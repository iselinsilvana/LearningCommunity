package com.iselinsilvana.learningcommunity.ui.composables

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.request.RequestOptions
import com.iselinsilvana.learningcommunity.R
import com.iselinsilvana.learningcommunity.fixtures.DummyData
import com.iselinsilvana.learningcommunity.models.CommunityMemberUiModel
import com.iselinsilvana.learningcommunity.ui.theme.Dimensions
import com.iselinsilvana.learningcommunity.ui.theme.LearningCommunityTheme
import com.skydoves.landscapist.glide.GlideImage

@Composable
internal fun CommunityMember(
    modifier: Modifier = Modifier,
    communityMember: CommunityMemberUiModel,
    connections: Set<Int>,
    setConnectionStatus: (userId: Int, isConnected: Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .height(150.dp)
            .background(color = MaterialTheme.colorScheme.background)
            .padding(Dimensions.paddingMedium),
        horizontalArrangement = Arrangement.spacedBy(Dimensions.paddingSmall)
    ) {
        // image
        val requestSize =
            with(LocalDensity.current) { Dimensions.imageSize.toPx().toInt() }
        GlideImage(
            modifier = Modifier
                .fillMaxHeight()
                .aspectRatio(ratio = 1f, matchHeightConstraintsFirst = true)
                .clip(RoundedCornerShape(Dimensions.cornerRadius))
                .background(color = MaterialTheme.colorScheme.primary),
            imageModel = communityMember.pictureUrl,
            requestOptions = {
                RequestOptions().override(requestSize)
            },
            placeHolder = rememberVectorPainter(ImageVector.vectorResource(R.drawable.face_24)),
            previewPlaceholder = R.drawable.face_24


        )

        // Infosection
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            TitleRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Dimensions.paddingSmall),
                name = communityMember.firstName,
                connections = communityMember.connections
            )

            Text(text = stringResource(R.string.intro), style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.weight(1f))

            LanguageRow(
                modifier = Modifier.fillMaxWidth(),
                native = communityMember.primaryNative,
                learning = communityMember.primaryLearning,
                savedConnection = communityMember.id in connections,
                setConnectionStatus = { newStatus: Boolean ->
                    setConnectionStatus(
                        communityMember.id,
                        newStatus
                    )
                }
            )
        }
    }
}

@Composable
private fun TitleRow(modifier: Modifier = Modifier, name: String, connections: Int) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // name of member
        Text(name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        // nr of connections, a badge if new
        Connections(connections)
    }
}

@Composable
private fun LanguageRow(
    modifier: Modifier = Modifier,
    native: String?,
    learning: String?,
    savedConnection: Boolean,
    setConnectionStatus: (isConnected: Boolean) -> Unit
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        LanguageSection(label = R.string.native_language, language = native.orEmpty())
        LanguageSection(R.string.learns_language, language = learning.orEmpty())
        ThumbsUp(
            modifier = Modifier
                .size(Dimensions.iconSize)
                .align(Alignment.CenterVertically)
                .clickable {
                    setConnectionStatus(!savedConnection)
                },
            activated = savedConnection
        )
    }
}

@Composable
private fun Connections(amount: Int) {
    if (amount > 0) {
        Text(
            amount.toString(),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold
        )
    } else {
        Text(
            text = stringResource(R.string.new_badge).uppercase(),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .background(color = MaterialTheme.colorScheme.primary, shape = CircleShape)
                .padding(horizontal = Dimensions.paddingSmall)
        )
    }
}

@Composable
private fun LanguageSection(
    @StringRes label: Int,
    language: String
) {
    val nativeString = stringResource(label).uppercase()
    val combinedString = buildAnnotatedString {
        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
            append("$nativeString ")
        }
        withStyle(style = SpanStyle(color = Color.Gray)) {
            append(language.uppercase())
        }
    }
    Text(combinedString, style = MaterialTheme.typography.bodySmall)
}

@Composable
private fun ThumbsUp(
    modifier: Modifier = Modifier,
    activated: Boolean
) {
    if (activated) {
        Icon(
            painter = painterResource(R.drawable.thumb_up_filled_24dp),
            contentDescription = stringResource(R.string.thumbs_up_filled_content_description),
            modifier = modifier,
            tint = MaterialTheme.colorScheme.primary
        )
    } else {
        Icon(
            painter = painterResource(R.drawable.thumb_up_empty_24dp),
            contentDescription = stringResource(R.string.thumbs_up_outlined_content_description),
            modifier = modifier,
            tint = Color.Gray
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun CommunityMemberNewPreview() {
    LearningCommunityTheme {
        CommunityMember(
            communityMember = DummyData.memberWithNoConnections,
            connections = emptySet(),
            setConnectionStatus = { _, _ -> }
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun CommunityMemberConnectedPreview() {
    LearningCommunityTheme {
        CommunityMember(
            communityMember = DummyData.memberWithConnections,
            connections = setOf(DummyData.memberWithConnections.id),
            setConnectionStatus = { _, _ -> }
        )
    }
}