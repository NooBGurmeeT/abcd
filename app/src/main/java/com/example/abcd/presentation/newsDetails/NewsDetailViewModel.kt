package com.example.abcd.presentation.newsDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abcd.domain.repository.model.NewsModel
import com.example.abcd.domain.usecase.GetNewsDetailUseCase
import com.example.abcd.util.Response
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class NewsDetailViewModel @Inject constructor(
    private val getNewsDetailUseCase: GetNewsDetailUseCase
) : ViewModel() {

    private val _newsDetail = MutableStateFlow<NewsModel?>(null)
    val newsDetail = _newsDetail.asStateFlow()

    private val _toastMessage = MutableSharedFlow<String>()
    val toastMessage: SharedFlow<String> = _toastMessage

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    var id: Int = -1


    fun getNewsDetail() {
        viewModelScope.launch(Dispatchers.IO) {
            try {


                _isLoading.emit(true)
                if (id == -1) {
                    _toastMessage.emit("Invalid news id")
                    return@launch
                }

                when (val response = getNewsDetailUseCase(id)) {
                    is Response.Error -> {
                        _toastMessage.emit(response.message)
                    }

                    is Response.Success<NewsModel> -> {
                        withContext(Dispatchers.Main.immediate) {
                            _newsDetail.update {  (response.data)}
                        }
                    }
                }
                _isLoading.emit(false)
            } catch (e: Exception) {
                _toastMessage.emit("Something went wrong")
                _isLoading.emit(false)
            }
        }
    }
}