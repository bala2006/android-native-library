package anl.motion
import kotlin.math.*
object Motion {
    // Unit-mass step response with zero initial velocity. Time in seconds.
    fun spring(t: Double, stiffness: Double, dampingRatio: Double): Double {
        require(t.isFinite() && t>=0 && stiffness.isFinite() && stiffness>0 && dampingRatio.isFinite() && dampingRatio>=0)
        val w=sqrt(stiffness);val z=dampingRatio
        if(abs(z-1)<1e-6)return 1-exp(-w*t)*(1+w*t)
        if(z<1){val wd=w*sqrt(1-z*z);return 1-exp(-z*w*t)*(cos(wd*t)+z*w/wd*sin(wd*t))}
        val d=sqrt(z*z-1);val r1=-w/(z+d);val r2=-w*(z+d)
        return 1+(r2*exp(r1*t)-r1*exp(r2*t))/(r1-r2)
    }
    fun wave(phase: Double, segment: Int, lag: Double, amplitude: Double): Double {
        require(phase.isFinite() && lag.isFinite() && amplitude.isFinite() && segment>=0)
        return sin(phase-segment*lag)*amplitude
    }
    fun decay(t:Double, initial:Double, rate:Double):Double {
        require(t.isFinite() && t>=0 && initial.isFinite() && rate.isFinite() && rate>=0)
        return initial*exp(-rate*t)
    }
}
