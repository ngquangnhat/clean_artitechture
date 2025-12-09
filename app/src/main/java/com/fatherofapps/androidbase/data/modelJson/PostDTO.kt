package com.fatherofapps.androidbase.data.modelJson

import com.fatherofapps.androidbase.data.models.Post

data class PostDTO(
    val userId: String,
    val id: String,
    val title: String,
    val body: String
) {
    fun toPost(): Post {
        return Post(
            userId = userId,
            id = id,
            title = title,
            body = body
        )
    }
}
