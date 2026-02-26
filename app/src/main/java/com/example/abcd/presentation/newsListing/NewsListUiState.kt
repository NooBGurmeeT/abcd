package com.example.abcd.presentation.newsListing

import com.example.abcd.domain.repository.model.NewsModel
import kotlinx.coroutines.flow.StateFlow

data class NewsListUiState(
    val isLoading: StateFlow<Boolean>,
    val newsList: StateFlow<List<NewsModel>>,
    val onNewSClick: (id: Int) -> Unit,
    val onRefresh: () -> Unit,
    val loadMore: () -> Unit,
    val onBackPress: () -> Unit
)
