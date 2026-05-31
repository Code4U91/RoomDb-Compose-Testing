package com.example.roomdbtesting.repositories

import com.example.roomdbtesting.data.local.ShoppingDao
import com.example.roomdbtesting.data.local.ShoppingItem
import com.example.roomdbtesting.data.remote.ImageResponse
import com.example.roomdbtesting.data.remote.PixabayAPI
import com.example.roomdbtesting.other.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class DefaultShoppingRepository @Inject constructor(
    private val shoppingDao: ShoppingDao,
    private val pixabayAPI: PixabayAPI
) : ShoppingRepository {

    override suspend fun insertShoppingItem(shoppingItem: ShoppingItem) {
        shoppingDao.insertShoppingItem(shoppingItem)
    }

    override suspend fun deleteShoppingItem(shoppingItem: ShoppingItem) {
        shoppingDao.deleteShoppingItem(shoppingItem)
    }

    override fun observeAllShoppingItems(): Flow<List<ShoppingItem>> {

        return shoppingDao.observeShoppingItem()
    }

    override fun observeTotalPrice(): Flow<Float> {
        return shoppingDao.getTotalAmount()
    }

    override suspend fun searchForImage(imageQuery: String): Resource<ImageResponse> {

        return try {

            val response = pixabayAPI.searchForImage(imageQuery)

            if (response.isSuccessful) {
                response.body()?.let {
                    return@let Resource.success(it)
                } ?: Resource.error("An unknown error occurred", null)
            } else {
                Resource.error("An unknown error occurred", null)
            }
        } catch (e: Exception) {

            Resource.error(
                "Couldn't reach server. Check your internet connection.",
                null
            )
        }
    }
}