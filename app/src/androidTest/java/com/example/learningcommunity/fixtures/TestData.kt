package com.example.learningcommunity.fixtures

import com.example.learningcommunity.models.CommunityMemberUiModel

object TestData {
    val tobi = CommunityMemberUiModel(
        id = 1,
        firstName = "Tobi",
        pictureUrl = "https://tandem2019.web.app/img/pic1.png",
        primaryNative = "de",
        primaryLearning = "en",
        connections = 0
    )

    val luca = CommunityMemberUiModel(
        id = 2,
        firstName = "Luca",
        pictureUrl = "https://tandem2019.web.app/img/pic1.png",
        primaryNative = "de",
        primaryLearning = "en",
        connections = 10
    )

    val memberWithNoConnections = tobi
    val memberWithConnections = luca
}
