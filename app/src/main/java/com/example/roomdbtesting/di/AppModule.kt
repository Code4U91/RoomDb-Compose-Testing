package com.example.roomdbtesting.di

import android.content.Context
import androidx.room.Room
import com.example.roomdbtesting.data.local.ShoppingDao
import com.example.roomdbtesting.other.BASE_URL
import com.example.roomdbtesting.other.DATABASE_NAME
import com.example.roomdbtesting.data.local.ShoppingDatabase
import com.example.roomdbtesting.data.remote.PixabayAPI
import com.example.roomdbtesting.repositories.DefaultShoppingRepository
import com.example.roomdbtesting.repositories.ShoppingRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideShoppingItemDatabase(
        @ApplicationContext context: Context
    ) = Room.databaseBuilder(context, ShoppingDatabase::class.java, DATABASE_NAME).build()

    @Singleton
    @Provides
    fun providesDefaultShoppingRepository(
        dao : ShoppingDao,
        api: PixabayAPI
    ) = DefaultShoppingRepository(dao, api) as ShoppingRepository

    @Singleton
    @Provides
    fun provideShoppingDao(
        database: ShoppingDatabase
    ) = database.getShoppingDao()

    @Singleton
    @Provides
    fun providePixabayApi(): PixabayAPI {
        return Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(BASE_URL)
            .build()
            .create(PixabayAPI::class.java)
    }
}