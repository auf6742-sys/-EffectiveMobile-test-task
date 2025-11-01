package com.example.effectivemobile

import com.example.network.AppModule
import com.example.network.CourseApi
import com.example.network.NetworkModule
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [NetworkModule::class, AppModule::class])
interface AppComponent {

    fun inject(activity: MainActivity)
    fun api(): CourseApi
    fun inject(activity: FavouriteActivity)


}