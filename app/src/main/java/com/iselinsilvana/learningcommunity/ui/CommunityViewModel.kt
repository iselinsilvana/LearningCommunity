package com.iselinsilvana.learningcommunity.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.iselinsilvana.learningcommunity.data.CommunityMembersQueryHandler
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CommunityViewModel(
    private val communityMembersQueryHandler: CommunityMembersQueryHandler
) : ViewModel() {
    val communityMembers = communityMembersQueryHandler.getCommunityMembers().cachedIn(
        viewModelScope
    )
    val connectionIds = communityMembersQueryHandler.getConnectionIds().stateIn(
        scope = viewModelScope,
        started = SharingStarted.Companion.WhileSubscribed(),
        initialValue = emptySet()
    )

    fun setConnection(userId: Int, newConnectionStatus: Boolean) {
        viewModelScope.launch {
            communityMembersQueryHandler.setConnection(userId = userId, newConnectionStatus = newConnectionStatus)
        }
    }

}