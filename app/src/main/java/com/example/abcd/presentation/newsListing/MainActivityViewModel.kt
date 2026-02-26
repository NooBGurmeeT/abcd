package com.example.abcd.presentation.newsListing

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abcd.constants.Constants
import com.example.abcd.domain.usecase.GetNewsFeedUseCase
import com.example.abcd.domain.repository.model.NewsModel
import com.example.abcd.util.Response
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel @Inject constructor(
    private val getNewsFeedUseCase: GetNewsFeedUseCase
) : ViewModel() {

    private val _newsList = MutableStateFlow<List<NewsModel>>(emptyList())
    val newsList = _newsList.asStateFlow()

    private val _toastMessage = MutableSharedFlow<String>()
    val toastMessage: SharedFlow<String> = _toastMessage

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private var currentPage = 1
    private var isLastPage = false

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        if (_isLoading.value || isLastPage) return

        viewModelScope.launch {
            _isLoading.value = true

            when (
                val response = getNewsFeedUseCase(
                    page = currentPage,
                    limit = Constants.NewsPageLimit
                )
            ) {
                is Response.Error -> {
                    _toastMessage.emit(response.message)
                }

                is Response.Success<List<NewsModel>> -> {
                    _newsList.update { it + response.data }
                    currentPage++
                    if (response.data.isEmpty()) isLastPage = true
                }
            }

            _isLoading.value = false
        }
    }
}