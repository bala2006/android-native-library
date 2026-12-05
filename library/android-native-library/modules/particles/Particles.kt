package anl.particles
import kotlin.random.Random
import kotlin.math.*
data class Particle(val x:Double,val y:Double,val vx:Double,val vy:Double,val life:Double,val age:Double=0.0)
class ParticlePool(private val capacity:Int,seed:Int){
    init{require(capacity in 1..10000)}
    private val random=Random(seed)
    private val active=ArrayList<Particle>(capacity)
    fun emit(x:Double,y:Double,count:Int,speed:Double,life:Double){
        require(x.isFinite()&&y.isFinite()&&count>=0&&speed.isFinite()&&speed>=0&&life.isFinite()&&life>0)
        repeat(min(count,capacity-active.size)){
            val a=random.nextDouble()*2*PI;val v=random.nextDouble()*speed
            active.add(Particle(x,y,cos(a)*v,sin(a)*v,life))
        }
    }
    fun step(dt:Double,gravity:Double=0.0){
        require(dt.isFinite()&&dt>=0&&gravity.isFinite())
        // Caller owns time accumulation; cap one update to bound visual jumps.
        val t=min(dt,.05)
        for(i in active.lastIndex downTo 0){
            val p=active[i];val age=p.age+t
            if(age>=p.life)active.removeAt(i)
            else active[i]=p.copy(x=p.x+p.vx*t,y=p.y+p.vy*t+.5*gravity*t*t,vy=p.vy+gravity*t,age=age)
        }
    }
    fun snapshot():List<Particle> = active.toList()
    fun clear(){active.clear()}
}
