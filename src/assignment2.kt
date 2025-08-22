class Student(val name: String,val roll: Int,val marks: Int)
{
    fun grade()
    {
        val ans=if(marks>85) "A" else if(marks>60) "B" else if(marks>40) "C" else "F"
        println("Grade:$ans")
    }
}
fun main(args: Array<String>)
{
    val Student1=Student("Parth",6,71)
    Student1.grade()
}