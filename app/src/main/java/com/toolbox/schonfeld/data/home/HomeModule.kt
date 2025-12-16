package com.toolbox.schonfeld.data.home

import com.toolbox.schonfeld.data.common.module.NetworkModule
import com.toolbox.schonfeld.data.home.remote.api.HomeApi
import com.toolbox.schonfeld.data.home.repository.HomeRepositoryImpl
import com.toolbox.schonfeld.domain.home.HomeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module(includes = [NetworkModule::class])
@InstallIn(SingletonComponent::class)
class HomeModule {

    @Singleton
    @Provides
    fun provideHomeApi(retrofit: Retrofit): HomeApi {
        return retrofit.create(HomeApi::class.java)
    }

    @Singleton
    @Provides
    fun provideHomeRepository(api: HomeApi): HomeRepository {
        return HomeRepositoryImpl(api)
    }
}