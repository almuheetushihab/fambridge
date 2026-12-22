package com.shihab.fambridge_companion.ui.screens.home.components

import android.content.res.Configuration
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Emergency
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shihab.fambridge_companion.R
import com.shihab.fambridge_companion.ui.components.GlassIconBadge
import com.shihab.fambridge_companion.ui.theme.Dimens
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.FamBridgeTheme
import com.shihab.fambridge_companion.ui.theme.GlassCornerShape
import com.shihab.fambridge_companion.ui.theme.PillShape

@Composable
fun ContactButton(
    label: String,
    phoneNumber: String,
    modifier: Modifier = Modifier,
    isEmergency: Boolean = false,
    accentStart: Color = if (isEmergency) {
        FamBridgeTheme.extendedColors.alertCoral
    } else {
        FamBridgeTheme.extendedColors.trustBlue
    },
    accentEnd: Color = if (isEmergency) {
        FamBridgeTheme.extendedColors.alertCoralDark
    } else {
        FamBridgeTheme.extendedColors.trustBlueDark
    },
    onCallClick: (String) -> Unit = {},
) {
    val extendedColors = FamBridgeTheme.extendedColors
    val backgroundBrush = Brush.linearGradient(
        colors = listOf(
            accentStart.copy(alpha = extendedColors.contactGradientStartAlpha),
            accentEnd.copy(alpha = extendedColors.contactGradientEndAlpha),
        ),
    )
    val glassBorderBrush = Brush.linearGradient(
        colors = listOf(
            extendedColors.glassHighlight.copy(alpha = extendedColors.contactBorderStartAlpha),
            extendedColors.glassBorderSoft,
        ),
    )
    val iconVector: ImageVector = if (isEmergency) {
        Icons.Rounded.Emergency
    } else {
        Icons.Rounded.Call
    }
    val callContentDescription = stringResource(
        if (isEmergency) R.string.cd_call_emergency_contact else R.string.cd_call_contact,
        label,
        phoneNumber,
    )
    val cardElevation = if (extendedColors.cardShadowElevationActive) {
        Dimens.elevationHigh
    } else {
        Dimens.elevationLow
    }

    Box(
        modifier = modifier
            .shadow(
                elevation = cardElevation,
                shape = GlassCornerShape,
                ambientColor = accentStart.copy(alpha = 0.38f),
                spotColor = accentStart.copy(alpha = 0.38f),
            )
            .clip(GlassCornerShape)
            .background(backgroundBrush)
            .border(
                width = Dimens.borderMedium,
                brush = glassBorderBrush,
                shape = GlassCornerShape,
            )
            .clickable(
                role = Role.Button,
                onClickLabel = callContentDescription,
                onClick = { onCallClick(phoneNumber) },
            ),
    ) {
        // Subtle radial sheen that does not affect layout measurement.
        Canvas(modifier = Modifier.matchParentSize()) {
            val sheenCenter = Offset(x = size.width * 0.88f, y = size.height * 0.08f)
            val sheenRadius = if (isEmergency) size.width * 0.42f else size.width * 0.72f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        extendedColors.glassHighlight.copy(alpha = extendedColors.contactSheenAlpha),
                        Color.Transparent,
                    ),
                    center = sheenCenter,
                    radius = sheenRadius,
                ),
                center = sheenCenter,
                radius = sheenRadius,
            )
        }

        if (isEmergency) {
            EmergencyContactContent(
                label = label,
                phoneNumber = phoneNumber,
                icon = iconVector,
                iconContentDescription = callContentDescription,
            )
        } else {
            FamilyContactContent(
                label = label,
                phoneNumber = phoneNumber,
                icon = iconVector,
                iconContentDescription = callContentDescription,
            )
        }
    }
}

@Composable
private fun EmergencyContactContent(
    label: String,
    phoneNumber: String,
    icon: ImageVector,
    iconContentDescription: String,
    modifier: Modifier = Modifier,
) {
    val extendedColors = FamBridgeTheme.extendedColors

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = Dimens.paddingLarge,
                vertical = Dimens.contactEmergencyVerticalPadding,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        GlassIconBadge(
            icon = icon,
            contentDescription = iconContentDescription,
            size = Dimens.iconBadgeEmergency,
            iconSize = Dimens.iconSizeMedium,
        )

        Spacer(modifier = Modifier.width(Dimens.spacingLargeCompact))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = extendedColors.onGradient,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(Dimens.spacingTiny))
            Text(
                text = phoneNumber,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = extendedColors.onGradientSubtle,
                letterSpacing = 1.sp,
            )
        }

        GlassIconBadge(
            icon = Icons.Rounded.ChevronRight,
            contentDescription = stringResource(R.string.cd_call_action_arrow),
            size = Dimens.iconBadgeChevron,
            iconSize = Dimens.iconSizeStatus,
            borderBrush = SolidColor(extendedColors.glassHighlight.copy(alpha = 0.42f)),
            borderWidth = Dimens.borderThin,
        )
    }
}

@Composable
private fun FamilyContactContent(
    label: String,
    phoneNumber: String,
    icon: ImageVector,
    iconContentDescription: String,
    modifier: Modifier = Modifier,
) {
    val extendedColors = FamBridgeTheme.extendedColors

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = Dimens.paddingMedium,
                vertical = Dimens.paddingLarge,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        GlassIconBadge(
            icon = icon,
            contentDescription = iconContentDescription,
            size = Dimens.iconBadgeContact,
            iconSize = Dimens.iconSizeButton,
        )

        Spacer(modifier = Modifier.height(Dimens.spacingMediumCompact))

        Text(
            text = label,
            style = MaterialTheme.typography.titleLarge,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = extendedColors.onGradient,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Spacer(modifier = Modifier.height(Dimens.paddingXSmall))

        Box(
            modifier = Modifier
                .clip(PillShape)
                .background(extendedColors.glassHighlight.copy(alpha = 0.16f))
                .padding(
                    horizontal = Dimens.phonePillHorizontalPadding,
                    vertical = Dimens.phonePillVerticalPadding,
                ),
        ) {
            Text(
                text = phoneNumber,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = extendedColors.onGradientMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Preview(name = "Family Contact Button Light", showBackground = true)
@Composable
private fun ContactButtonFamilyLightPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        ContactButton(
            label = stringResource(R.string.contact_son),
            phoneNumber = stringResource(R.string.contact_son_phone_placeholder),
            modifier = Modifier
                .padding(Dimens.paddingMedium)
                .width(180.dp),
        )
    }
}

@Preview(
    name = "Emergency Contact Button Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun ContactButtonEmergencyDarkPreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        ContactButton(
            label = stringResource(R.string.contact_emergency),
            phoneNumber = stringResource(R.string.contact_emergency_phone),
            isEmergency = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.paddingMedium),
        )
    }
}
