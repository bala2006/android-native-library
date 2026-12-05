package anl.showcase.feature.onboarding

import android.animation.ValueAnimator
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.currentStateAsState
import anl.art.*
import anl.designsystem.*
import anl.geometry.Geometry
import anl.shader.ShaderOrb
import anl.showcase.core.designsystem.ShowcaseDimensions
import anl.showcase.core.designsystem.ShowcaseMotion
import kotlin.math.PI

@Composable
fun Showcase() {
    var chosen by rememberSaveable { mutableStateOf(Creature.TURTLE.name) }
    var reduced by rememberSaveable { mutableStateOf(false) }
    var step by rememberSaveable { mutableIntStateOf(0) }
    val lifecycleState by LocalLifecycleOwner.current.lifecycle.currentStateAsState()
    val animate = !reduced && ValueAnimator.areAnimatorsEnabled() && lifecycleState.isAtLeast(Lifecycle.State.STARTED)
    val phase: () -> Float = if (animate) {
        val clock = rememberInfiniteTransition(label = "scene")
        val angle = clock.animateFloat(0f, (2 * PI).toFloat(),
            infiniteRepeatable(tween(ShowcaseMotion.loopMillis, easing = LinearEasing)), label = "phase")
        val readPhase: () -> Float = { angle.value }
        readPhase
    } else { { 0f } }
    ShowcaseContent(chosen, reduced, step, animate, phase,
        onChoose = { chosen = it.name }, onReduce = { reduced = it }, onAdvance = { step = 1 - step })
}

@Composable
private fun ShowcaseContent(
    chosen: String,
    reduced: Boolean,
    step: Int,
    animate: Boolean,
    phase: () -> Float,
    onChoose: (Creature) -> Unit,
    onReduce: (Boolean) -> Unit,
    onAdvance: () -> Unit
) {
    val tokens = NativeDesign.tokens
    val colors = MaterialTheme.colorScheme
    Surface(color = colors.background, modifier = Modifier.fillMaxSize()) {
        BoxWithConstraints(Modifier.fillMaxSize().safeDrawingPadding()) {
            val gutter = Geometry.gutter(maxWidth.value.toDouble()).dp
            val compact = maxWidth < ShowcaseDimensions.compactBreakpoint || LocalDensity.current.fontScale > 1.3f
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = gutter, vertical = tokens.large),
                verticalArrangement = Arrangement.spacedBy(tokens.large)) {
                Text("Small steps, lasting growth.", style = MaterialTheme.typography.headlineLarge)
                Text("An original code-drawn, responsive onboarding showcase.", style = MaterialTheme.typography.bodyLarge)
                val art: @Composable () -> Unit = { GuideArt(chosen, phase) }
                val controls: @Composable () -> Unit = { GuideControls(chosen, reduced, step, onChoose, onReduce, onAdvance) }
                if (compact) { art(); controls() }
                else Row(horizontalArrangement = Arrangement.spacedBy(tokens.large), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.weight(1f)) { art() }
                    Box(Modifier.weight(1f)) { controls() }
                }
                NativeSection("Shader fallback") {
                    ShaderOrb(colors.primary, phase, Modifier.fillMaxWidth().height(ShowcaseDimensions.shaderHeight), reducedMotion = !animate)
                    Text("The scene uses Compose drawing and switches to a static effect when motion is reduced.")
                }
            }
        }
    }
}

@Composable
private fun GuideArt(chosen: String, phase: () -> Float) {
    val colors = MaterialTheme.colorScheme
    NativeHero(Modifier.fillMaxWidth().heightIn(min = ShowcaseDimensions.heroMinHeight)) {
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            CreatureArt(Creature.valueOf(chosen), CreaturePalette(colors.primary, colors.primaryContainer, colors.onSurface),
                phase, Modifier.widthIn(max = ShowcaseDimensions.creatureMaxWidth).fillMaxWidth(),
                description = "Selected creature: " + chosen.lowercase())
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GuideControls(chosen: String, reduced: Boolean, step: Int, onChoose: (Creature) -> Unit,
    onReduce: (Boolean) -> Unit, onAdvance: () -> Unit) {
    val tokens = NativeDesign.tokens
    NativeSection(if (step == 0) "Choose your guide" else "Your journey starts here") {
        if (step == 0) FlowRow(horizontalArrangement = Arrangement.spacedBy(tokens.small)) {
            for (creature in Creature.entries) {
                FilterChip(selected = chosen == creature.name, onClick = { onChoose(creature) },
                    label = { Text(creature.name.lowercase().replaceFirstChar { it.uppercase() }) })
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(tokens.related)) {
            Switch(checked = reduced, onCheckedChange = onReduce)
            Text("Reduce motion")
        }
        NativePrimaryButton(if (step == 0) "Continue" else "Choose again", onAdvance, Modifier.fillMaxWidth())
    }
}
