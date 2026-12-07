package com.junkfood.seal.ui.ios

import android.graphics.drawable.Animatable
import android.view.View
import android.widget.ImageView
import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.junkfood.seal.R

/**
 * Camada de arte animada atrás das superfícies translúcidas do Lumìria.
 *
 * A animação só roda enquanto o app está visível (RESUMED). Em segundo plano ela é parada, o que
 * evita gastar CPU/GPU e bateria — e deixa a UI mais fluida durante downloads.
 */
@Composable
fun LumiriaAnimatedBackground(
    modifier: Modifier = Modifier,
    @DrawableRes resource: Int = R.drawable.lumiria_background,
    blurRadius: Float = 14f,
) {
    var imageView by remember { mutableStateOf<ImageView?>(null) }

    LifecycleResumeEffect(imageView) {
        (imageView?.drawable as? Animatable)?.start()
        onPauseOrDispose { (imageView?.drawable as? Animatable)?.stop() }
    }

    AndroidView(
        modifier = modifier,
        factory = { context ->
            ImageView(context).apply {
                scaleType = ImageView.ScaleType.CENTER_CROP
                isClickable = false
                isFocusable = false
                isFocusableInTouchMode = false
                importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
                contentDescription = null
                // Renderiza o GIF numa camada de hardware: o resto da UI não força redesenho dele.
                setLayerType(View.LAYER_TYPE_HARDWARE, null)
                setImageResource(resource)
                // Arte levemente desfocada: realça o vidro e esconde a baixa resolução do GIF.
                if (blurRadius > 0f && android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
                    setRenderEffect(
                        android.graphics.RenderEffect.createBlurEffect(
                            blurRadius,
                            blurRadius,
                            android.graphics.Shader.TileMode.CLAMP,
                        )
                    )
                }
            }
        },
        update = { view -> if (imageView !== view) imageView = view },
    )
}
