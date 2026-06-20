package com.iselinsilvana.learningcommunity.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "remote_keys")
data class RemoteKeyEntity(@PrimaryKey val memberId: Int, val nextKey: Int?)