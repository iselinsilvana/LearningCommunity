package com.iselinsilvana.learningcommunity.data.remote

import arrow.core.Either
import retrofit2.http.GET
import retrofit2.http.Path

interface CommunityService {

    @GET("community_{page}.json")
    suspend fun getCommunityMembers(@Path("page") page: Int): Either<Throwable, CommunityMembersResponse>
}