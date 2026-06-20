package com.example.learningcommunity.data.local

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query

@Entity(tableName = "remote_keys")
data class RemoteKeyEntity(@PrimaryKey val memberId: Int, val nextKey: Int?)

@Dao
interface RemoteKeyDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(ids: List<RemoteKeyEntity>)

    // replace all entries with this key to have nextkey = null
    @Query("UPDATE remote_keys SET nextKey = NULL WHERE nextKey = :outdatedKey")
    suspend fun setNextKeyToNull(outdatedKey: Int)

    @Query("SELECT * FROM remote_keys WHERE memberId = :id")
    suspend fun remoteKeyByMemberId(id: Int): RemoteKeyEntity
}