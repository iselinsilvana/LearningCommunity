package com.iselinsilvana.learningcommunity.data

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.iselinsilvana.learningcommunity.data.local.daos.CommunityMemberDAO
import com.iselinsilvana.learningcommunity.models.CommunityMemberUiModel
import com.iselinsilvana.learningcommunity.data.local.daos.ConnectionIdDAO
import com.iselinsilvana.learningcommunity.data.local.entities.ConnectionIdEntity
import com.iselinsilvana.learningcommunity.models.toCommunityMemberResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface CommunityMembersQueryHandler {
    fun getCommunityMembers(): Flow<PagingData<CommunityMemberUiModel>>
    fun getConnectionIds(): Flow<Set<Int>>
    suspend fun setConnection(userId: Int, newConnectionStatus: Boolean)
}

class CommunityMembersQueryHandlerImpl(
    private val communityMemberDao: CommunityMemberDAO,
    private val connectionIdDao: ConnectionIdDAO,
    private val communityMemberMediator: CommunityMemberMediator
) : CommunityMembersQueryHandler {
    @OptIn(ExperimentalPagingApi::class)
    override fun getCommunityMembers(): Flow<PagingData<CommunityMemberUiModel>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        remoteMediator = communityMemberMediator,
        pagingSourceFactory = {
            communityMemberDao.getMembers()
        }
    ).flow.map { pagingData -> pagingData.map { it.toCommunityMemberResult() } }

    override fun getConnectionIds(): Flow<Set<Int>> = connectionIdDao.getConnectionIds().map {
        it.toSet()
    }

    override suspend fun setConnection(userId: Int, newConnectionStatus: Boolean) {
        if (newConnectionStatus) {
            connectionIdDao.insert(ConnectionIdEntity(userId))
        } else {
            connectionIdDao.delete(ConnectionIdEntity(userId))
        }
    }
}