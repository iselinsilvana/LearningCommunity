package com.iselinsilvana.learningcommunity.data.local.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.iselinsilvana.learningcommunity.data.local.entities.ConnectionIdEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ConnectionIdDAO {
    @Query("SELECT * FROM connection_ids")
    fun getAll(): List<ConnectionIdEntity>

    @Query("SELECT id FROM connection_ids")
    fun getConnectionIds(): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insert(connectionIdEntity: ConnectionIdEntity)

    @Delete
    suspend fun delete(connectionIdEntity: ConnectionIdEntity)

    @Query("DELETE FROM connection_ids")
    fun clearAll()
}