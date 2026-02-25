package org.delcom.pam_p4_ifs23033.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs23033.R
import org.delcom.pam_p4_ifs23033.helper.ConstHelper
import org.delcom.pam_p4_ifs23033.helper.RouteHelper
import org.delcom.pam_p4_ifs23033.helper.ToolsHelper
import org.delcom.pam_p4_ifs23033.network.watches.data.ResponseWatchData
import org.delcom.pam_p4_ifs23033.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23033.ui.components.LoadingUI
import org.delcom.pam_p4_ifs23033.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs23033.ui.viewmodels.WatchViewModel
import org.delcom.pam_p4_ifs23033.ui.viewmodels.WatchesUIState

@Composable
fun WatchesScreen(navController: NavHostController, watchViewModel: WatchViewModel) {
    val uiStateWatch by watchViewModel.uiState.collectAsState()
    var isLoading by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf(TextFieldValue("")) }
    var watches by remember { mutableStateOf<List<ResponseWatchData>>(emptyList()) }

    fun fetchWatchesData() {
        isLoading = true
        watchViewModel.getAllWatches(searchQuery.text)
    }

    LaunchedEffect(Unit) { fetchWatchesData() }

    LaunchedEffect(uiStateWatch.watches) {
        if (uiStateWatch.watches !is WatchesUIState.Loading) {
            isLoading = false
            watches = if (uiStateWatch.watches is WatchesUIState.Success) {
                (uiStateWatch.watches as WatchesUIState.Success).data
            } else emptyList()
        }
    }

    if (isLoading) { LoadingUI(); return }

    Column(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.background)) {
        TopAppBarComponent(
            navController = navController, title = "Collection", showBackButton = false,
            withSearch = true, searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it }, onSearchAction = { fetchWatchesData() }
        )
        Box(modifier = Modifier.weight(1f)) {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                items(watches) { watch ->
                    WatchItem(watch) { RouteHelper.to(navController, "watches/${watch.id}") }
                }
            }
            if (watches.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Belum ada koleksi jam.", style = MaterialTheme.typography.bodyLarge)
                }
            }
            FloatingActionButton(
                onClick = { RouteHelper.to(navController, ConstHelper.RouteNames.WatchesAdd.path) },
                modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
                containerColor = MaterialTheme.colorScheme.primary
            ) { Icon(Icons.Default.Add, "Tambah Jam", tint = MaterialTheme.colorScheme.onPrimary) }
        }
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun WatchItem(watch: ResponseWatchData, onOpen: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp).clickable { onOpen() },
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                // 👇 Tambahkan watch.updatedAt di sini 👇
                model = ToolsHelper.getWatchImageUrl(watch.id, watch.updatedAt),
                contentDescription = watch.nama,
                placeholder = painterResource(R.drawable.img_placeholder),
                error = painterResource(R.drawable.img_placeholder),
                modifier = Modifier.size(80.dp).clip(MaterialTheme.shapes.small).background(MaterialTheme.colorScheme.surfaceVariant),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(watch.nama, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(watch.price, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Text(watch.deskripsi, style = MaterialTheme.typography.bodySmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}