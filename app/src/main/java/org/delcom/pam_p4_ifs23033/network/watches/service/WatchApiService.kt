package org.delcom.pam_p4_ifs23033.network.watches.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23033.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatch
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatchAdd
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatches
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface WatchApiService {
    // Ambil semua data jam tangan
    @GET("watches")
    suspend fun getAllWatches(
        @Query("search") search: String? = null
    ): ResponseMessage<ResponseWatches?>

    // Ambil data jam tangan berdasarkan ID
    @GET("watches/{watchId}")
    suspend fun getWatchById(
        @Path("watchId") watchId: String
    ): ResponseMessage<ResponseWatch?>

    // Tambah data jam tangan
    @Multipart
    @POST("watches")
    suspend fun postWatch(
        @Part("nama") nama: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("price") price: RequestBody,
        @Part("specs") specs: RequestBody,
        @Part("features") features: RequestBody,
        @Part("material") material: RequestBody,
        @Part("batteryLife") batteryLife: RequestBody,
        @Part file: MultipartBody.Part
    ): ResponseMessage<ResponseWatchAdd?>

    // Ubah data jam tangan
    @Multipart
    @PUT("watches/{watchId}")
    suspend fun putWatch(
        @Path("watchId") watchId: String,
        @Part("nama") nama: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("price") price: RequestBody,
        @Part("specs") specs: RequestBody,
        @Part("features") features: RequestBody,
        @Part("material") material: RequestBody,
        @Part("batteryLife") batteryLife: RequestBody,
        @Part file: MultipartBody.Part? = null
    ): ResponseMessage<String?>

    // Hapus data jam tangan
    @DELETE("watches/{watchId}")
    suspend fun deleteWatch(
        @Path("watchId") watchId: String
    ): ResponseMessage<String?>
}