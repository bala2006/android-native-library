package anl.showcase
import android.animation.ValueAnimator
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.currentStateAsState
import anl.art.*
import anl.shader.ShaderOrb
import anl.geometry.Geometry
import kotlin.math.PI

class MainActivity:ComponentActivity(){
    override fun onCreate(savedInstanceState:Bundle?){
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{Showcase()}
    }
}
private val scheme=lightColorScheme(primary=Color(0xFF366850),secondary=Color(0xFF87523D),surface=Color(0xFFFFFBF5),background=Color(0xFFF4F2E9),onSurface=Color(0xFF25372E))
@OptIn(ExperimentalLayoutApi::class)
@Composable fun Showcase(){
    var chosen by rememberSaveable { mutableStateOf("TURTLE") }
    var reduced by rememberSaveable { mutableStateOf(false) }
    var step by rememberSaveable { mutableIntStateOf(0) }
    val lifecycleState by LocalLifecycleOwner.current.lifecycle.currentStateAsState()
    val animate=!reduced && ValueAnimator.areAnimatorsEnabled() && lifecycleState.isAtLeast(Lifecycle.State.STARTED)
    val phase:()->Float=if(animate){
        val clock=rememberInfiniteTransition(label="scene")
        val angle=clock.animateFloat(0f,(2*PI).toFloat(),infiniteRepeatable(tween(2200,easing=LinearEasing)),label="phase")
        val readPhase:()->Float={angle.value}
        readPhase
    }else{{0f}}
    MaterialTheme(colorScheme=scheme){
        Surface(color=scheme.background,modifier=Modifier.fillMaxSize()){
            BoxWithConstraints(Modifier.fillMaxSize().safeDrawingPadding()){
                val gutter=Geometry.gutter(maxWidth.value.toDouble()).dp
                val compact=maxWidth<600.dp || LocalDensity.current.fontScale>1.3f
                Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal=gutter,vertical=24.dp),verticalArrangement=Arrangement.spacedBy(24.dp)){
                    Text("Small steps, lasting growth.",style=MaterialTheme.typography.headlineLarge)
                    Text("An original code-drawn, responsive onboarding showcase.",style=MaterialTheme.typography.bodyLarge)
                    val art:@Composable ()->Unit={
                        Box(Modifier.fillMaxWidth().heightIn(min=192.dp).background(scheme.surface,RoundedCornerShape(28.dp)),contentAlignment=Alignment.Center){
                            CreatureArt(Creature.valueOf(chosen),CreaturePalette(scheme.primary,Color(0xFFB7CF96),scheme.onSurface),phase,Modifier.widthIn(max=240.dp).fillMaxWidth(),description="Selected creature: "+chosen.lowercase())
                        }
                    }
                    val controls:@Composable ()->Unit={
                        Column(verticalArrangement=Arrangement.spacedBy(12.dp)){
                            Text(if(step==0)"Choose your guide" else "Your journey starts here",style=MaterialTheme.typography.titleLarge)
                            if(step==0)FlowRow(horizontalArrangement=Arrangement.spacedBy(8.dp)){
                                for(creature in Creature.entries){
                                    FilterChip(selected=chosen==creature.name,onClick={chosen=creature.name},label={Text(creature.name.lowercase().replaceFirstChar{it.uppercase()})})
                                }
                            }
                            Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(12.dp)){
                                Switch(checked=reduced,onCheckedChange={reduced=it})
                                Text("Reduce motion")
                            }
                            Button(onClick={step=1-step},modifier=Modifier.fillMaxWidth().heightIn(min=56.dp),shape=RoundedCornerShape(28.dp)){Text(if(step==0)"Continue" else "Choose again")}
                        }
                    }
                    if(compact){art();controls()}else Row(horizontalArrangement=Arrangement.spacedBy(24.dp),verticalAlignment=Alignment.CenterVertically){Box(Modifier.weight(1f)){art()};Box(Modifier.weight(1f)){controls()}}
                    Text("Shader fallback",style=MaterialTheme.typography.titleLarge)
                    ShaderOrb(scheme.primary,phase,Modifier.fillMaxWidth().height(144.dp),reducedMotion=!animate)
                    Text("The scene uses Compose drawing and switches to a static effect when motion is reduced.")
                }
            }
        }
    }
}
