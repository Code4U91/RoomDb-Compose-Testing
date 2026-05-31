package com.example.roomdbtesting.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("shopping_items")
data class ShoppingItem(

    @PrimaryKey(autoGenerate = true) val id: Int,

    val amount: Int,
    val price: Float,
    val itemName: String,
    val imageUrl: String

)