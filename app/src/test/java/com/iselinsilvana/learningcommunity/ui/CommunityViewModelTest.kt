package com.iselinsilvana.learningcommunity.ui

import androidx.paging.PagingData
import com.iselinsilvana.learningcommunity.data.CommunityMembersQueryHandler
import com.iselinsilvana.learningcommunity.models.CommunityMemberUiModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CommunityViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private lateinit var fakeQueryHandler: FakeQueryHandler
    private lateinit var viewModel: CommunityViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        fakeQueryHandler = FakeQueryHandler()
        viewModel = CommunityViewModel(fakeQueryHandler)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `connectionIds emits initial empty set`() = runTest {
        val connectionIds = viewModel.connectionIds.first()

        assertTrue(connectionIds.isEmpty())
    }

    @Test
    fun `connectionIds emits values from query handler`() = runTest {
        fakeQueryHandler.connectionIdsFlow.value = setOf(1, 2, 3)

        val connectionIds = viewModel.connectionIds.first()

        assertEquals(setOf(1, 2, 3), connectionIds)
    }

    @Test
    fun `setConnection with true adds connection`() = runTest {
        viewModel.setConnection(userId = 42, newConnectionStatus = true)

        assertEquals(42, fakeQueryHandler.lastSetConnectionUserId)
        assertEquals(true, fakeQueryHandler.lastSetConnectionStatus)
    }

    @Test
    fun `setConnection with false removes connection`() = runTest {
        viewModel.setConnection(userId = 99, newConnectionStatus = false)

        assertEquals(99, fakeQueryHandler.lastSetConnectionUserId)
        assertEquals(false, fakeQueryHandler.lastSetConnectionStatus)
    }
}

class FakeQueryHandler : CommunityMembersQueryHandler {
    val connectionIdsFlow = MutableStateFlow<Set<Int>>(emptySet())

    var lastSetConnectionUserId: Int? = null
    var lastSetConnectionStatus: Boolean? = null

    override fun getCommunityMembers(): Flow<PagingData<CommunityMemberUiModel>> {
        return flowOf(PagingData.empty())
    }

    override fun getConnectionIds(): Flow<Set<Int>> {
        return connectionIdsFlow
    }

    override suspend fun setConnection(userId: Int, newConnectionStatus: Boolean) {
        lastSetConnectionUserId = userId
        lastSetConnectionStatus = newConnectionStatus
    }
}
