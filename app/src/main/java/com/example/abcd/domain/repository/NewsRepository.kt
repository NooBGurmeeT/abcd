package com.example.abcd.domain.repository

import com.example.abcd.domain.repository.model.NewsModel
import com.example.abcd.util.Response

interface NewsRepository {

    suspend fun getNewsList(page:Int, limit:Int): Response<List<NewsModel>>

    suspend fun getNewsDetail(id:Int): Response<NewsModel>
}