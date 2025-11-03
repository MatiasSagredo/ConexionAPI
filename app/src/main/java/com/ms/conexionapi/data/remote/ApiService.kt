package com.ms.conexionapi.data.remote

import com.ms.conexionapi.data.model.Post
import retrofit2.http.GET

interface ApiService {
    @GET("/posts")
    suspend fun getPosts(): List<Post>
}