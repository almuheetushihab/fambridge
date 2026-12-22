package com.shihab.fambridge_companion.ui.screens.home

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import com.shihab.fambridge_companion.R
import com.shihab.fambridge_companion.ui.components.AmbientGlassBackground
import com.shihab.fambridge_companion.ui.screens.home.components.ContactButton
import com.shihab.fambridge_companion.ui.screens.home.components.HomeHeader
import com.shihab.fambridge_companion.ui.screens.home.components.HomeLoadingPlaceholder
import com.shihab.fambridge_companion.ui.screens.home.components.QuickCallSectionHeader
import com.shihab.fambridge_companion.ui.screens.home.components.ScreenSharingCard
import com.shihab.fambridge_companion.ui.theme.Dimens
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.FamBridgeTheme

private const val TEL_SCHEME_PREFIX = "tel:"

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    initialSharingActive: Boolean = false,
) {
    var isSharingActive by rememberSaveable(initialSharingActive) {
        mutableStateOf(initialSharingActive)
    }
    var pendingPhoneNumber by rememberSaveable { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val extendedColors = FamBridgeTheme.extendedColors
    val callPermissionDeniedMessage = stringResource(R.string.call_permission_denied)
    val callFailedMessage = stringResource(R.string.call_failed)

    val callPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { isGranted ->
        val numberToCall = pendingPhoneNumber
        pendingPhoneNumber = null

        if (isGranted && numberToCall != null) {
            placePhoneCall(
                context = context,
                phoneNumber = numberToCall,
                permissionDeniedMessage = callPermissionDeniedMessage,
                callFailedMessage = callFailedMessage,
            )
        } else if (!isGranted) {
            Toast.makeText(
                context,
                callPermissionDeniedMessage,
                Toast.LENGTH_LONG,
            ).show()
        }
    }

    val handleCallClick: (String) -> Unit = { phoneNumber ->
        val hasCallPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.CALL_PHONE,
        ) == PackageManager.PERMISSION_GRANTED

        if (hasCallPermission) {
            placePhoneCall(
                context = context,
                phoneNumber = phoneNumber,
                permissionDeniedMessage = callPermissionDeniedMessage,
                callFailedMessage = callFailedMessage,
            )
        } else {
            pendingPhoneNumber = phoneNumber
            callPermissionLauncher.launch(Manifest.permission.CALL_PHONE)
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        AmbientGlassBackground(isAccentActive = isSharingActive)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Dimens.paddingLarge, vertical = Dimens.paddingMedium),
        ) {
            if (isLoading) {
                HomeLoadingPlaceholder()
            } else {
                Spacer(modifier = Modifier.height(Dimens.paddingSmall))

                HomeHeader(isSharingActive = isSharingActive)

                Spacer(modifier = Modifier.height(Dimens.paddingLarge))

                ScreenSharingCard(
                    isSharingActive = isSharingActive,
                    onToggleSharing = { isSharingActive = it },
                )

                Spacer(modifier = Modifier.height(Dimens.paddingXLarge))

                QuickCallSectionHeader()

                Spacer(modifier = Modifier.height(Dimens.paddingMedium))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Dimens.paddingMedium),
                ) {
                    ContactButton(
                        label = stringResource(R.string.contact_son),
                        phoneNumber = stringResource(R.string.contact_son_phone_placeholder),
                        accentStart = extendedColors.trustBlue,
                        accentEnd = extendedColors.trustBlueDark,
                        onCallClick = handleCallClick,
                        modifier = Modifier.weight(1f),
                    )
                    ContactButton(
                        label = stringResource(R.string.contact_daughter),
                        phoneNumber = stringResource(R.string.contact_daughter_phone_placeholder),
                        accentStart = extendedColors.careTeal,
                        accentEnd = extendedColors.trustBlue,
                        onCallClick = handleCallClick,
                        modifier = Modifier.weight(1f),
                    )
                }

                Spacer(modifier = Modifier.height(Dimens.paddingMedium))

                ContactButton(
                    label = stringResource(R.string.contact_emergency),
                    phoneNumber = stringResource(R.string.contact_emergency_phone),
                    isEmergency = true,
                    accentStart = extendedColors.alertCoral,
                    accentEnd = extendedColors.alertCoralDark,
                    onCallClick = handleCallClick,
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(Dimens.paddingLarge))
            }
        }
    }
}

private fun placePhoneCall(
    context: Context,
    phoneNumber: String,
    permissionDeniedMessage: String,
    callFailedMessage: String,
) {
    val callIntent = Intent(Intent.ACTION_CALL).apply {
        data = "$TEL_SCHEME_PREFIX$phoneNumber".toUri()
    }
    try {
        context.startActivity(callIntent)
    } catch (_: SecurityException) {
        Toast.makeText(
            context,
            permissionDeniedMessage,
            Toast.LENGTH_LONG,
        ).show()
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(
            context,
            callFailedMessage,
            Toast.LENGTH_LONG,
        ).show()
    }
}

@Preview(
    name = "Home Light",
    showSystemUi = true,
)
@Composable
private fun HomeScreenPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        HomeScreen()
    }
}

@Preview(
    name = "Home Dark",
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun HomeScreenDarkPreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        HomeScreen(initialSharingActive = true)
    }
}

@Preview(
    name = "Home Loading",
    showSystemUi = true,
)
@Composable
private fun HomeScreenLoadingPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        HomeScreen(isLoading = true)
    }
}
