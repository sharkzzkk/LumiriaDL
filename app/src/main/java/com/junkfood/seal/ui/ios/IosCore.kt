package com.junkfood.seal.ui.ios

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.junkfood.seal.ui.theme.IosTheme
import com.junkfood.seal.ui.theme.IosType

/* --------------------------------------------------------------------------------------------- */
/*  Glass + surfaces                                                                              */
/* --------------------------------------------------------------------------------------------- */

/**
 * "Liquid glass" do iOS: preenchimento translúcido, brilho especular no topo, borda com reflexo
 * (mais clara nos cantos superior-esquerdo / inferior-direito) e sombra suave.
 */
@Composable
fun Modifier.iosGlass(
    shape: Shape = RoundedCornerShape(28.dp),
    strong: Boolean = false,
    bordered: Boolean = true,
    elevation: Dp = 0.dp,
): Modifier {
    val colors = IosTheme.colors
    val dark = colors.isDark
    val base = if (strong) colors.glassStrong else colors.glass
    val sheen =
        Brush.verticalGradient(
            0f to Color.White.copy(alpha = if (dark) 0.14f else 0.50f),
            0.35f to Color.White.copy(alpha = if (dark) 0.04f else 0.14f),
            1f to Color.Transparent,
        )
    val rim =
        Brush.linearGradient(
            0f to Color.White.copy(alpha = if (dark) 0.50f else 0.95f),
            0.35f to Color.White.copy(alpha = if (dark) 0.08f else 0.30f),
            0.65f to Color.White.copy(alpha = if (dark) 0.04f else 0.15f),
            1f to Color.White.copy(alpha = if (dark) 0.30f else 0.70f),
            start = androidx.compose.ui.geometry.Offset.Zero,
            end = androidx.compose.ui.geometry.Offset.Infinite,
        )
    return this
        .then(
            if (elevation > 0.dp)
                Modifier.shadow(
                    elevation,
                    shape,
                    clip = false,
                    ambientColor = Color.Black.copy(alpha = if (dark) 0.35f else 0.10f),
                    spotColor = Color.Black.copy(alpha = if (dark) 0.45f else 0.16f),
                )
            else Modifier
        )
        .clip(shape)
        .background(base)
        .background(sheen)
        .then(if (bordered) Modifier.border(1.dp, rim, shape) else Modifier)
}

/**
 * Card de grupo. Por padrão é de vidro (translúcido); passe [color] para um card sólido.
 */
@Composable
fun IosCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(26.dp),
    color: Color = Color.Unspecified,
    border: Boolean = true,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = IosTheme.colors
    if (color == Color.Unspecified) {
        Column(
            modifier =
                modifier.fillMaxWidth().iosGlass(shape = shape, bordered = border, elevation = 6.dp),
            content = content,
        )
    } else {
        Column(
            modifier =
                modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = if (colors.isDark) 0.dp else 1.dp,
                        shape = shape,
                        ambientColor = Color.Black.copy(alpha = 0.05f),
                        spotColor = Color.Black.copy(alpha = 0.06f),
                    )
                    .clip(shape)
                    .background(color)
                    .then(
                        if (border) Modifier.border(0.5.dp, colors.border, shape) else Modifier
                    ),
            content = content,
        )
    }
}

@Composable
fun IosHairline(modifier: Modifier = Modifier, startIndent: Dp = 0.dp, color: Color = IosTheme.colors.separator) {
    Box(
        modifier
            .fillMaxWidth()
            .padding(start = startIndent)
            .height(0.5.dp)
            .background(color)
    )
}

@Composable
fun IosSectionHeader(
    text: String,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(start = 32.dp, end = 20.dp, top = 24.dp, bottom = 8.dp),
    uppercase: Boolean = true,
) {
    Text(
        text = if (uppercase) text.uppercase() else text,
        modifier = modifier.padding(contentPadding),
        style = IosType.Footnote.copy(fontSize = 13.sp, letterSpacing = 0.1.sp),
        color = IosTheme.colors.secondaryLabel,
    )
}

@Composable
fun IosSectionFooter(
    text: String,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(start = 32.dp, end = 32.dp, top = 8.dp, bottom = 4.dp),
) {
    Text(
        text = text,
        modifier = modifier.padding(contentPadding),
        style = IosType.Footnote,
        color = IosTheme.colors.secondaryLabel,
    )
}

/* --------------------------------------------------------------------------------------------- */
/*  List rows                                                                                     */
/* --------------------------------------------------------------------------------------------- */

/** Marks rows rendered inside an [IosCard] so they can paint their own separators. */
val LocalIosRowInGroup = staticCompositionLocalOf { false }

