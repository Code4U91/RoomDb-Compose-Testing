package com.example.roomdbtesting.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomdbtesting.data.local.ShoppingItem
import com.example.roomdbtesting.data.remote.ImageResponse
import com.example.roomdbtesting.other.Event
import com.example.roomdbtesting.other.MAX_NAME_LENGTH
import com.example.roomdbtesting.other.MAX_PRICE_LENGTH
import com.example.roomdbtesting.other.Resource
import com.example.roomdbtesting.repositories.ShoppingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ShoppingViewModel @Inject constructor(
    private val repository: ShoppingRepository
) : ViewModel() {

    val shoppingItems = repository.observeAllShoppingItems()
    val totalPrice = repository.observeTotalPrice()

    private val _images = MutableStateFlow<Event<Resource<ImageResponse>>?>(null)
    val images = _images.asStateFlow()


    private val _currentImageUrl = MutableStateFlow("")
    val currentImageUrl = _currentImageUrl.asStateFlow()


    private val _insertShoppingItemsStatus = MutableStateFlow<Event<Resource<ShoppingItem>>?>(null)
    val insertShoppingItemsStatus = _insertShoppingItemsStatus.asStateFlow()


    fun setCurImageUrl(url : String){
        _currentImageUrl.value = url
    }

    fun deleteShoppingItem(shoppingItem: ShoppingItem) = viewModelScope.launch {
        repository.deleteShoppingItem(shoppingItem)
    }

    fun insertShoppingItemIntoDb(shoppingItem: ShoppingItem) = viewModelScope.launch {
        repository.insertShoppingItem(shoppingItem)
    }

    fun insertShoppingItem(name : String, amountString : String, priceString : String){

        if(name.isEmpty() || amountString.isEmpty() || priceString.isEmpty()){

            _insertShoppingItemsStatus.value = Event(Resource.error("The fields must not be empty", null))
            return
        }

        if(name.length > MAX_NAME_LENGTH){

            _insertShoppingItemsStatus.value = Event(Resource.error("The name of the item must not exceed $MAX_NAME_LENGTH characters", null))
            return
        }

        if(priceString.length > MAX_PRICE_LENGTH){

            _insertShoppingItemsStatus.value = Event(Resource.error("The price of the item must not exceed $MAX_PRICE_LENGTH characters", null))
            return
        }

        val amount = try {
            amountString.toInt()
        } catch (e : Exception){
            _insertShoppingItemsStatus.value = Event(Resource.error("Please enter a valid amount", null))
            return
        }

        val shoppingItem = ShoppingItem(
            0,
            amount = amount,
            price = priceString.toFloat(),
            itemName = name,
            imageUrl = _currentImageUrl.value,
        )
           // ShoppingItem(name, amount, priceString.toFloat(), _currentImageUrl.value)

        insertShoppingItemIntoDb(shoppingItem)
        setCurImageUrl("") // test

       // _insertShoppingItemsStatus.emit(Event(Resource.success(shoppingItem)))
        _insertShoppingItemsStatus.value = Event(Resource.success(shoppingItem))

    }

    fun searchForImage(imageQuery: String){

        if(imageQuery.isEmpty()){
            return
        }

        _images.value = Event(Resource.loading(null))

        viewModelScope.launch {

            val response = repository.searchForImage(imageQuery)

            _images.value = Event(response)
        }

    }

}