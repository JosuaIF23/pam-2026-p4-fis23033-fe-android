package org.delcom.pam_p4_ifs23033.network.watches.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23033.helper.SuspendHelper
import org.delcom.pam_p4_ifs23033.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatch
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatchAdd
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatches

class WatchRepository(private val watchApiService: WatchApiService) : IWatchRepository {

    override suspend fun getAllWatches(search: String?): ResponseMessage<ResponseWatches?> {
        return SuspendHelper.safeApiCall { watchApiService.getAllWatches(search) }
    }

    override suspend fun getWatchById(watchId: String): ResponseMessage<ResponseWatch?> {
        return SuspendHelper.safeApiCall { watchApiService.getWatchById(watchId) }
    }

    override suspend fun postWatch(
        nama: RequestBody, deskripsi: RequestBody, price: RequestBody,
        specs: RequestBody, features: RequestBody, material: RequestBody,
        batteryLife: RequestBody, file: MultipartBody.Part
    ): ResponseMessage<ResponseWatchAdd?> {
        return SuspendHelper.safeApiCall {
            watchApiService.postWatch(
                nama = nama, deskripsi = deskripsi, price = price,
                specs = specs, features = features, material = material,
                batteryLife = batteryLife, file = file
            )
        }
    }

    override suspend fun putWatch(
        watchId: String, nama: RequestBody, deskripsi: RequestBody, price: RequestBody,
        specs: RequestBody, features: RequestBody, material: RequestBody,
        batteryLife: RequestBody, file: MultipartBody.Part?
    ): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall {
            watchApiService.putWatch(
                watchId = watchId, nama = nama, deskripsi = deskripsi, price = price,
                specs = specs, features = features, material = material,
                batteryLife = batteryLife, file = file
            )
        }
    }

    override suspend fun deleteWatch(watchId: String): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall { watchApiService.deleteWatch(watchId) }
    }
}