@Composable
fun IosIconTile(
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 30.dp,
    iconSize: Dp = 17.dp,
    shape: Shape = RoundedCornerShape(8.dp),
) {
    Box(
        modifier =
            modifier
                .size(size)
                .clip(shape)
                .background(
                    Brush.verticalGradient(
                        listOf(tint.copy(alpha = 0.95f), tint.copy(alpha = 0.80f))
                    )
                ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(iconSize),
        )
    }
}

@Composable
fun IosChevron(modifier: Modifier = Modifier, color: Color = IosTheme.colors.tertiaryLabel) {
    Icon(
        imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight,
        contentDescription = null,
        modifier = modifier.size(20.dp),
        tint = color,
    )
}

/**
 * A single iOS table-view row: optional coloured icon tile, title, optional subtitle and any
 * trailing content (value, switch, checkmark...). Supports click, long press and a chevron.
 */
@Composable
fun IosRow(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    icon: ImageVector? = null,
    iconTint: Color? = null,
    iconBackground: Color? = null,
    leading: (@Composable () -> Unit)? = null,
    trailing: (@Composable RowScope.() -> Unit)? = null,
    showChevron: Boolean = false,
    enabled: Boolean = true,
    destructive: Boolean = false,
    showDivider: Boolean = LocalIosRowInGroup.current,
    dividerStartIndent: Dp = if (icon != null || leading != null) 62.dp else 16.dp,
    titleStyle: androidx.compose.ui.text.TextStyle = IosType.Body,
    minHeight: Dp = 52.dp,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    onClickLabel: String? = null,
) {
    val colors = IosTheme.colors
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val background by
        animateColorAsState(
            targetValue = if (pressed && enabled) colors.fill.copy(alpha = 0.7f) else Color.Transparent,
            animationSpec = tween(120),
            label = "iosRowBackground",
        )
    val clickModifier =
        when {
            onClick == null -> Modifier
            onLongClick == null ->
                Modifier.clickable(
                    enabled = enabled,
                    interactionSource = interaction,
                    indication = null,
                    onClickLabel = onClickLabel,
                    role = Role.Button,
                    onClick = onClick,
                )
            else ->
                Modifier.combinedClickable(
                    enabled = enabled,
                    interactionSource = interaction,
                    indication = null,
                    onClickLabel = onClickLabel,
                    onLongClickLabel = null,
                    onLongClick = onLongClick,
                    onClick = onClick,
                )
        }

    Column(modifier.fillMaxWidth().background(background).then(clickModifier)) {
        Row(
            modifier =
                Modifier.fillMaxWidth()
                    .heightIn(min = minHeight)
                    .padding(start = if (icon != null || leading != null) 14.dp else 16.dp, end = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            when {
                leading != null -> {
                    leading()
                    Spacer(Modifier.width(12.dp))
                }
                icon != null -> {
                    IosIconTile(
                        icon = icon,
                        tint =
                            iconBackground
                                ?: iconTint
                                ?: colors.blue,
                    )
                    Spacer(Modifier.width(12.dp))
                }
            }
            Column(modifier = Modifier.weight(1f).padding(vertical = 11.dp)) {
                Text(
                    text = title,
                    style = titleStyle,
                    color =
                        when {
                            destructive -> colors.red
                            enabled -> colors.label
                            else -> colors.tertiaryLabel
                        },
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (!subtitle.isNullOrEmpty()) {
                    Text(
                        text = subtitle,
                        modifier = Modifier.padding(top = 1.dp),
                        style = IosType.Footnote,
                        color = colors.secondaryLabel,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            if (trailing != null) {
                CompositionLocalProvider(LocalContentColor provides colors.secondaryLabel) {
                    Row(verticalAlignment = Alignment.CenterVertically, content = trailing)
                }
            }
            if (showChevron) {
                Spacer(Modifier.width(6.dp))
                IosChevron()
            }
        }
        if (showDivider) IosHairline(startIndent = dividerStartIndent)
    }
}

/** Value label used on the trailing side of a row ("English", "1080p", ...). */
@Composable
fun IosRowValue(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = IosType.Body,
        color = IosTheme.colors.secondaryLabel,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

/* --------------------------------------------------------------------------------------------- */
/*  Controls                                                                                      */
/* --------------------------------------------------------------------------------------------- */

/** Native-looking iOS switch: green track, white thumb, springy motion. */
@Composable
fun IosSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val colors = IosTheme.colors
    val trackWidth = 51.dp
    val trackHeight = 31.dp
    val thumbSize = 27.dp
    val travel = trackWidth - thumbSize - 2.dp

    val offset by
        animateDpAsState(
            targetValue = if (checked) travel else 0.dp,
            animationSpec = spring(dampingRatio = 0.82f, stiffness = Spring.StiffnessMediumLow),
            label = "iosSwitchThumb",
        )
    val trackColor by
        animateColorAsState(
            targetValue =
                when {
                    !enabled -> colors.fill
                    checked -> colors.green
                    else -> colors.fillTertiary
                },
            animationSpec = tween(180),
            label = "iosSwitchTrack",
        )

    Box(
        modifier =
            modifier
                .size(width = trackWidth, height = trackHeight)
                .clip(CircleShape)
                .background(trackColor)
                .then(
                    if (onCheckedChange != null)
                        Modifier.clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            enabled = enabled,
                            role = Role.Switch,
                        ) { onCheckedChange(!checked) }
                    else Modifier
                )
                .padding(2.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        Box(
            modifier =
                Modifier.offset(x = offset)
                    .size(thumbSize)
                    .shadow(2.dp, CircleShape, clip = false)
                    .clip(CircleShape)
                    .background(Color.White)
                    .then(if (!enabled) Modifier.alpha(0.7f) else Modifier)
        )
    }
}

/** iOS-style checkmark used by single-choice lists. */
@Composable
fun IosCheckmark(selected: Boolean, modifier: Modifier = Modifier, tint: Color = IosTheme.colors.tint) {
    Icon(
        imageVector = Icons.Outlined.Check,
        contentDescription = null,
        modifier = modifier.size(22.dp).alpha(if (selected) 1f else 0f),
        tint = tint,
    )
}

/* --------------------------------------------------------------------------------------------- */
/*  Buttons                                                                                       */
/* --------------------------------------------------------------------------------------------- */

enum class IosButtonStyle {
    Filled,
    Tinted,
    Gray,
    Plain,
    Destructive,
}

@Composable
fun IosButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: IosButtonStyle = IosButtonStyle.Filled,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    fillWidth: Boolean = false,
) {
    val colors = IosTheme.colors
    val container =
        when (style) {
            IosButtonStyle.Filled -> colors.tint
            IosButtonStyle.Tinted -> colors.tintSoft
            IosButtonStyle.Gray -> colors.fill
            IosButtonStyle.Plain -> Color.Transparent
            IosButtonStyle.Destructive -> colors.red.copy(alpha = 0.12f)
        }
    val content =
        when (style) {
            IosButtonStyle.Filled -> colors.onTint
            IosButtonStyle.Tinted -> colors.tint
            IosButtonStyle.Gray -> colors.label
            IosButtonStyle.Plain -> colors.tint
            IosButtonStyle.Destructive -> colors.red
        }
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by
        animateFloatAsState(
            targetValue = if (pressed) 0.97f else 1f,
            animationSpec = spring(stiffness = Spring.StiffnessMedium),
            label = "iosButtonScale",
        )

    Row(
        modifier =
            modifier
                .then(if (fillWidth) Modifier.fillMaxWidth() else Modifier)
                .scale(scale)
                .heightIn(min = 50.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(if (enabled) container else colors.fill)
                .clickable(
                    interactionSource = interaction,
                    indication = null,
                    enabled = enabled,
                    onClick = onClick,
                )
                .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ProvideTextStyle(IosType.Headline) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = if (enabled) content else colors.tertiaryLabel,
                )
                Spacer(Modifier.width(8.dp))
            }
            Text(text = text, color = if (enabled) content else colors.tertiaryLabel)
        }
    }
}

/** Compact pill button (used in toolbars and sheets). */
@Composable
fun IosPillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = IosTheme.colors.tint,
    contentColor: Color = IosTheme.colors.onTint,
    icon: ImageVector? = null,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by
        animateFloatAsState(
            targetValue = if (pressed) 0.96f else 1f,
            animationSpec = spring(stiffness = Spring.StiffnessMedium),
            label = "iosPillScale",
        )
    Row(
        modifier =
            modifier
                .scale(scale)
                .clip(CircleShape)
                .background(containerColor)
                .clickable(interactionSource = interaction, indication = null, onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(icon, null, modifier = Modifier.size(16.dp), tint = contentColor)
            Spacer(Modifier.width(6.dp))
        }
        Text(text, style = IosType.Subheadline.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold), color = contentColor)
    }
}

