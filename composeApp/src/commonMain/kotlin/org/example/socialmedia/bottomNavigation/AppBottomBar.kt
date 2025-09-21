package org.example.socialmedia.bottomNavigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.tab.LocalTabNavigator
import org.example.socialmedia.tabs.ChatTabs
import org.example.socialmedia.tabs.LiveStraming
import org.example.socialmedia.tabs.Profile


@Composable
fun AppBottomBar() {
    val tabNavigator = LocalTabNavigator.current
    val items = listOf(ChatTabs, LiveStraming, Profile)

    NavigationBar(
        containerColor = Color.White,) {
        items.forEach { tab ->
            val selected = tabNavigator.current == tab
            NavigationBarItem(
                selected = selected,
                onClick = { tabNavigator.current = tab },
                icon = {
                    tab.options.icon?.let { painter ->
                        Image(painter = painter, contentDescription = tab.options.title, modifier = Modifier.size(20.dp))
                    }
                },
                label = {
                    Text(text = tab.options.title ?: "")
                },
                alwaysShowLabel = true
            )
        }
    }
}