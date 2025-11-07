package com.example.inventoryui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryui.data.repository.CategoryRepository
import com.example.inventoryui.model.Category
import es.dmoral.toasty.Toasty
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoryViewModel(private val repository: CategoryRepository, private val context: Context) : ViewModel() {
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
                Toasty.error(context, "Error al cargar categorías: ${e.message}").show()
            }
        }
    }

    fun loadCategory(id: Long) {
        viewModelScope.launch {
            try {
                _selectedCategory.value = repository.getCategory(id)
            } catch (e: Exception) {
                Toasty.error(context, "Error al cargar categoría: ${e.message}").show()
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
                Toasty.success(context, "Categoría creada con éxito").show()
            } catch (e: Exception) {
                Toasty.error(context, "Error al crear categoría: ${e.message}").show()
            }
        }
    }

    fun deleteCategory(id: Long) {
        viewModelScope.launch {
            try {
                repository.deleteCategory(id)
                loadCategories()
                Toasty.success(context, "Categoría eliminada con éxito").show()
            } catch (e: Exception) {
                Toasty.error(context, "Error al eliminar categoría: ${e.message}").show()
            }
        }
    }
}