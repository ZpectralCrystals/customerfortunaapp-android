
package com.fortuna.customerfortuna.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun AppTopBar(
    userName: String,
    onMenuClick: () -> Unit,
    showWelcome: Boolean = true,
    onProfileClick: () -> Unit
) {

    val cs = MaterialTheme.colorScheme

    val topBarHeight by animateDpAsState(
        targetValue = if (showWelcome) 162.dp else 96.dp,
        label = "TopBarHeight"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(topBarHeight)
    ) {

        Image(
            painter = painterResource(id = R.drawable.bg_top_bar),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(topBarHeight)
                .padding(horizontal = 20.dp, vertical = 24.dp)
        ) {

            IconButton(
                onClick = onProfileClick,
                modifier = Modifier.align(Alignment.TopEnd)
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menú",

                    tint = cs.onBackground
                )
            }

            Column(
                modifier = Modifier.align(
                    if (showWelcome) Alignment.BottomStart
                    else Alignment.CenterStart
                )
            ) {

                Image(
                    painter = painterResource(id = R.drawable.fortuna_logo),
                    contentDescription = "Fortuna logo",
                    modifier = Modifier.height(28.dp)
                )

                if (showWelcome) {
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Bienvenido",
                        fontSize = 16.sp,
                        color = cs.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = userName,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = cs.onBackground
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppTopBarWelcomePreview() {
    FortunaTheme {
        AppTopBar(
            userName = "Sonia",
            onMenuClick = {},
            showWelcome = true,
            onProfileClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AppTopBarNoWelcomePreview() {
    FortunaTheme {
        AppTopBar(
            userName = "Sonia",
            onMenuClick = {},
            showWelcome = false,
            onProfileClick = {}
        )
    }
}
