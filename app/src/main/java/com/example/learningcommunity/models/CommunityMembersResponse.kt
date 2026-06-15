package com.example.learningcommunity.models

import kotlinx.serialization.Serializable

@Serializable
data class CommunityMembersResponse(
    val response: List<CommunityMember>
)

@Serializable
data class CommunityMember(
    val id: Int,
    val topic: String?,
    val firstName: String?,
    val pictureUrl: String?,
    val natives: List<String?>,
    val learns: List<String?>,
    val referenceCnt: Int?
)