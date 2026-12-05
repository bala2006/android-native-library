package anl.art
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import kotlin.math.sin
enum class Creature { BIRD, FOX, TURTLE, SNAKE, FISH }
enum class ArtStyle { SOFT, PAPER }
data class CreaturePalette(val main:Color,val accent:Color,val ink:Color)
private fun polygon(vararg xy:Float)=Path().apply{moveTo(xy[0],xy[1]);for(i in 2 until xy.size step 2)lineTo(xy[i],xy[i+1]);close()}
@Composable
fun CreatureArt(kind:Creature,palette:CreaturePalette,phase:()->Float,modifier:Modifier=Modifier,style:ArtStyle=ArtStyle.SOFT,description:String?=null){
    val semantics=if(description==null)Modifier else Modifier.semantics{contentDescription=description}
    androidx.compose.foundation.layout.Box(modifier.aspectRatio(1f).then(semantics).drawWithCache{
        val wing=polygon(0.38f,0.56f,0.12f,0.16f,0.71f,0.45f)
        val tail=polygon(0.25f,0.51f,0.03f,0.31f,0.11f,0.66f)
        val ear=polygon(0.57f,0.37f,0.58f,0.10f,0.75f,0.36f)
        val ear2=polygon(0.72f,0.37f,0.87f,0.13f,0.89f,0.43f)
        val fin=polygon(0.30f,0.55f,0.06f,0.30f,0.06f,0.78f)
        val beak=polygon(0.79f,0.36f,0.96f,0.43f,0.78f,0.49f)
        val paperBody=polygon(.18f,.61f,.35f,.34f,.68f,.36f,.82f,.64f,.51f,.79f)
        val unit=size.minDimension
        onDrawBehind{
            val p=phase();val sway=sin(p)*.018f
            translate((size.width-unit)/2,(size.height-unit)/2){
                scale(unit,unit,pivot=Offset.Zero){
                    translate(0f,sway){
                        when(kind){
                            Creature.BIRD->{
                                rotate(sin(p)*22f,Offset(.28f,.52f)){drawPath(tail,palette.main)}
                                if(style==ArtStyle.PAPER)drawPath(paperBody,palette.main)else drawOval(palette.main,Offset(.20f,.39f),Size(.56f,.35f))
                                drawCircle(palette.main,.17f,Offset(.67f,.40f));drawPath(beak,palette.accent)
                                rotate(sin(p)*30f,Offset(.50f,.53f)){drawPath(wing,palette.accent)}
                                drawCircle(palette.ink,.021f,Offset(.73f,.37f))
                            }
                            Creature.FOX->{
                                rotate(sin(p)*15f,Offset(.27f,.59f)){drawPath(tail,palette.accent)}
                                drawOval(palette.main,Offset(.20f,.48f),Size(.53f,.29f))
                                drawPath(ear,palette.main);drawPath(ear2,palette.main)
                                drawCircle(palette.main,.19f,Offset(.72f,.43f));drawOval(palette.accent,Offset(.70f,.47f),Size(.24f,.13f))
                                drawCircle(palette.ink,.02f,Offset(.79f,.42f))
                                for(i in 0..3){val x=.29f+i*.12f;val dy=sin(p+i*3.14f)*.03f;drawOval(palette.main,Offset(x,.66f+dy),Size(.07f,.14f))}
                            }
                            Creature.TURTLE->{
                                for(i in 0..3){val x=.26f+i*.13f;drawOval(palette.accent,Offset(x,.63f+sin(p+i*3.14f)*.03f),Size(.10f,.15f))}
                                drawOval(palette.main,Offset(.15f,.32f),Size(.65f,.38f));drawOval(palette.accent,Offset(.25f,.39f),Size(.45f,.23f))
                                drawCircle(palette.main,.11f,Offset(.83f,.56f));drawCircle(palette.ink,.016f,Offset(.87f,.53f))
                            }
                            Creature.SNAKE->{
                                for(i in 0..13){val x=.12f+i*.052f;val y=.52f+sin(p-i*.5f)*.09f;drawCircle(palette.main,.035f+i*.0015f,Offset(x,y))}
                                val head=Offset(.84f,.52f+sin(p-7f)*.09f);drawOval(palette.accent,head-Offset(.06f,.05f),Size(.15f,.10f));drawCircle(palette.ink,.012f,head+Offset(.04f,-.015f))
                            }
                            Creature.FISH->{
                                rotate(sin(p)*25f,Offset(.30f,.54f)){drawPath(fin,palette.accent)}
                                drawOval(palette.main,Offset(.24f,.32f),Size(.62f,.42f));drawOval(palette.accent,Offset(.43f,.49f),Size(.17f,.09f));drawCircle(palette.ink,.025f,Offset(.76f,.46f))
                            }
                        }
                    }
                }
            }
        }
    })
}
