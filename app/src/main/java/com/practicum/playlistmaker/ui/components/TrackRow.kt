package com.practicum.playlistmaker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.presentation.AppTrack
import com.practicum.playlistmaker.ui.materialTheme.YS


@Composable
fun TrackRow(
    track: AppTrack,
    isDarkTheme: Boolean,
    onClick: () -> Unit = {}
) {
    val itemBackground = if (!isDarkTheme) Color.White else Color(0xFF1A1B22)
    val textPrimary = if (!isDarkTheme) Color(0xFF1A1B22) else Color.White
    val textSecondary = if (!isDarkTheme) Color(0xFFAEAFB4) else Color.White.copy(alpha = 0.84f)
    val chevronTint = if (!isDarkTheme) Color(0xFFAEAFB4) else Color.White
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(61.dp)
            .clickable { onClick() }
            .padding(horizontal = 13.dp, vertical = 8.dp)
            .background(itemBackground),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = track.artworkUrl100 ?: R.drawable.ic_music,
            placeholder = painterResource(R.drawable.ic_music),
            error = painterResource(R.drawable.ic_music),
            contentDescription = stringResource(R.string.track_item_description, track.trackName),
            modifier = Modifier
                .size(45.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = track.trackName,
                fontFamily = YS,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                lineHeight = 19.sp,
                color = textPrimary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = track.artistName,
                    fontFamily = YS,
                    fontWeight = FontWeight.Normal,
                    fontSize = 11.sp,
                    lineHeight = 13.sp,
                    color = textSecondary
                )
                Spacer(modifier = Modifier.width(4.dp))
                Box(
                    modifier = Modifier
                        .size(3.dp)
                        .background(textSecondary, shape = CircleShape)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = track.trackTime,
                    fontFamily = YS,
                    fontWeight = FontWeight.Normal,
                    fontSize = 11.sp,
                    lineHeight = 13.sp,
                    color = textSecondary
                )
            }
        }
        androidx.compose.material3.Icon(
            painter = painterResource(id = R.drawable.ic_chevron_right),
            contentDescription = null,
            tint = chevronTint,
            modifier = Modifier.size(24.dp)
        )
    }
}