package com.junkfood.seal.ui.ios

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.junkfood.seal.ui.theme.IosTheme
import com.junkfood.seal.ui.theme.IosType

private val InlineHeight = 56.dp

/**
 * Desfoca o app por trás de uma janela de diálogo/sheet (Android 12+), dando o efeito de vidro
 * fosco real. Em versões antigas não faz nada e o preenchimento translúcido continua legível.
 */
@Composable
fun IosBehindBlur(radius: Dp = 24.dp) {
    if (android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.S) return
    val view = androidx.compose.ui.platform.LocalView.current
    val px = with(LocalDensity.current) { radius.roundToPx() }
    androidx.compose.runtime.SideEffect {
        val window =
            (view.parent as? androidx.compose.ui.window.DialogWindowProvider)?.window
                ?: return@SideEffect
        window.addFlags(android.view.WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
        val attrs = window.attributes
        attrs.blurBehindRadius = px
        window.attributes = attrs
    }
}

/* --------------------------------------------------------------------------------------------- */
/*  Navigation bars                                                                               */
/* --------------------------------------------------------------------------------------------- */

/**
 * iOS large-title navigation bar. It collapses from a 34pt bold title into a compact, centered
 * inline title with a translucent "liquid glass" background as the content scrolls.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IosLargeNavBar(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    scrollBehavior: TopAppBarScrollBehavior? = null,
    expandedHeight: Dp = 104.dp,
    actions: @Composable RowScope.() -> Unit = {},
) {
    val colors = IosTheme.colors
    val density = LocalDensity.current
    val statusTop = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    val expandedPx = with(density) { expandedHeight.toPx() }
    val collapsedPx = with(density) { InlineHeight.toPx() }
    val offset = scrollBehavior?.state?.heightOffset ?: 0f
    val fraction =
        if (expandedPx > collapsedPx)
            (-offset / (expandedPx - collapsedPx)).coerceIn(0f, 1f)
        else 1f
    val heightPx = (expandedPx + offset).coerceIn(collapsedPx, expandedPx)

    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .height(with(density) { heightPx.toDp() } + statusTop)
                .clipToBounds()
    ) {
        // Frosted background fades in as the large title collapses.
        if (fraction > 0.01f) {
            Box(
                Modifier.fillMaxSize()
                    .background(colors.glass.copy(alpha = colors.glass.alpha * fraction))
            )
            Box(
                Modifier.fillMaxSize()
                    .background(
                        androidx.compose.ui.graphics.Brush.verticalGradient(
                            0f to colors.glassHighlight.copy(alpha = (if (colors.isDark) 0.06f else 0.5f) * fraction),
                            1f to Color.Transparent,
                        )
                    )
            )
            IosHairline(modifier = Modifier.align(Alignment.BottomCenter), color = colors.separator.copy(alpha = fraction))
        }

        Column(Modifier.fillMaxSize().padding(top = statusTop)) {
            Box(Modifier.fillMaxWidth().height(InlineHeight)) {
                if (onBack != null) {
                    IosCircleButton(
                        icon = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
                        onClick = onBack,
                        modifier = Modifier.align(Alignment.CenterStart).padding(start = 12.dp),
                        contentDescription = "Back",
                        size = 36.dp,
                    )
                }
                Text(
                    text = title,
                    modifier = Modifier.align(Alignment.Center).padding(horizontal = 64.dp).alpha(fraction),
                    style = IosType.Headline,
                    color = colors.label,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Row(
                    modifier = Modifier.align(Alignment.CenterEnd).padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    content = actions,
                )
            }
            Column(
                modifier =
                    Modifier.padding(start = 20.dp, end = 20.dp, top = 2.dp)
                        .alpha((1f - fraction * 1.35f).coerceIn(0f, 1f))
            ) {
                Text(
                    text = title,
                    style = IosType.LargeTitle,
                    color = colors.label,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        style = IosType.Footnote,
                        color = colors.secondaryLabel,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

/** Compact, centered navigation bar (pushed sub-pages that do not need a large title). */
@Composable
fun IosInlineNavBar(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    onClose: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    val colors = IosTheme.colors
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .background(colors.glass)
                .padding(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding())
    ) {
        Box(Modifier.fillMaxWidth().height(InlineHeight)) {
            if (onBack != null) {
                IosCircleButton(
                    icon = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
                    onClick = onBack,
                    modifier = Modifier.align(Alignment.CenterStart).padding(start = 12.dp),
                    contentDescription = "Back",
                    size = 36.dp,
                )
            }
            if (onClose != null) {
                IosCircleButton(
                    icon = Icons.Outlined.Close,
                    onClick = onClose,
                    modifier = Modifier.align(Alignment.CenterStart).padding(start = 12.dp),
                    contentDescription = "Close",
                    size = 36.dp,
                )
            }
            Column(
                modifier = Modifier.align(Alignment.Center).padding(horizontal = 64.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = title,
                    style = IosType.Headline,
                    color = colors.label,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        style = IosType.Caption1,
                        color = colors.secondaryLabel,
                        maxLines = 1,
                    )
                }
            }
            Row(
                modifier = Modifier.align(Alignment.CenterEnd).padding(end = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                content = actions,
            )
        }
        IosHairline(color = colors.separator)
    }
}

