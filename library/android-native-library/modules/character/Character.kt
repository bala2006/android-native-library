package anl.character
import anl.rig.Joint
import kotlin.math.*
enum class Morphology { AVIAN, QUADRUPED, SERPENTINE, AQUATIC, BIPED, ARTHROPOD }
fun joints(kind:Morphology, segments:Int=8):List<Joint> {
    require(segments in 2..32)
    val root=Joint("root",null,0.0,0.0)
    fun part(id:String,x:Double,y:Double,parent:String="root")=Joint(id,parent,x,y)
    return when(kind){
        Morphology.AVIAN -> listOf(root,part("head",.28,-.18),part("wingLeft",0.0,-.04),part("wingRight",0.0,.04),part("tail",-.28,.0))
        Morphology.QUADRUPED -> listOf(root,part("head",.30,-.16),part("frontLeft",.22,.12),part("frontRight",.22,.18),part("backLeft",-.22,.12),part("backRight",-.22,.18),part("tail",-.34,0.0))
        Morphology.SERPENTINE -> listOf(root)+(0 until segments).map{part("segment$it",if(it==0)0.0 else -.08,0.0,if(it==0)"root" else "segment"+(it-1))}
        Morphology.AQUATIC -> listOf(root,part("head",.25,0.0),part("finLeft",0.0,-.1),part("finRight",0.0,.1),part("tail",-.3,0.0))
        Morphology.BIPED -> listOf(root,part("head",0.0,-.3),part("armLeft",-.12,-.18),part("armRight",.12,-.18),part("legLeft",-.08,.15),part("legRight",.08,.15))
        Morphology.ARTHROPOD -> listOf(root)+(0 until 6).map{part("leg$it",(it/2-1)*.14,if(it%2==0)-.1 else .1)}
    }
}
fun pose(kind:Morphology,phase:Double,segments:Int=8,reducedMotion:Boolean=false):Map<String,Double>{
    require(phase.isFinite());if(reducedMotion)return emptyMap()
    return joints(kind,segments).drop(1).mapIndexed{i,j ->
        val angle=when {
            j.id=="head" -> .06*sin(phase*.5)
            kind==Morphology.AVIAN && j.id.startsWith("wing") -> .65*sin(phase)*(if(j.id=="wingLeft")1 else -1)
            kind==Morphology.SERPENTINE -> .16*sin(phase-i*.55)
            j.id=="tail" -> .28*sin(phase-.9)
            else -> .3*sin(phase+(if(i%2==0)0.0 else PI))
        };j.id to angle
    }.toMap()
}
