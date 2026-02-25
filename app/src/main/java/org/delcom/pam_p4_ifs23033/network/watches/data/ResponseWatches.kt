package org.delcom.pam_p4_ifs23033.network.watches.data

import kotlinx.serialization.Serializable

@Serializable
data class ResponseWatches(
    val watches: List<ResponseWatchData>
)

@Serializable
data class ResponseWatch(
    val watch: ResponseWatchData
)

@Serializable
data class ResponseWatchAdd(
    val watchId: String
)

@Serializable
data class ResponseWatchData(
    val id: String,
    val nama: String,
    val deskripsi: String,
    val price: String,       // Field baru
    val specs: String,       // Field baru
    val features: String,    // Field baru
    val material: String,    // Field baru
    val batteryLife: String, // Field baru
    val createdAt: String,
    val updatedAt: String
)