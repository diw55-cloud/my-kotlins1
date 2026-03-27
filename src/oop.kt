class person(val jina: String, var age: Int){
    fun Introduce(){
        println("Hi, my name is $jina and I am $age years old")
    }

}

fun main (args: Array<String>) {
    val myobj=person(jina = "Denis", age=21)
    myobj.Introduce()
    val myobj2=person(jina ="Mark", age=13)
}