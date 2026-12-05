package anl.adaptive
import anl.geometry.Geometry
enum class PaneMode { SINGLE, LIST_DETAIL, SUPPORTING }
enum class Navigation { BAR, RAIL }
data class LayoutPlan(val gutter:Int,val columns:Int,val paneMode:PaneMode,val navigation:Navigation,val stackMetrics:Boolean)
fun layoutPlan(windowWidth:Double,localWidth:Double,fontScale:Double,hasDetail:Boolean=false,hasSupporting:Boolean=false,occludingHinge:Boolean=false):LayoutPlan {
    require(windowWidth.isFinite()&&windowWidth>=0&&localWidth.isFinite()&&localWidth>=0&&fontScale.isFinite()&&fontScale>0)
    val gutter=Geometry.gutter(windowWidth)
    val available=(localWidth-2*gutter).coerceAtLeast(0.0)
    val scale=fontScale.coerceAtLeast(1.0)
    val columns=Geometry.columns(available,144*scale,12.0,4)
    val canSplit=windowWidth>=840 && localWidth>=720*scale && !occludingHinge
    val mode=when {canSplit&&hasDetail->PaneMode.LIST_DETAIL;canSplit&&hasSupporting->PaneMode.SUPPORTING;else->PaneMode.SINGLE}
    return LayoutPlan(gutter,columns,mode,if(windowWidth>=600)Navigation.RAIL else Navigation.BAR,available<336*scale||fontScale>1.3)
}
