package com.example.learningcommunity.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.learningcommunity.data.local.daos.CommunityMemberDAO
import com.example.learningcommunity.data.local.daos.ConnectionIdDAO
import com.example.learningcommunity.data.local.daos.RemoteKeyDAO
import com.example.learningcommunity.data.local.entities.CommunityMemberEntity
import com.example.learningcommunity.data.local.entities.ConnectionIdEntity
import com.example.learningcommunity.data.local.entities.RemoteKeyEntity

@Database(entities = [CommunityMemberEntity::class, ConnectionIdEntity::class, RemoteKeyEntity::class], version = 2)
@TypeConverters(Converters::class)
abstract class LearningCommunityDatabase() : RoomDatabase() {
    abstract fun communityMemberDao(): CommunityMemberDAO
    abstract fun connectionIdDao(): ConnectionIdDAO
    abstract fun remoteKeyDao(): RemoteKeyDAO
}