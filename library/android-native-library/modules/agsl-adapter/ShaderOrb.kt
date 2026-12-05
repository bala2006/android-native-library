package anl.shader
import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.toArgb
private const val SOURCE="""uniform float2 resolution;
uniform float time;
layout(color) uniform half4 tint;
half4 main(float2 p){
 float2 q=(p-resolution*.5)/max(1.0,min(resolution.x,resolution.y));
 float a=atan(q.y,q.x);
 float r=.29+.015*sin(3.0*a+time);
 float mask=1.0-smoothstep(r-.025,r+.025,length(q));
 half alpha=half(mask)*tint.a;
 return half4(tint.rgb*alpha,alpha);
}"""
@Composable
fun ShaderOrb(color:Color,phase:()->Float,modifier:Modifier=Modifier,reducedMotion:Boolean=false){
    val draw=if(Build.VERSION.SDK_INT>=33&&!reducedMotion)orbModifier(color,phase) else fallback(color)
    Box(modifier.then(draw))
}
private fun fallback(color:Color)=Modifier.drawWithCache{
    val brush=Brush.radialGradient(listOf(color,color.copy(alpha=0f)),radius=(size.minDimension*.5f).coerceAtLeast(1f))
    onDrawBehind{drawRect(brush)}
}
@RequiresApi(33)
private fun orbModifier(color:Color,phase:()->Float)=Modifier.drawWithCache{
    val shader=try{RuntimeShader(SOURCE).apply{setFloatUniform("resolution",size.width,size.height);setColorUniform("tint",color.toArgb())}}catch(_:IllegalArgumentException){null}
    val brush=shader?.let{ShaderBrush(it)}?:Brush.radialGradient(listOf(color,color.copy(alpha=0f)),radius=(size.minDimension*.5f).coerceAtLeast(1f))
    onDrawBehind{shader?.setFloatUniform("time",phase());drawRect(brush)}
}
