package service

import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import okhttp3.ConnectionPool
import okhttp3.Dispatcher
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

object RetrofitClient {
    private val BASE_URL = ConfigLoader.getProperty("api.base_url")

    val client by lazy {
        val dispatcher = Dispatcher(
            Executors.newCachedThreadPool {
                Thread(it).apply { isDaemon = true }
            }
        )
        OkHttpClient.Builder()
            .dispatcher(dispatcher)
            .connectionPool(ConnectionPool(0,1,TimeUnit.MILLISECONDS))
            .build()
    }
    val instance: WeatherApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(CoroutineCallAdapterFactory())
            .build()
        retrofit.create(WeatherApiService::class.java)
    }
}
