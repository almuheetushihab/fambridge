package com.shihab.fambridge_companion.ui.screens.pricing

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.shihab.fambridge_companion.R
import com.shihab.fambridge_companion.ui.components.ShimmerBox
import com.shihab.fambridge_companion.ui.theme.Dimens
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.GlassInnerShape
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

private const val AUTO_CONNECT_DELAY_MS = 3000L
private const val PAIRING_CODE_MIN = 100000
private const val PAIRING_CODE_MAX = 999999

@Composable
fun PairingScreen(
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    onConnected: () -> Unit = {},
) {
    val pairingCode = remember { generateDummyCode() }
    val progressDescription = stringResource(R.string.cd_pairing_progress)

    LaunchedEffect(isLoading) {
        if (!isLoading) {
            delay(AUTO_CONNECT_DELAY_MS.milliseconds)
            onConnected()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(Dimens.paddingLarge),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = stringResource(R.string.pairing_code_title),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Spacer(modifier = Modifier.height(Dimens.paddingLarge))

        if (isLoading) {
            ShimmerBox(
                modifier = Modifier
                    .width(Dimens.shimmerPairingCodeWidth)
                    .height(Dimens.shimmerPairingCodeHeight),
                shape = GlassInnerShape,
                description = stringResource(R.string.cd_pairing_code_loading),
            )
        } else {
            Box(
                modifier = Modifier
                    .clip(GlassInnerShape)
                    .background(MaterialTheme.colorScheme.secondary)
                    .padding(horizontal = Dimens.paddingXLarge, vertical = Dimens.paddingLarge),
            ) {
                Text(
                    text = pairingCode.ifEmpty { stringResource(R.string.pairing_code_placeholder) },
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 8.sp,
                    color = MaterialTheme.colorScheme.onSecondary,
                )
            }
        }

        Spacer(modifier = Modifier.height(Dimens.paddingXLarge))

        Row(verticalAlignment = Alignment.CenterVertically) {
            CircularProgressIndicator(
                modifier = Modifier
                    .size(Dimens.progressIndicatorSize)
                    .semantics { contentDescription = progressDescription },
                strokeWidth = Dimens.progressIndicatorStroke,
                color = MaterialTheme.colorScheme.primary,
            )
            Spacer(modifier = Modifier.width(Dimens.paddingMedium))
            Text(
                text = stringResource(R.string.pairing_waiting),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
    }
}

private fun generateDummyCode(): String = (PAIRING_CODE_MIN..PAIRING_CODE_MAX).random().toString()

@Preview(name = "Pairing Light", showBackground = true)
@Composable
private fun PairingScreenPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        PairingScreen()
    }
}

@Preview(
    name = "Pairing Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun PairingScreenDarkPreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        PairingScreen()
    }
}

@Preview(name = "Pairing Loading", showBackground = true)
@Composable
private fun PairingScreenLoadingPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        PairingScreen(isLoading = true)
    }
}
