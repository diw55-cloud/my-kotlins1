fun main(args: Array<String>) {
    print("Enter number:")
    val num=readln().toInt()
    if (num%2==0){
        println("Even number")
    }
    else{
        println("Odd number")
    }
    print("Enter age:")
    val age = readln().toInt()
    if (age == 21){
        println("You can vote")
    }
    else{
        println("You can not vote ")
    }
}