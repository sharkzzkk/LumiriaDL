package com.junkfood.seal.ui.component

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.junkfood.seal.ui.ios.IosRow
import com.junkfood.seal.ui.theme.IosTheme
import com.junkfood.seal.ui.theme.IosType

@Composable
fun SettingTitle(text: String) {
    Text(
        modifier = Modifier.padding(start = 20.dp, top = 28.dp, bottom = 12.dp),
        text = text,
        style = IosType.LargeTitle,
        color = IosTheme.colors.label,
    )
}

/**
 * iOS Settings row: coloured icon tile, title, short description and a disclosure chevron.
 */
@Composable
fun SettingItem(
    title: String,
    description: String,
    icon: ImageVector?,
    iconColor: androidx.compose.ui.graphics.Color = IosTheme.colors.blue,
    onClick: () -> Unit,
) {
    IosRow(
        title = title,
        subtitle = description,
        icon = icon,
        iconTint = iconColor,
        showChevron = true,
        onClick = onClick,
        minHeight = 58.dp,
    )
}
