package com.fatherofapps.androidbase.data.apis

import com.fatherofapps.androidbase.data.modelJson.PostDTO
import retrofit2.Response
import retrofit2.http.GET

interface JsonPlaceHolderAPI {
    @GET("posts")
    suspend fun getPosts(): Response<List<PostDTO>>

}