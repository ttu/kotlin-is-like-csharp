// Kotlin doesn't have tuples with 4 or more elements, use data classes
data class Forecast(
    val city: String,
    val high: Int,
    val low: Int,
    val rainChance: Double
)

fun fetchForecast() = Forecast("Helsinki", 21, 13, 0.4)

val forecast = fetchForecast()
println(forecast.city)

val (city, high, low, rainChance) = fetchForecast()