/** Round, glassy toolbar button (back / close / more). */
@Composable
fun IosCircleButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    tint: Color = IosTheme.colors.tint,
    filled: Boolean = false,
    size: Dp = 38.dp,
) {
    val colors = IosTheme.colors
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    Box(
        modifier =
            modifier
                .size(size)
                .then(
                    if (filled) Modifier.clip(CircleShape).background(colors.tint)
                    else Modifier.iosGlass(shape = CircleShape, elevation = 4.dp)
                )
                .clickable(interactionSource = interaction, indication = null, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(size * 0.5f).alpha(if (pressed) 0.5f else 1f),
            tint = if (filled) colors.onTint else tint,
        )
    }
}

/** Floating action button in iOS style: solid blue circle with a soft tinted shadow. */
@Composable
fun IosFloatingButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    label: String? = null,
    containerColor: Color = IosTheme.colors.tint,
    contentColor: Color = IosTheme.colors.onTint,
) {
    val colors = IosTheme.colors
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by
        animateFloatAsState(
            targetValue = if (pressed) 0.94f else 1f,
            animationSpec = spring(stiffness = Spring.StiffnessMedium),
            label = "fabScale",
        )
    Row(
        modifier =
            modifier
                .scale(scale)
                .shadow(
                    elevation = 12.dp,
                    shape = CircleShape,
                    ambientColor = containerColor.copy(alpha = 0.5f),
                    spotColor = containerColor.copy(alpha = 0.55f),
                )
                .height(58.dp)
                .clip(CircleShape)
                .background(containerColor.copy(alpha = 0.92f))
                .background(
                    Brush.verticalGradient(
                        0f to Color.White.copy(alpha = 0.38f),
                        0.5f to Color.White.copy(alpha = 0.06f),
                        1f to Color.Transparent,
                    )
                )
                .border(
                    1.dp,
                    Brush.linearGradient(
                        0f to Color.White.copy(alpha = 0.85f),
                        0.5f to Color.White.copy(alpha = 0.10f),
                        1f to Color.White.copy(alpha = 0.45f),
                        start = androidx.compose.ui.geometry.Offset.Zero,
                        end = androidx.compose.ui.geometry.Offset.Infinite,
                    ),
                    CircleShape,
                )
                .clickable(interactionSource = interaction, indication = null, onClick = onClick)
                .padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, contentDescription, tint = contentColor, modifier = Modifier.size(24.dp))
        if (label != null) {
            Spacer(Modifier.width(8.dp))
            Text(
                label,
                style = IosType.Headline,
                color = contentColor,
                modifier = Modifier.padding(end = 2.dp),
            )
        }
    }
}

