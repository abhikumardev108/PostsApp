package com.example.postsapp.retrofit

import com.example.postsapp.model.Post
import retrofit2.http.GET

interface ApiService {

    // https://jsonplaceholder.typicode.com/posts

    @GET("posts")
    suspend fun getPosts(): List<Post>


}