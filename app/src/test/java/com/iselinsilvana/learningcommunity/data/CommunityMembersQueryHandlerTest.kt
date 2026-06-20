package com.iselinsilvana.learningcommunity.data

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.iselinsilvana.learningcommunity.data.local.daos.CommunityMemberDAO
import com.iselinsilvana.learningcommunity.data.local.daos.ConnectionIdDAO
import com.iselinsilvana.learningcommunity.data.local.entities.CommunityMemberEntity
import com.iselinsilvana.learningcommunity.data.local.entities.ConnectionIdEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock

class CommunityMembersQueryHandlerTest {

    private lateinit var fakeConnectionIdDao: FakeConnectionIdDAO
    private lateinit var fakeCommunityMemberDao: FakeCommunityMemberDAO
    private lateinit var mockMediator: CommunityMemberMediator
    private lateinit var queryHandler: CommunityMembersQueryHandlerImpl

    @Before
    fun setup() {
        fakeConnectionIdDao = FakeConnectionIdDAO()
        fakeCommunityMemberDao = FakeCommunityMemberDAO()
        mockMediator = mock()
        queryHandler = CommunityMembersQueryHandlerImpl(
            communityMemberDao = fakeCommunityMemberDao,
            connectionIdDao = fakeConnectionIdDao,
            communityMemberMediator = mockMediator
        )
    }

    @Test
    fun `getConnectionIds returns empty set when no connections`() = runTest {
        val result = queryHandler.getConnectionIds().first()

        assertTrue(result.isEmpty())
    }

    @Test
    fun `getConnectionIds returns set of connection ids`() = runTest {
        fakeConnectionIdDao.connectionIds.value = listOf(1, 2, 3)

        val result = queryHandler.getConnectionIds().first()

        assertEquals(setOf(1, 2, 3), result)
    }

    @Test
    fun `getConnectionIds converts list to set removing duplicates`() = runTest {
        fakeConnectionIdDao.connectionIds.value = listOf(1, 2, 2, 3, 3, 3)

        val result = queryHandler.getConnectionIds().first()

        assertEquals(setOf(1, 2, 3), result)
    }

    @Test
    fun `setConnection with true inserts connection`() = runTest {
        queryHandler.setConnection(userId = 42, newConnectionStatus = true)

        assertTrue(fakeConnectionIdDao.insertedIds.contains(42))
        assertTrue(fakeConnectionIdDao.deletedIds.isEmpty())
    }

    @Test
    fun `setConnection with false deletes connection`() = runTest {
        queryHandler.setConnection(userId = 42, newConnectionStatus = false)

        assertTrue(fakeConnectionIdDao.deletedIds.contains(42))
        assertTrue(fakeConnectionIdDao.insertedIds.isEmpty())
    }

    @Test
    fun `multiple setConnection calls track all operations`() = runTest {
        queryHandler.setConnection(userId = 1, newConnectionStatus = true)
        queryHandler.setConnection(userId = 2, newConnectionStatus = true)
        queryHandler.setConnection(userId = 3, newConnectionStatus = false)

        assertEquals(listOf(1, 2), fakeConnectionIdDao.insertedIds)
        assertEquals(listOf(3), fakeConnectionIdDao.deletedIds)
    }
}

class FakeConnectionIdDAO : ConnectionIdDAO {
    val connectionIds = MutableStateFlow<List<Int>>(emptyList())
    val insertedIds = mutableListOf<Int>()
    val deletedIds = mutableListOf<Int>()

    override fun getAll(): List<ConnectionIdEntity> {
        return connectionIds.value.map { ConnectionIdEntity(it) }
    }

    override fun getConnectionIds(): Flow<List<Int>> {
        return connectionIds
    }

    override suspend fun insert(connectionIdEntity: ConnectionIdEntity) {
        insertedIds.add(connectionIdEntity.id)
    }

    override suspend fun delete(connectionIdEntity: ConnectionIdEntity) {
        deletedIds.add(connectionIdEntity.id)
    }

    override fun clearAll() {
        connectionIds.value = emptyList()
        insertedIds.clear()
        deletedIds.clear()
    }
}

class FakeCommunityMemberDAO : CommunityMemberDAO {
    override fun getMembers(): PagingSource<Int, CommunityMemberEntity> {
        return object : PagingSource<Int, CommunityMemberEntity>() {
            override fun getRefreshKey(state: PagingState<Int, CommunityMemberEntity>): Int? = null
            override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CommunityMemberEntity> {
                return LoadResult.Page(emptyList(), null, null)
            }
        }
    }

    override suspend fun insertAll(communityMemberEntities: List<CommunityMemberEntity>) {}
    override suspend fun delete(communityMemberEntity: CommunityMemberEntity) {}
    override suspend fun clearAll() {}
}