/* --------------------------------------------------------------------------------------------- */
/*  Chips / segmented controls                                                                    */
/* --------------------------------------------------------------------------------------------- */

@Composable
fun IosFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
) {
    val colors = IosTheme.colors
    val container by
        animateColorAsState(
            targetValue = if (selected) colors.tint else colors.cardBackground,
            animationSpec = tween(180),
            label = "chipContainer",
        )
    val content by
        animateColorAsState(
            targetValue = if (selected) colors.onTint else colors.label,
            animationSpec = tween(180),
            label = "chipContent",
        )
    Row(
        modifier =
            modifier
                .height(36.dp)
                .clip(CircleShape)
                .background(container)
                .then(
                    if (selected) Modifier
                    else Modifier.border(0.5.dp, colors.separator, CircleShape)
                )
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onClick,
                )
                .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(icon, null, modifier = Modifier.size(15.dp), tint = content)
            Spacer(Modifier.width(5.dp))
        }
        Text(
            text = label,
            style = IosType.Subheadline.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Medium),
            color = content,
        )
    }
}

/** iOS segmented control with a sliding white capsule. */
@Composable
fun IosSegmentedControl(
    items: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = IosTheme.colors
    BoxWithConstraintsCompat(modifier) { width ->
        val count = items.size.coerceAtLeast(1)
        val itemWidth = (width - 4.dp) / count
        Box(
            modifier =
                Modifier.fillMaxWidth()
                    .height(34.dp)
                    .iosGlass(shape = RoundedCornerShape(12.dp)),
        ) {
            val offset by
                animateDpAsState(
                    targetValue = 2.dp + itemWidth * selectedIndex,
                    animationSpec = spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMediumLow),
                    label = "segmentedThumb",
                )
            Box(
                modifier =
                    Modifier.offset(x = offset, y = 2.dp)
                        .width(itemWidth)
                        .height(30.dp)
                        .shadow(2.dp, RoundedCornerShape(8.dp), clip = false)
                        .clip(RoundedCornerShape(8.dp))
                        .background(colors.cardBackground)
            )
            Row(Modifier.fillMaxWidth().height(34.dp)) {
                items.forEachIndexed { index, label ->
                    Box(
                        modifier =
                            Modifier.weight(1f)
                                .height(34.dp)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null,
                                ) { onSelect(index) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = label,
                            style =
                                IosType.Footnote.copy(
                                    fontSize = 13.sp,
                                    fontWeight =
                                        if (selectedIndex == index)
                                            androidx.compose.ui.text.font.FontWeight.SemiBold
                                        else androidx.compose.ui.text.font.FontWeight.Medium,
                                ),
                            color = if (selectedIndex == index) colors.label else colors.secondaryLabel,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BoxWithConstraintsCompat(modifier: Modifier, content: @Composable (Dp) -> Unit) {
    androidx.compose.foundation.layout.BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        content(maxWidth)
    }
}

/* --------------------------------------------------------------------------------------------- */
/*  Search field                                                                                  */
/* --------------------------------------------------------------------------------------------- */

@Composable
fun IosSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Search",
    leadingIcon: ImageVector? = null,
    trailing: (@Composable () -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = true,
) {
    val colors = IosTheme.colors
    val interaction = remember { MutableInteractionSource() }
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .heightIn(min = 44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(colors.fill)
                .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingIcon != null) {
            Icon(leadingIcon, null, modifier = Modifier.size(18.dp), tint = colors.secondaryLabel)
            Spacer(Modifier.width(8.dp))
        }
        androidx.compose.foundation.text.BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f).padding(vertical = 12.dp),
            textStyle = IosType.Body.copy(color = colors.label),
            cursorBrush = androidx.compose.ui.graphics.SolidColor(colors.tint),
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            singleLine = singleLine,
            interactionSource = interaction,
            decorationBox = { inner ->
                Box {
                    if (value.isEmpty()) {
                        Text(placeholder, style = IosType.Body, color = colors.tertiaryLabel)
                    }
                    inner()
                }
            },
        )
        if (trailing != null) {
            Spacer(Modifier.width(8.dp))
            trailing()
        }
    }
}

/* --------------------------------------------------------------------------------------------- */
/*  Misc                                                                                          */
/* --------------------------------------------------------------------------------------------- */

@Immutable
data class IosPalette(val accent: Color = Color.Unspecified)

@Composable
fun IosListGroup(
    modifier: Modifier = Modifier,
    header: String? = null,
    footer: String? = null,
    contentPadding: PaddingValues = PaddingValues(horizontal = 16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        if (header != null) IosSectionHeader(header)
        CompositionLocalProvider(LocalIosRowInGroup provides true) {
            IosCard(modifier = Modifier.padding(contentPadding), content = content)
        }
        if (footer != null) IosSectionFooter(footer)
    }
}

/** Small red/gray circular badge used for counts in tab bars. */
@Composable
fun IosBadge(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier =
            modifier
                .heightIn(min = 18.dp)
                .clip(CircleShape)
                .background(IosTheme.colors.red)
                .padding(horizontal = 5.dp, vertical = 2.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
            color = Color.White,
        )
    }
}

