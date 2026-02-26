package com.example.abcd.presentation.newsListing

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.abcd.R
import com.example.abcd.domain.repository.model.NewsModel
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
class NewsListingScreenUi {

    @Composable
    fun LayUi(uiState: NewsListUiState) {

        val newsList by uiState.newsList.collectAsState()
        val isLoading by uiState.isLoading.collectAsState()
        val listState = rememberLazyListState()

        LaunchedEffect(listState) {
            snapshotFlow {
                listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
            }.collectLatest { lastVisibleIndex ->
                if (lastVisibleIndex != null &&
                    lastVisibleIndex >= newsList.size - 5
                ) {
                    uiState.loadMore()
                }
            }
        }

        Scaffold(
            topBar = { NewsListingTopBar() }
        ) { paddingValues ->

            BackHandler { uiState.onBackPress() }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {

                items(newsList) { news ->
                    NewsItem(news, uiState.onNewSClick)
                }

                if (isLoading) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun NewsItem(news: NewsModel, onNewsClick: (id: Int) -> Unit) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .clickable { onNewsClick(news.id) },
            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = news.imageUrl,
                contentDescription = news.title,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                placeholder = painterResource(R.drawable.ic_android_black_24dp),
                error = painterResource(R.drawable.ic_android_black_24dp)
            )

            Column(
                modifier = Modifier.padding(start = 16.dp)
            ) {
                Text(
                    text = news.title,
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = news.description ?: "",
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }

    @Composable
    private fun NewsListingTopBar() {
        TopAppBar(
            title = {
                Text(
                    text = "Top News",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        )
    }
}