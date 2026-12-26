package com.skydive.vault

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.skydive.vault.ui.theme.SkyDiveTheme
import com.skydive.vault.ui.navigation.SkyDiveNavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SkyDiveApp()
        }
    }

    companion object {
        const val KEY_MASTER = "master_key"
        const val PREFS_NAME = "skydive_prefs"
    }
}

@Composable
fun SkyDiveApp() {
    SkyDiveTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            SkyDiveNavHost()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SkyDiveAppPreview() {
    SkyDiveApp()
}
