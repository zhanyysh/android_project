package com.example.learn.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.learn.data.LocalDataProvider
import androidx.compose.ui.unit.dp

enum class MyCityScreen {
    CategoryList,
    RecommendationList,
    Detail
}

enum class MyCityContentType {
    ListOnly,
    ListAndDetail
}

enum class MyCityNavigationType {
    BottomNavigation,
    NavigationRail,
    PermanentNavigationDrawer
}

@Composable
fun MyCityApp(
    windowSize: WindowWidthSizeClass,
    viewModel: MyCityViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    val contentType = when (windowSize) {
        WindowWidthSizeClass.Expanded -> MyCityContentType.ListAndDetail
        WindowWidthSizeClass.Medium -> MyCityContentType.ListAndDetail
        else -> MyCityContentType.ListOnly
    }

    val navigationType = when (windowSize) {
        WindowWidthSizeClass.Expanded -> MyCityNavigationType.PermanentNavigationDrawer
        WindowWidthSizeClass.Medium -> MyCityNavigationType.NavigationRail
        else -> MyCityNavigationType.BottomNavigation
    }

    when (contentType) {
        MyCityContentType.ListAndDetail -> {
            MyCityAppExpanded(
                uiState = uiState,
                viewModel = viewModel,
                navigationType = navigationType
            )
        }
        MyCityContentType.ListOnly -> {
            MyCityAppCompact(
                uiState = uiState,
                viewModel = viewModel
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityAppCompact(
    uiState: MyCityUiState,
    viewModel: MyCityViewModel
) {
    // Determine current screen based on state
    // If we have a place selected, show Detail
    // If we have a valid category (-1 is default invalid) but no place, show List
    // Otherwise show Categories
    val currentScreen = when {
        uiState.currentPlace != null -> MyCityScreen.Detail
        uiState.currentCategory.id != -1 -> MyCityScreen.RecommendationList
        else -> MyCityScreen.CategoryList
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (currentScreen) {
                            MyCityScreen.CategoryList -> "Рим"
                            MyCityScreen.RecommendationList -> uiState.currentCategory.name
                            MyCityScreen.Detail -> uiState.currentPlace?.name ?: ""
                        }
                    )
                },
                navigationIcon = {
                    if (currentScreen != MyCityScreen.CategoryList) {
                        IconButton(onClick = {
                            if (currentScreen == MyCityScreen.Detail) {
                                viewModel.updateCurrentPlace(null)
                            } else {
                                viewModel.updateCurrentCategory(LocalDataProvider.defaultCategory)
                            }
                        }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors()
            )
        }
    ) { innerPadding ->

        if (currentScreen != MyCityScreen.CategoryList) {
            BackHandler {
                if (currentScreen == MyCityScreen.Detail) {
                    viewModel.updateCurrentPlace(null)
                } else {
                    viewModel.updateCurrentCategory(LocalDataProvider.defaultCategory)
                }
            }
        }

        when (currentScreen) {
            MyCityScreen.CategoryList -> {
                CategoryListScreen(
                    categories = LocalDataProvider.allCategories,
                    onCategoryClick = { category ->
                        viewModel.updateCurrentCategory(category)
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }
            MyCityScreen.RecommendationList -> {
                RecommendationListScreen(
                    placeList = LocalDataProvider.getPlacesByCategory(uiState.currentCategory),
                    onPlaceClick = { place ->
                        viewModel.updateCurrentPlace(place)
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }
            MyCityScreen.Detail -> {
                RecommendationDetailScreen(
                    place = uiState.currentPlace!!,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityAppExpanded(
    uiState: MyCityUiState,
    viewModel: MyCityViewModel,
    navigationType: MyCityNavigationType
) {
    Row(modifier = Modifier.fillMaxSize()) {
        // Navigation Rail для Medium и Expanded размеров
        if (navigationType == MyCityNavigationType.NavigationRail ||
            navigationType == MyCityNavigationType.PermanentNavigationDrawer
        ) {
            MyCityNavigationRail(
                categories = LocalDataProvider.allCategories,
                currentCategory = uiState.currentCategory,
                onCategorySelected = { category ->
                    viewModel.updateCurrentCategory(category)
                    viewModel.updateCurrentPlace(null)
                }
            )
            VerticalDivider()
        }

        // Основное содержимое
        Column(modifier = Modifier.weight(1f)) {
            // TopAppBar
            TopAppBar(
                title = { Text("Рим") },
                colors = TopAppBarDefaults.topAppBarColors()
            )

            // Контент: список рекомендаций и детали
            Row(modifier = Modifier.fillMaxSize()) {
                // Recommendation List
                if (uiState.currentCategory.id != -1) {
                    RecommendationListScreen(
                        placeList = LocalDataProvider.getPlacesByCategory(uiState.currentCategory),
                        onPlaceClick = { place ->
                            viewModel.updateCurrentPlace(place)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    )
                    VerticalDivider()
                } else {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Выберите категорию",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    VerticalDivider()
                }

                // Detail Panel
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(MaterialTheme.colorScheme.surface)
                ) {
                    if (uiState.currentPlace != null) {
                        RecommendationDetailScreen(
                            place = uiState.currentPlace!!,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Выберите место",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MyCityNavigationRail(
    categories: List<com.example.learn.data.Category>,
    currentCategory: com.example.learn.data.Category,
    onCategorySelected: (com.example.learn.data.Category) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationRail(modifier = modifier) {
        categories.forEach { category ->
            NavigationRailItem(
                selected = currentCategory.id == category.id,
                onClick = { onCategorySelected(category) },
                icon = {
                    Icon(
                        painter = painterResource(category.iconResId),
                        contentDescription = category.name
                    )
                },
                label = { Text(category.name) }
            )
        }
    }
}
