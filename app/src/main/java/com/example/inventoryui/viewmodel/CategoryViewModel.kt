package com.example.inventoryui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryui.data.SessionManager
import com.example.inventoryui.data.repository.CategoryRepository
import com.example.inventoryui.model.Category
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoryViewModel(private val appContext: Context) : ViewModel() {
    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories = _categories.asStateFlow()

    private var token: String? = null

    init {
        viewModelScope.launch {
            SessionManager.getToken(appContext).collect {
                token = it
                if (!token.isNullOrEmpty()) {
                    loadCategories()
                }
            }
        }
    }

    fun loadCategories() {
        viewModelScope.launch {
            token?.let {
                try {
                    val result = CategoryRepository.getAllCategories(it)
                    _categories.value = result
                } catch (e: Exception) {
                    // Manejar el error
                }
            }
        }
    }

    fun createCategory(name: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            token?.let {
                try {
                    CategoryRepository.createCategory(it, Category(name = name))
                    loadCategories()
                    onSuccess()
                } catch (e: Exception) {
                    // Manejar el error
                }
            }
        }
    }

    fun deleteCategory(id: Int, onSuccess: () -> Unit) {
        viewModelScope.launch {
            token?.let {
                try {
                    CategoryRepository.deleteCategory(it, id)
                    loadCategories()
                    onSuccess()
                } catch (e: Exception) {
                    // Manejar el error
                }
            }
        }
    }
}