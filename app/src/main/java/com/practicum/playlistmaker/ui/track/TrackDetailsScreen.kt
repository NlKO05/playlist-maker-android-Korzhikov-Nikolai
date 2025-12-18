package com.practicum.playlistmaker.ui.track

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.domain.Track
import com.practicum.playlistmaker.presentation.AppTrack
import com.practicum.playlistmaker.ui.materialTheme.YS
import com.practicum.playlistmaker.ui.playlists.PlaylistViewModel
import kotlinx.coroutines.launch
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.draw.clip
import kotlinx.coroutines.flow.firstOrNull


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackDetailsScreen(
    appTrack: AppTrack,
    playlistViewModel: PlaylistViewModel,
    onBackClick: () -> Unit,
    isDarkTheme: Boolean
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    var showSheet by remember { mutableStateOf(false) }
    var isFavorite by remember { mutableStateOf(false) }
    LaunchedEffect(appTrack) {
        val domainTrack = Track(
            trackId = 0,
            trackName = appTrack.trackName,
            artistName = appTrack.artistName,
            trackTimeMillis = parseTimeToMillis(appTrack.trackTime),
            artworkUrl100 = appTrack.artworkUrl100,
            previewUrl = null
        )
        val existing = playlistViewModel.getTrackByNameAndArtist(domainTrack).firstOrNull()
        isFavorite = existing?.favorite ?: false
    }
    val backgroundColor = if (isDarkTheme) Color(0xFF1A1B22) else Color.White
    val textColor = if (isDarkTheme) Color.White else Color(0xFF1A1B22)
    val secondaryTextColor = if (isDarkTheme) Color.White.copy(alpha = 0.84f) else Color(0xFF1A1B22).copy(alpha = 0.7f)
    val buttonBg = if (isDarkTheme) Color.White.copy(alpha = 0.25f) else Color(0xFF1A1B22).copy(alpha = 0.25f)
    val overlayColor = Color(0xFF1A1B22).copy(alpha = 0.5f)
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
                        painter = painterResource(id = R.drawable.ic_arrow_left),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = textColor
                    )
                }
            }
            Spacer(modifier = Modifier.height(26.dp))
            AsyncImage(
                model = appTrack.artworkUrl100 ?: R.drawable.ic_music,
                placeholder = painterResource(R.drawable.ic_music),
                error = painterResource(R.drawable.ic_music),
                contentDescription = null,
                modifier = Modifier
                    .padding(start = 24.dp)
                    .size(312.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.height(24.dp))
            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                Text(
                    text = appTrack.trackName,
                    fontFamily = YS,
                    fontWeight = FontWeight.Normal,
                    fontSize = 22.sp,
                    lineHeight = 26.sp,
                    color = textColor
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = appTrack.artistName,
                    fontFamily = YS,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    lineHeight = 16.sp,
                    color = secondaryTextColor
                )
            }
            Spacer(modifier = Modifier.height(134.dp))
            Row(
                horizontalArrangement = Arrangement.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp)
            ) {
                IconButton(onClick = { showSheet = true }) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_add_to_playlist),
                        contentDescription = stringResource(R.string.add_to_playlist),
                        tint = Color.White,
                        modifier = Modifier
                            .size(51.dp)
                            .background(buttonBg, RoundedCornerShape(69.dp))
                            .padding(11.dp)
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = {
                    isFavorite = !isFavorite
                    val domainTrack = Track(
                        trackId = 0,
                        trackName = appTrack.trackName,
                        artistName = appTrack.artistName,
                        trackTimeMillis = parseTimeToMillis(appTrack.trackTime),
                        artworkUrl100 = appTrack.artworkUrl100,
                        previewUrl = null
                    )
                    playlistViewModel.toggleFavorite(domainTrack, isFavorite)
                }) {
                    Icon(
                        painter = painterResource(id = if (isFavorite) R.drawable.ic_favorite_filled else R.drawable.ic_favorite_outline),
                        contentDescription = stringResource(R.string.favorite),
                        tint = Color.White,
                        modifier = Modifier
                            .size(51.dp)
                            .background(buttonBg, RoundedCornerShape(69.dp))
                            .padding(8.dp)
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(32.dp)
                    .background(backgroundColor)
                    .padding(horizontal = 16.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.duration),
                    fontFamily = YS,
                    fontWeight = FontWeight.Normal,
                    fontSize = 13.sp,
                    lineHeight = 15.sp,
                    color = Color(0xFFAEAFB4)
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = appTrack.trackTime,
                    fontFamily = YS,
                    fontWeight = FontWeight.Normal,
                    fontSize = 13.sp,
                    lineHeight = 15.sp,
                    color = textColor,
                    textAlign = TextAlign.Right
                )
            }
        }
        if (showSheet) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(overlayColor)
            )
            ModalBottomSheet(
                onDismissRequest = { showSheet = false },
                sheetState = sheetState,
                containerColor = backgroundColor,
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(505.dp)
                    .align(Alignment.BottomCenter)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(0.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = stringResource(R.string.add_to_playlist),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        fontFamily = YS,
                        fontWeight = FontWeight.Medium,
                        fontSize = 19.sp,
                        lineHeight = 22.sp,
                        textAlign = TextAlign.Center,
                        color = textColor
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    val playlists by playlistViewModel.playlists.collectAsState()
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(backgroundColor)
                    ) {
                        items(playlists, key = { it.id }) { pl ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(61.dp)
                                    .clickable {
                                        val domainTrack = Track(
                                            trackId = 0,
                                            trackName = appTrack.trackName,
                                            artistName = appTrack.artistName,
                                            trackTimeMillis = parseTimeToMillis(appTrack.trackTime),
                                            artworkUrl100 = appTrack.artworkUrl100,
                                            previewUrl = null
                                        )
                                        scope.launch {
                                            playlistViewModel.addTrackToPlaylist(domainTrack, pl.id)
                                            showSheet = false
                                        }
                                    }
                                    .padding(horizontal = 13.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AsyncImage(
                                    model = pl.coverUrl ?: R.drawable.ic_music,
                                    placeholder = painterResource(R.drawable.ic_music),
                                    error = painterResource(R.drawable.ic_music),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(45.dp)
                                        .clip(RoundedCornerShape(2.dp))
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
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = stringResource(R.string.tracks_count, pl.tracks.size),
                                        fontFamily = YS,
                                        fontWeight = FontWeight.Normal,
                                        fontSize = 11.sp,
                                        lineHeight = 13.sp,
                                        color = Color(0xFFAEAFB4)
                                    )
                                }
                            }
                            HorizontalDivider(color = Color.Transparent)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(onClick = { }) {
                        Text(stringResource(R.string.create_new_playlist), color = Color(0xFF3772E7))
                    }
                }
            }
        }
    }
}

private fun parseTimeToMillis(trackTime: String): Long {
    val parts = trackTime.split(":")
    val minutes = parts.getOrNull(0)?.toIntOrNull() ?: 0
    val seconds = parts.getOrNull(1)?.toIntOrNull() ?: 0
    return (minutes * 60 + seconds) * 1000L
}

