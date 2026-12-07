package com.junkfood.seal.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.junkfood.seal.ui.ios.IosCard
import com.junkfood.seal.ui.ios.IosCheckmark
import com.junkfood.seal.ui.ios.IosChevron
import com.junkfood.seal.ui.ios.IosHairline
import com.junkfood.seal.ui.ios.IosIconTile
import com.junkfood.seal.ui.ios.IosRow
import com.junkfood.seal.ui.ios.IosSwitch
import com.junkfood.seal.ui.ios.LocalIosRowInGroup
import com.junkfood.seal.ui.theme.IosTheme
import com.junkfood.seal.ui.theme.IosType
import com.junkfood.seal.ui.theme.applyOpacity

/* --------------------------------------------------------------------------------------------- */
/*  Helpers                                                                                       */
/* --------------------------------------------------------------------------------------------- */

@Composable
private fun iconTintFor(key: String?): Color {
    val palette =
        listOf(
            IosTheme.colors.blue,
            IosTheme.colors.green,
            IosTheme.colors.orange,
            IosTheme.colors.purple,
            IosTheme.colors.pink,
            IosTheme.colors.teal,
            IosTheme.colors.indigo,
            IosTheme.colors.yellow,
            IosTheme.colors.red,
            IosTheme.colors.gray,
        )
    val index = ((key?.hashCode() ?: 0) and Int.MAX_VALUE) % palette.size
    return palette[index]
}

/** Wraps a row in a floating inset card when it is not part of an [IosCard] group. */
@Composable
private fun IosRowContainer(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val inGroup = LocalIosRowInGroup.current
    if (inGroup) {
        Box(modifier.fillMaxWidth()) { content() }
    } else {
        Box(
            modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 3.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(IosTheme.colors.cardBackground)
        ) {
            content()
        }
    }
}

/* --------------------------------------------------------------------------------------------- */
/*  Rows                                                                                          */
/* --------------------------------------------------------------------------------------------- */

@Composable
fun PreferenceSubtitle(
    text: String,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(start = 28.dp, end = 20.dp, top = 22.dp, bottom = 7.dp),
    color: Color = IosTheme.colors.secondaryLabel,
) {
    Text(
        text = text.uppercase(),
        modifier = modifier.padding(contentPadding),
        color = color,
        style = IosType.Footnote.copy(letterSpacing = 0.2.sp),
    )
}

