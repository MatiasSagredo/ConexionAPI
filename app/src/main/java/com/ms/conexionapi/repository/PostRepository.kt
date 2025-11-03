package com.ms.conexionapi.repository

import com.ms.conexionapi.data.model.Post
import com.ms.conexionapi.data.remote.RetrofitInstance

class PostRepository {
    suspend fun getPosts(): List<Post> {
        return RetrofitInstance.api.getPosts()
    }
}