package org.delcom.pam_p4_ifs23033.network.watches.service

import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import org.delcom.pam_p4_ifs23033.BuildConfig
import org.delcom.pam_p4_ifs23033.helper.UnsafeOkHttpClient // <-- PENTING: Import ini
import java.util.concurrent.TimeUnit

class WatchAppContainer: IWatchAppContainer {
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = if (BuildConfig.DEBUG) {
            HttpLoggingInterceptor.Level.BASIC
        } else {
            HttpLoggingInterceptor.Level.NONE
        }
    }

    // 👇 INI JUGA KITA UBAH AGAR BISA MENEMBUS SSL 👇
    val okHttpClient = UnsafeOkHttpClient.getUnsafeOkHttpClient().apply {
        if (BuildConfig.DEBUG) {
            addInterceptor(loggingInterceptor)
        }

        connectTimeout(2, TimeUnit.MINUTES)
        readTimeout(2, TimeUnit.MINUTES)
        writeTimeout(2, TimeUnit.MINUTES)
    }.build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL_PANTS_API)
        .addConverterFactory(GsonConverterFactory.create())
        .client(okHttpClient)
        .build()

    private val retrofitService: WatchApiService by lazy {
        retrofit.create(WatchApiService::class.java)
    }

    override val watchRepository: IWatchRepository by lazy {
        WatchRepository(retrofitService)
    }
}