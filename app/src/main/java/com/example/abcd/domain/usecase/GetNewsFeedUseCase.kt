package com.example.abcd.domain.usecase

import com.example.abcd.domain.repository.NewsRepository
import com.example.abcd.domain.repository.model.NewsModel
import com.example.abcd.util.Response
import javax.inject.Inject

class GetNewsFeedUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(
        page:Int,
        limit:Int
    ): Response<List<NewsModel>> {
        return repository.getNewsList(page, limit)
    }
}