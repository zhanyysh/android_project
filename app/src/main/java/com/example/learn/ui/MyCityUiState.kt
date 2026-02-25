package com.example.learn.ui

import com.example.learn.data.Category
import com.example.learn.data.LocalDataProvider
import com.example.learn.data.Place

data class MyCityUiState(
    val currentCategory: Category = LocalDataProvider.defaultCategory,
    val currentPlace: Place? = null,
    val isShowingListPage: Boolean = true
)

