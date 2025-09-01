package model

data class WeatherResponse(
    val location: Location,
    val forecast: Forecast
)

data class Location(
    val name: String
)

data class Forecast(
    val forecastday: List<ForecastDay>
)

data class ForecastDay(
    val date: String,
    val day: Day,
    val hour: List<HourlyForecast>
)

data class Day(
    val maxtemp_c: Double,
    val mintemp_c: Double,
    val condition: Condition
)

data class Condition(
    val text: String
)

data class HourlyForecast(
    val time: String,
    val humidity: Double,
    val wind_kph: Double,
    val wind_dir: String
)
