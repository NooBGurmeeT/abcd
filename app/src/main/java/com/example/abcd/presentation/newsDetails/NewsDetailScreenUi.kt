package com.example.abcd.presentation.newsDetails

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.abcd.R
import com.example.abcd.domain.repository.model.NewsModel
import kotlinx.coroutines.flow.StateFlow

class NewsDetailScreenUi {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun LayUI(
        newsModel: StateFlow<NewsModel?>,
        isLoading: StateFlow<Boolean>,
        onBackPressed: () -> Unit,
    ) {

        val news = newsModel.collectAsState().value
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = news?.title ?: "Please wait",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackPressed) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->


            BackHandler {
                onBackPressed()
            }

            if (isLoading.value) {
                Box(modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)) {
                    CircularProgressIndicator()
                }
            } else {
                Column(
                    modifier = Modifier
                        .padding(paddingValues)
                        .fillMaxSize()

                ) {
                    AsyncImage(
                        model = news?.imageUrl,
                        contentDescription = news?.title,
                        modifier = Modifier
                            .size(100.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        placeholder = painterResource(R.drawable.ic_android_black_24dp),
                        error = painterResource(R.drawable.ic_android_black_24dp),
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = news?.description ?: "",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

        }
    }
}