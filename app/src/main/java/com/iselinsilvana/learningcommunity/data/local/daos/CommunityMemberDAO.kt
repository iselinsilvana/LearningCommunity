package com.iselinsilvana.learningcommunity.data.local.daos

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.iselinsilvana.learningcommunity.data.local.entities.CommunityMemberEntity

@Dao
interface CommunityMemberDAO {
    @Query("SELECT * FROM community_members")
    fun getMembers(): PagingSource<Int, CommunityMemberEntity>

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertAll(communityMemberEntities: List<CommunityMemberEntity>)

    @Delete
    suspend fun delete(communityMemberEntity: CommunityMemberEntity)

    @Query("DELETE FROM community_members")
    suspend fun clearAll()
}