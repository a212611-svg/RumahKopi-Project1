package com.example.a212611_dr_norizal_project1.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.a212611_dr_norizal_project1.data.CartItem
import com.example.a212611_dr_norizal_project1.data.MenuItem

@Entity(tableName = "cart_items")
data class CartEntity(
    @PrimaryKey val name: String,
    val description: String,
    val price: Double,
    val imageRes: Int,
    val quantity: Int = 0
)

// Database -> UI
fun CartEntity.toCartItem() = CartItem(
    menuItem = MenuItem(name, description, price, imageRes),
    quantity = quantity
)