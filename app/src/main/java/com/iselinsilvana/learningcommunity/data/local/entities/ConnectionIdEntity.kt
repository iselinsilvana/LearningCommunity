package com.iselinsilvana.learningcommunity.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "connection_ids")
data class ConnectionIdEntity(
    @PrimaryKey val id: Int
)