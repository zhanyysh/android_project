package com.example.learn.data

import androidx.annotation.DrawableRes

data class Place(
    val id: Int,
    val name: String,
    val description: String,
    @DrawableRes val imageResId: Int
)

