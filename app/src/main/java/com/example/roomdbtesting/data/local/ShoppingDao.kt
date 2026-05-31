package com.example.roomdbtesting.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ShoppingDao {


    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    fun insertShoppingItem(shoppingItem: ShoppingItem)

    @Delete
    fun deleteShoppingItem(shoppingItem: ShoppingItem)

    @Query("SELECT * FROM shopping_items")
    fun observeShoppingItem() : Flow<List<ShoppingItem>>

    @Query("SELECT SUM(price * amount) FROM shopping_items")
    fun getTotalAmount() : Flow<Float>
}