package com.example.playlistmaker.settings.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.playlistmaker.App
import com.example.playlistmaker.core.ui.theme.PlaylistMakerTheme
import com.example.playlistmaker.settings.ui.view_model.SettingsViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class SettingsFragment : Fragment() {

    private val viewModel: SettingsViewModel by viewModel<SettingsViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(
                ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
            )
            setContent {
                val themeSwitcher by viewModel.observeTheme().observeAsState(false)

                LaunchedEffect(themeSwitcher) {
                    (requireContext().applicationContext as App).switchTheme(themeSwitcher)
                }

                PlaylistMakerTheme(darkTheme = themeSwitcher) {
                    SettingsScreen(
                        onBackClick = { findNavController().navigateUp() },
                        isDarkTheme = themeSwitcher,
                        onChangeTheme = { viewModel.changeThemeApp(it) },
                        onShareClick = { viewModel.openCourse() },
                        onSupportClick = { viewModel.contactSupportToEmail() },
                        onUserAgreementClick = { viewModel.openOffer() },
                    )
                }
            }
        }
    }
}