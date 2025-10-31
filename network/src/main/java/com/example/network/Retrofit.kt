package com.example.network

import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module

class NetworkModule {

private val baseURL = "https://drive.usercontent.google.com/"
    @Provides
    @Singleton
fun retrofit(): Retrofit {
    return Retrofit.Builder()
        .baseUrl(baseURL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()



}
    @Provides
    @Singleton
    fun retrofitApi(retrofit: Retrofit): CourseApi {
       return retrofit.create(CourseApi::class.java)
    }

}