package com.example.learningcommunity.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.learningcommunity.R
import com.example.learningcommunity.ui.theme.Dimensions
import com.example.learningcommunity.ui.theme.LearningCommunityTheme

@Composable
internal fun CommunityMember(modifier: Modifier = Modifier) {
    Row(
        modifier = Modifier
            .padding(Dimensions.paddingMedium)
            .background(Color.White),
        horizontalArrangement = Arrangement.spacedBy(Dimensions.paddingSmall)
    ) {
        // image placeholder
        Icon(
            painter = painterResource(R.drawable.face_24),
            contentDescription = stringResource(R.string.placeholder_icon_face_content_description),
            modifier = Modifier
                .size(Dimensions.imageSize)
                .clip(RoundedCornerShape(Dimensions.cornerRadius))
                .background(color = Color.Green)
        )
        // Infosection
        Column() {
            Text("Iselin")
        }
    }
}

@Composable
@Preview(showBackground = true)
fun CommunityMemberPreview() {
    LearningCommunityTheme {
        CommunityMember()
    }
}