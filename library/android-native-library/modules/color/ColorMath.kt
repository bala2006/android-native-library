package anl.color
import kotlin.math.pow
data class Rgba(val r:Double,val g:Double,val b:Double,val a:Double=1.0){
    init{require(listOf(r,g,b,a).all{it.isFinite()&&it in 0.0..1.0})}
    fun over(bg:Rgba):Rgba {
        val alpha=a+bg.a*(1-a)
        if(alpha==0.0)return Rgba(0.0,0.0,0.0,0.0)
        fun blend(f:Double,b:Double)=(f*a+b*bg.a*(1-a))/alpha
        return Rgba(blend(r,bg.r),blend(g,bg.g),blend(b,bg.b),alpha)
    }
    fun luminance():Double{
        require(a==1.0){"Composite on opaque surface first"}
        fun linear(x:Double)=if(x<=0.04045)x/12.92 else ((x+0.055)/1.055).pow(2.4)
        return .2126*linear(r)+.7152*linear(g)+.0722*linear(b)
    }
}
fun contrast(fg:Rgba,bg:Rgba):Double{
    require(bg.a==1.0)
    val a=fg.over(bg).luminance();val b=bg.luminance()
    return (maxOf(a,b)+.05)/(minOf(a,b)+.05)
}
