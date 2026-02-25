package org.delcom.pam_p4_ifs23033.ui.viewmodels

import androidx.annotation.Keep
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatchData
import org.delcom.pam_p4_ifs23033.network.watches.service.IWatchRepository
import javax.inject.Inject

sealed interface WatchesUIState {
    data class Success(val data: List<ResponseWatchData>) : WatchesUIState
    data class Error(val message: String) : WatchesUIState
    object Loading : WatchesUIState
}

sealed interface WatchUIState {
    data class Success(val data: ResponseWatchData) : WatchUIState
    data class Error(val message: String) : WatchUIState
    object Loading : WatchUIState
}

sealed interface WatchActionUIState {
    data class Success(val message: String) : WatchActionUIState
    data class Error(val message: String) : WatchActionUIState
    object Loading : WatchActionUIState
}

data class UIStateWatch(
    val watches: WatchesUIState = WatchesUIState.Loading,
    var watch: WatchUIState = WatchUIState.Loading,
    var watchAction: WatchActionUIState = WatchActionUIState.Loading
)

@HiltViewModel
@Keep
class WatchViewModel @Inject constructor(
    private val repository: IWatchRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(UIStateWatch())
    val uiState = _uiState.asStateFlow()

    fun getAllWatches(search: String? = null) {
        viewModelScope.launch {
            _uiState.update { it.copy(watches = WatchesUIState.Loading) }
            _uiState.update { state ->
                val tmpState = runCatching { repository.getAllWatches(search) }.fold(
                    onSuccess = {
                        if (it.status == "success") WatchesUIState.Success(it.data!!.watches)
                        else WatchesUIState.Error(it.message)
                    },
                    onFailure = { WatchesUIState.Error(it.message ?: "Unknown error") }
                )
                state.copy(watches = tmpState)
            }
        }
    }

    fun postWatch(
        nama: RequestBody, deskripsi: RequestBody, price: RequestBody,
        specs: RequestBody, features: RequestBody, material: RequestBody,
        batteryLife: RequestBody, file: MultipartBody.Part
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(watchAction = WatchActionUIState.Loading) }
            _uiState.update { state ->
                val tmpState = runCatching {
                    repository.postWatch(nama, deskripsi, price, specs, features, material, batteryLife, file)
                }.fold(
                    onSuccess = {
                        if (it.status == "success") WatchActionUIState.Success(it.data!!.watchId)
                        else WatchActionUIState.Error(it.message)
                    },
                    onFailure = { WatchActionUIState.Error(it.message ?: "Unknown error") }
                )
                state.copy(watchAction = tmpState)
            }
        }
    }

    fun getWatchById(watchId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(watch = WatchUIState.Loading) }
            _uiState.update { state ->
                val tmpState = runCatching { repository.getWatchById(watchId) }.fold(
                    onSuccess = {
                        if (it.status == "success") WatchUIState.Success(it.data!!.watch)
                        else WatchUIState.Error(it.message)
                    },
                    onFailure = { WatchUIState.Error(it.message ?: "Unknown error") }
                )
                state.copy(watch = tmpState)
            }
        }
    }

    fun putWatch(
        watchId: String, nama: RequestBody, deskripsi: RequestBody, price: RequestBody,
        specs: RequestBody, features: RequestBody, material: RequestBody,
        batteryLife: RequestBody, file: MultipartBody.Part?
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(watchAction = WatchActionUIState.Loading) }
            _uiState.update { state ->
                val tmpState = runCatching {
                    repository.putWatch(watchId, nama, deskripsi, price, specs, features, material, batteryLife, file)
                }.fold(
                    onSuccess = {
                        if (it.status == "success") WatchActionUIState.Success(it.message)
                        else WatchActionUIState.Error(it.message)
                    },
                    onFailure = { WatchActionUIState.Error(it.message ?: "Unknown error") }
                )
                state.copy(watchAction = tmpState)
            }
        }
    }

    fun deleteWatch(watchId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(watchAction = WatchActionUIState.Loading) }
            _uiState.update { state ->
                val tmpState = runCatching { repository.deleteWatch(watchId) }.fold(
                    onSuccess = {
                        if (it.status == "success") WatchActionUIState.Success(it.message)
                        else WatchActionUIState.Error(it.message)
                    },
                    onFailure = { WatchActionUIState.Error(it.message ?: "Unknown error") }
                )
                state.copy(watchAction = tmpState)
            }
        }
    }
}