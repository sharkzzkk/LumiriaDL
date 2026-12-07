package com.junkfood.seal.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.junkfood.seal.R
import com.junkfood.seal.ui.ios.IosDialogShell
import com.junkfood.seal.ui.ios.IosDialogTitle
import com.junkfood.seal.ui.ios.IosHairline
import com.junkfood.seal.ui.theme.IosTheme
import com.junkfood.seal.ui.theme.IosType

private val ButtonHeight = 50.dp

@Composable
fun HelpDialog(
    text: String,
    onDismissRequest: () -> Unit = {},
    dismissButton: @Composable (() -> Unit)? = null,
    confirmButton: @Composable () -> Unit = {
        ConfirmButton(text = stringResource(id = R.string.got_it)) { onDismissRequest() }
    },
) {
    SealDialog(
        onDismissRequest = onDismissRequest,
        title = { IosDialogTitle(stringResource(id = R.string.how_does_it_work)) },
        text = { Text(text = text) },
        confirmButton = confirmButton,
        dismissButton = dismissButton,
    )
}

@Composable
fun SealDialog(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    confirmButton: @Composable (() -> Unit)?,
    dismissButton: @Composable (() -> Unit)? = null,
    icon: @Composable (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    text: @Composable (() -> Unit)? = null,
    shape: Shape = RoundedCornerShape(30.dp),
    containerColor: Color = IosTheme.colors.glassStrong,
    iconContentColor: Color = IosTheme.colors.tint,
    titleContentColor: Color = IosTheme.colors.label,
    textContentColor: Color = IosTheme.colors.secondaryLabel,
    tonalElevation: Dp = 0.dp,
    properties: DialogProperties = DialogProperties(),
) {
    val colors = IosTheme.colors
    IosDialogShell(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        properties = properties,
        icon =
            icon?.let {
                {
                    CompositionLocalProvider(LocalContentColor provides iconContentColor) { it() }
                }
            },
        title =
            title?.let {
                {
                    CompositionLocalProvider(LocalContentColor provides titleContentColor) {
                        ProvideTextStyle(IosType.Headline.copy(textAlign = TextAlign.Center)) {
                            it()
                        }
                    }
                }
            },
        text =
            text?.let {
                {
                    CompositionLocalProvider(LocalContentColor provides textContentColor) {
                        ProvideTextStyle(IosType.Footnote) { it() }
                    }
                }
            },
    ) {
        IosHairline(color = colors.separator)
        Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (dismissButton != null) {
                Box(
                    modifier = Modifier.weight(1f).fillMaxHeight().height(ButtonHeight),
                    contentAlignment = Alignment.Center,
                ) {
                    dismissButton.invoke()
                }
                Box(Modifier.width(0.5.dp).fillMaxHeight().background(colors.separator))
            }
            if (confirmButton != null) {
                Box(
                    modifier = Modifier.weight(1f).fillMaxHeight().height(ButtonHeight),
                    contentAlignment = Alignment.Center,
                ) {
                    confirmButton.invoke()
                }
            }
        }
    }
}

/** Full-width action row used by the stacked-button alert variant. */
@Composable
fun SealDialogButtonVariant(
    modifier: Modifier = Modifier,
    shape: Shape = MiddleButtonShape,
    text: String,
    onClick: () -> Unit,
) {
    val colors = IosTheme.colors
    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .height(ButtonHeight)
                .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = IosType.Headline,
            color = colors.tint,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
        )
    }
}

val TopButtonShape =
    RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp, bottomStart = 4.dp, bottomEnd = 4.dp)

val MiddleButtonShape = RoundedCornerShape(4.dp)

val BottomButtonShape =
    RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp, bottomStart = 30.dp, bottomEnd = 30.dp)

@Composable
fun SealDialogVariant(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    buttons: @Composable (() -> Unit)? = null,
    icon: @Composable (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    text: @Composable (() -> Unit)? = null,
    shape: Shape = RoundedCornerShape(30.dp),
    containerColor: Color = IosTheme.colors.glassStrong,
    iconContentColor: Color = IosTheme.colors.tint,
    titleContentColor: Color = IosTheme.colors.label,
    textContentColor: Color = IosTheme.colors.secondaryLabel,
    tonalElevation: Dp = 0.dp,
    properties: DialogProperties = DialogProperties(),
) {
    val colors = IosTheme.colors
    IosDialogShell(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        properties = properties,
        icon =
            icon?.let {
                {
                    CompositionLocalProvider(LocalContentColor provides iconContentColor) { it() }
                }
            },
        title =
            title?.let {
                {
                    CompositionLocalProvider(LocalContentColor provides titleContentColor) {
                        ProvideTextStyle(IosType.Headline.copy(textAlign = TextAlign.Center)) {
                            it()
                        }
                    }
                }
            },
        text =
            text?.let {
                {
                    CompositionLocalProvider(LocalContentColor provides textContentColor) {
                        ProvideTextStyle(IosType.Footnote) { it() }
                    }
                }
            },
    ) {
        buttons?.let {
            IosHairline(color = colors.separator)
            Column(modifier = Modifier.fillMaxWidth()) {
                it.invoke()
            }
        }
    }
}

@Composable
fun DialogSubtitle(
    modifier: Modifier = Modifier,
    text: String,
    color: Color = IosTheme.colors.secondaryLabel,
) {
    Text(
        text = text.uppercase(),
        modifier =
            modifier.fillMaxWidth().padding(horizontal = 4.dp).padding(top = 16.dp, bottom = 6.dp),
        color = color,
        style = IosType.Footnote,
    )
}
