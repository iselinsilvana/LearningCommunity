package com.example.learningcommunity

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import arrow.core.Either
import com.example.learningcommunity.data.remote.CommunityService
import com.example.learningcommunity.data.remote.CommunityMember

class CommunityMembersPagingSource(
    val communityService: CommunityService
) : PagingSource<Int, CommunityMember>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CommunityMember> {
        val nextPageNumber = params.key ?: 1
        val response = communityService.getCommunityMembers(nextPageNumber)

        return when (response) {
            is Either.Right -> {
                LoadResult.Page(
                    data = response.value.memberList,
                    prevKey = null,
                    nextKey = nextPageNumber + 1
                )
            }
            is Either.Left -> {
                Log.d("iselin", "paging response is left. ${response.value}")
                LoadResult.Error(response.value)
            }
        }
    }

    override fun getRefreshKey(state: PagingState<Int, CommunityMember>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}