package com.finix.launcher

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val greyFilter =
    ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) })

@Composable
fun AppDrawer(apps: List<AppInfo>, onClose: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.75f)
            .padding(16.dp),
        shape = RoundedCornerShape(32.dp),
        color = Color(0xE60A0A0F),
        border = BorderStroke(1.dp, Color(0x33FFFFFF))
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            contentPadding = PaddingValues(12.dp)
        ) {
            items(apps, key = { it.packageName }) { app ->
                GlassAppTile(app, onClose)
            }
        }
    }
}

@Composable
fun GlassAppTile(app: AppInfo, onLaunch: () -> Unit) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .clickable {
                context.packageManager
                    .getLaunchIntentForPackage(app.packageName)
                    ?.let { context.startActivity(it) }
                onLaunch()
            }
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = Color(0x33FFFFFF),
            border = BorderStroke(1.dp, Color(0x22FFFFFF))
        ) {
            Image(
                bitmap = app.icon,
                contentDescription = app.label,
                colorFilter = greyFilter,
                modifier = Modifier.padding(10.dp).size(44.dp)
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = app.label,
            color = Color(0xFFD0D0D0),
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
    }
}
