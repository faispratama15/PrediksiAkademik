
package com.example.prediksiakademik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.prediksiakademik.ui.screens.AboutScreen
import com.example.prediksiakademik.ui.screens.HistoryScreen
import com.example.prediksiakademik.ui.screens.HomeScreen
import com.example.prediksiakademik.ui.screens.PredictionScreen
import com.example.prediksiakademik.ui.theme.*

enum class AppTab {
    HOME,
    PREDICTION,
    HISTORY,
    ABOUT
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PrediksiAkademikTheme {

                var selectedTab by rememberSaveable {
                    mutableStateOf(AppTab.HOME)
                }

                // Tombol kembali menuju Beranda
                BackHandler(
                    enabled = selectedTab != AppTab.HOME
                ) {
                    selectedTab = AppTab.HOME
                }

                Scaffold(
                    bottomBar = {
                        NavigationBar(
                            containerColor = LavenderCard,
                            contentColor = TextDark,
                            tonalElevation = 0.dp
                        ) {

                            NavigationBarItem(
                                selected = selectedTab == AppTab.HOME,
                                onClick = {
                                    selectedTab = AppTab.HOME
                                },
                                icon = {
                                    Text("⌂")
                                },
                                label = {
                                    Text("Beranda")
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = PurpleDark,
                                    selectedTextColor = PurpleDark,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary,
                                    indicatorColor = Color(0xFFDCE3D5)
                                )
                            )

                            NavigationBarItem(
                                selected = selectedTab == AppTab.PREDICTION,
                                onClick = {
                                    selectedTab = AppTab.PREDICTION
                                },
                                icon = {
                                    Text("◎")
                                },
                                label = {
                                    Text("Prediksi")
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = PurpleDark,
                                    selectedTextColor = PurpleDark,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary,
                                    indicatorColor = Color(0xFFDCE3D5)
                                )
                            )

                            NavigationBarItem(
                                selected = selectedTab == AppTab.HISTORY,
                                onClick = {
                                    selectedTab = AppTab.HISTORY
                                },
                                icon = {
                                    Text("◷")
                                },
                                label = {
                                    Text("Riwayat")
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = PurpleDark,
                                    selectedTextColor = PurpleDark,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary,
                                    indicatorColor = Color(0xFFDCE3D5)
                                )
                            )

                            NavigationBarItem(
                                selected = selectedTab == AppTab.ABOUT,
                                onClick = {
                                    selectedTab = AppTab.ABOUT
                                },
                                icon = {
                                    Text("ⓘ")
                                },
                                label = {
                                    Text("Tentang")
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = PurpleDark,
                                    selectedTextColor = PurpleDark,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary,
                                    indicatorColor = Color(0xFFDCE3D5)
                                )
                            )
                        }
                    }
                ) { innerPadding ->

                    Surface(
                        modifier = Modifier.padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        when (selectedTab) {

                            AppTab.HOME -> {
                                HomeScreen(
                                    onStartPrediction = {
                                        selectedTab = AppTab.PREDICTION
                                    },
                                    onOpenHistory = {
                                        selectedTab = AppTab.HISTORY
                                    }
                                )
                            }

                            AppTab.PREDICTION -> {
                                PredictionScreen()
                            }

                            AppTab.HISTORY -> {
                                HistoryScreen()
                            }

                            AppTab.ABOUT -> {
                                AboutScreen()
                            }
                        }
                    }
                }
            }
        }
    }
}