@Composable
fun PreferenceItem(
    title: String,
    description: String? = null,
    icon: Any? = null,
    enabled: Boolean = true,
    onLongClickLabel: String? = null,
    onLongClick: (() -> Unit)? = null,
    onClickLabel: String? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    onClick: () -> Unit = {},
) {
    IosRowContainer {
        IosRow(
            title = title,
            subtitle = description,
            enabled = enabled,
            leading =
                when {
                    leadingIcon != null -> leadingIcon
                    icon != null -> {
                        {
                            when (icon) {
                                is ImageVector ->
                                    IosIconTile(icon = icon, tint = iconTintFor(icon.name))
                                is Painter ->
                                    Box(
                                        Modifier.size(30.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(iconTintFor(null)),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Icon(
                                            painter = icon,
                                            contentDescription = null,
                                            modifier = Modifier.size(17.dp),
                                            tint = Color.White,
                                        )
                                    }
                            }
                        }
                    }
                    else -> null
                },
            trailing = trailingIcon?.let { { trailingIcon.invoke() } },
            showChevron = trailingIcon == null,
            onClick = onClick,
            onLongClick = onLongClick,
            onClickLabel = onClickLabel,
        )
    }
}

@Composable
fun PreferenceItemVariant(
    modifier: Modifier = Modifier,
    title: String,
    description: String? = null,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    onLongClickLabel: String? = null,
    onLongClick: () -> Unit = {},
    onClickLabel: String? = null,
    onClick: () -> Unit = {},
) {
    IosRowContainer(modifier) {
        IosRow(
            title = title,
            subtitle = description,
            enabled = enabled,
            icon = icon,
            iconTint = icon?.let { iconTintFor(it.name) },
            onClick = onClick,
            onLongClick = onLongClick,
            onClickLabel = onClickLabel,
        )
    }
}

@Composable
fun PreferenceSingleChoiceItem(
    modifier: Modifier = Modifier,
    text: String,
    selected: Boolean,
    contentPadding: PaddingValues = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
    onClick: () -> Unit,
) {
    IosRowContainer(modifier) {
        IosRow(
            title = text,
            showDivider = LocalIosRowInGroup.current,
            trailing = { IosCheckmark(selected = selected) },
            onClick = onClick,
        )
    }
}

@Composable
fun PreferenceSwitch(
    title: String,
    description: String? = null,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    isChecked: Boolean = true,
    thumbContent: (@Composable () -> Unit)? = rememberThumbContent(isChecked = isChecked),
    onClick: () -> Unit = {},
) {
    IosRowContainer {
        IosRow(
            title = title,
            subtitle = description,
            enabled = enabled,
            icon = icon,
            iconTint = icon?.let { iconTintFor(it.name) },
            trailing = { IosSwitch(checked = isChecked, onCheckedChange = null, enabled = enabled) },
            onClick = if (enabled) onClick else null,
        )
    }
}

@Composable
fun PreferenceSwitchVariant(
    title: String,
    description: String? = null,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    isChecked: Boolean = true,
    thumbContent: (@Composable () -> Unit)? = rememberThumbContent(isChecked = isChecked),
    onClick: (() -> Unit) = {},
) {
    PreferenceSwitch(
        title = title,
        description = description,
        icon = icon,
        enabled = enabled,
        isChecked = isChecked,
        onClick = onClick,
    )
}

@Composable
fun PreferenceSwitchWithDivider(
    title: String,
    description: String? = null,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    isSwitchEnabled: Boolean = enabled,
    isChecked: Boolean = true,
    thumbContent: (@Composable () -> Unit)? = rememberThumbContent(isChecked = isChecked),
    onClick: () -> Unit = {},
    onChecked: () -> Unit = {},
) {
    IosRowContainer {
        IosRow(
            title = title,
            subtitle = description,
            enabled = enabled,
            icon = icon,
            iconTint = icon?.let { iconTintFor(it.name) },
            trailing = {
                IosSwitch(
                    checked = isChecked,
                    onCheckedChange = { onChecked() },
                    enabled = isSwitchEnabled,
                )
            },
            onClick = onClick,
        )
    }
}

@Composable
fun PreferenceSwitchWithContainer(
    title: String,
    icon: ImageVector? = null,
    isChecked: Boolean,
    thumbContent: @Composable (() -> Unit)? = rememberThumbContent(isChecked = isChecked),
    onClick: () -> Unit,
) {
    val colors = IosTheme.colors
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(colors.tintSoft)
    ) {
        IosRow(
            title = title,
            icon = icon,
            iconTint = colors.tint,
            trailing = { IosSwitch(checked = isChecked, onCheckedChange = null) },
            onClick = onClick,
            minHeight = 58.dp,
        )
    }
}

@Composable
fun rememberThumbContent(
    isChecked: Boolean,
    checkedIcon: ImageVector = Icons.Outlined.Check,
): (@Composable () -> Unit)? = null

@Composable
fun CreditItem(
    title: String,
    license: String? = null,
    enabled: Boolean = true,
    onClick: () -> Unit = {},
) {
    IosRowContainer {
        IosRow(
            title = title,
            subtitle = license,
            enabled = enabled,
            showChevron = onClick != null,
            onClick = onClick,
        )
    }
}

