package com.example.learningcommunity

import arrow.core.Either
import com.example.learningcommunity.models.CommunityMembersResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface CommunityService {

    @GET("community_{page}.json")
    suspend fun getCommunityMembers(@Path("page") page: Int): Either<Throwable, CommunityMembersResponse>
}