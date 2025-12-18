package com.practicum.playlistmaker.ui.playlists

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.domain.Playlist
import com.practicum.playlistmaker.ui.components.TrackRow
import com.practicum.playlistmaker.ui.materialTheme.YS
import kotlinx.coroutines.flow.firstOrNull


@Composable
fun PlaylistDetailsScreen(
    playlistId: Long,
    viewModel: PlaylistViewModel,
    onBackClick: () -> Unit,
    isDarkTheme: Boolean
) {
    var playlist by remember { mutableStateOf<Playlist?>(null) }

    LaunchedEffect(playlistId) {
        playlist = viewModel.getPlaylist(playlistId).firstOrNull()
    }

    val backgroundColor = if (isDarkTheme) Color(0xFF1A1B22) else Color.White
    val textColor = if (isDarkTheme) Color.White else Color(0xFF1A1B22)
    val borderColor = Color(0xFFAEAFB4)


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {


            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(start = 16.dp)
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_left),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = textColor
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(188.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_add_photo),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(borderColor),
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            playlist?.let { pl ->

                Text(
                    text = pl.name,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    fontFamily = YS,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    lineHeight = 28.sp,
                    color = textColor
                )

                Spacer(modifier = Modifier.height(12.dp))


                Text(
                    text = pl.description,
                    fontFamily = YS,
                    fontWeight = FontWeight.Normal,
                    fontSize = 18.sp,
                    lineHeight = 21.sp,
                    color = textColor,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))


                val totalMin = pl.tracks.sumOf { it.trackTimeMillis } / 60000
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$totalMin минут",
                        fontFamily = YS,
                        fontWeight = FontWeight.Normal,
                        fontSize = 18.sp,
                        lineHeight = 21.sp,
                        color = textColor
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Box(
                        modifier = Modifier
                            .size(3.dp)
                            .background(borderColor, CircleShape)
                            .offset(y = 5.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = stringResource(R.string.tracks_count, pl.tracks.size),
                        fontFamily = YS,
                        fontWeight = FontWeight.Normal,
                        fontSize = 18.sp,
                        lineHeight = 21.sp,
                        color = textColor
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))


                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .size(24.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_more),
                        contentDescription = null,
                        tint = textColor
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))


                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(top = 8.dp)
                ) {
                    items(pl.tracks) { track ->
                        TrackRow(track = track.toAppTrack(), isDarkTheme = isDarkTheme) { }
                    }
                }
            } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Image(
                        painter = painterResource(R.drawable.ic_music),
                        contentDescription = null,
                        modifier = Modifier.size(100.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Best songs 2021",
                        fontFamily = YS,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        lineHeight = 28.sp,
                        color = textColor
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row {
                        Text(
                            text = "YS/Regular/18",
                            fontFamily = YS,
                            fontSize = 18.sp,
                            lineHeight = 21.sp,
                            color = textColor
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Box(Modifier.size(3.dp).background(borderColor, CircleShape).offset(y = 9.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "YS/Regular/18",
                            fontFamily = YS,
                            fontSize = 18.sp,
                            lineHeight = 21.sp,
                            color = textColor
                        )
                    }
                }
            }
        }
    }
}