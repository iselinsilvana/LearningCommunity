package com.example.learningcommunity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CommunityViewModel(
    private val communityMembersQueryHandler: CommunityMembersQueryHandler
) : ViewModel() {
    val communityMembers = communityMembersQueryHandler.getCommunityMembers().cachedIn(viewModelScope)
    val connectionIds = communityMembersQueryHandler.getConnectionIds().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = emptySet()
    )

    fun setConnection(userId: Int, newConnectionStatus: Boolean) {
        viewModelScope.launch {
            communityMembersQueryHandler.setConnection(userId = userId, newConnectionStatus = newConnectionStatus)
        }
    }

}