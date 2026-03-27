fun denis(){
    println("This is my function")
}
fun main(args: Array<String>) {
    denis()
    denis()
    emobstud(name="Denis",age = 21,"fullstack")
}
fun emobstud(name: String,age: Int,Course: String) {
    println("Student name $name age: $age ,course $Course")
}