package com.example.a212611_dr_norizal_project1.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a212611_dr_norizal_project1.data.CartItem
import com.example.a212611_dr_norizal_project1.data.MenuItem
import com.example.a212611_dr_norizal_project1.data.room.CartRepository
import com.example.a212611_dr_norizal_project1.data.room.toCartItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CartViewModel(
    private val repository: CartRepository
) : ViewModel() {

    val cartItems: StateFlow<List<CartItem>> =
        repository.cartItems
            .map { list -> list.map { it.toCartItem() } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val cartTotal: StateFlow<Double> =
        cartItems
            .map { list -> list.sumOf { it.menuItem.price * it.quantity } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val cartItemCount: StateFlow<Int> =
        cartItems
            .map { list -> list.sumOf { it.quantity } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    fun addToCart(item: MenuItem) {
        viewModelScope.launch { repository.addToCart(item) }
    }

    fun removeFromCart(cartItem: CartItem) {
        viewModelScope.launch { repository.removeFromCart(cartItem.menuItem.name) }
    }
}