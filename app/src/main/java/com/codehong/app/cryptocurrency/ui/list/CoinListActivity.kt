package com.codehong.app.cryptocurrency.ui.list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material.Scaffold
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CoinListActivity : ComponentActivity() {

    private val viewModel by viewModels<CoinListViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Scaffold {
                CoinListScreen(viewModel)
            }
        }
    }
}