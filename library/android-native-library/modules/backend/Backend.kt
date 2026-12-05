package anl.backend
enum class Workload { UI, VECTOR, PIXEL_EFFECT, CUSTOM_3D, COMPUTE }
enum class Backend { COMPOSE, CANVAS, AGSL, GLES, VULKAN, UNSUPPORTED }
data class Capabilities(val api:Int,val agslValidated:Boolean=false,val glesValidated:Boolean=false,val vulkanValidated:Boolean=false)
fun select(work:Workload,cap:Capabilities,measuredGpuNeed:Boolean=false,reducedMotion:Boolean=false):Backend{
    require(cap.api>=1)
    return when(work){
        Workload.UI->Backend.COMPOSE
        Workload.VECTOR->Backend.CANVAS
        Workload.PIXEL_EFFECT->if(cap.api>=33&&cap.agslValidated&&!reducedMotion)Backend.AGSL else Backend.CANVAS
        Workload.CUSTOM_3D->when{measuredGpuNeed&&cap.vulkanValidated->Backend.VULKAN;cap.glesValidated->Backend.GLES;else->Backend.UNSUPPORTED}
        Workload.COMPUTE->if(measuredGpuNeed&&cap.vulkanValidated)Backend.VULKAN else Backend.UNSUPPORTED
    }
}
