package com.shihab.fambridge_companion.ui.screens.home.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_companion.R
import com.shihab.fambridge_companion.ui.components.GlassIconBadge
import com.shihab.fambridge_companion.ui.theme.Dimens
import com.shihab.fambridge_companion.ui.theme.FamBridgeCompanionTheme
import com.shihab.fambridge_companion.ui.theme.FamBridgeTheme

@Composable
fun QuickCallSectionHeader(
    modifier: Modifier = Modifier,
    title: String = stringResource(R.string.emergency_contacts_title),
) {
    val extendedColors = FamBridgeTheme.extendedColors

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth(),
    ) {
        GlassIconBadge(
            icon = Icons.Rounded.Call,
            contentDescription = stringResource(R.string.cd_quick_call_icon),
            size = Dimens.iconBadgeSmall,
            iconSize = Dimens.iconSizeCompact,
            iconTint = extendedColors.quickCallIconTint,
            shape = CircleShape,
            backgroundBrush = Brush.linearGradient(
                colors = listOf(
                    extendedColors.trustBlue.copy(
                        alpha = extendedColors.quickCallIconGradientStartAlpha,
                    ),
                    extendedColors.careTeal.copy(
                        alpha = extendedColors.quickCallIconGradientEndAlpha,
                    ),
                ),
            ),
            borderBrush = SolidColor(extendedColors.quickCallIconBorderColor),
            borderWidth = Dimens.borderThin,
        )

        Spacer(modifier = Modifier.width(Dimens.paddingCompact))

        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
        )
    }
}

@Preview(name = "Quick Call Header Light", showBackground = true)
@Composable
private fun QuickCallSectionHeaderLightPreview() {
    FamBridgeCompanionTheme(darkTheme = false) {
        QuickCallSectionHeader(modifier = Modifier.padding(Dimens.paddingMedium))
    }
}

@Preview(
    name = "Quick Call Header Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun QuickCallSectionHeaderDarkPreview() {
    FamBridgeCompanionTheme(darkTheme = true) {
        QuickCallSectionHeader(modifier = Modifier.padding(Dimens.paddingMedium))
    }
}
