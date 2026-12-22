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
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ScreenShare
import androidx.compose.material.icons.automirrored.rounded.StopScreenShare
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Emergency
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import com.shihab.fambridge_companion.R
import com.shihab.fambridge_companion.ui.theme.AlertCoral
import com.shihab.fambridge_companion.ui.theme.CareTeal
import com.shihab.fambridge_companion.ui.theme.CareTealLight
import com.shihab.fambridge_companion.ui.theme.Dimens
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.TrustBlue
import com.shihab.fambridge_companion.ui.theme.TrustBlueDark

private val GlassCornerShape = RoundedCornerShape(26.dp)
private val PillShape = RoundedCornerShape(50)

@Composable
fun HomeScreen() {
    var isSharingActive by remember { mutableStateOf(value = false) }
    var pendingPhoneNumber by rememberSaveable { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val callPermissionDeniedMessage = stringResource(R.string.call_permission_denied)
    val callFailedMessage = stringResource(R.string.call_failed)

    val callPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { isGranted ->
        val numberToCall = pendingPhoneNumber
        pendingPhoneNumber = null

        if (isGranted && (numberToCall != null)) {
            placePhoneCall(
                context = context,
                phoneNumber = numberToCall,
                permissionDeniedMessage = callPermissionDeniedMessage,
                callFailedMessage = callFailedMessage
            )
        } else if (!isGranted) {
            Toast.makeText(
                context,
                callPermissionDeniedMessage,
                Toast.LENGTH_LONG
            ).show()
        }
    }

    val handleCallClick: (String) -> Unit = { phoneNumber ->
        val hasCallPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.CALL_PHONE
        ) == PackageManager.PERMISSION_GRANTED

        if (hasCallPermission) {
            placePhoneCall(
                context = context,
                phoneNumber = phoneNumber,
                permissionDeniedMessage = callPermissionDeniedMessage,
                callFailedMessage = callFailedMessage
            )
        } else {
            pendingPhoneNumber = phoneNumber
            callPermissionLauncher.launch(Manifest.permission.CALL_PHONE)
        }
    }

    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f

    Box(modifier = Modifier.fillMaxSize()) {
        // Full-bleed ambient translucent background extending behind transparent system bars
        AmbientGlassBackground(
            isDark = isDark,
            isSharingActive = isSharingActive
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Dimens.paddingLarge, vertical = Dimens.paddingMedium)
        ) {
            Spacer(modifier = Modifier.height(Dimens.paddingSmall))

            HomeHeader(
                isDark = isDark,
                isSharingActive = isSharingActive
            )

            Spacer(modifier = Modifier.height(Dimens.paddingLarge))

            // Frosted glass screen-sharing card
            ScreenSharingCard(
                isDark = isDark,
                isSharingActive = isSharingActive,
            ) { isSharingActive = it }

            Spacer(modifier = Modifier.height(Dimens.paddingXLarge))

            // Quick Call section header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    TrustBlue.copy(alpha = if (isDark) 0.30f else 0.16f),
                                    CareTeal.copy(alpha = if (isDark) 0.24f else 0.12f)
                                )
                            )
                        )
                        .border(
                            width = 1.dp,
                            color = if (isDark) {
                                Color.White.copy(alpha = 0.18f)
                            } else {
                                TrustBlue.copy(alpha = 0.22f)
                            },
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Call,
                        contentDescription = null,
                        tint = if (isDark) CareTealLight else TrustBlueDark,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.emergency_contacts_title),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Spacer(modifier = Modifier.height(Dimens.paddingMedium))

            // Family contact grid - dummy data, pore real contact list hobe
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Dimens.paddingMedium)
            ) {
                ContactButton(
                    label = stringResource(R.string.contact_son),
                    phoneNumber = "+8801700000000",
                    onCallClick = handleCallClick,
                    isDark = isDark,
                    accentStart = TrustBlue,
                    accentEnd = TrustBlueDark,
                    modifier = Modifier.weight(1f)
                )
                ContactButton(
                    label = stringResource(R.string.contact_daughter),
                    phoneNumber = "+8801800000000",
                    onCallClick = handleCallClick,
                    isDark = isDark,
                    accentStart = CareTeal,
                    accentEnd = TrustBlue,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(Dimens.paddingMedium))

            ContactButton(
                label = stringResource(R.string.contact_emergency),
                phoneNumber = "999",
                onCallClick = handleCallClick,
                isEmergency = true,
                isDark = isDark,
                accentStart = AlertCoral,
                accentEnd = Color(0xFFB83E1D),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Dimens.paddingLarge))
        }
    }
}

