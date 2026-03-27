open class Mzazi {
    val dad = "Likes watching football"
    val mum = "Likes going shopping"
}

class Boy : Mzazi() {
    fun boys() {
        println("The boy: $dad")
    }
}

class Girl : Mzazi() {
    fun girl() {
        println("The girl: $mum")
    }
}

fun main(args: Array<String>) {
    val mvulana = Boy()
    mvulana.boys()
}