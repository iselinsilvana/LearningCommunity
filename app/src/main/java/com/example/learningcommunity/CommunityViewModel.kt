package com.example.learningcommunity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.example.learningcommunity.models.CommunityMemberResult
import com.example.learningcommunity.models.toCommunityMemberResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CommunityViewModel(
    private val communityService: CommunityService
) : ViewModel() {

    val communityMembersPagingFlow: Flow<PagingData<CommunityMemberResult>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        pagingSourceFactory = {
            CommunityMembersPagingSource(
                communityService
            )
        }
    ).flow.map { pagingData -> pagingData.map { it.toCommunityMemberResult() } }.cachedIn(viewModelScope)

}