package com.example.businesscard

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.businesscard.screens.DateLandscape
import com.example.businesscard.screens.DateLandscape600dp
import com.example.businesscard.screens.DatePortrait
import com.example.businesscard.screens.DatePortrait600dp
import com.example.businesscard.ui.theme.BusinessCardTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                )
                {
                    innerpadding -> DefaultPreview()
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    BusinessCardTheme {
        val configuration = LocalConfiguration.current
        val orientation = configuration.orientation

        val width = LocalConfiguration.current.screenWidthDp.dp
        val height = LocalConfiguration.current.screenHeightDp.dp

        when (orientation) {
            Configuration.ORIENTATION_PORTRAIT -> {
                val isTablet = width >= 600.dp
                if (!isTablet) DatePortrait()
                else DatePortrait600dp()
            }
            Configuration.ORIENTATION_LANDSCAPE -> {
                val isTablet = height >= 600.dp
                if (!isTablet) DateLandscape()
                else DateLandscape600dp()
            }
            else -> {
                DatePortrait()
            }
        }

    }
}