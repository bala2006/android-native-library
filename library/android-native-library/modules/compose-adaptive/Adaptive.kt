package anl.compose
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import anl.art.Creature
import anl.art.CreatureArt
import anl.art.CreaturePalette
import anl.designsystem.NativeDesign
import anl.geometry.Geometry

@Composable
fun <T> AdaptiveGrid(
    values: List<T>,
    modifier: Modifier = Modifier,
    minCellDp: Double? = null,
    maxColumns: Int = 4,
    cell: @Composable (T) -> Unit
) {
    val tokens = NativeDesign.tokens
    val minimum = minCellDp ?: tokens.gridMinCell.value.toDouble()
    BoxWithConstraints(modifier) {
        val scale = LocalDensity.current.fontScale.toDouble().coerceAtLeast(1.0)
        val count = Geometry.columns(maxWidth.value.toDouble(), minimum * scale, tokens.related.value.toDouble(), maxColumns)
        LazyVerticalGrid(columns = GridCells.Fixed(count),
            horizontalArrangement = Arrangement.spacedBy(tokens.related),
            verticalArrangement = Arrangement.spacedBy(tokens.related)) { items(values) { cell(it) } }
    }
}

@Composable
fun PaperBird(modifier: Modifier = Modifier, description: String? = null) {
    val c = MaterialTheme.colorScheme
    CreatureArt(Creature.BIRD, CreaturePalette(c.primary, c.primaryContainer, c.onSurface),
        phase = { 0f }, modifier = modifier, description = description)
}
