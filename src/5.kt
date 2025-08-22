fun main(args:Array<String>)
{
    var p=10
    for(p in 10 downTo 1 step 2)
    {
        if(p==6)
        {
            break
        }
        println(p)
    }
}