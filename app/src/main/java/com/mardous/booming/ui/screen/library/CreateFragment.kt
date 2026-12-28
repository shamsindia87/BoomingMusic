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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.mardous.booming.extensions.requestView
import com.mardous.booming.extensions.topLevelTransition
import com.mardous.booming.ui.component.base.AbsMainActivityFragment
import com.mardous.booming.ui.dialogs.playlists.CreatePlaylistDialog
import com.mardous.booming.ui.theme.BoomingMusicTheme

class CreateFragment : AbsMainActivityFragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = ComposeView(requireContext()).apply {
        setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
        setContent {
            BoomingMusicTheme {
                CreateScreen(
                    onCreatePlaylist = {
                        CreatePlaylistDialog().show(childFragmentManager, "create_playlist")
                    },
                    onPlaylists = { findNavController().navigate(R.id.nav_playlists) },
                    onFolders = { findNavController().navigate(R.id.nav_folders) }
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
private fun CreateScreen(
    onCreatePlaylist: () -> Unit,
    onPlaylists: () -> Unit,
    onFolders: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(top = 48.dp, start = 16.dp, end = 16.dp, bottom = 96.dp)
    ) {
        Text(
            text = stringResource(R.string.create_action),
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(24.dp))
        CreateRow(
            icon = R.drawable.ic_playlist_add_24dp,
            title = stringResource(R.string.create_playlist_label),
            subtitle = stringResource(R.string.create_a_playlist),
            green = true,
            onClick = onCreatePlaylist
        )
        Spacer(Modifier.height(12.dp))
        CreateRow(
            icon = R.drawable.ic_playlist_play_24dp,
            title = stringResource(R.string.playlists_label),
            subtitle = stringResource(R.string.your_library_label),
            green = false,
            onClick = onPlaylists
        )
        Spacer(Modifier.height(12.dp))
        CreateRow(
            icon = R.drawable.ic_folder_24dp,
            title = stringResource(R.string.downloads_label),
            subtitle = stringResource(R.string.folders_label),
            green = false,
            onClick = onFolders
        )
    }
}

@Composable
private fun CreateRow(
    icon: Int,
    title: String,
    subtitle: String,
    green: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = Color(0xFF181818),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(if (green) Color(0xFF1ED760) else Color(0xFF282828))
            ) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = if (green) Color.Black else Color.White
                )
            }
            Column {
                Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text(subtitle, color = Color(0xFFB3B3B3), fontSize = 13.sp)
            }
        }
    }
}
