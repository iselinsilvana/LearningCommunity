package com.iselinsilvana.learningcommunity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.paging.compose.collectAsLazyPagingItems
import com.iselinsilvana.learningcommunity.ui.CommunityViewModel
import com.iselinsilvana.learningcommunity.ui.composables.CommunityMemberList
import com.iselinsilvana.learningcommunity.ui.theme.Dimensions
import com.iselinsilvana.learningcommunity.ui.theme.LearningCommunityTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    private val viewModel: CommunityViewModel by viewModel()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningCommunityTheme {
                val communityMembers =
                    viewModel.communityMembers.collectAsLazyPagingItems()
                val connectionIds by
                    viewModel.connectionIds.collectAsState()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            modifier = Modifier.shadow(Dimensions.elevation),
                            title = { Text(stringResource(R.string.app_bar_title)) }
                        )
                    }
                ) { innerPadding ->
                    CommunityMemberList(
                        modifier = Modifier
                            .padding(innerPadding)
                            .consumeWindowInsets(innerPadding),
                        communityMembers = communityMembers,
                        connections = connectionIds,
                        setConnection = viewModel::setConnection
                    )
                }
            }
        }
    }
}