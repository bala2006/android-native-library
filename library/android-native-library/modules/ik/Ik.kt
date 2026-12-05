package anl.ik
import kotlin.math.*
data class Vec2(val x:Double,val y:Double){init{require(x.isFinite()&&y.isFinite())}}
data class IkResult(val joint:Vec2,val end:Vec2,val reached:Boolean)
fun solveTwoBone(root:Vec2,target:Vec2,a:Double,b:Double,bend:Int=1):IkResult{
    require(a.isFinite()&&b.isFinite()&&a>0&&b>0&&bend in listOf(-1,1))
    val dx=target.x-root.x;val dy=target.y-root.y;val d=hypot(dx,dy)
    val distance=d.coerceIn(abs(a-b),a+b)
    val ux=if(d>1e-12)dx/d else 1.0;val uy=if(d>1e-12)dy/d else 0.0
    val along=if(distance>1e-12)(a*a-b*b+distance*distance)/(2*distance) else 0.0
    val side=sqrt(max(0.0,a*a-along*along))*bend
    val joint=Vec2(root.x+ux*along-uy*side,root.y+uy*along+ux*side)
    val end=Vec2(root.x+ux*distance,root.y+uy*distance)
    return IkResult(joint,end,abs(distance-d)<1e-9)
}
