package com.example.learningcommunity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import androidx.paging.cachedIn
import androidx.paging.map
import com.example.learningcommunity.models.CommunityMemberResult
import com.example.learningcommunity.models.CommunityMemberWithConnectionStatus
import com.example.learningcommunity.models.LearningCommunityDatabase
import com.example.learningcommunity.models.toCommunityMemberResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CommunityViewModel(
    communityService: CommunityService,
    communityDatabase: LearningCommunityDatabase
) : ViewModel() {

    val communityMemberDao = communityDatabase.communityMemberDao()
    @OptIn(ExperimentalPagingApi::class)
    val communityMembersPagingFlow: Flow<PagingData<CommunityMemberResult>> = Pager<Int, CommunityMemberWithConnectionStatus>(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        remoteMediator = CommunityMemberMediator(
            lastMemberId = null,
            database = communityDatabase,
            networkService = communityService
        ),
        pagingSourceFactory = {
            communityMemberDao.getMembersWithConnectionStatus()
        }
    ).flow.map { pagingData -> pagingData.map { it.toCommunityMemberResult() } }.cachedIn(viewModelScope)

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