/** Simple bullet separator between metadata values. */
@Composable
fun IosMetaRow(vararg values: String, modifier: Modifier = Modifier) {
    Text(
        text = values.filter { it.isNotBlank() }.joinToString("  ·  "),
        modifier = modifier,
        style = IosType.Footnote,
        color = IosTheme.colors.secondaryLabel,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

/** Circular progress ring in the system tint, used in place of Material spinners. */
@Composable
fun IosSpinner(
    modifier: Modifier = Modifier,
    progress: Float? = null,
    color: Color = IosTheme.colors.tint,
    strokeWidth: Dp = 2.5.dp,
) {
    if (progress == null || progress < 0f) {
        androidx.compose.material3.CircularProgressIndicator(
            modifier = modifier,
            color = color,
            strokeWidth = strokeWidth,
            trackColor = color.copy(alpha = 0.15f),
        )
    } else {
        androidx.compose.material3.CircularProgressIndicator(
            progress = { progress },
            modifier = modifier,
            color = color,
            strokeWidth = strokeWidth,
            trackColor = color.copy(alpha = 0.15f),
        )
    }
}

@Composable
fun IosDividerSpacer(height: Dp = 24.dp) {
    Spacer(Modifier.height(height))
}

/** Border used for subtle outlines (e.g. thumbnail containers). */
@Composable
fun iosHairlineBorder(color: Color = IosTheme.colors.border): BorderStroke =
    BorderStroke(0.5.dp, color)

/** Keep a stateful value alive across configuration changes. */
@Composable
fun rememberIosExpanded(initial: Boolean = false): Pair<Boolean, (Boolean) -> Unit> {
    var expanded by remember { mutableStateOf(initial) }
    return expanded to { value: Boolean -> expanded = value }
}
