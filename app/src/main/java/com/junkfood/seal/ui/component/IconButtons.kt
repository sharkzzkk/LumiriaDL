package com.junkfood.seal.ui.component

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ContentPaste
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.junkfood.seal.R
import com.junkfood.seal.ui.common.HapticFeedback.slightHapticFeedback
import com.junkfood.seal.ui.ios.IosCircleButton
import com.junkfood.seal.ui.theme.IosTheme

@Composable
fun PasteFromClipBoardButton(onPaste: (String) -> Unit = {}) {
    val clipboardManager = LocalClipboardManager.current
    PasteButton(onClick = { clipboardManager.getText()?.let { onPaste(it.toString()) } })
}

@Composable
fun PasteButton(onClick: () -> Unit = {}) {
    IconButton(onClick = onClick) {
        Icon(
            Icons.Outlined.ContentPaste,
            stringResource(R.string.paste),
            tint = IosTheme.colors.tint,
        )
    }
}

@Composable
fun AddButton(onClick: () -> Unit, enabled: Boolean = true) {
    IconButton(onClick = onClick, enabled = enabled) {
        Icon(
            imageVector = Icons.Outlined.Add,
            contentDescription = stringResource(R.string.add),
            tint = IosTheme.colors.tint,
        )
    }
}

@Composable
fun ClearButton(onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            modifier = Modifier.size(20.dp),
            imageVector = Icons.Outlined.Close,
            contentDescription = stringResource(id = R.string.clear),
            tint = IosTheme.colors.tertiaryLabel,
        )
    }
}

/** iOS-style back chevron in a frosted circle. */
@Composable
fun BackButton(onClick: () -> Unit) {
    val view = LocalView.current
    IosCircleButton(
        icon = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
        onClick = {
            onClick()
            view.slightHapticFeedback()
        },
        contentDescription = stringResource(R.string.back),
        size = 36.dp,
    )
}
