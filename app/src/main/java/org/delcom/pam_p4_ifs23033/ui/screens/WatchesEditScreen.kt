package org.delcom.pam_p4_ifs23033.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import okhttp3.MultipartBody
import org.delcom.pam_p4_ifs23033.R
import org.delcom.pam_p4_ifs23033.helper.*
import org.delcom.pam_p4_ifs23033.helper.ToolsHelper.toRequestBodyText
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatchData
import org.delcom.pam_p4_ifs23033.ui.components.*
import org.delcom.pam_p4_ifs23033.ui.viewmodels.*

@Composable
fun WatchesEditScreen(
    navController: NavHostController,
    snackbarHost: SnackbarHostState,
    watchViewModel: WatchViewModel,
    watchId: String
) {
    val uiStateWatch by watchViewModel.uiState.collectAsState()
    var isLoading by remember { mutableStateOf(false) }
    var watch by remember { mutableStateOf<ResponseWatchData?>(null) }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        isLoading = true
        watchViewModel.uiState.value.watchAction = WatchActionUIState.Loading
        watchViewModel.uiState.value.watch = WatchUIState.Loading
        watchViewModel.getWatchById(watchId)
    }

    LaunchedEffect(uiStateWatch.watch) {
        if (uiStateWatch.watch !is WatchUIState.Loading) {
            if (uiStateWatch.watch is WatchUIState.Success) {
                watch = (uiStateWatch.watch as WatchUIState.Success).data
                isLoading = false
            } else {
                RouteHelper.back(navController)
                isLoading = false
            }
        }
    }

    LaunchedEffect(uiStateWatch.watchAction) {
        when (val state = uiStateWatch.watchAction) {
            is WatchActionUIState.Success -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.SUCCESS, state.message)
                RouteHelper.to(navController, ConstHelper.RouteNames.WatchesDetail.path.replace("{watchId}", watchId), true, ConstHelper.RouteNames.WatchesDetail.path.replace("{watchId}", watchId))
                isLoading = false
            }
            is WatchActionUIState.Error -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.ERROR, state.message)
                isLoading = false
            }
            else -> {}
        }
    }

    if (isLoading || watch == null) { LoadingUI(); return }

    // State form (ambil nilai lama)
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var nama by remember { mutableStateOf(watch!!.nama) }
    var deskripsi by remember { mutableStateOf(watch!!.deskripsi) }
    var price by remember { mutableStateOf(watch!!.price) }
    var specs by remember { mutableStateOf(watch!!.specs) }
    var features by remember { mutableStateOf(watch!!.features) }
    var material by remember { mutableStateOf(watch!!.material) }
    var batteryLife by remember { mutableStateOf(watch!!.batteryLife) }

    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri -> imageUri = uri }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        TopAppBarComponent(navController = navController, title = "Edit Jam", showBackButton = true)

        Box(modifier = Modifier.weight(1f)) {
            Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {

                Box(modifier = Modifier.size(150.dp).clip(RoundedCornerShape(12.dp)).background(MaterialTheme.colorScheme.surfaceVariant).clickable { imagePicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }.align(Alignment.CenterHorizontally), contentAlignment = Alignment.Center) {
                    if (imageUri != null) {
                        AsyncImage(model = imageUri, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                    } else {
                        // 👇 UBAH BARIS INI 👇
                        AsyncImage(model = ToolsHelper.getWatchImageUrl(watch!!.id, watch!!.updatedAt), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                    }
                }

                // 7 Form Inputs
                OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama Jam") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Harga") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = deskripsi, onValueChange = { deskripsi = it }, label = { Text("Deskripsi") }, modifier = Modifier.fillMaxWidth().height(100.dp))
                OutlinedTextField(value = specs, onValueChange = { specs = it }, label = { Text("Spesifikasi") }, modifier = Modifier.fillMaxWidth().height(100.dp))
                OutlinedTextField(value = features, onValueChange = { features = it }, label = { Text("Fitur") }, modifier = Modifier.fillMaxWidth().height(100.dp))
                OutlinedTextField(value = material, onValueChange = { material = it }, label = { Text("Material") }, modifier = Modifier.fillMaxWidth().height(100.dp))
                OutlinedTextField(value = batteryLife, onValueChange = { batteryLife = it }, label = { Text("Baterai & Mesin") }, modifier = Modifier.fillMaxWidth().height(100.dp))
                Spacer(modifier = Modifier.height(80.dp))
            }

            FloatingActionButton(
                onClick = {
                    if (nama.isEmpty() || price.isEmpty()) return@FloatingActionButton
                    isLoading = true
                    val filePart: MultipartBody.Part? = imageUri?.let { ToolsHelper.uriToMultipart(context, it, "file") }
                    watchViewModel.putWatch(
                        watchId, nama.toRequestBodyText(), deskripsi.toRequestBodyText(), price.toRequestBodyText(),
                        specs.toRequestBodyText(), features.toRequestBodyText(), material.toRequestBodyText(), batteryLife.toRequestBodyText(), filePart
                    )
                },
                modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp), containerColor = MaterialTheme.colorScheme.primary
            ) { Icon(Icons.Default.Save, "Update") }
        }
    }
}