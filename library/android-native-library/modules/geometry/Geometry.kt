package anl.geometry
import kotlin.math.*
object Geometry {
    fun valid(value: Int): Boolean = value >= 0 && (value % 4 == 0 || value % 6 == 0 || value % 8 == 0)
    enum class Snap { NEAREST, UP, DOWN }
    fun snap(value: Double, mode: Snap = Snap.NEAREST): Int {
        require(value.isFinite() && value in 0.0..(Int.MAX_VALUE-8).toDouble())
        val candidates = listOf(4,6,8).flatMap { s -> listOf(floor(value/s).toInt()*s,ceil(value/s).toInt()*s) }.distinct().sorted()
        return when(mode) {
            Snap.UP -> candidates.first { it >= value }
            Snap.DOWN -> candidates.last { it <= value }
            Snap.NEAREST -> candidates.minByOrNull { abs(it-value) }!!
        }
    }
    fun innerRadius(outer: Double, inset: Double): Double {
        require(outer.isFinite() && inset.isFinite() && outer>=0 && inset>=0)
        return max(0.0,outer-inset)
    }
    fun columns(available: Double, minCell: Double, gap: Double, maxColumns: Int): Int {
        require(available.isFinite() && minCell.isFinite() && gap.isFinite() && available>=0 && minCell>0 && gap>=0 && maxColumns>0)
        return floor((available+gap)/(minCell+gap)).toInt().coerceIn(1,maxColumns)
    }
    fun cellWidth(available: Double, columns: Int, gap: Double): Double {
        require(available.isFinite() && gap.isFinite() && available>=0 && gap>=0 && columns>0 && available >= (columns-1)*gap)
        return (available-(columns-1)*gap)/columns
    }
    fun gutter(windowDp: Double): Int {
        require(windowDp.isFinite() && windowDp>=0)
        return when { windowDp<360 -> 16;windowDp<600 -> 20;windowDp<840 ->24;else->32 }
    }
}
