package com.iselinsilvana.learningcommunity.data.local.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.iselinsilvana.learningcommunity.data.local.entities.RemoteKeyEntity

@Dao
interface RemoteKeyDAO {
    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertAll(ids: List<RemoteKeyEntity>)

    // replace all entries with this key to have nextkey = null
    @Query("UPDATE remote_keys SET nextKey = NULL WHERE nextKey = :outdatedKey")
    suspend fun setNextKeyToNull(outdatedKey: Int)

    @Query("SELECT * FROM remote_keys WHERE memberId = :id")
    suspend fun remoteKeyByMemberId(id: Int): RemoteKeyEntity
}