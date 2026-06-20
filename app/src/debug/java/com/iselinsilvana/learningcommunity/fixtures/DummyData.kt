package com.iselinsilvana.learningcommunity.fixtures

import com.iselinsilvana.learningcommunity.models.CommunityMemberUiModel

object DummyData {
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

    val arnauld = CommunityMemberUiModel(
        id = 3,
        firstName = "Arnauld",
        pictureUrl = "https://tandem2019.web.app/img/pic1.png",
        primaryNative = "de",
        primaryLearning = "ko",
        connections = 0
    )

    val jenie = CommunityMemberUiModel(
        id = 4,
        firstName = "Jenie",
        pictureUrl = "https://tandem2019.web.app/img/pic1.png",
        primaryNative = "ja",
        primaryLearning = "en",
        connections = 20
    )

    val leonor = CommunityMemberUiModel(
        id = 5,
        firstName = "Leonor",
        pictureUrl = "https://tandem2019.web.app/img/pic1.png",
        primaryNative = "de",
        primaryLearning = "en",
        connections = 1
    )

    val memberWithNoConnections = tobi
    val memberWithConnections = luca
    val memberWithManyConnections = jenie

    val sampleMembers = listOf(tobi, luca, arnauld, jenie, leonor)

    val sampleConnectionIds = setOf(2, 4)
}
