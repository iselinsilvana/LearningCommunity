package com.example.learningcommunity.models

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "connection_ids")
data class ConnectionIdEntity(
    @PrimaryKey val id: Int
)

@Dao
interface ConnectionIdDAO {
    @Query("SELECT * FROM connection_ids")
    fun getAll(): List<ConnectionIdEntity>

    @Query("SELECT id FROM connection_ids")
    fun getConnectionIds(): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(connectionIdEntity: ConnectionIdEntity)

    @Delete
    fun delete(connectionIdEntity: ConnectionIdEntity)

    @Query("DELETE FROM connection_ids")
    fun clearAll()
}