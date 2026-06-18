package com.example.learningcommunity.models

import java.util.UUID

class CommunityMemberResult(
    val id: Int,
    val uniqueId: String = generateRandomId(),
    val firstName: String,
    val pictureUrl: String?,
    val primaryNative: String?,
    val primaryLearning: String?,
    val connections: Int,
    val savedConnection: Boolean = false
)

internal fun CommunityMemberWithConnectionStatus.toCommunityMemberResult(): CommunityMemberResult =
    CommunityMemberResult(
        id = this.id,
        firstName = this.firstName ?: "Nemo",
        pictureUrl = this.pictureUrl,
        primaryNative = this.natives.firstOrNull(),
        primaryLearning = this.learns.firstOrNull(),
        connections = this.referenceCnt ?: 0,
        savedConnection = this.isConnected
    )

private fun generateRandomId(): String {
    return UUID.randomUUID().toString()
}