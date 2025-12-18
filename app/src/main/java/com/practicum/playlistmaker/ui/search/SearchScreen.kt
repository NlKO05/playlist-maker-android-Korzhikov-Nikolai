package com.practicum.playlistmaker.ui.search

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.presentation.AppTrack
import com.practicum.playlistmaker.presentation.SearchState
import com.practicum.playlistmaker.ui.components.TrackRow
import com.practicum.playlistmaker.ui.materialTheme.YS
import androidx.compose.material3.HorizontalDivider

import androidx.compose.runtime.collectAsState

private val SearchFieldBgLight = Color(0xFFE6E8EB)
private val SearchFieldBgDark = Color.White
private val PlaceholderLight = Color(0xFFAEAFB4)
private val PlaceholderDark = Color(0xFF1A1B22)
private val CursorColor = Color(0xFF3772E7)

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    isDarkTheme: Boolean,
    onBackClick: () -> Unit,
    onTrackClick: (AppTrack) -> Unit
) {
    val query by viewModel.searchText.collectAsState()
    val state by viewModel.state.collectAsState()
    val backgroundColor = if (isDarkTheme) Color(0xFF1A1B22) else Color.White
    val textColor = if (isDarkTheme) Color.White else Color(0xFF1A1B22)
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
                        contentDescription = stringResource(R.string.back),
                        modifier = Modifier.size(24.dp),
                        tint = textColor
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.search),
                    fontFamily = YS,
                    fontWeight = FontWeight.Medium,
                    fontSize = 22.sp,
                    lineHeight = 26.sp,
                    color = textColor
                )
            }
            SearchBar(
                query = query,
                onQueryChange = viewModel::onSearchTextChanged,
                onSearch = viewModel::searchTracks,
                onClear = viewModel::clearSearch,
                isDarkTheme = isDarkTheme
            )
            when (val currentState = state) {
                SearchState.Empty -> {}
                SearchState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = CursorColor)
                }
                is SearchState.Content -> LazyColumn {
                    items(currentState.tracks) { track ->
                        TrackRow(track, isDarkTheme) { onTrackClick(track) }
                        HorizontalDivider(color = textColor.copy(alpha = 0.1f))
                    }
                }
                SearchState.EmptyResult -> EmptyResultUI(isDarkTheme = isDarkTheme, textColor = textColor)
                is SearchState.Error -> ErrorUI(
                    message = currentState.message,
                    isDarkTheme = isDarkTheme,
                    textColor = textColor
                )
            }
        }
    }
}

@Composable
private fun EmptyResultUI(isDarkTheme: Boolean, textColor: Color) {
    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        Column(
            modifier = Modifier.padding(top = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                painter = painterResource(
                    id = if (!isDarkTheme) R.drawable.ic_no_results_light else R.drawable.ic_no_results_dark
                ),
                contentDescription = stringResource(R.string.no_results),
                modifier = Modifier.size(120.dp),
                tint = Color.Unspecified
            )
            Text(
                text = stringResource(R.string.no_results),
                fontFamily = YS,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }
    }
}

@Composable
private fun ErrorUI(
    message: String,
    isDarkTheme: Boolean,
    textColor: Color
) {
    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        Column(
            modifier = Modifier.padding(top = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Icon(
                painter = painterResource(
                    id = if (!isDarkTheme) R.drawable.ic_search_failed_light else R.drawable.ic_search_failed_dark
                ),
                contentDescription = null,
                modifier = Modifier.size(120.dp),
                tint = Color.Unspecified
            )
            Text(
                text = message.ifEmpty { stringResource(R.string.unknown_error) },
                fontFamily = YS,
                fontSize = 19.sp,
                lineHeight = 22.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                textAlign = TextAlign.Center
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    onClear: () -> Unit,
    isDarkTheme: Boolean
) {
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val backgroundColor = if (!isDarkTheme) SearchFieldBgLight else SearchFieldBgDark
    val placeholderColor = if (!isDarkTheme) PlaceholderLight else PlaceholderDark
    val cursorColor = CursorColor

    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .padding(horizontal = 11.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(36.dp)
                .background(backgroundColor, shape = RoundedCornerShape(8.dp))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_search_16),
                    contentDescription = stringResource(R.string.search),
                    tint = placeholderColor,
                    modifier = Modifier
                        .size(16.dp)
                        .clickable {
                            onSearch()
                            focusManager.clearFocus()
                            keyboardController?.hide()
                        }
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                ) {
                    if (query.isEmpty()) {
                        Text(
                            text = stringResource(R.string.search),
                            fontFamily = YS,
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp,
                            lineHeight = 19.sp,
                            color = placeholderColor,
                            modifier = Modifier.align(Alignment.CenterStart)
                        )
                    }
                    BasicTextField(
                        value = query,
                        onValueChange = onQueryChange,
                        singleLine = true,
                        textStyle = androidx.compose.ui.text.TextStyle(
                            fontFamily = YS,
                            fontSize = 16.sp,
                            lineHeight = 19.sp,
                            color = Color.Black
                        ),
                        cursorBrush = SolidColor(cursorColor),
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = {
                            onSearch()
                            focusManager.clearFocus()
                            keyboardController?.hide()
                        }),
                        interactionSource = interactionSource
                    )
                }
                if (query.isNotEmpty()) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_clear_16),
                        contentDescription = stringResource(R.string.clear),
                        tint = placeholderColor,
                        modifier = Modifier
                            .size(16.dp)
                            .clickable {
                                onClear()
                                focusManager.clearFocus()
                                keyboardController?.hide()
                            }
                    )
                }
            }
        }
    }
}