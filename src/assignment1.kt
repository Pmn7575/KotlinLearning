fun printLength(str:String?)
{
    val len=str?.length ?: 0
    val cond=if(len==0) "null" else "$len"
    print("$cond")
}
fun main(args:Array<String>)
{
    printLength("parth")
}