package com.example.bakeryapp2

import androidx.lifecycle.ViewModel
import com.example.bakeryapp2.model.Items
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CartViewModel : ViewModel(){
    private val _cartItems= MutableStateFlow<List<Items>>(emptyList())
val cartItems: StateFlow<List<Items>> = _cartItems
fun addToCart(item: Items){
    _cartItems.value = _cartItems.value + item
}}


//private fun getBakeryPhotos() {
//    viewModelScope.launch {
//        val listResult = BakeryApi.retrofitService.getPhotos()
//        mars
//    }
//}