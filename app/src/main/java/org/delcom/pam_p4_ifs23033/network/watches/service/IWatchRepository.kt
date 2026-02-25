package org.delcom.pam_p4_ifs23033.network.watches.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23033.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatch
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatchAdd
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatches

interface IWatchRepository {
    suspend fun getAllWatches(search: String? = null): ResponseMessage<ResponseWatches?>

    suspend fun getWatchById(watchId: String): ResponseMessage<ResponseWatch?>

    suspend fun postWatch(
        nama: RequestBody, deskripsi: RequestBody, price: RequestBody,
        specs: RequestBody, features: RequestBody, material: RequestBody,
        batteryLife: RequestBody, file: MultipartBody.Part
    ): ResponseMessage<ResponseWatchAdd?>

    suspend fun putWatch(
        watchId: String, nama: RequestBody, deskripsi: RequestBody, price: RequestBody,
        specs: RequestBody, features: RequestBody, material: RequestBody,
        batteryLife: RequestBody, file: MultipartBody.Part? = null
    ): ResponseMessage<String?>

    suspend fun deleteWatch(watchId: String): ResponseMessage<String?>
}