package org.example.socialmedia.tabs

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.painter.Painter
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import org.jetbrains.compose.resources.painterResource
import socialmedia.composeapp.generated.resources.Res
import socialmedia.composeapp.generated.resources.bubblechat
import socialmedia.composeapp.generated.resources.straming

object LiveStraming  : Tab {
    override val options: TabOptions
        @Composable
        get()  {
            val title = "Live"

            // ✅ painterResource is composable, so safe to call here
            val icon: Painter = painterResource(Res.drawable.straming)

            return remember { TabOptions(index = 0u, title = title, icon = icon) }
        }

    @Composable
    override fun Content() {
        TODO("Not yet implemented")
    }
}