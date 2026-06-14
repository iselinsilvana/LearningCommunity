package com.example.learningcommunity

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import arrow.core.Either
import kotlinx.coroutines.launch

class CommunityViewModel(
    private val communityService: CommunityService
) : ViewModel() {

/*    init {
        fetchCommunityMembers()
    }*/

    internal fun fetchCommunityMembers() {
        viewModelScope.launch {
            val members = communityService.getCommunityMembers(1)
            when (members) {
                is Either.Right -> {
                    Log.d("iselin", "members is right")
                }
                is Either.Left -> {
                    Log.d("iselin", "members is left")
                }
            }
        }
    }
}