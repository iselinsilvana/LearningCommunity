package com.example.learningcommunity

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import arrow.core.Either
import com.example.learningcommunity.models.CommunityMemberResult
import com.example.learningcommunity.models.toCommunityMemberResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.getAndUpdate
import kotlinx.coroutines.launch

class CommunityViewModel(
    private val communityService: CommunityService
) : ViewModel() {

    private val _communityMembers = MutableStateFlow(emptyList<CommunityMemberResult>())
    val communityMembers: StateFlow<List<CommunityMemberResult>> = _communityMembers

    init {
        fetchCommunityMembers()
    }

    private fun fetchCommunityMembers() {
        viewModelScope.launch {
            val members = communityService.getCommunityMembers(1)
            when (members) {
                is Either.Right -> {
                    Log.d("iselin", "members is right. ${members.value}")
                   val test =  members.value.memberList.map { it.toCommunityMemberResult() }
                    _communityMembers.getAndUpdate {
                        it + test
                    }
                }
                is Either.Left -> {
                    Log.d("iselin", "members is left. ${members.value}")
                }
            }
        }
    }
}