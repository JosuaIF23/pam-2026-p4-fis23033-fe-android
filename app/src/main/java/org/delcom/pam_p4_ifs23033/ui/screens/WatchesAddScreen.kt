package org.delcom.pam_p4_ifs23033.ui.screens

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs23033.R
import org.delcom.pam_p4_ifs23033.helper.*
import org.delcom.pam_p4_ifs23033.helper.ToolsHelper.toRequestBodyText
import org.delcom.pam_p4_ifs23033.ui.components.*
import org.delcom.pam_p4_ifs23033.ui.viewmodels.*

@Composable
fun WatchesAddScreen(navController: NavHostController, snackbarHost: SnackbarHostState, watchViewModel: WatchViewModel) {
    val uiStateWatch by watchViewModel.uiState.collectAsState()
    var isLoading by remember { mutableStateOf(false) }
    val context = LocalContext.current

    LaunchedEffect(Unit) { watchViewModel.uiState.value.watchAction = WatchActionUIState.Loading }

    LaunchedEffect(uiStateWatch.watchAction) {
        when (val state = uiStateWatch.watchAction) {
            is WatchActionUIState.Success -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.SUCCESS, "Berhasil ditambahkan!")
                RouteHelper.to(navController, ConstHelper.RouteNames.Watches.path, true)
            }
            is WatchActionUIState.Error -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.ERROR, state.message)
                isLoading = false
            }
            else -> {}
        }
    }

    if (isLoading) { LoadingUI(); return }

    // State Input
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var nama by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var specs by remember { mutableStateOf("") }
    var features by remember { mutableStateOf("") }
    var material by remember { mutableStateOf("") }
    var batteryLife by remember { mutableStateOf("") }

    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri -> imageUri = uri }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        TopAppBarComponent(navController = navController, title = "Tambah Jam", showBackButton = true)

        Box(modifier = Modifier.weight(1f)) {
            Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {

                // Gambar
                Box(modifier = Modifier.size(150.dp).clip(RoundedCornerShape(12.dp)).background(MaterialTheme.colorScheme.surfaceVariant).clickable { imagePicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }.align(Alignment.CenterHorizontally), contentAlignment = Alignment.Center) {
                    if (imageUri != null) AsyncImage(model = imageUri, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                    else Text("Pilih Gambar")
                }

                // 7 Form Inputs
                OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama Jam") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Harga (Contoh: Rp 5.000.000)") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = deskripsi, onValueChange = { deskripsi = it }, label = { Text("Deskripsi Singkat") }, modifier = Modifier.fillMaxWidth().height(100.dp))
                OutlinedTextField(value = specs, onValueChange = { specs = it }, label = { Text("Spesifikasi Teknis") }, modifier = Modifier.fillMaxWidth().height(100.dp))
                OutlinedTextField(value = features, onValueChange = { features = it }, label = { Text("Fitur Unggulan") }, modifier = Modifier.fillMaxWidth().height(100.dp))
                OutlinedTextField(value = material, onValueChange = { material = it }, label = { Text("Material / Bahan") }, modifier = Modifier.fillMaxWidth().height(100.dp))
                OutlinedTextField(value = batteryLife, onValueChange = { batteryLife = it }, label = { Text("Daya Tahan Baterai / Mesin") }, modifier = Modifier.fillMaxWidth().height(100.dp))
                Spacer(modifier = Modifier.height(80.dp))
            }

            FloatingActionButton(
                onClick = {
                    if (imageUri == null || nama.isEmpty() || price.isEmpty()) return@FloatingActionButton // Tambahkan alert validasi jika perlu
                    isLoading = true
                    watchViewModel.postWatch(
                        nama.toRequestBodyText(), deskripsi.toRequestBodyText(), price.toRequestBodyText(),
                        specs.toRequestBodyText(), features.toRequestBodyText(), material.toRequestBodyText(),
                        batteryLife.toRequestBodyText(), ToolsHelper.uriToMultipart(context, imageUri!!, "file")
                    )
                },
                modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
                containerColor = MaterialTheme.colorScheme.primary
            ) { Icon(Icons.Default.Save, "Simpan") }
        }
    }
}