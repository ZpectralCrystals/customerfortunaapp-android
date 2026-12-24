
package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import com.fortuna.customerfortuna.navigation.BottomBarItem
import com.fortuna.customerfortuna.navigation.bottomBarItems
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun AppBottomBar(
    currentDestination: NavDestination?,
    onItemSelected: (BottomBarItem) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(104.dp)
            .background(Color.White)
    ) {

        bottomBarItems.forEach { item ->

            val selected = currentDestination
                ?.hierarchy
                ?.any { it.route == item.route } == true

            val tabRes = if (selected) item.iconSelected else item.iconDefault

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable { onItemSelected(item) }
            ) {
                Image(
                    painter = painterResource(id = tabRes),
                    contentDescription = item.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppBottomBarPreview() {
    FortunaTheme {
        AppBottomBar(
            currentDestination = null,
            onItemSelected = {}
        )
    }
}
