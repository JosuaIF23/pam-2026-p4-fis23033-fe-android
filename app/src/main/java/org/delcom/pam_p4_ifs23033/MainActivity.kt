package org.delcom.pam_p4_ifs23033

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import dagger.hilt.android.AndroidEntryPoint
import org.delcom.pam_p4_ifs23033.ui.UIApp
import org.delcom.pam_p4_ifs23033.ui.theme.DelcomTheme
import org.delcom.pam_p4_ifs23033.ui.viewmodels.PlantViewModel
import org.delcom.pam_p4_ifs23033.ui.viewmodels.WatchViewModel // <-- Import WatchViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    // Inisialisasi ViewModel untuk Plants
    private val plantViewModel: PlantViewModel by viewModels()

    // Inisialisasi ViewModel untuk Watches (TAMBAHAN BARU)
    private val watchViewModel: WatchViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DelcomTheme {
                UIApp(
                    plantViewModel = plantViewModel,
                    watchViewModel = watchViewModel // <-- Kirim ke UIApp
                )
            }
        }
    }
}