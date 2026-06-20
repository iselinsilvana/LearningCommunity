package com.example.learningcommunity.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [CommunityMemberEntity::class, ConnectionIdEntity::class, RemoteKeyEntity::class], version = 2)
@TypeConverters(Converters::class)
abstract class LearningCommunityDatabase() : RoomDatabase() {
    abstract fun communityMemberDao(): CommunityMemberDAO
    abstract fun connectionIdDao(): ConnectionIdDAO
    abstract fun remoteKeyDao(): RemoteKeyDAO
}