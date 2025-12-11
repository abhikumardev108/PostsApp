package com.example.postsapp.repository

import com.example.postsapp.model.Post
import com.example.postsapp.retrofit.ApiService
import javax.inject.Inject



// This is single source of truth.
class PostRepository @Inject constructor(private val apiService: ApiService) {


    suspend fun getData(): List<Post> {
        return apiService.getPosts()
    }


}