package com.example.abcd.presentation.newsDetails

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.abcd.R
import com.example.abcd.ui.theme.AbcdTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class NewsDetailAcitvity : ComponentActivity() {
    private val viewModel: NewsDetailViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        handleIntent()
        setContent {
            AbcdTheme {
                NewsDetailScreenUi().LayUI(
                    newsModel = viewModel.newsDetail,
                    isLoading = viewModel.isLoading,
                    onBackPressed = { finish() }
                )
            }
        }

    }

    private fun handleIntent() {
        viewModel.id = intent.getIntExtra("id", -1)
        viewModel.getNewsDetail()
    }
}