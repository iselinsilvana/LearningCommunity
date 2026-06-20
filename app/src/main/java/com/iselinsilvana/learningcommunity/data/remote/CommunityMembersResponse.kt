package com.iselinsilvana.learningcommunity.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CommunityMembersResponse(
    @SerialName("response") val memberList: List<CommunityMember>
)

@Serializable
data class CommunityMember(
    val id: Int,
    val topic: String?,
    val firstName: String?,
    val pictureUrl: String?,
    val natives: List<String>,
    val learns: List<String>,
    val referenceCnt: Int?
)