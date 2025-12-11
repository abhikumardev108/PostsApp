package com.example.postsapp.di

import android.app.Application
import dagger.hilt.android.HiltAndroidApp



@HiltAndroidApp       // initializes hilt in our app.
class PostsApp: Application()