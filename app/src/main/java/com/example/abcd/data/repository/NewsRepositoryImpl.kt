package com.example.abcd.data.repository

import com.example.abcd.data.mapper.toDomainModel
import com.example.abcd.data.retrofit.ApiService
import com.example.abcd.domain.repository.NewsRepository
import com.example.abcd.domain.repository.model.NewsModel
import com.example.abcd.util.Response
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : NewsRepository{
    override suspend fun getNewsList(
        page: Int,
        limit: Int
    ): Response<List<NewsModel>> {
        return try {
            val data = apiService.getNewsPost(page = page, limit = limit).map {
                it.toDomainModel()
            }
             Response.Success(data)
        } catch (e:Exception){
            Response.Error("failed to fetch news list from api", e)
        }
    }

    override suspend fun getNewsDetail(id: Int): Response<NewsModel> {
        return try {
            val data = apiService.getNewsDetail(id = id).toDomainModel()
            Response.Success(data)
        } catch (e:Exception){
            Response.Error("failed to fetch news detail from api", e)
        }
    }


}