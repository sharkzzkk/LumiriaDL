package com.junkfood.seal.ui.common

import android.os.Build
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.IntOffset
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDeepLink
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.junkfood.seal.ui.common.motion.EmphasizeEasing
import com.junkfood.seal.ui.common.motion.EmphasizedAccelerate
import com.junkfood.seal.ui.common.motion.EmphasizedDecelerate
import com.junkfood.seal.ui.common.motion.materialSharedAxisXIn
import com.junkfood.seal.ui.common.motion.materialSharedAxisXOut

const val DURATION_ENTER = 400
const val DURATION_EXIT = 200
const val initialOffset = 0.10f

private fun <T> enterTween() = tween<T>(durationMillis = DURATION_ENTER, easing = EmphasizeEasing)

private fun <T> exitTween() = tween<T>(durationMillis = DURATION_ENTER, easing = EmphasizeEasing)

private val fadeSpring =
    spring<Float>(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMedium)
private val fadeTween = tween<Float>(durationMillis = DURATION_EXIT)

private val fadeSpec = fadeTween

/** Rotas das abas principais: trocar entre elas usa apenas um fade suave (sem slide). */
private val TabRoutes = setOf(Route.HOME, Route.DOWNLOADS, Route.TASK_LIST, Route.SETTINGS_PAGE)

private fun androidx.navigation.NavBackStackEntry.isTab() = destination.route in TabRoutes

// Curvas curtas e suaves, no estilo iOS (desaceleração no final, sem "estalo" no começo).
private const val PUSH_DURATION = 300
private const val FADE_IN_DURATION = 220
private const val FADE_OUT_DURATION = 120
private val IosDecelerate = CubicBezierEasing(0.2f, 0.0f, 0.0f, 1.0f)
private val IosAccelerate = CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f)

private fun <T> pushTween() = tween<T>(durationMillis = PUSH_DURATION, easing = IosDecelerate)

private fun <T> popTween() = tween<T>(durationMillis = PUSH_DURATION, easing = IosDecelerate)

private fun fadeInSpec() = tween<Float>(durationMillis = FADE_IN_DURATION, easing = IosDecelerate)

private fun fadeOutSpec() = tween<Float>(durationMillis = FADE_OUT_DURATION, easing = IosAccelerate)

fun NavGraphBuilder.animatedComposable(
    route: String,
    arguments: List<NamedNavArgument> = emptyList(),
    deepLinks: List<NavDeepLink> = emptyList(),
    @Suppress("UNUSED_PARAMETER") usePredictiveBack: Boolean = Build.VERSION.SDK_INT >= 34,
    content: @Composable AnimatedVisibilityScope.(NavBackStackEntry) -> Unit,
) =
    composable(
        route = route,
        arguments = arguments,
        deepLinks = deepLinks,
        enterTransition = {
            if (initialState.isTab() && targetState.isTab()) {
                fadeIn(fadeInSpec())
            } else {
                // Push: a nova tela desliza de leve da direita enquanto aparece.
                slideInHorizontally(pushTween(), initialOffsetX = { (it * 0.22f).toInt() }) +
                    fadeIn(fadeInSpec())
            }
        },
        exitTransition = {
            if (initialState.isTab() && targetState.isTab()) {
                fadeOut(fadeOutSpec())
            } else {
                // A tela de trás recua um pouco (parallax) e some rápido.
                slideOutHorizontally(pushTween(), targetOffsetX = { -(it * 0.08f).toInt() }) +
                    fadeOut(fadeOutSpec())
            }
        },
        popEnterTransition = {
            if (initialState.isTab() && targetState.isTab()) {
                fadeIn(fadeInSpec())
            } else {
                slideInHorizontally(popTween(), initialOffsetX = { -(it * 0.08f).toInt() }) +
                    fadeIn(fadeInSpec())
            }
        },
        popExitTransition = {
            if (initialState.isTab() && targetState.isTab()) {
                fadeOut(fadeOutSpec())
            } else {
                slideOutHorizontally(popTween(), targetOffsetX = { (it * 0.22f).toInt() }) +
                    fadeOut(fadeOutSpec())
            }
        },
        content = content,
    )

/** Mantido por compatibilidade: usa as mesmas transições suaves das demais telas. */
fun NavGraphBuilder.animatedComposableVariant(
    route: String,
    arguments: List<NamedNavArgument> = emptyList(),
    deepLinks: List<NavDeepLink> = emptyList(),
    content: @Composable AnimatedVisibilityScope.(NavBackStackEntry) -> Unit,
) = animatedComposable(route = route, arguments = arguments, deepLinks = deepLinks, content = content)

val springSpec =
    spring(stiffness = Spring.StiffnessMedium, visibilityThreshold = IntOffset.VisibilityThreshold)

@OptIn(ExperimentalAnimationApi::class)
fun NavGraphBuilder.slideInVerticallyComposable(
    route: String,
    arguments: List<NamedNavArgument> = emptyList(),
    deepLinks: List<NavDeepLink> = emptyList(),
    content: @Composable AnimatedVisibilityScope.(NavBackStackEntry) -> Unit,
) =
    composable(
        route = route,
        arguments = arguments,
        deepLinks = deepLinks,
        enterTransition = {
            slideInVertically(initialOffsetY = { it / 3 }, animationSpec = pushTween()) +
                fadeIn(fadeInSpec())
        },
        exitTransition = { fadeOut(fadeOutSpec()) },
        popEnterTransition = { fadeIn(fadeInSpec()) },
        popExitTransition = {
            slideOutVertically(targetOffsetY = { it / 3 }, animationSpec = popTween()) +
                fadeOut(fadeOutSpec())
        },
        content = content,
    )
