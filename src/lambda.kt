fun  main(args:Array<String>)
{
    fun calculateSum(a:Int,b:Int): Int
    {
        val sum = a+b
        println("Printing Sum $sum")
        val a={a:Int , b:Int -> a+b}
        return sum
    }
}       