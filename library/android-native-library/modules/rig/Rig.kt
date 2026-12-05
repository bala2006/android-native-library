package anl.rig
import kotlin.math.*
data class Joint(val id:String,val parent:String?,val x:Double,val y:Double,val angle:Double=0.0)
data class Transform(val x:Double,val y:Double,val angle:Double)
fun worldTransforms(joints:List<Joint>,pose:Map<String,Double> = emptyMap()):Map<String,Transform> {
    val result=linkedMapOf<String,Transform>()
    require(joints.map{it.id}.distinct().size==joints.size)
    for(j in joints){
        require(j.x.isFinite() && j.y.isFinite() && j.angle.isFinite() && (pose[j.id]?:0.0).isFinite())
        val p=if(j.parent==null)Transform(0.0,0.0,0.0) else requireNotNull(result[j.parent]){"Parents must precede children"}
        result[j.id]=Transform(p.x+cos(p.angle)*j.x-sin(p.angle)*j.y,p.y+sin(p.angle)*j.x+cos(p.angle)*j.y,p.angle+j.angle+(pose[j.id]?:0.0))
    }
    require(pose.keys.all{it in result})
    return result
}
