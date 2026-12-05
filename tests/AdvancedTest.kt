import anl.adaptive.*
import anl.color.*
import anl.ik.*
import anl.particles.*
import anl.backend.*
import kotlin.math.*
fun advancedTests(){
    check(layoutPlan(320.0,320.0,2.0).columns==1)
    check(layoutPlan(840.0,840.0,1.0,true).paneMode==PaneMode.LIST_DETAIL)
    check(layoutPlan(840.0,840.0,1.0,true,occludingHinge=true).paneMode==PaneMode.SINGLE)
    check(abs(contrast(Rgba(0.0,0.0,0.0),Rgba(1.0,1.0,1.0))-21)<1e-8)
    check(contrast(Rgba(0.0,0.0,0.0,.5),Rgba(1.0,1.0,1.0))<5)
    for(target in listOf(Vec2(1.0,1.0),Vec2(9.0,0.0),Vec2(0.0,0.0))){
        val r=solveTwoBone(Vec2(0.0,0.0),target,1.0,1.0)
        check(abs(hypot(r.joint.x,r.joint.y)-1)<1e-8)
        check(abs(hypot(r.end.x-r.joint.x,r.end.y-r.joint.y)-1)<1e-8)
    }
    val a=ParticlePool(4,17);val b=ParticlePool(4,17)
    a.emit(0.0,0.0,99,1.0,.1);b.emit(0.0,0.0,99,1.0,.1)
    check(a.snapshot()==b.snapshot()&&a.snapshot().size==4)
    a.step(.05);a.step(.05);check(a.snapshot().isEmpty())
    check(select(Workload.PIXEL_EFFECT,Capabilities(32,true))==Backend.CANVAS)
    check(select(Workload.PIXEL_EFFECT,Capabilities(33,true))==Backend.AGSL)
    check(select(Workload.CUSTOM_3D,Capabilities(35,vulkanValidated=true),true)==Backend.VULKAN)
    check(select(Workload.COMPUTE,Capabilities(35))==Backend.UNSUPPORTED)
    println("Advanced reference checks passed")
}
