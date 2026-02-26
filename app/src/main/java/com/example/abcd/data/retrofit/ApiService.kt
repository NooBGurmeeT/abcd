package com.example.abcd.data.retrofit


import com.example.abcd.data.retrofit.dto.NewsDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("posts")
    suspend fun getNewsPost(
        @Query("page") page: Int,
        @Query("limit") limit: Int,
    ): List<NewsDto>

    @GET("posts/{id}")
    suspend fun getNewsDetail(
        @Path("id") id: Int
    ): NewsDto
}