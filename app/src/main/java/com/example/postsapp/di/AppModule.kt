package com.example.postsapp.di

import androidx.compose.runtime.tooling.CompositionInstance
import com.example.postsapp.retrofit.ApiService
import com.example.postsapp.retrofit.RetrofitInstance
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    // provides retrofit instance
    @Provides
    @Singleton
    fun provideRetrofitInstance() : RetrofitInstance {
        return RetrofitInstance
    }

    // provides apiService
    @Provides
    @Singleton
    fun provideApiService(retrofitInstance: RetrofitInstance) : ApiService {
        return retrofitInstance.api
    }

}