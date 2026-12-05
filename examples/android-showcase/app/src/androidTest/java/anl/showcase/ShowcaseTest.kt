package anl.showcase
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
class ShowcaseTest{
    @get:Rule val rule=createAndroidComposeRule<MainActivity>()
    @Test fun chooseGuideAndAdvance(){
        rule.mainClock.autoAdvance=false
        rule.onNodeWithText("Fox").performClick()
        rule.mainClock.advanceTimeBy(250)
        rule.onNodeWithContentDescription("Selected creature: fox").assertExists()
        rule.onNodeWithText("Continue").performClick()
        rule.mainClock.advanceTimeBy(250)
        rule.onNodeWithText("Your journey starts here").assertExists()
    }
}
