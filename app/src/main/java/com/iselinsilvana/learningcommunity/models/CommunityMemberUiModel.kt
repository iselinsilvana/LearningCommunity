package com.iselinsilvana.learningcommunity.models

import com.iselinsilvana.learningcommunity.data.local.entities.CommunityMemberEntity

class CommunityMemberUiModel(
    val id: Int,
    val firstName: String,
    val pictureUrl: String?,
    val primaryNative: String?,
    val primaryLearning: String?,
    val connections: Int,
)

internal fun CommunityMemberEntity.toCommunityMemberResult(): CommunityMemberUiModel =
    CommunityMemberUiModel(
        id = this.id,
        firstName = this.firstName ?: "Nemo",
        pictureUrl = this.pictureUrl,
        primaryNative = this.natives.firstOrNull(),
        primaryLearning = this.learns.firstOrNull(),
        connections = this.referenceCnt ?: 0,
    )