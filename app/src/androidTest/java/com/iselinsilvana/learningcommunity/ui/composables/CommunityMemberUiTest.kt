package com.iselinsilvana.learningcommunity.ui.composables

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.iselinsilvana.learningcommunity.fixtures.DummyData
import com.iselinsilvana.learningcommunity.ui.theme.LearningCommunityTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class CommunityMemberUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun displaysName() {
        composeTestRule.setContent {
            LearningCommunityTheme {
                CommunityMember(
                    communityMember = DummyData.tobi,
                    connections = emptySet(),
                    setConnectionStatus = { _, _ -> }
                )
            }
        }

        composeTestRule.onNodeWithText("Tobi").assertIsDisplayed()
    }

    @Test
    fun displaysNewBadge_whenNoConnections() {
        composeTestRule.setContent {
            LearningCommunityTheme {
                CommunityMember(
                    communityMember = DummyData.memberWithNoConnections,
                    connections = emptySet(),
                    setConnectionStatus = { _, _ -> }
                )
            }
        }

        composeTestRule.onNodeWithText("NEW").assertIsDisplayed()
    }

    @Test
    fun displaysConnectionCount_whenHasConnections() {
        composeTestRule.setContent {
            LearningCommunityTheme {
                CommunityMember(
                    communityMember = DummyData.memberWithConnections,
                    connections = emptySet(),
                    setConnectionStatus = { _, _ -> }
                )
            }
        }

        composeTestRule.onNodeWithText("10").assertIsDisplayed()
    }

    @Test
    fun displaysOutlinedThumbsUp_whenNotConnected() {
        composeTestRule.setContent {
            LearningCommunityTheme {
                CommunityMember(
                    communityMember = DummyData.tobi,
                    connections = emptySet(),
                    setConnectionStatus = { _, _ -> }
                )
            }
        }

        composeTestRule
            .onNodeWithContentDescription("Thumbs up outline")
            .assertIsDisplayed()
    }

    @Test
    fun displaysFilledThumbsUp_whenConnected() {
        composeTestRule.setContent {
            LearningCommunityTheme {
                CommunityMember(
                    communityMember = DummyData.tobi,
                    connections = setOf(DummyData.tobi.id),
                    setConnectionStatus = { _, _ -> }
                )
            }
        }

        composeTestRule
            .onNodeWithContentDescription("Thumbs up filled")
            .assertIsDisplayed()
    }

    @Test
    fun clickingThumbsUp_callsSetConnectionStatus() {
        var capturedUserId: Int? = null
        var capturedStatus: Boolean? = null

        composeTestRule.setContent {
            LearningCommunityTheme {
                CommunityMember(
                    communityMember = DummyData.tobi,
                    connections = emptySet(),
                    setConnectionStatus = { userId, isConnected ->
                        capturedUserId = userId
                        capturedStatus = isConnected
                    }
                )
            }
        }

        composeTestRule
            .onNodeWithContentDescription("Thumbs up outline")
            .performClick()

        assertEquals(DummyData.tobi.id, capturedUserId)
        assertEquals(true, capturedStatus)
    }

    @Test
    fun clickingFilledThumbsUp_disconnects() {
        var capturedStatus: Boolean? = null

        composeTestRule.setContent {
            LearningCommunityTheme {
                CommunityMember(
                    communityMember = DummyData.tobi,
                    connections = setOf(DummyData.tobi.id),
                    setConnectionStatus = { _, isConnected ->
                        capturedStatus = isConnected
                    }
                )
            }
        }

        composeTestRule
            .onNodeWithContentDescription("Thumbs up filled")
            .performClick()

        assertEquals(false, capturedStatus)
    }
}
