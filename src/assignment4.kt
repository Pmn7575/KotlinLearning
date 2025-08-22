class Car(val make: String,val model: String,val year: Int,var mileage: Double)
{
    fun details()
    {
        println("Make:$make")
        println("Model:$model")
        println("year:$year")
        println("Mileage:$mileage")
    }
    fun mil(mileage: Double)
    {
        println("Mileage:$mileage")
    }

}
fun main(args: Array<String>)
{
    val Car1=Car("Skoda","Rapid",2025,20.5)
    Car1.details()
    Car1.mil(25.5)
}