package com.example.foodapp.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.foodapp.Repository.MainRepository
import com.example.foodapp.domain.CategoryModel

class MainViewModel: ViewModel() {
    private val repository= MainRepository()


    fun loadCategory(): LiveData<MutableList<CategoryModel>>{

        return repository.loadCategory()
    }
}