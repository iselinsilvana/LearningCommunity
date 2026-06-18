package com.example.learningcommunity.models

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase

@Entity(tableName = "connection_ids")
data class ConnectionIdEntity(
    @PrimaryKey val id: Int
)

@Dao
interface ConnectionIdDAO {
    @Query("SELECT * FROM connection_ids")
    fun getAll(): List<ConnectionIdEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(connectionIdEntity: ConnectionIdEntity)

    @Delete
    fun delete(connectionIdEntity: ConnectionIdEntity)

    @Query("DELETE FROM connection_ids")
    fun clearAll()
}

@Database(entities = [ConnectionIdEntity::class], version = 2)
abstract class LearningCommunityDatabase() : RoomDatabase() {
    abstract fun connectionIdDao(): ConnectionIdDAO

    companion object Companion {
        fun createDatabase(applicationContext: Context) : LearningCommunityDatabase {
            return Room.databaseBuilder(
                applicationContext,
                LearningCommunityDatabase::class.java,
                "learning_community"
            ).build()
        }
    }
}