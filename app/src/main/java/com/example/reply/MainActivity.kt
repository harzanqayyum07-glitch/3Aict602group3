package com.example.reply

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.reply.ui.ReplyApp
import com.example.reply.ui.theme.ReplyTheme
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReplyTheme {
                Surface {
                    // Kira saiz window
                    val windowSize = calculateWindowSizeClass(this)
                    // Panggil ReplyApp dengan parameter windowSize
                    ReplyApp(windowSize = windowSize.widthSizeClass)
                }
            }
        }
    }
}

// Composable utama untuk app
@Composable
fun ReplyApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            // Layout untuk phone
            PhoneLayout()
        }
        WindowWidthSizeClass.Medium -> {
            // Layout untuk tablet kecil
            TabletLayout()
        }
        WindowWidthSizeClass.Expanded -> {
            // Layout untuk tablet besar
            LargeTabletLayout()
        }
        else -> {
            // Fallback layout
            PhoneLayout()
        }
    }
}

// Contoh layout phone
@Composable
fun PhoneLayout() {
    Surface {
        // Content phone di sini
    }
}

// Contoh layout tablet kecil
@Composable
fun TabletLayout() {
    Surface {
        // Content tablet kecil di sini
    }
}

// Contoh layout tablet besar
@Composable
fun LargeTabletLayout() {
    Surface {
        // Content tablet besar di sini
    }
}

// Preview untuk Compact (phone)
@Preview(showBackground = true)
@Composable
fun ReplyAppCompactPreview() {
    ReplyTheme {
        Surface {
            ReplyApp(windowSize = WindowWidthSizeClass.Compact)
        }
    }
}

// Preview untuk Medium (tablet kecil)
@Preview(showBackground = true)
@Composable
fun ReplyAppMediumPreview() {
    ReplyTheme {
        Surface {
            ReplyApp(windowSize = WindowWidthSizeClass.Medium)
        }
    }
}

// Preview untuk Expanded (tablet besar)
@Preview(showBackground = true)
@Composable
fun ReplyAppExpandedPreview() {
    ReplyTheme {
        Surface {
            ReplyApp(windowSize = WindowWidthSizeClass.Expanded)
        }
    }
}

