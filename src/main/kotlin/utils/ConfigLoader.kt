import java.util.*

object ConfigLoader {
    private const val PROPERTIES_FILE = "application.properties"
    private val properties = Properties()

    init {
        try {
            val classLoader = Thread.currentThread().contextClassLoader
            val resourceStream = classLoader.getResourceAsStream(PROPERTIES_FILE)
            resourceStream?.use { stream ->
                properties.load(stream)
            } ?: throw IllegalStateException("Config file not found: $PROPERTIES_FILE")
        } catch (e: Exception) {
            println("Error loading properties: ${e.message}")
            throw e
        }
    }

    fun getProperty(key: String, defaultValue: String? = null): String {
        return properties.getProperty(key, defaultValue)
            ?: throw IllegalArgumentException("Property '$key' not found and no default value provided.")
    }
}
