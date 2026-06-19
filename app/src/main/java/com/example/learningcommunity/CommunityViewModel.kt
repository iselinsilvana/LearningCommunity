package com.example.learningcommunity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import androidx.room.withTransaction
import com.example.learningcommunity.models.CommunityMemberResult
import com.example.learningcommunity.models.ConnectionIdEntity
import com.example.learningcommunity.models.LearningCommunityDatabase
import com.example.learningcommunity.models.toCommunityMemberResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CommunityViewModel(
    communityService: CommunityService,
    private val communityDatabase: LearningCommunityDatabase
) : ViewModel() {

    val communityMemberDao = communityDatabase.communityMemberDao()
    val connectionDao = communityDatabase.connectionIdDao()

    @OptIn(ExperimentalPagingApi::class)
    val communityMembersPagingFlow: Flow<PagingData<CommunityMemberResult>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        remoteMediator = CommunityMemberMediator(
            database = communityDatabase,
            networkService = communityService
        ),
        pagingSourceFactory = {
            communityMemberDao.getMembers()
        }
    ).flow.map { pagingData -> pagingData.map { it.toCommunityMemberResult() } }
        .cachedIn(viewModelScope)

    val connectionIdsFlow = connectionDao.getConnectionIds().map {
        it.toSet()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = emptySet()
    )

    fun setConnection(userId: Int, newConnectionStatus: Boolean) {
        viewModelScope.launch {
            communityDatabase.withTransaction {
                if (newConnectionStatus) {
                    communityDatabase.connectionIdDao().insert(ConnectionIdEntity(userId))
                } else {
                    communityDatabase.connectionIdDao().delete(ConnectionIdEntity(userId))
                }
            }
        }
    }

}