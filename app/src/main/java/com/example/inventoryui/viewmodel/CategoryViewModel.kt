package com.example.inventoryui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryui.data.repository.CategoryRepository
import com.example.inventoryui.model.Category
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoryViewModel(private val repository: CategoryRepository) : ViewModel() {
    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories = _categories.asStateFlow()

    private val _selectedCategory = MutableStateFlow<Category?>(null)
    val selectedCategory: StateFlow<Category?> = _selectedCategory

    init {
        loadCategories()
    }

    fun loadCategories() {
        viewModelScope.launch {
            try {
                _categories.value = repository.getCategories()
            } catch (e: Exception) {
                // Manejar el error
            }
        }
    }

    fun loadCategory(id: Long) {
        viewModelScope.launch {
            try {
                _selectedCategory.value = repository.getCategory(id)
            } catch (e: Exception) {
                // Manejar el error
                _selectedCategory.value = null
            }
        }
    }

    fun clearSelectedCategory() {
        _selectedCategory.value = null
    }

    fun createCategory(category: Category) {
        viewModelScope.launch {
            try {
                repository.createCategory(category)
                loadCategories()
            } catch (e: Exception) {
                // Manejar el error
            }
        }
    }

    fun deleteCategory(id: Long) {
        viewModelScope.launch {
            try {
                repository.deleteCategory(id)
                loadCategories()
            } catch (e: Exception) {
                // Manejar el error
            }
        }
    }
}