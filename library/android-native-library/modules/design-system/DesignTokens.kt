package anl.designsystem

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class DesignTokens(
    val micro: Dp = 4.dp,
    val small: Dp = 8.dp,
    val related: Dp = 12.dp,
    val medium: Dp = 16.dp,
    val large: Dp = 24.dp,
    val section: Dp = 32.dp,
    val cardRadius: Dp = 20.dp,
    val controlRadius: Dp = 16.dp,
    val heroRadius: Dp = 28.dp,
    val minimumTouchTarget: Dp = 48.dp,
    val primaryMinHeight: Dp = 56.dp,
    val gridMinCell: Dp = 144.dp
) {
    init {
        fun valid(v: Dp): Boolean {
            val n = v.value
            return n.isFinite() && n >= 0 && (n % 4f == 0f || n % 6f == 0f || n % 8f == 0f)
        }
        require(listOf(micro, small, related, medium, large, section, cardRadius, controlRadius, heroRadius, minimumTouchTarget, primaryMinHeight, gridMinCell).all(::valid))
        require(minimumTouchTarget >= 48.dp && primaryMinHeight >= minimumTouchTarget && gridMinCell > 0.dp)
    }
}

private val LocalDesignTokens = staticCompositionLocalOf { DesignTokens() }

object NativeDesign {
    val tokens: DesignTokens
        @Composable get() = LocalDesignTokens.current
}

@Composable
fun NativeTheme(
    colors: ColorScheme,
    tokens: DesignTokens = DesignTokens(),
    typography: Typography = Typography(),
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalDesignTokens provides tokens) {
        MaterialTheme(colorScheme = colors, typography = typography, content = content)
    }
}
