package anl.onboarding
data class Step(val id:String,val required:Boolean=true,val next:(Map<String,String>)->String?)
class Flow(private val steps:Map<String,Step>,private val initial:String) {
    init {require(initial in steps && steps.all{(id,s)->id==s.id})}
    private val history=mutableListOf(initial)
    private val answers=linkedMapOf<String,String>()
    var completed=false;private set
    val current get()=history.last()
    fun snapshot():Map<String,String> = answers.toMap()
    fun answer(value:String){check(!completed);require(value.isNotBlank());answers[current]=value}
    fun advance():Boolean {
        check(!completed);val s=steps.getValue(current)
        if(s.required && current !in answers)return false
        val next=s.next(snapshot())
        if(next==null){completed=true;return true}
        require(next in steps && next !in history){"Invalid or cyclic flow"}
        history.add(next);return true
    }
    fun back():Boolean {if(history.size==1)return false;completed=false;answers.remove(history.removeAt(history.lastIndex));return true}
    fun skipAll(){answers.clear();completed=true}
}
