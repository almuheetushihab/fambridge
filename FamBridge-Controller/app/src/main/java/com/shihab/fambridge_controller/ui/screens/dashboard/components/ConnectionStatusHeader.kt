package com.shihab.fambridge_controller.ui.screens.dashboard.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_controller.R
import com.shihab.fambridge_controller.ui.theme.Dimens
import com.shihab.fambridge_controller.ui.theme.FamBridgeControllerTheme

@Composable
fun ConnectionStatusHeader(
    modifier: Modifier = Modifier,
    isConnected: Boolean = true,
    title: String = stringResource(
        if (isConnected) R.string.dashboard_title else R.string.dashboard_title_disconnected,
    ),
    subtitle: String = stringResource(
        if (isConnected) R.string.dashboard_subtitle else R.string.dashboard_subtitle_disconnected,
    ),
) {
    val statusColor = if (isConnected) {
        MaterialTheme.colorScheme.secondary
    } else {
        MaterialTheme.colorScheme.error
    }
    val statusDescription = stringResource(
        if (isConnected) {
            R.string.connection_status_connected_cd
        } else {
            R.string.connection_status_disconnected_cd
        }
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(Dimens.statusIndicatorSize)
                .clip(CircleShape)
                .background(statusColor)
                .semantics { contentDescription = statusDescription }
        )

        Spacer(modifier = Modifier.height(Dimens.paddingMedium))

        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(Dimens.paddingSmall))

        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ConnectionStatusHeaderConnectedPreview() {
    FamBridgeControllerTheme {
        ConnectionStatusHeader(
            modifier = Modifier.padding(Dimens.paddingLarge),
            isConnected = true
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ConnectionStatusHeaderDisconnectedPreview() {
    FamBridgeControllerTheme {
        ConnectionStatusHeader(
            modifier = Modifier.padding(Dimens.paddingLarge),
            isConnected = false
        )
    }
}
