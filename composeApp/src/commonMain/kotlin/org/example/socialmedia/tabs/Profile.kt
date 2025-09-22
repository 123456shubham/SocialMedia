package org.example.socialmedia.tabs

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.painter.Painter
import cafe.adriel.voyager.navigator.CurrentScreen
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import org.example.socialmedia.HideBottomBar
import org.example.socialmedia.bottomNavigation.LocalShowBottomBar
import org.example.socialmedia.screen.LiveStreamScreen
import org.example.socialmedia.screen.ProfileScreen
import org.jetbrains.compose.resources.painterResource
import socialmedia.composeapp.generated.resources.Res
import socialmedia.composeapp.generated.resources.bubblechat
import socialmedia.composeapp.generated.resources.user

object Profile : Tab {
    override val options: TabOptions
        @Composable
        get() {

            val title = "Profile"

            // ✅ painterResource is composable, so safe to call here
            val icon: Painter = painterResource(Res.drawable.user)
            return remember { TabOptions(index = 0u, title = title, icon = icon) }
        }

    @Composable
    override fun Content() {
        val updateBottomBar = LocalShowBottomBar.current
        Navigator(ProfileScreen) { navigator ->
            val currentScreen = navigator.items.lastOrNull() // ✅ get current screen from stack
            updateBottomBar(currentScreen !is HideBottomBar)
            CurrentScreen()
        }

    }
}