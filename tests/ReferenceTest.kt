import anl.geometry.Geometry
import anl.motion.Motion
import anl.rig.*
import anl.onboarding.*
import anl.character.*
import kotlin.math.*
fun main(){
    check(Geometry.valid(54)&&!Geometry.valid(10))
    check(Geometry.snap(49.0,Geometry.Snap.UP)==52)
    check(Geometry.snap(49.0,Geometry.Snap.DOWN)==48)
    check(Geometry.columns(300.0,100.0,12.0,4)==2)
    check(Geometry.innerRadius(28.0,8.0)==20.0)
    check(Geometry.cellWidth(350.0,3,12.0)>108.0)
    for(z in listOf(.4,1.0,2.0)){check(abs(Motion.spring(0.0,100.0,z))<1e-8);check(abs(Motion.spring(10.0,100.0,z)-1)<1e-5)}
    val t=worldTransforms(listOf(Joint("root",null,0.0,0.0,PI/2),Joint("child","root",1.0,0.0)))
    check(abs(t.getValue("child").y-1)<1e-8)
    for(kind in Morphology.entries){val j=joints(kind);check(worldTransforms(j,pose(kind,1.0)).size==j.size);check(pose(kind,1.0,reducedMotion=true).isEmpty())}
    val flow=Flow(mapOf("goal" to Step("goal"){if(it["goal"]=="a")"a" else "b"},"a" to Step("a"){null},"b" to Step("b"){null}),"goal")
    check(!flow.advance());flow.answer("a");check(flow.advance());flow.answer("old");check(flow.back());flow.answer("b");check(flow.advance());check(flow.current=="b" && "a" !in flow.snapshot());flow.answer("new");check(flow.advance()&&flow.completed)
    advancedTests()
    println("Kotlin reference checks passed")
}
