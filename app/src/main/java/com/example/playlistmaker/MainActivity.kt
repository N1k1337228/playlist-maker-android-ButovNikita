package com.example.playlistmaker // <-- УБЕДИСЬ, ЧТО ТУТ ТВОЙ ПАКЕТ

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    val context = LocalContext.current
    val mainBackground = Color(0xFF3772E7)
    val textColor = Color(0xFF1A1B22)
    val iconColor = Color(0xFFAEAFB4)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainBackground)
    ) {
        Text(
            text = stringResource(R.string.main_title),
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 24.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MenuButton(stringResource(R.string.search), R.drawable.ic_search) {
                context.startActivity(Intent(context, SearchActivity::class.java))
            }
            MenuButton(stringResource(R.string.playlists), R.drawable.ic_playlist) {}
            MenuButton(stringResource(R.string.favorites), R.drawable.ic_favorite) {}
            MenuButton(stringResource(R.string.settings), R.drawable.ic_settings) {
                context.startActivity(Intent(context, SettingsActivity::class.java))
            }
        }
    }
}

@Composable
private fun MenuButton(text: String, iconRes: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painter = painterResource(id = iconRes), contentDescription = null, modifier = Modifier.size(24.dp), tint = Color(0xFF1A1B22))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = text, color = Color(0xFF1A1B22), fontSize = 16.sp, modifier = Modifier.weight(1f))
        Icon(painter = painterResource(id = R.drawable.ic_arrow_forward), contentDescription = null, modifier = Modifier.size(24.dp), tint = Color(0xFFAEAFB4))
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainScreen()
}