@Composable
private fun AmbientGlassBackground(
    isDark: Boolean,
    isSharingActive: Boolean
) {
    val activeOrbColor by animateColorAsState(
        targetValue = if (isSharingActive) CareTeal else TrustBlue,
        animationSpec = tween(durationMillis = 500),
        label = "activeOrbColor"
    )

    val baseBrush = if (isDark) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFF0C1520),
                Color(0xFF101B26),
                Color(0xFF11161E)
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFFEAF4FD),
                Color(0xFFF3F8FB),
                Color(0xFFF8F4F2)
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(baseBrush)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Top-right TrustBlue / CareTeal soft glow orb
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        activeOrbColor.copy(alpha = if (isDark) 0.34f else 0.24f),
                        Color.Transparent
                    ),
                    center = Offset(size.width * 0.90f, size.height * 0.12f),
                    radius = size.width * 0.78f
                ),
                center = Offset(size.width * 0.90f, size.height * 0.12f),
                radius = size.width * 0.78f
            )

            // Mid-left CareTeal soft glow orb
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        CareTeal.copy(alpha = if (isDark) 0.24f else 0.18f),
                        Color.Transparent
                    ),
                    center = Offset(size.width * 0.08f, size.height * 0.42f),
                    radius = size.width * 0.70f
                ),
                center = Offset(size.width * 0.08f, size.height * 0.42f),
                radius = size.width * 0.70f
            )

            // Lower-right subtle AlertCoral warmth behind Emergency button
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        AlertCoral.copy(alpha = if (isDark) 0.20f else 0.14f),
                        Color.Transparent
                    ),
                    center = Offset(size.width * 0.85f, size.height * 0.76f),
                    radius = size.width * 0.65f
                ),
                center = Offset(size.width * 0.85f, size.height * 0.76f),
                radius = size.width * 0.65f
            )
        }
    }
}

@Composable
private fun HomeHeader(
    isDark: Boolean,
    isSharingActive: Boolean
) {
    val badgeTint by animateColorAsState(
        targetValue = if (isSharingActive) {
            if (isDark) CareTealLight else CareTeal
        } else {
            TrustBlue
        },
        animationSpec = tween(durationMillis = 400),
        label = "headerBadgeTint"
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            // Subtle frosted brand pill
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(PillShape)
                    .background(
                        if (isDark) Color.White.copy(alpha = 0.09f)
                        else Color.White.copy(alpha = 0.68f)
                    )
                    .border(
                        width = 1.dp,
                        color = if (isDark) Color.White.copy(alpha = 0.16f)
                        else Color.White.copy(alpha = 0.90f),
                        shape = PillShape
                    )
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.VerifiedUser,
                    contentDescription = null,
                    tint = badgeTint,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.app_name),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isDark) Color.White.copy(alpha = 0.88f) else TrustBlueDark
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = stringResource(R.string.home_title),
                style = MaterialTheme.typography.headlineLarge,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(modifier = Modifier.width(Dimens.paddingMedium))

        // Frosted circular family emblem
        Box(
            modifier = Modifier
                .size(58.dp)
                .shadow(
                    elevation = 10.dp,
                    shape = CircleShape,
                    ambientColor = badgeTint.copy(alpha = 0.25f),
                    spotColor = badgeTint.copy(alpha = 0.25f)
                )
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        colors = if (isDark) {
                            listOf(
                                Color.White.copy(alpha = 0.16f),
                                badgeTint.copy(alpha = 0.22f)
                            )
                        } else {
                            listOf(
                                Color.White.copy(alpha = 0.88f),
                                badgeTint.copy(alpha = 0.18f)
                            )
                        }
                    )
                )
                .border(
                    width = 1.5.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = if (isDark) 0.35f else 0.95f),
                            badgeTint.copy(alpha = 0.40f)
                        )
                    ),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.FamilyRestroom,
                contentDescription = null,
                tint = badgeTint,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}

