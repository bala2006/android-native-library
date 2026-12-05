package anl.gles
import android.opengl.GLES20.*
import android.opengl.GLSurfaceView
import java.nio.ByteBuffer
import java.nio.ByteOrder
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
class GlesOrb:GLSurfaceView.Renderer{
    private var program=0
    private var position=-1
    private val vertices=ByteBuffer.allocateDirect(8*4).order(ByteOrder.nativeOrder()).asFloatBuffer().apply{put(floatArrayOf(-1f,-1f,1f,-1f,-1f,1f,1f,1f));position(0)}
    override fun onSurfaceCreated(gl:GL10?,config:EGLConfig?){
        program=0 // old context may be gone; never delete old-context names
        val v=compile(GL_VERTEX_SHADER,"attribute vec2 position; varying vec2 uv; void main(){uv=position;gl_Position=vec4(position,0.0,1.0);}")
        try{
            val f=compile(GL_FRAGMENT_SHADER,"precision mediump float; varying vec2 uv; void main(){float a=1.0-smoothstep(0.25,0.9,length(uv));gl_FragColor=vec4(0.25*a,0.55*a,0.9*a,1.0);}")
            try{
                val p=glCreateProgram();check(p!=0);glAttachShader(p,v);glAttachShader(p,f);glLinkProgram(p)
                val ok=IntArray(1);glGetProgramiv(p,GL_LINK_STATUS,ok,0)
                if(ok[0]==0){val log=glGetProgramInfoLog(p);glDeleteProgram(p);error(log)}
                program=p;position=glGetAttribLocation(p,"position");check(position>=0)
            }finally{glDeleteShader(f)}
        }finally{glDeleteShader(v)}
    }
    override fun onSurfaceChanged(gl:GL10?,width:Int,height:Int){glViewport(0,0,width,height)}
    override fun onDrawFrame(gl:GL10?){
        glClearColor(0f,0f,0f,1f);glClear(GL_COLOR_BUFFER_BIT)
        if(program==0)return
        glUseProgram(program);vertices.position(0);glEnableVertexAttribArray(position);glVertexAttribPointer(position,2,GL_FLOAT,false,0,vertices);glDrawArrays(GL_TRIANGLE_STRIP,0,4);glDisableVertexAttribArray(position)
    }
    fun releaseOnRenderThread(){if(program!=0)glDeleteProgram(program);program=0}
    private fun compile(type:Int,source:String):Int{
        val shader=glCreateShader(type);check(shader!=0);glShaderSource(shader,source);glCompileShader(shader)
        val ok=IntArray(1);glGetShaderiv(shader,GL_COMPILE_STATUS,ok,0)
        if(ok[0]==0){val log=glGetShaderInfoLog(shader);glDeleteShader(shader);error(log)};return shader
    }
}
