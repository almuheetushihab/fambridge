package com.shihab.fambridge_controller.ui.screens.pairing

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.shihab.fambridge_controller.R
import com.shihab.fambridge_controller.ui.theme.Dimens
import com.shihab.fambridge_controller.ui.theme.FamBridgeControllerTheme

@Composable
fun PairingScreen(
    onConnectClick: (String) -> Unit
) {
    var code by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(Dimens.paddingLarge),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.enter_pairing_code),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(Dimens.paddingLarge))

        OutlinedTextField(
            value = code,
            onValueChange = { newValue ->
                if (newValue.length <= 6 && newValue.all { it.isDigit() }) {
                    code = newValue
                }
            },
            label = { Text(stringResource(R.string.pairing_code_label)) },
            singleLine = true,
            textStyle = MaterialTheme.typography.headlineLarge.copy(
                textAlign = TextAlign.Center
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(Dimens.paddingXLarge))

        Button(
            onClick = { onConnectClick(code) },
            enabled = code.length == 6,
            modifier = Modifier
                .fillMaxWidth()
                .height(Dimens.buttonHeightLarge)
        ) {
            Text(
                text = stringResource(R.string.connect_button),
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PairingScreenPreview() {
    FamBridgeControllerTheme {
        PairingScreen(onConnectClick = {})
    }
}