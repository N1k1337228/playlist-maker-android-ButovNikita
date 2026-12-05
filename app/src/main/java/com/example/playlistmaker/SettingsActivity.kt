package com.example.playlistmaker // <-- Проверь свой пакет!

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(onBackClick: () -> Unit) {
    val context = LocalContext.current
    var isDarkTheme by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .statusBarsPadding()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
                    .padding(end = 16.dp)
                    .clickable { onBackClick() },
                tint = Color(0xFF1A1B22)
            )
            Text(
                text = stringResource(R.string.settings),
                fontSize = 22.sp,
                color = Color(0xFF1A1B22)
            )
        }

        // Тёмная тема
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(stringResource(R.string.dark_theme), modifier = Modifier.weight(1f), fontSize = 16.sp)
            Switch(
                checked = isDarkTheme,
                onCheckedChange = { isDarkTheme = it },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color(0xFF3772E7),
                    checkedTrackColor = Color(0xFF3772E7)
                )
            )
        }

        // Поделиться
        SettingsRow(stringResource(R.string.share_app), R.drawable.ic_share) {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, context.getString(R.string.share_text))
            }
            context.startActivity(Intent.createChooser(shareIntent, null))
        }

        // Поддержка
        SettingsRow(stringResource(R.string.write_to_support), R.drawable.ic_support) {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf(context.getString(R.string.support_email)))
                putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.support_subject))
                putExtra(Intent.EXTRA_TEXT, context.getString(R.string.support_body))
            }
            context.startActivity(intent)
        }

        // Соглашение
        SettingsRow(stringResource(R.string.user_agreement), R.drawable.ic_arrow_forward) {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse(context.getString(R.string.user_agreement_url))
            }
            context.startActivity(intent)
        }
    }
}

@Composable
private fun SettingsRow(text: String, iconRes: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = text, color = Color(0xFF1A1B22), fontSize = 16.sp, modifier = Modifier.weight(1f))
        Icon(painter = painterResource(id = iconRes), contentDescription = null, modifier = Modifier.size(24.dp), tint = Color(0xFFAEAFB4))
    }
}