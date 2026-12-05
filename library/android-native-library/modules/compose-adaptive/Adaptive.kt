package anl.compose
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import anl.geometry.Geometry
object Tokens {
    val xs=4.dp;val sm=8.dp;val md=16.dp;val lg=24.dp;val xl=32.dp
    val cardRadius=20.dp;val controlRadius=16.dp;val touchTarget=48.dp
}
@Composable
fun <T> AdaptiveGrid(values:List<T>,modifier:Modifier=Modifier,minCellDp:Double=144.0,maxColumns:Int=4,cell:@Composable (T)->Unit){
    BoxWithConstraints(modifier) {
        val textScale=LocalDensity.current.fontScale.toDouble().coerceAtLeast(1.0)
        val count=Geometry.columns(maxWidth.value.toDouble(),minCellDp*textScale,12.0,maxColumns)
        LazyVerticalGrid(columns=GridCells.Fixed(count),horizontalArrangement=Arrangement.spacedBy(12.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){items(values){cell(it)}}
    }
}
@Composable
fun PaperBird(modifier:Modifier=Modifier,description:String?=null){
    val primary=MaterialTheme.colorScheme.primary
    val light=MaterialTheme.colorScheme.primaryContainer
    Canvas(modifier.aspectRatio(1f).then(if(description==null)Modifier else Modifier.semantics{contentDescription=description})){
        val s=size.minDimension;val o=Offset((size.width-s)/2,(size.height-s)/2)
        fun pt(x:Float,y:Float)=Offset(o.x+x*s,o.y+y*s)
        fun triangle(a:Offset,b:Offset,c:Offset)=Path().apply{moveTo(a.x,a.y);lineTo(b.x,b.y);lineTo(c.x,c.y);close()}
        drawOval(primary,topLeft=pt(.20f,.38f),size=Size(.56f*s,.37f*s))
        drawCircle(primary,.19f*s,pt(.67f,.38f))
        drawPath(triangle(pt(.81f,.35f),pt(.96f,.42f),pt(.79f,.47f)),light)
        drawPath(triangle(pt(.37f,.56f),pt(.10f,.12f),pt(.69f,.49f)),light)
        drawCircle(MaterialThemePlaceholder,.024f*s,pt(.72f,.34f))
    }
}
private val MaterialThemePlaceholder=androidx.compose.ui.graphics.Color(0xFF152432)
