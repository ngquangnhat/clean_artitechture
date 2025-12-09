package com.fatherofapps.androidbase.data.services

import com.fatherofapps.androidbase.base.network.BaseRemoteService
import com.fatherofapps.androidbase.base.network.NetworkResult
import com.fatherofapps.androidbase.data.apis.JsonPlaceHolderAPI
import com.fatherofapps.androidbase.data.modelJson.PostDTO
import javax.inject.Inject

class JsonPlacerHolderRemoteService @Inject constructor(
    private val jsonPlaceHolderAPI: JsonPlaceHolderAPI
) : BaseRemoteService() {
    suspend fun getPosts(): NetworkResult<List<PostDTO>> {
        return callApi {
            jsonPlaceHolderAPI.getPosts()
        }
    }
}