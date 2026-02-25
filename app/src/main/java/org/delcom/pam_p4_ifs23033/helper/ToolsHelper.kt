package org.delcom.pam_p4_ifs23033.helper

import android.content.Context
import android.net.Uri
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import org.delcom.pam_p4_ifs23033.BuildConfig
import java.io.File

object ToolsHelper {

    // 👇 Sudah ditambahkan parameter updatedAt untuk Plants 👇
    fun getPlantImageUrl(plantId: String, updatedAt: String = ""): String {
        return "${BuildConfig.BASE_URL_PANTS_API}plants/${plantId}/image?v=$updatedAt"
    }

    // 👇 Sudah ditambahkan parameter updatedAt untuk Watches 👇
    fun getWatchImageUrl(watchId: String, updatedAt: String = ""): String {
        return "${BuildConfig.BASE_URL_PANTS_API}watches/${watchId}/image?v=$updatedAt"
    }

    fun getProfilePhotoUrl(): String{
        // Untuk profile biasanya kita pakai timestamp saat ini jika ingin selalu refresh
        return "${BuildConfig.BASE_URL_PANTS_API}profile/photo"
    }

    fun String.toRequestBodyText(): RequestBody {
        return this.toRequestBody("text/plain".toMediaTypeOrNull())
    }

    fun uriToMultipart(
        context: Context,
        uri: Uri,
        partName: String
    ): MultipartBody.Part {
        val file = uriToFile(context, uri)

        val requestFile = file
            .asRequestBody("image/*".toMediaTypeOrNull())

        return MultipartBody.Part.createFormData(
            partName,
            file.name,
            requestFile
        )
    }

    fun uriToFile(context: Context, uri: Uri): File {
        val file = File.createTempFile("upload", ".tmp", context.cacheDir)

        context.contentResolver.openInputStream(uri)?.use { input ->
            file.outputStream().use { output ->
                input.copyTo(output)
            }
        }

        return file
    }
}