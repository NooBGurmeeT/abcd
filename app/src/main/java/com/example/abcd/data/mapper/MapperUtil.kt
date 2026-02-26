package com.example.abcd.data.mapper

import com.example.abcd.data.retrofit.dto.NewsDto
import com.example.abcd.domain.repository.model.NewsModel

fun NewsDto.toDomainModel(): NewsModel {
    return NewsModel(
        id = this.id,
        userId = this.userId,
        title = this.title,
        description = this.body
    )

}