package com.example.learn.ui

import androidx.lifecycle.ViewModel
import com.example.learn.data.Category
import com.example.learn.data.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MyCityViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MyCityUiState())
    val uiState: StateFlow<MyCityUiState> = _uiState.asStateFlow()

    fun updateCurrentCategory(category: Category) {
        _uiState.update {
            it.copy(
                currentCategory = category,
                isShowingListPage = true
            )
        }
    }

    fun updateCurrentPlace(place: Place?) {
        _uiState.update {
            it.copy(
                currentPlace = place,
                isShowingListPage = place == null
            )
        }
    }
}

