package com.example.roomdbtesting.repositories

import com.example.roomdbtesting.data.local.ShoppingItem
import com.example.roomdbtesting.data.remote.ImageResponse
import com.example.roomdbtesting.other.Resource
import kotlinx.coroutines.flow.Flow

interface ShoppingRepository {

    suspend fun insertShoppingItem(shoppingItem: ShoppingItem)

    suspend fun deleteShoppingItem(shoppingItem: ShoppingItem)

    fun observeAllShoppingItems() : Flow<List<ShoppingItem>>

    fun observeTotalPrice() : Flow<Float>

    suspend fun searchForImage(imageQuery: String) : Resource<ImageResponse>

}