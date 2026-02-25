package org.delcom.pam_p4_ifs23033

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import dagger.hilt.android.HiltAndroidApp
import org.delcom.pam_p4_ifs23033.helper.UnsafeOkHttpClient

@HiltAndroidApp
class App : Application(), ImageLoaderFactory {

    // Ini adalah konfigurasi tambahan agar Coil (AsyncImage)
    // mau menerima gambar dari server HTTPS Ktor kamu
    override fun newImageLoader(): ImageLoader {
        return ImageLoader.Builder(this)
            .okHttpClient {
                UnsafeOkHttpClient.getUnsafeOkHttpClient().build()
            }
            .build()
    }
}