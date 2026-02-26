package com.example.abcd.data.retrofit.dto


data class NewsDto (
    val id: Int,
    val userId:Int,
    val title:String,
    val body: String? = null,
)
