package anl.showcase.core.designsystem

import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import anl.designsystem.NativeTheme

private val showcaseColors = lightColorScheme(
    primary = Color(0xFF366850),
    onPrimary = Color.White,
    secondary = Color(0xFF87523D),
    primaryContainer = Color(0xFFB7CF96),
    surface = Color(0xFFFFFBF5),
    background = Color(0xFFF4F2E9),
    onSurface = Color(0xFF25372E)
)

object ShowcaseDimensions {
    val heroMinHeight = 192.dp
    val creatureMaxWidth = 240.dp
    val shaderHeight = 144.dp
    val compactBreakpoint = 600.dp
}
object ShowcaseMotion {
    const val loopMillis = 2200
}

@Composable
fun ShowcaseTheme(content: @Composable () -> Unit) {
    NativeTheme(colors = showcaseColors, content = content)
}
