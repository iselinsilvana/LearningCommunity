package com.example.learningcommunity.models

import androidx.paging.PagingSource
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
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

data class CommunityMemberWithConnectionStatus(
    @PrimaryKey val id: Int,
    @ColumnInfo(name = "first_name") val firstName: String?,
    @ColumnInfo(name = "picture_url") val pictureUrl: String?,
    val natives: List<String>,
    val learns: List<String>,
    val referenceCnt: Int?,
    val isConnected: Boolean,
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

fun CommunityMember.toEntity() = CommunityMemberEntity(
    id = this.id,
    firstName = this.firstName,
    pictureUrl = this.pictureUrl,
    natives = this.natives,
    learns = this.learns,
    referenceCnt = this.referenceCnt
)

@Dao
interface CommunityMemberDAO {
    @Query("SELECT * FROM community_members")
    fun getMembers(): PagingSource<Int, CommunityMemberEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(communityMemberEntities: List<CommunityMemberEntity>)

    @Delete
    suspend fun delete(communityMemberEntity: CommunityMemberEntity)

    @Query("DELETE FROM community_members")
    suspend fun clearAll()
}

@Database(entities = [CommunityMemberEntity::class, ConnectionIdEntity::class, RemoteKeyEntity::class], version = 2)
@TypeConverters(Converters::class)
abstract class LearningCommunityDatabase() : RoomDatabase() {
    abstract fun communityMemberDao(): CommunityMemberDAO
    abstract fun connectionIdDao(): ConnectionIdDAO
    abstract fun remoteKeyDao(): RemoteKeyDAO
}