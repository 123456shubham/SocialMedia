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
import org.example.socialmedia.screen.ChatScreen
import org.jetbrains.compose.resources.painterResource
import socialmedia.composeapp.generated.resources.Res
import socialmedia.composeapp.generated.resources.bubblechat

object ChatTabs : Tab{
    override val options: TabOptions
        @Composable
        get()  {
            val title = "Chat"

            // ✅ painterResource is composable, so safe to call here
            val icon: Painter = painterResource(Res.drawable.bubblechat)

            return remember { TabOptions(index = 0u, title = title, icon = icon) }
        }

    @Composable
    override fun Content() {
        val updateBottomBar = LocalShowBottomBar.current
        Navigator(ChatScreen) { navigator ->
            val currentScreen = navigator.items.lastOrNull() // ✅ get current screen from stack

            // If the screen implements HideBottomBar, hide it
            updateBottomBar(currentScreen !is HideBottomBar)

            CurrentScreen()
        }
    }

}