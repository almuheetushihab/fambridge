package com.shihab.fambridge_controller

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.shihab.fambridge_controller.ui.screens.pairing.PairingScreen
import com.shihab.fambridge_controller.ui.theme.FamBridgeControllerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FamBridgeControllerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppRoot()
                }
            }
        }
    }
}

@Composable
fun AppRoot() {
    val context = LocalContext.current

    PairingScreen(
        onConnectClick = { code ->
            Log.d("FamBridge", "Connect clicked with code: $code")
            Toast.makeText(context, "Connecting with code: $code", Toast.LENGTH_SHORT).show()
        }
    )
}