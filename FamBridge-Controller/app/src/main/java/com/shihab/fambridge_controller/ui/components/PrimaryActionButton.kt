package com.shihab.fambridge_controller.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_controller.R
import com.shihab.fambridge_controller.ui.theme.Dimens
import com.shihab.fambridge_controller.ui.theme.FamBridgeControllerTheme

@Composable
fun PrimaryActionButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    enabled: Boolean = true,
    isLoading: Boolean = false,
) {
    val loadingDescription = stringResource(R.string.action_loading_cd)

    Button(
        onClick = onClick,
        enabled = enabled && !isLoading,
        modifier = modifier
            .fillMaxWidth()
            .height(Dimens.buttonHeightLarge)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .size(Dimens.progressIndicatorSize)
                    .semantics { contentDescription = loadingDescription },
                color = LocalContentColor.current,
                strokeWidth = Dimens.progressIndicatorStrokeWidth
            )
        } else {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PrimaryActionButtonPreview() {
    FamBridgeControllerTheme {
        PrimaryActionButton(
            text = stringResource(R.string.view_screen_button)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PrimaryActionButtonDisabledPreview() {
    FamBridgeControllerTheme {
        PrimaryActionButton(
            text = stringResource(R.string.view_screen_button),
            enabled = false
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PrimaryActionButtonLoadingPreview() {
    FamBridgeControllerTheme {
        PrimaryActionButton(
            text = stringResource(R.string.view_screen_button),
            isLoading = true
        )
    }
}
