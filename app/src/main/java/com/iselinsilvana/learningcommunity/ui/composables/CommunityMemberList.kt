package com.iselinsilvana.learningcommunity.ui.composables

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.iselinsilvana.learningcommunity.fixtures.DummyData
import com.iselinsilvana.learningcommunity.models.CommunityMemberUiModel
import com.iselinsilvana.learningcommunity.ui.theme.LearningCommunityTheme
import kotlinx.coroutines.flow.MutableStateFlow

@Composable
fun CommunityMemberList(
    modifier: Modifier = Modifier,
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

@Preview(showBackground = true)
@Composable
private fun CommunityMemberListPreview() {
    val pagingData = PagingData.from(DummyData.sampleMembers)
    val fakeDataFlow = MutableStateFlow(pagingData)
    val fakeConnections = remember { mutableStateOf(DummyData.sampleConnectionIds) }

    LearningCommunityTheme {
        CommunityMemberList(
            communityMembers = fakeDataFlow.collectAsLazyPagingItems(),
            connections = fakeConnections.value,
            setConnection = {memberId, newStatus ->
                if (newStatus) {
                    fakeConnections.value += setOf(memberId)
                } else {
                    fakeConnections.value -= setOf(memberId)
                }
            }
        )
    }
}