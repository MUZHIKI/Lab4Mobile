package com.example.lab_4_mobile.ui.navigation

import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lab_4_mobile.R
import com.example.lab_4_mobile.model.Category
import com.example.lab_4_mobile.ui.screens.AboutScreen
import com.example.lab_4_mobile.ui.screens.CategoriesScreen
import com.example.lab_4_mobile.ui.screens.CategoryPlacesScreen
import com.example.lab_4_mobile.ui.screens.HomeScreen
import com.example.lab_4_mobile.ui.screens.MessageScreen
import com.example.lab_4_mobile.ui.screens.PlaceDetailScreen
import com.example.lab_4_mobile.ui.screens.SettingsScreen
import com.example.lab_4_mobile.ui.viewmodel.CityViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
fun CityApp(viewModel: CityViewModel = viewModel()) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val activity = remember(context) { context as? ComponentActivity }
    val widthSizeClass = activity?.let { calculateWindowSizeClass(it).widthSizeClass }
        ?: WindowWidthSizeClass.Compact

    val drawerState = androidx.compose.material3.rememberDrawerState(
        initialValue = if (viewModel.drawerOpen) DrawerValue.Open else DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()

    LaunchedEffect(drawerState.isOpen) {
        viewModel.updateDrawerOpenState(drawerState.isOpen)
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: AppRoute.HOME
    val selectedBottomRoute = if (currentRoute in bottomDestinations.map { it.route }) {
        currentRoute
    } else {
        viewModel.selectedBottomRoute
    }

    val showBottomBar = currentRoute != AppRoute.PLACE_DETAIL
    val showMenuButton = widthSizeClass != WindowWidthSizeClass.Expanded

    LaunchedEffect(currentRoute) {
        if (currentRoute in bottomDestinations.map { it.route }) {
            viewModel.onBottomSelected(currentRoute)
        }
    }

    val content: @Composable () -> Unit = {
        CityScaffold(
            selectedBottomRoute = selectedBottomRoute,
            showBottomBar = showBottomBar,
            showMenuButton = showMenuButton,
            onMenuClick = {
                scope.launch {
                    if (drawerState.isClosed) drawerState.open() else drawerState.close()
                }
            },
            onBottomClick = { route ->
                viewModel.onBottomSelected(route)
                if (route == AppRoute.HOME) {
                    navController.navigateHome()
                } else {
                    navController.navigateTopLevel(route)
                }
            },
            navContent = { innerPadding ->
                NavHost(navController = navController, startDestination = AppRoute.HOME) {
                    composable(AppRoute.HOME) {
                        HomeScreen(
                            categories = viewModel.orderedCategories,
                            onCategoryClick = { navController.navigate(AppRoute.category(it)) },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                    composable(AppRoute.CATEGORIES) {
                        CategoriesScreen(
                            categories = viewModel.orderedCategories,
                            onCategoryClick = { id -> navController.navigate(AppRoute.category(id)) },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                    composable(AppRoute.ABOUT) {
                        AboutScreen(modifier = Modifier.padding(innerPadding))
                    }
                    composable(AppRoute.SETTINGS) {
                        SettingsScreen(
                            darkThemeEnabled = viewModel.darkThemeEnabled,
                            familyModeEnabled = viewModel.familyModeEnabled,
                            onDarkThemeChanged = viewModel::updateDarkTheme,
                            onFamilyModeChanged = viewModel::updateFamilyMode,
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                    composable(
                        route = AppRoute.CATEGORY,
                        arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
                    ) { entry ->
                        val categoryId = entry.arguments?.getString("categoryId").orEmpty()
                        val places = viewModel.placesByCategory(categoryId)
                        if (places.isEmpty()) {
                            MessageScreen(
                                text = stringResource(R.string.no_places),
                                modifier = Modifier.padding(innerPadding)
                            )
                        } else {
                            CategoryPlacesScreen(
                                places = places,
                                onPlaceClick = { placeId -> navController.navigate(AppRoute.placeDetail(placeId)) },
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                    }
                    composable(
                        route = AppRoute.PLACE_DETAIL,
                        arguments = listOf(navArgument("placeId") { type = NavType.StringType })
                    ) { entry ->
                        val placeId = entry.arguments?.getString("placeId").orEmpty()
                        val place = viewModel.placeById(placeId)
                        if (place == null) {
                            MessageScreen(
                                text = stringResource(R.string.place_not_found),
                                modifier = Modifier.padding(innerPadding)
                            )
                        } else {
                            PlaceDetailScreen(place = place, modifier = Modifier.padding(innerPadding))
                        }
                    }
                }
            }
        )
    }

    if (widthSizeClass == WindowWidthSizeClass.Expanded) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet {
                    DrawerMenu(
                        categories = viewModel.orderedCategories,
                        onNavigate = { route ->
                            if (route == AppRoute.HOME) {
                                navController.navigateHome()
                            } else {
                                navController.navigateTopLevel(route)
                            }
                        },
                        onCategory = { id -> navController.navigate(AppRoute.category(id)) }
                    )
                }
            },
            content = content
        )
    } else {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet {
                    DrawerMenu(
                        categories = viewModel.orderedCategories,
                        onNavigate = { route ->
                            scope.launch { drawerState.close() }
                            if (route == AppRoute.HOME) {
                                navController.navigateHome()
                            } else {
                                navController.navigateTopLevel(route)
                            }
                        },
                        onCategory = { id ->
                            scope.launch { drawerState.close() }
                            navController.navigate(AppRoute.category(id))
                        }
                    )
                }
            },
            content = content
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CityScaffold(
    selectedBottomRoute: String,
    showBottomBar: Boolean,
    showMenuButton: Boolean,
    onMenuClick: () -> Unit,
    onBottomClick: (String) -> Unit,
    navContent: @Composable (androidx.compose.foundation.layout.PaddingValues) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.app_name)) },
                navigationIcon = {
                    if (showMenuButton) {
                        IconButton(onClick = onMenuClick) {
                            Icon(Icons.Default.Menu, contentDescription = stringResource(R.string.menu_open))
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomDestinations.forEach { destination ->
                        NavigationBarItem(
                            selected = selectedBottomRoute == destination.route,
                            onClick = { onBottomClick(destination.route) },
                            icon = { Icon(destination.icon, contentDescription = stringResource(destination.titleRes)) },
                            label = { Text(text = stringResource(destination.titleRes)) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        navContent(padding)
    }
}

@Composable
private fun DrawerMenu(
    categories: List<Category>,
    onNavigate: (String) -> Unit,
    onCategory: (String) -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = stringResource(R.string.drawer_sections), style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        NavigationDrawerItem(
            label = { Text(stringResource(R.string.bottom_home)) },
            selected = false,
            onClick = { onNavigate(AppRoute.HOME) }
        )

        Spacer(modifier = Modifier.height(8.dp))

        categories.forEach { category ->
            NavigationDrawerItem(
                label = { Text(stringResource(category.titleRes)) },
                selected = false,
                onClick = { onCategory(category.id) }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        NavigationDrawerItem(
            label = { Text(stringResource(R.string.about_title)) },
            selected = false,
            onClick = { onNavigate(AppRoute.ABOUT) }
        )
        NavigationDrawerItem(
            label = { Text(stringResource(R.string.settings_title)) },
            selected = false,
            onClick = { onNavigate(AppRoute.SETTINGS) }
        )
    }
}

private fun NavHostController.navigateTopLevel(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

private fun NavHostController.navigateHome() {
    val poppedToHome = popBackStack(AppRoute.HOME, inclusive = false)
    if (!poppedToHome) {
        navigate(AppRoute.HOME) {
            popUpTo(graph.findStartDestination().id) {
                saveState = false
            }
            launchSingleTop = true
            restoreState = false
        }
    }
}
