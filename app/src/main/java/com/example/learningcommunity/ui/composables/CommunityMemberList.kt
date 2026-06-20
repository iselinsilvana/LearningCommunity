package com.example.learningcommunity.ui.composables

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemKey
import com.example.learningcommunity.models.CommunityMemberUiModel

@Composable
fun CommunityMemberList(
    modifier: Modifier,
    communityMembers: LazyPagingItems<CommunityMemberUiModel>,
    connections: Set<Int>,
    setConnection: (userId: Int, isConnected: Boolean) -> Unit
) {
    LazyColumn(modifier = modifier) {
        items(
            count = communityMembers.itemCount,
            key = communityMembers.itemKey { it.id }
        ) { index ->
            val communityMember = communityMembers[index]
            if (communityMember != null) {
                if (index != 0) {
                    HorizontalDivider()
                }
                CommunityMember(
                    communityMember = communityMember,
                    connections = connections,
                    setConnectionStatus = setConnection
                )
            }
        }
    }
}