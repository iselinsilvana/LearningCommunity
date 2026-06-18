package com.example.learningcommunity.models

import android.content.Context
import androidx.room.ColumnInfo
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
import androidx.room.TypeConverter
import androidx.room.TypeConverters

@Entity(tableName = "community_members")
data class CommunityMemberEntity(
    @PrimaryKey val id: Int,
    @ColumnInfo(name = "first_name") val firstName: String?,
    @ColumnInfo(name = "picture_url") val pictureUrl: String?,
    val natives: List<String>,
    val learns: List<String>,
    val referenceCnt: Int?
)

class Converters {
    @TypeConverter
    fun fromListOfStrings(list: List<String>?): String? {
        return list?.joinToString(",")
    }

    @TypeConverter
    fun toListOfStrings(value: String?): List<String>? {
        return value?.split(",")?.map { it.trim() }
    }
}

@Dao
interface CommunityMemberDAO {
    @Query("SELECT * FROM community_members")
    fun getAll(): List<CommunityMemberEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(vararg communityMemberEntities: CommunityMemberEntity)

    @Delete
    fun delete(communityMemberEntity: CommunityMemberEntity)

    @Query("DELETE FROM community_members")
    fun clearAll()

    @Query(
        "SELECT * FROM community_members " +
        "LEFT JOIN connection_ids ON connection_ids.id = community_members.id"
    )
    fun getAllMembersAndConnectionStatus(): List<CommunityMemberEntity>
}

@Database(entities = [CommunityMemberEntity::class, ConnectionIdEntity::class], version = 2)
@TypeConverters(Converters::class)
abstract class LearningCommunityDatabase() : RoomDatabase() {
    abstract fun communityMemberDao(): CommunityMemberDAO
    abstract fun connectionIdDao(): ConnectionIdDAO

    companion object {
        fun createDatabase(applicationContext: Context): LearningCommunityDatabase {
            return Room.databaseBuilder(
                applicationContext,
                LearningCommunityDatabase::class.java,
                "learning_community"
            ).build()
        }
    }
}