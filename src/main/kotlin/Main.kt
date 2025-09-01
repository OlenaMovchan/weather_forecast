import io.github.cdimascio.dotenv.dotenv
import kotlinx.coroutines.runBlocking
import service.RetrofitClient

suspend fun main() = runBlocking {
    val dotenv = dotenv()
    val apiKey = dotenv["WEATHER_API_KEY"]

    if (apiKey.isNullOrEmpty()) {
        println("Error: API key not found. Check the .env file.")
        return@runBlocking
    }

    val citiesString = ConfigLoader.getProperty("cities")
    val cities = citiesString.split(",").map { it.trim() }

    println(
        "City       | Date       | Min Temp (°C) | Max Temp (°C) | Time    | Humidity (%) | Wind (kph) | Wind Dir"
    )
    println(
        "------------------------------------------------------------------------------------------------------------"
    )

    for (city in cities) {
        try {
            val response = RetrofitClient.instance.getForecast(apiKey, city, days = 2)
            val forecast = response.forecast.forecastday.getOrNull(1)

            if (forecast != null) {
                println(
                    "${response.location.name.padEnd(10)} | ${forecast.date} | " +
                            "${"%.1f".format(forecast.day.mintemp_c).padEnd(13)} | " +
                            "${"%.1f".format(forecast.day.maxtemp_c).padEnd(13)} | " +
                            "--:--   |      --      |     --     |   --"
                )

                for (hour in forecast.hour) {
                    val time = hour.time.substringAfter(" ").substringBefore(":") + ":00"
                    val hourlyHumidity = "%.0f".format(hour.humidity)
                    val hourlyWindSpeed = "%.1f".format(hour.wind_kph)
                    val hourlyWindDir = hour.wind_dir

                    println(
                        "           |            |               |               | " +
                                "${time.padEnd(7)} | ${hourlyHumidity.padEnd(12)} | ${hourlyWindSpeed.padEnd(10)} | $hourlyWindDir"
                    )
                }

                println(
                    "------------------------------------------------------------------------------------------------------------"
                )
            } else {
                println("Error fetching data for $city: Tomorrow's forecast not available.")
            }
        } catch (e: Exception) {
            println("Error fetching data for $city: ${e.message}")
        }
    }
}

