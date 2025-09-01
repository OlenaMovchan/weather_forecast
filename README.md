## Weather Forecast CLI

This is a Kotlin console application that uses the WeatherAPI.com API to fetch and display the next day's forecast for a list of predefined cities.

### Features

* Retrieves next-day forecast data for Chisinau, Madrid, Kyiv, and Amsterdam.
* Outputs the forecast to the console in a human-readable table format.
* Displays key weather metrics: minimum and maximum temperature, humidity, and wind speed and direction.
* Uses **Kotlin** for a modern, concise, and safe codebase.
* Handles API communication using **Retrofit** and **Coroutines** for asynchronous operations.
* Manages dependencies with **Gradle**.

-----

### Prerequisites

To run this project, you need the following installed on your machine:

* **Java Development Kit (JDK) 11 or higher**
* **A WeatherAPI.com API Key** 

-----

### Setup and Installation

1.  **Clone the Repository:**

    ```bash
    git clone https://github.com/OlenaMovchan/weather_forecast.git
    cd weather_forecast/
    ```

2.  **Obtain Your API Key:**

    * Go to the [WeatherAPI.com website](https://www.weatherapi.com/) and sign up for a free plan.
    * Find your unique API key on your account dashboard.

3.  **Configure Environment Variables:**
    To keep your API key secure, you must use a `.env` file and environment variables.

    * Create a new file named `.env` in the root directory of the project.
    * Open `.env.example` and copy its content into your new `.env` file.
    * Paste your API key next to `WEATHER_API_KEY=`:
      ```properties
      WEATHER_API_KEY=your_api_key_here
      ```
    * **Note:** The `.env` file is already added to `.gitignore`, ensuring your private key is not committed to the repository.

-----

### How to Run

1.  **Build the Project:**

    ```bash
    ./gradlew build
    ```

2.  **Run the Application:**
    You can run the application directly using Gradle:

    ```bash
    ./gradlew run
    ```

### Example Output

```
City       | Date       | Min Temp (°C) | Max Temp (°C) | Time    | Humidity (%) | Wind (kph) | Wind Dir
------------------------------------------------------------------------------------------------------------
Chisinau   | 2025-09-02 | 17,6          | 33,5          | --:--   |      --      |     --     |   --
           |            |               |               | 00:00   | 60           | 9,7        | NNW
           |            |               |               | 01:00   | 64           | 7,6        | N
           |            |               |               | 02:00   | 67           | 9,7        | NW
           |            |               |               | 03:00   | 68           | 10,8       | NW
           |            |               |               | 04:00   | 69           | 10,8       | NW
           |            |               |               | 05:00   | 70           | 11,5       | NW
           |            |               |               | 06:00   | 69           | 13,0       | NW
           |            |               |               | 07:00   | 56           | 18,0       | NNW
           |            |               |               | 08:00   | 47           | 20,2       | N
           |            |               |               | 09:00   | 40           | 21,2       | N
           |            |               |               | 10:00   | 33           | 21,2       | N
           |            |               |               | 11:00   | 27           | 22,3       | N
           |            |               |               | 12:00   | 23           | 22,7       | N
           |            |               |               | 13:00   | 20           | 22,7       | N
           |            |               |               | 14:00   | 19           | 20,9       | N
           |            |               |               | 15:00   | 20           | 19,1       | N
           |            |               |               | 16:00   | 21           | 18,0       | N
           |            |               |               | 17:00   | 23           | 16,9       | N
           |            |               |               | 18:00   | 26           | 11,9       | N
           |            |               |               | 19:00   | 34           | 8,6        | NNE
           |            |               |               | 20:00   | 37           | 6,1        | NNE
           |            |               |               | 21:00   | 40           | 5,0        | N
           |            |               |               | 22:00   | 41           | 6,1        | N
           |            |               |               | 23:00   | 44           | 7,2        | N
------------------------------------------------------------------------------------------------------------
Madrid     | 2025-09-02 | 16,4          | 27,5          | --:--   |      --      |     --     |   --
           |            |               |               | 00:00   | 32           | 16,2       | NW
           |            |               |               | 01:00   | 34           | 14,8       | NW
           |            |               |               | 02:00   | 36           | 11,9       | NNW
           |            |               |               | 03:00   | 39           | 6,8        | NNW
           |            |               |               | 04:00   | 41           | 5,4        | NNW
           |            |               |               | 05:00   | 42           | 3,6        | NNW
           |            |               |               | 06:00   | 44           | 2,2        | NNW
           |            |               |               | 07:00   | 45           | 1,4        | S
           |            |               |               | 08:00   | 42           | 1,1        | SSW
           |            |               |               | 09:00   | 40           | 5,0        | SW
           |            |               |               | 10:00   | 36           | 7,2        | SW
           |            |               |               | 11:00   | 33           | 10,1       | WSW
           |            |               |               | 12:00   | 28           | 12,6       | WSW
           |            |               |               | 13:00   | 24           | 13,7       | WSW
           |            |               |               | 14:00   | 21           | 15,8       | WSW
           |            |               |               | 15:00   | 21           | 16,9       | WSW
           |            |               |               | 16:00   | 21           | 17,6       | W
           |            |               |               | 17:00   | 21           | 16,9       | W
           |            |               |               | 18:00   | 23           | 16,9       | WNW
           |            |               |               | 19:00   | 26           | 16,6       | WNW
           |            |               |               | 20:00   | 29           | 14,4       | WNW
           |            |               |               | 21:00   | 31           | 12,2       | WNW
           |            |               |               | 22:00   | 33           | 8,6        | WNW
           |            |               |               | 23:00   | 36           | 5,4        | NW
------------------------------------------------------------------------------------------------------------
Kyiv       | 2025-09-02 | 17,5          | 26,7          | --:--   |      --      |     --     |   --
           |            |               |               | 00:00   | 73           | 15,5       | N
           |            |               |               | 01:00   | 76           | 15,5       | N
           |            |               |               | 02:00   | 74           | 13,7       | N
           |            |               |               | 03:00   | 73           | 14,0       | N
           |            |               |               | 04:00   | 73           | 13,7       | N
           |            |               |               | 05:00   | 76           | 13,3       | N
           |            |               |               | 06:00   | 76           | 13,7       | NNE
           |            |               |               | 07:00   | 70           | 15,5       | NNE
           |            |               |               | 08:00   | 62           | 15,5       | NNE
           |            |               |               | 09:00   | 56           | 15,5       | NNE
           |            |               |               | 10:00   | 50           | 15,8       | NNE
           |            |               |               | 11:00   | 45           | 15,1       | N
           |            |               |               | 12:00   | 39           | 15,5       | N
           |            |               |               | 13:00   | 35           | 16,2       | N
           |            |               |               | 14:00   | 33           | 16,2       | N
           |            |               |               | 15:00   | 31           | 16,2       | N
           |            |               |               | 16:00   | 31           | 16,6       | N
           |            |               |               | 17:00   | 33           | 16,2       | N
           |            |               |               | 18:00   | 39           | 13,0       | N
           |            |               |               | 19:00   | 47           | 12,6       | N
           |            |               |               | 20:00   | 51           | 12,2       | NNE
           |            |               |               | 21:00   | 55           | 11,2       | NNE
           |            |               |               | 22:00   | 58           | 10,1       | NNE
           |            |               |               | 23:00   | 61           | 9,0        | NE
------------------------------------------------------------------------------------------------------------
Amsterdam  | 2025-09-02 | 13,9          | 22,0          | --:--   |      --      |     --     |   --
           |            |               |               | 00:00   | 77           | 8,6        | SSW
           |            |               |               | 01:00   | 77           | 8,3        | SSW
           |            |               |               | 02:00   | 79           | 10,1       | SSW
           |            |               |               | 03:00   | 78           | 10,8       | SSW
           |            |               |               | 04:00   | 82           | 11,5       | S
           |            |               |               | 05:00   | 83           | 12,2       | SSW
           |            |               |               | 06:00   | 84           | 13,7       | SSW
           |            |               |               | 07:00   | 88           | 14,4       | SSW
           |            |               |               | 08:00   | 86           | 14,4       | SSW
           |            |               |               | 09:00   | 86           | 14,4       | SSW
           |            |               |               | 10:00   | 78           | 14,0       | SSW
           |            |               |               | 11:00   | 63           | 16,9       | SSW
           |            |               |               | 12:00   | 55           | 20,5       | SW
           |            |               |               | 13:00   | 47           | 19,1       | SW
           |            |               |               | 14:00   | 43           | 19,1       | SW
           |            |               |               | 15:00   | 47           | 14,8       | WSW
           |            |               |               | 16:00   | 47           | 9,7        | WSW
           |            |               |               | 17:00   | 48           | 4,0        | SW
           |            |               |               | 18:00   | 52           | 3,6        | ESE
           |            |               |               | 19:00   | 55           | 4,7        | SSW
           |            |               |               | 20:00   | 61           | 11,2       | SW
           |            |               |               | 21:00   | 68           | 13,3       | SSW
           |            |               |               | 22:00   | 72           | 16,6       | S
           |            |               |               | 23:00   | 74           | 19,1       | S
------------------------------------------------------------------------------------------------------------
```