@Composable
fun TemplateItem(
    label: String = "",
    template: String? = null,
    selected: Boolean = false,
    isMultiSelectEnabled: Boolean = false,
    checked: Boolean = false,
    onClick: () -> Unit = {},
    onSelect: () -> Unit = {},
    onCheckedChange: (Boolean) -> Unit = {},
    onLongClick: () -> Unit = {},
) {
    IosRowContainer {
        IosRow(
            title = label,
            subtitle = template,
            trailing = {
                if (isMultiSelectEnabled) {
                    IosCheckmark(selected = checked)
                } else if (selected) {
                    IosCheckmark(selected = true)
                } else {
                    IosChevron()
                }
            },
            onClick = {
                if (isMultiSelectEnabled) onCheckedChange(!checked) else onSelect()
            },
            onLongClick = onLongClick,
        )
    }
}

/* --------------------------------------------------------------------------------------------- */
/*  Cards                                                                                         */
/* --------------------------------------------------------------------------------------------- */

@Composable
fun PreferencesCautionCard(
    title: String,
    description: String? = null,
    icon: ImageVector? = null,
    onClick: () -> Unit = {},
) {
    val colors = IosTheme.colors
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(colors.red.copy(alpha = 0.10f))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().clickable { onClick() }.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            icon?.let {
                IosIconTile(icon = it, tint = colors.red)
                Spacer(Modifier.width(12.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = IosType.Headline, color = colors.red, maxLines = 2)
                if (description != null) {
                    Text(
                        description,
                        modifier = Modifier.padding(top = 2.dp),
                        style = IosType.Footnote,
                        color = colors.red.copy(alpha = 0.85f),
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
fun PreferencesHintCard(
    title: String = "Title",
    description: String? = "Description",
    icon: ImageVector? = Icons.Outlined.Info,
    containerColor: Color = IosTheme.colors.tintSoft,
    contentColor: Color = IosTheme.colors.tint,
    onClick: () -> Unit = {},
) {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(containerColor)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().clickable { onClick() }.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            icon?.let {
                IosIconTile(icon = it, tint = contentColor)
                Spacer(Modifier.width(12.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = IosType.Headline, color = contentColor, maxLines = 2)
                if (description != null) {
                    Text(
                        description,
                        modifier = Modifier.padding(top = 2.dp),
                        style = IosType.Footnote,
                        color = contentColor.copy(alpha = 0.8f),
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            IosChevron(color = contentColor.copy(alpha = 0.7f))
        }
    }
}

@Composable
fun PreferenceInfo(
    modifier: Modifier = Modifier,
    text: String,
    icon: ImageVector = Icons.Outlined.Info,
    applyPaddings: Boolean = true,
) {
    Box(
        modifier
            .fillMaxWidth()
            .then(if (applyPaddings) Modifier.padding(horizontal = 16.dp, vertical = 8.dp) else Modifier)
            .clip(RoundedCornerShape(20.dp))
            .background(IosTheme.colors.fillSecondary)
            .padding(16.dp)
    ) {
        Row {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
                tint = IosTheme.colors.tint,
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = text,
                style = IosType.Footnote,
                color = IosTheme.colors.secondaryLabel,
            )
        }
    }
}

/* --------------------------------------------------------------------------------------------- */
/*  Internal text helpers kept for compatibility                                                  */
/* --------------------------------------------------------------------------------------------- */

@Composable
internal fun PreferenceItemTitle(
    modifier: Modifier = Modifier,
    text: String,
    maxLines: Int = 2,
    style: TextStyle = IosType.Body,
    enabled: Boolean,
    color: Color = IosTheme.colors.label,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    Text(
        modifier = modifier,
        text = text,
        maxLines = maxLines,
        style = style,
        color = color.applyOpacity(enabled),
        overflow = overflow,
    )
}

@Composable
internal fun PreferenceItemDescription(
    modifier: Modifier = Modifier,
    text: String,
    maxLines: Int = Int.MAX_VALUE,
    style: TextStyle = IosType.Footnote,
    enabled: Boolean,
    color: Color = IosTheme.colors.secondaryLabel,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    Text(
        modifier = modifier,
        text = text,
        maxLines = maxLines,
        style = style,
        color = color.applyOpacity(enabled),
        overflow = overflow,
    )
}