@Composable
private fun ScreenSharingCard(
    isDark: Boolean,
    isSharingActive: Boolean,
    onToggleSharing: (Boolean) -> Unit
) {
    val accentColor by animateColorAsState(
        targetValue = if (isSharingActive) CareTeal else TrustBlue,
        animationSpec = tween(durationMillis = 400),
        label = "sharingAccent"
    )
    val accentTextColor = if (isDark && isSharingActive) CareTealLight else accentColor

    val glassSurfaceBrush = if (isDark) {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.14f),
                accentColor.copy(alpha = 0.10f)
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.82f),
                Color.White.copy(alpha = 0.56f)
            )
        )
    }

    val glassBorderBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = if (isDark) 0.28f else 0.95f),
            accentColor.copy(alpha = if (isSharingActive) 0.45f else 0.22f)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = if (isDark) 0.dp else 14.dp,
                shape = GlassCornerShape,
                ambientColor = accentColor.copy(alpha = 0.18f),
                spotColor = accentColor.copy(alpha = 0.18f)
            )
            .clip(GlassCornerShape)
            .background(glassSurfaceBrush)
            .border(
                width = 1.2.dp,
                brush = glassBorderBrush,
                shape = GlassCornerShape
            )
            .padding(Dimens.paddingLarge)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(accentColor.copy(alpha = if (isDark) 0.26f else 0.14f))
                    .border(
                        width = 1.dp,
                        color = accentColor.copy(alpha = if (isDark) 0.28f else 0.16f),
                        shape = RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isSharingActive) {
                        Icons.AutoMirrored.Rounded.ScreenShare
                    } else {
                        Icons.AutoMirrored.Rounded.StopScreenShare
                    },
                    contentDescription = null,
                    tint = accentTextColor,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Text(
                text = stringResource(R.string.sharing_toggle_label),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(Dimens.paddingSmall))

            Switch(
                checked = isSharingActive,
                onCheckedChange = onToggleSharing,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = CareTeal,
                    checkedBorderColor = CareTeal,
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = if (isDark) {
                        Color.White.copy(alpha = 0.22f)
                    } else {
                        TrustBlue.copy(alpha = 0.24f)
                    },
                    uncheckedBorderColor = Color.Transparent
                )
            )
        }

        Spacer(modifier = Modifier.height(Dimens.paddingMedium))

        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f)
        )

        Spacer(modifier = Modifier.height(Dimens.paddingMedium))

        // Translucent status pill
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(accentColor.copy(alpha = if (isDark) 0.18f else 0.10f))
                .border(
                    width = 1.dp,
                    color = accentColor.copy(alpha = if (isDark) 0.24f else 0.14f),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(18.dp)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = 0.24f)),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(9.dp)
                        .clip(CircleShape)
                        .background(accentTextColor)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = if (isSharingActive) {
                    stringResource(R.string.status_active)
                } else {
                    stringResource(R.string.status_waiting)
                },
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = if (isSharingActive) {
                    accentTextColor
                } else {
                    MaterialTheme.colorScheme.onBackground.copy(alpha = 0.80f)
                }
            )
        }
    }
}

