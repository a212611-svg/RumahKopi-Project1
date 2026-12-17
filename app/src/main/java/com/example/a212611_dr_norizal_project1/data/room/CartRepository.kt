package com.example.a212611_dr_norizal_project1.data.room

import com.example.a212611_dr_norizal_project1.data.MenuItem
import kotlinx.coroutines.flow.Flow

class CartRepository(private val dao: CartDao) {

    val cartItems: Flow<List<CartEntity>> = dao.getAll()

    suspend fun addToCart(item: MenuItem) {
        val existing = dao.getByName(item.name)
        if (existing != null) {
            dao.update(existing.copy(quantity = existing.quantity + 1))
        } else {
            dao.insert(
                CartEntity(
                    name = item.name,
                    description = item.description,
                    price = item.price,
                    imageRes = item.imageRes,
                    quantity = 1
                )
            )
        }
    }

    suspend fun removeFromCart(name: String) {
        val existing = dao.getByName(name) ?: return
        if (existing.quantity > 1) {
            dao.update(existing.copy(quantity = existing.quantity - 1))
        } else {
            dao.delete(existing)
        }
    }
}