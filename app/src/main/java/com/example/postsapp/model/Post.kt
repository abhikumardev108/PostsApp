package com.example.postsapp.model

import com.google.gson.annotations.SerializedName


data class Post(
    val userId: Int = 0,
    val id: Int = 0,

    @SerializedName("title")
    val title: String = "",

    @SerializedName("body")
    val description: String = ""
)