private fun placePhoneCall(
    context: Context,
    phoneNumber: String,
    permissionDeniedMessage: String,
    callFailedMessage: String
) {
    val callIntent = Intent(Intent.ACTION_CALL).apply {
        data = "tel:$phoneNumber".toUri()
    }
    try {
        context.startActivity(callIntent)
    } catch (_: SecurityException) {
        Toast.makeText(
            context,
            permissionDeniedMessage,
            Toast.LENGTH_LONG
        ).show()
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(
            context,
            callFailedMessage,
            Toast.LENGTH_LONG
        ).show()
    }
}

@Composable
private fun ContactButton(
    label: String,
    phoneNumber: String,
    onCallClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    isEmergency: Boolean = false,
    isDark: Boolean = false,
    accentStart: Color = if (isEmergency) AlertCoral else TrustBlue,
    accentEnd: Color = if (isEmergency) Color(0xFFB83E1D) else TrustBlueDark
) {
    val backgroundBrush = Brush.linearGradient(
        colors = listOf(
            accentStart.copy(alpha = if (isDark) 0.84f else 0.90f),
            accentEnd.copy(alpha = if (isDark) 0.72f else 0.82f)
        )
    )
    val glassBorderBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = if (isDark) 0.42f else 0.62f),
            Color.White.copy(alpha = 0.14f)
        )
    )
    val iconVector: ImageVector = if (isEmergency) {
        Icons.Rounded.Emergency
    } else {
        Icons.Rounded.Call
    }

    Box(
        modifier = modifier
            .shadow(
                elevation = if (isDark) 4.dp else 14.dp,
                shape = GlassCornerShape,
                ambientColor = accentStart.copy(alpha = 0.38f),
                spotColor = accentStart.copy(alpha = 0.38f)
            )
            .clip(GlassCornerShape)
            .background(backgroundBrush)
            .border(
                width = 1.2.dp,
                brush = glassBorderBrush,
                shape = GlassCornerShape
            )
            .clickable {
                onCallClick(phoneNumber)
            }
    ) {
        // Subtle radial glass sheen that never affects the card's measured size
        Canvas(modifier = Modifier.matchParentSize()) {
            val sheenCenter = Offset(x = size.width * 0.88f, y = size.height * 0.08f)
            val sheenRadius = if (isEmergency) size.width * 0.42f else size.width * 0.72f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.28f),
                        Color.Transparent
                    ),
                    center = sheenCenter,
                    radius = sheenRadius
                ),
                center = sheenCenter,
                radius = sheenRadius
            )
        }

        if (isEmergency) {
            // Prominent horizontal hero card for Emergency
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.paddingLarge, vertical = 22.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                GlowingIconBubble(
                    icon = iconVector,
                    contentDescription = label,
                    size = 64.dp,
                    iconSize = 32.dp
                )

                Spacer(modifier = Modifier.width(18.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = phoneNumber,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White.copy(alpha = 0.88f),
                        letterSpacing = 1.sp
                    )
                }

                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.22f))
                        .border(
                            width = 1.dp,
                            color = Color.White.copy(alpha = 0.42f),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        } else {
            // Vertical glass contact tile for Son & Daughter
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.paddingMedium, vertical = Dimens.paddingLarge),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                GlowingIconBubble(
                    icon = iconVector,
                    contentDescription = label,
                    size = 60.dp,
                    iconSize = 28.dp
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = label,
                    style = MaterialTheme.typography.titleLarge,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Box(
                    modifier = Modifier
                        .clip(PillShape)
                        .background(Color.White.copy(alpha = 0.16f))
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = phoneNumber,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.92f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun GlowingIconBubble(
    icon: ImageVector,
    contentDescription: String,
    size: androidx.compose.ui.unit.Dp,
    iconSize: androidx.compose.ui.unit.Dp
) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.22f))
            .border(
                width = 1.5.dp,
                color = Color.White.copy(alpha = 0.45f),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = Color.White,
            modifier = Modifier.size(iconSize)
        )
    }
}

@Preview(
    name = "Home Light",
    showSystemUi = true
)
@Composable
fun HomeScreenPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        HomeScreen()
    }
}

@Preview(
    name = "Home Dark",
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun HomeScreenDarkPreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        HomeScreen()
    }
}
