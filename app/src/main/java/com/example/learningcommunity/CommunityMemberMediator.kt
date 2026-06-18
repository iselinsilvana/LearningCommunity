package com.example.learningcommunity

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import arrow.core.Either
import com.example.learningcommunity.models.CommunityMemberWithConnectionStatus
import com.example.learningcommunity.models.LearningCommunityDatabase
import com.example.learningcommunity.models.RemoteKeyEntity
import com.example.learningcommunity.models.toEntity
import retrofit2.HttpException
import java.io.IOException

private const val elementsInNetworkResponse = 20

@OptIn(ExperimentalPagingApi::class)
class CommunityMemberMediator(
    private val lastMemberId: Int?,
    private val database: LearningCommunityDatabase,
    private val networkService: CommunityService
) : RemoteMediator<Int, CommunityMemberWithConnectionStatus>() {
    val communityMemberDao = database.communityMemberDao()
    val remoteKeyDao = database.remoteKeyDao()

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, CommunityMemberWithConnectionStatus>
    ): MediatorResult {
        return try {
            val loadKey = when (loadType) {
                LoadType.REFRESH -> null
                LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
                LoadType.APPEND -> {
                    // if last member seen is null, we need to start at the beginning
                    lastMemberId?.let {
                        val remoteKey = database.withTransaction {
                            remoteKeyDao.remoteKeyByMemberId(id = it)
                        }

                        // if remote key of the last seen item is null, we reached the end of the list
                        remoteKey.nextKey
                            ?: return MediatorResult.Success(
                                endOfPaginationReached = true
                            )
                    }
                }
            }

            val currentPage = loadKey ?: 1
            val response = networkService.getCommunityMembers(page = currentPage)

            return when (response) {
                is Either.Left -> {
                    val throwable = response.value

                    // if we try to get more items after the end of the list, we will get a 404 response.
                    // if the last page has 20 items exactly, we will not know that it is the last
                    if (throwable is HttpException && throwable.code() == 404 && loadKey != null) {
                        // have to set remoteKey.nextKey to null
                        database.withTransaction {
                            remoteKeyDao.setNextKeyToNull(loadKey)
                        }
                        // todo: find out what is correct in this case, to throw or to send a success
                        return MediatorResult.Success(
                            endOfPaginationReached = true
                        )
                    } else throw response.value
                }

                is Either.Right -> {
                    database.withTransaction {
                        val memberList = response.value.memberList

                        // if there are less than 20 results, we know we reached the end of the list
                        val hasNextPage = memberList.size >= elementsInNetworkResponse

                        // let's update the remote key table with the next page for the items we just got
                        database.withTransaction {
                            val nextKey = if (hasNextPage) currentPage + 1 else null
                            val listOfRemoteKeyEntities = memberList.map { member ->
                                RemoteKeyEntity(
                                    memberId = member.id,
                                    nextKey = nextKey
                                )
                            }
                            remoteKeyDao.insertAll(listOfRemoteKeyEntities)
                        }

                        if (loadType == LoadType.REFRESH) {
                            communityMemberDao.clearAll()
                        }
                        val entities = response.value.memberList.map { it.toEntity() }
                        communityMemberDao.insertAll(entities)

                        MediatorResult.Success(endOfPaginationReached = hasNextPage)
                    }
                }
            }
        } catch (e: IOException) {
            MediatorResult.Error(e)
        } catch (e: HttpException) {
            MediatorResult.Error(e)
        }
    }
}