/* --------------------------------------------------------------------------------------------- */
/*  Tab bar                                                                                       */
/* --------------------------------------------------------------------------------------------- */

data class IosTabItem(
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
)

@Composable
fun IosTabBar(
    items: List<IosTabItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = IosTheme.colors
    val bottomInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    // Cápsula flutuante de vidro, como a tab bar do iOS 26/27.
    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 6.dp, bottom = bottomInset + 10.dp)
    ) {
        Row(
            modifier =
                Modifier.fillMaxWidth()
                    .height(64.dp)
                    .iosGlass(shape = CircleShape, elevation = 14.dp)
                    .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            items.forEachIndexed { index, item ->
                val selected = index == selectedIndex
                val lens by
                    animateColorAsState(
                        targetValue =
                            if (selected) colors.tint.copy(alpha = if (colors.isDark) 0.28f else 0.16f)
                            else Color.Transparent,
                        animationSpec = tween(220),
                        label = "tabLens",
                    )
                val scale by
                    animateFloatAsState(
                        targetValue = if (selected) 1f else 0.94f,
                        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                        label = "tabScale",
                    )
                Column(
                    modifier =
                        Modifier.weight(1f)
                            .fillMaxSize()
                            .scale(scale)
                            .clip(CircleShape)
                            .background(lens)
                            .then(
                                if (selected)
                                    Modifier.border(
                                        0.8.dp,
                                        Color.White.copy(alpha = if (colors.isDark) 0.22f else 0.7f),
                                        CircleShape,
                                    )
                                else Modifier
                            )
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                            ) { onSelect(index) },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.icon,
                        contentDescription = item.label,
                        modifier = Modifier.size(24.dp),
                        tint = if (selected) colors.tint else colors.secondaryLabel,
                    )
                    Text(
                        text = item.label,
                        style = IosType.Caption2.copy(fontSize = 10.sp),
                        color = if (selected) colors.tint else colors.secondaryLabel,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

/* --------------------------------------------------------------------------------------------- */
/*  Bottom sheet                                                                                  */
/* --------------------------------------------------------------------------------------------- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IosSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState =
        rememberIosSheetState(),
    contentPadding: PaddingValues = PaddingValues(horizontal = 20.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = IosTheme.colors
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        containerColor = colors.glassStrong,
        contentColor = colors.label,
        scrimColor = colors.scrim.copy(alpha = colors.scrim.alpha * 0.6f),
        shape = RoundedCornerShape(topStart = 34.dp, topEnd = 34.dp),
        dragHandle = {
            Box(Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 6.dp), contentAlignment = Alignment.Center) {
                Box(
                    Modifier.size(width = 36.dp, height = 5.dp)
                        .clip(CircleShape)
                        .background(colors.tertiaryLabel.copy(alpha = 0.5f))
                )
            }
        },
    ) {
        IosBehindBlur()
        Column(modifier = Modifier.padding(contentPadding)) {
            content()
            Spacer(Modifier.height(28.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun rememberIosSheetState(skipPartiallyExpanded: Boolean = true): SheetState =
    androidx.compose.material3.rememberModalBottomSheetState(
        skipPartiallyExpanded = skipPartiallyExpanded
    )

/* --------------------------------------------------------------------------------------------- */
/*  Dialogs                                                                                       */
/* --------------------------------------------------------------------------------------------- */

/** iOS alert container: 270pt wide, heavily rounded, frosted card. */
@Composable
fun IosDialogShell(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    icon: (@Composable () -> Unit)? = null,
    title: (@Composable () -> Unit)? = null,
    text: (@Composable () -> Unit)? = null,
    properties: DialogProperties = DialogProperties(),
    buttons: @Composable ColumnScope.() -> Unit,
) {
    val colors = IosTheme.colors
    Dialog(onDismissRequest = onDismissRequest, properties = properties) {
        IosBehindBlur()
        Column(
            modifier =
                modifier
                    .widthIn(min = 270.dp, max = 320.dp)
                    .iosGlass(shape = RoundedCornerShape(30.dp), strong = true, elevation = 16.dp)
                    .padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            icon?.let {
                Box(Modifier.padding(bottom = 10.dp)) { it() }
            }
            title?.let {
                Box(Modifier.fillMaxWidth().padding(horizontal = 20.dp)) { it() }
            }
            text?.let {
                Box(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp)) { it() }
            }
            Spacer(Modifier.height(12.dp))
            buttons()
        }
    }
}

@Composable
fun IosDialogTitle(text: String) {
    Text(
        text = text,
        modifier = Modifier.fillMaxWidth(),
        style = IosType.Headline.copy(fontWeight = FontWeight.SemiBold),
        color = IosTheme.colors.label,
        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
    )
}

@Composable
fun IosDialogMessage(text: String) {
    Text(
        text = text,
        modifier = Modifier.fillMaxWidth(),
        style = IosType.Footnote,
        color = IosTheme.colors.secondaryLabel,
        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
    )
}
