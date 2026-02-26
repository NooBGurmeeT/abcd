package com.example.abcd.domain.usecase

import com.example.abcd.domain.repository.NewsRepository
import com.example.abcd.domain.repository.model.NewsModel
import com.example.abcd.util.Response
import javax.inject.Inject

class GetNewsDetailUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(id: Int): Response<NewsModel> {
        return repository.getNewsDetail(id)
    }
}