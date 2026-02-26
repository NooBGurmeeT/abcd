package com.example.abcd.domain.repository.model

data class NewsModel(
    val id: Int,
    val userId:Int,
    val title:String,
    val description: String? = null,
    val imageUrl: String = "https://picsum.photos/200/300"
)