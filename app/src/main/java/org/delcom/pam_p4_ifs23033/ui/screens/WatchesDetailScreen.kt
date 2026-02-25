package org.delcom.pam_p4_ifs23033.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs23033.R
import org.delcom.pam_p4_ifs23033.helper.*
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatchData
import org.delcom.pam_p4_ifs23033.ui.components.*
import org.delcom.pam_p4_ifs23033.ui.viewmodels.WatchActionUIState
import org.delcom.pam_p4_ifs23033.ui.viewmodels.WatchUIState
import org.delcom.pam_p4_ifs23033.ui.viewmodels.WatchViewModel

@Composable
fun WatchesDetailScreen(
    navController: NavHostController,
    snackbarHost: SnackbarHostState,
    watchViewModel: WatchViewModel,
    watchId: String
) {
    val uiStateWatch by watchViewModel.uiState.collectAsState()
    var isLoading by remember { mutableStateOf(false) }
    var isConfirmDelete by remember { mutableStateOf(false) }
    var watch by remember { mutableStateOf<ResponseWatchData?>(null) }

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
            }
        }
    }

    fun onDelete() {
        isLoading = true
        watchViewModel.deleteWatch(watchId)
    }

    LaunchedEffect(uiStateWatch.watchAction) {
        when (val state = uiStateWatch.watchAction) {
            is WatchActionUIState.Success -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.SUCCESS, state.message)
                RouteHelper.to(navController, ConstHelper.RouteNames.Watches.path, true)
                isLoading = false
            }
            is WatchActionUIState.Error -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.ERROR, state.message)
                isLoading = false
            }
            else -> {}
        }
    }

    if (isLoading || watch == null) {
        LoadingUI()
        return
    }

    val detailMenuItems = listOf(
        TopAppBarMenuItem(
            text = "Ubah Data", icon = Icons.Filled.Edit,
            onClick = { RouteHelper.to(navController, ConstHelper.RouteNames.WatchesEdit.path.replace("{watchId}", watch!!.id)) }
        ),
        TopAppBarMenuItem(text = "Hapus Data", icon = Icons.Filled.Delete, onClick = { isConfirmDelete = true })
    )

    Column(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.background)) {
        TopAppBarComponent(navController = navController, title = "Detail Jam", showBackButton = true, customMenuItems = detailMenuItems)

        Box(modifier = Modifier.weight(1f)) {
            WatchesDetailUI(watch = watch!!)

            BottomDialog(
                type = BottomDialogType.ERROR, show = isConfirmDelete, onDismiss = { isConfirmDelete = false },
                title = "Konfirmasi Hapus", message = "Yakin ingin menghapus jam tangan ini?",
                confirmText = "Ya, Hapus", onConfirm = { onDelete() }, cancelText = "Batal", destructiveAction = true
            )
        }
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun WatchesDetailUI(watch: ResponseWatchData) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
        Box(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp).background(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.shapes.medium), contentAlignment = Alignment.Center) {
            AsyncImage(
                // 👇 Tambahkan watch.updatedAt di sini 👇
                model = ToolsHelper.getWatchImageUrl(watch.id, watch.updatedAt),
                contentDescription = watch.nama,
                placeholder = painterResource(R.drawable.img_placeholder),
                error = painterResource(R.drawable.img_placeholder),
                modifier = Modifier.fillMaxWidth(0.8f).height(250.dp).padding(16.dp),
                contentScale = ContentScale.Fit
            )
        }

        Text(text = watch.nama, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
        Text(text = watch.price, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(24.dp))

        // Blok-blok Informasi (7 Field)
        WatchDetailCard("Deskripsi", watch.deskripsi)
        WatchDetailCard("Spesifikasi Teknis", watch.specs)
        WatchDetailCard("Fitur Utama", watch.features)
        WatchDetailCard("Material & Bahan", watch.material)
        WatchDetailCard("Baterai & Mesin", watch.batteryLife)
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun WatchDetailCard(title: String, content: String) {
    Card(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = MaterialTheme.colorScheme.outlineVariant)
            Text(text = content, style = MaterialTheme.typography.bodyMedium, lineHeight = 22.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}