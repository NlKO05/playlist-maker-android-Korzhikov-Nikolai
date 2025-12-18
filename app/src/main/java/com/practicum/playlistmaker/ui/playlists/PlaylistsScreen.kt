package com.practicum.playlistmaker.ui.playlists

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.ui.materialTheme.YS

import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.ColorFilter

@Composable
fun PlaylistsScreen(
    viewModel: PlaylistViewModel,
    onCreatePlaylist: () -> Unit,
    onOpenPlaylist: (Long) -> Unit,
    onBackClick: () -> Unit,
    isDarkTheme: Boolean
) {
    val playlists by viewModel.playlists.collectAsState()

    val backgroundColor = if (isDarkTheme) Color(0xFF1A1B22) else Color.White
    val textColor = if (isDarkTheme) Color.White else Color(0xFF1A1B22)
    val borderColor = Color(0xFFAEAFB4)
    val fabBg = if (isDarkTheme) Color.White.copy(alpha = 0.25f) else Color(0xFF1A1B22).copy(alpha = 0.25f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(start = 16.dp)
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_left),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = textColor
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.playlists),
                    fontFamily = YS,
                    fontSize = 22.sp,
                    lineHeight = 26.sp,
                    fontWeight = FontWeight.Medium,
                    color = textColor
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 0.dp)
            ) {
                items(playlists, key = { it.id }) { pl ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(61.dp)
                            .background(backgroundColor)
                            .clickable { onOpenPlaylist(pl.id) }
                            .padding(horizontal = 13.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_add_photo),
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(borderColor),
                            modifier = Modifier
                                .size(45.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = pl.name,
                                fontFamily = YS,
                                fontWeight = FontWeight.Normal,
                                fontSize = 16.sp,
                                lineHeight = 19.sp,
                                color = textColor
                            )
                            Spacer(modifier = Modifier.height(1.dp))
                            Text(
                                text = stringResource(R.string.tracks_count, pl.tracks.size),
                                fontFamily = YS,
                                fontWeight = FontWeight.Normal,
                                fontSize = 11.sp,
                                lineHeight = 13.sp,
                                color = borderColor
                            )
                        }
                        Icon(
                            painter = painterResource(R.drawable.ic_chevron_right),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                            tint = borderColor
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onCreatePlaylist,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 32.dp)
                .size(51.dp),
            containerColor = fabBg,
            contentColor = Color.White,
            shape = CircleShape,
            elevation = FloatingActionButtonDefaults.elevation(0.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_add),
                contentDescription = stringResource(R.string.create_playlist),
                tint = Color.White,
                modifier = Modifier.padding(13.dp)
            )
        }
    }
}