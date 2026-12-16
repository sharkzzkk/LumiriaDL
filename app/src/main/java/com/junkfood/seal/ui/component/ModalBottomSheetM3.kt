package com.junkfood.seal.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetDefaults
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.junkfood.seal.ui.theme.IosTheme
import com.junkfood.seal.ui.theme.IosType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SealModalBottomSheet(
    modifier: Modifier = Modifier,
    sheetState: SheetState =
        with(LocalDensity.current) {
            SheetState(
                initialValue = SheetValue.Expanded,
                skipPartiallyExpanded = true,
                velocityThreshold = { 56.dp.toPx() },
                positionalThreshold = { 125.dp.toPx() },
            )
        },
    onDismissRequest: () -> Unit,
    contentPadding: PaddingValues = PaddingValues(horizontal = 20.dp),
    properties: ModalBottomSheetProperties = ModalBottomSheetDefaults.properties,
    blurBehind: Boolean = true,
    content: @Composable ColumnScope.() -> Unit = {},
) {
    val colors = IosTheme.colors
    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        properties = properties,
        containerColor = colors.glassStrong,
        contentColor = colors.label,
        scrimColor = colors.scrim.copy(alpha = colors.scrim.alpha * 0.6f),
        shape = RoundedCornerShape(topStart = 34.dp, topEnd = 34.dp),
        dragHandle = {
            Box(
                Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 4.dp),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    Modifier.size(width = 36.dp, height = 5.dp)
                        .clip(CircleShape)
                        .background(colors.tertiaryLabel.copy(alpha = 0.45f))
                )
            }
        },
    ) {
        if (blurBehind) com.junkfood.seal.ui.ios.IosBehindBlur()
        Column(modifier = Modifier.padding(paddingValues = contentPadding)) {
            content()
            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}

@Composable
fun DrawerSheetSubtitle(
    modifier: Modifier = Modifier,
    text: String,
    color: Color = IosTheme.colors.secondaryLabel,
) {
    Text(
        text = text.uppercase(),
        modifier = modifier.fillMaxWidth().padding(start = 8.dp, top = 20.dp, bottom = 8.dp),
        color = color,
        style = IosType.Footnote,
    )
}
