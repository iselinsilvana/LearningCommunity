package com.example.learningcommunity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.example.learningcommunity.ui.composables.CommunityMember
import com.example.learningcommunity.ui.theme.Dimensions
import com.example.learningcommunity.ui.theme.LearningCommunityTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    private val viewModel: CommunityViewModel by viewModel()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningCommunityTheme {
                val communityMemberFlow =
                    viewModel.communityMembersPagingFlow.collectAsLazyPagingItems()
                val connectionIdsFlow by
                    viewModel.connectionIdsFlow.collectAsState()
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            modifier = Modifier.shadow(Dimensions.elevation),
                            title = { Text(stringResource(R.string.app_bar_title)) }
                        )
                    }
                ) { innerPadding ->
                    LazyColumn(
                        modifier = Modifier
                            .padding(innerPadding)
                            .consumeWindowInsets(innerPadding),
                        state = rememberLazyListState()
                    ) {
                        items(
                            count = communityMemberFlow.itemCount,
                            key = communityMemberFlow.itemKey { it.id }
                        ) { index ->
                            val communityMember = communityMemberFlow[index]
                            if (communityMember != null) {
                                CommunityMember(communityMember = communityMember, connections = connectionIdsFlow, setConnectionStatus = viewModel::setConnection)
                                HorizontalDivider()
                            }
                        }
                    }
                }
            }
        }
    }
}