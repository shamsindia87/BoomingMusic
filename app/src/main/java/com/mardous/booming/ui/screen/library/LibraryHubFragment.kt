package com.mardous.booming.ui.screen.library

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.fragment.findNavController
import com.mardous.booming.R
import com.mardous.booming.data.model.ContentType
import com.mardous.booming.extensions.navigation.detailArgs
import com.mardous.booming.extensions.navigation.playlistDetailArgs
import com.mardous.booming.extensions.requestView
import com.mardous.booming.extensions.topLevelTransition
import com.mardous.booming.ui.component.base.AbsMainActivityFragment
import com.mardous.booming.ui.theme.BoomingMusicTheme

class LibraryHubFragment : AbsMainActivityFragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = ComposeView(requireContext()).apply {
        setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
        setContent {
            BoomingMusicTheme {
                LibraryHubScreen(
                    onNavigate = { findNavController().navigate(it) },
                    onFavorites = {
                        libraryViewModel.favoritePlaylist().observe(viewLifecycleOwner) {
                            findNavController().navigate(
                                R.id.nav_playlist_detail,
                                playlistDetailArgs(it.playListId)
                            )
                        }
                    },
                    onContent = {
                        findNavController().navigate(R.id.nav_detail_list, detailArgs(it))
                    }
                )
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        topLevelTransition(view)
        checkForMargins(view)
    }

    override fun onResume() {
        super.onResume()
        requestView { checkForMargins(it) }
    }

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {}
    override fun onMenuItemSelected(menuItem: MenuItem): Boolean = false
}

@Composable
private fun LibraryHubScreen(
    onNavigate: (Int) -> Unit,
    onFavorites: () -> Unit,
    onContent: (ContentType) -> Unit
) {
    val pills = listOf(
        R.string.playlists_label to R.id.nav_playlists,
        R.string.songs_label to R.id.nav_songs,
        R.string.albums_label to R.id.nav_albums,
        R.string.artists_label to R.id.nav_artists,
        R.string.downloads_label to R.id.nav_folders,
        R.string.genres_label to R.id.nav_genres,
        R.string.release_years_label to R.id.nav_years
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .verticalScroll(rememberScrollState())
            .padding(top = 48.dp, bottom = 96.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF1ED760))
            ) {
                Text("B", color = Color.Black, fontWeight = FontWeight.Bold)
            }
            Text(
                text = stringResource(R.string.your_library_label),
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 12.dp)
            )
        }
        Spacer(Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            pills.forEachIndexed { index, (label, destination) ->
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (index == 0) Color(0xFF1ED760) else Color(0xFF2A2A2A),
                    modifier = Modifier.clickable { onNavigate(destination) }
                ) {
                    Text(
                        text = stringResource(label),
                        color = if (index == 0) Color.Black else Color.White,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }
        }
        Spacer(Modifier.height(20.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onFavorites() }
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF450AF5), Color(0xFF8E8EE5), Color(0xFFC4EFD9))
                        )
                    )
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_favorite_24dp),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
            Column(Modifier.padding(start = 14.dp)) {
                Text(
                    stringResource(R.string.favorites_label),
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
                Text("Playlist", color = Color(0xFFB3B3B3), fontSize = 13.sp)
            }
        }
        LibraryRow(R.drawable.ic_download_24dp, R.string.downloads_label) {
            onNavigate(R.id.nav_folders)
        }
        LibraryRow(R.drawable.ic_playlist_play_24dp, R.string.playlists_label) {
            onNavigate(R.id.nav_playlists)
        }
        LibraryRow(R.drawable.ic_music_note_24dp, R.string.songs_label) {
            onNavigate(R.id.nav_songs)
        }
        LibraryRow(R.drawable.ic_album_24dp, R.string.albums_label) {
            onNavigate(R.id.nav_albums)
        }
        LibraryRow(R.drawable.ic_artist_24dp, R.string.artists_label) {
            onNavigate(R.id.nav_artists)
        }
        LibraryRow(R.drawable.ic_folder_24dp, R.string.folders_label) {
            onNavigate(R.id.nav_folders)
        }
        LibraryRow(R.drawable.ic_history_24dp, R.string.history_label) {
            onContent(ContentType.History)
        }
        LibraryRow(R.drawable.ic_library_add_24dp, R.string.last_added_label) {
            onContent(ContentType.RecentSongs)
        }
        LibraryRow(R.drawable.ic_trending_up_24dp, R.string.top_tracks_label) {
            onContent(ContentType.TopTracks)
        }
    }
}

@Composable
private fun LibraryRow(icon: Int, label: Int, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFF282828))
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = Color.White
            )
        }
        Text(
            text = stringResource(label),
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 14.dp)
        )
    }
}
