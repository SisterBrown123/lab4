package com.example.izhevskguide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Museum
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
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
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.izhevskguide.data.DataProvider
import com.example.izhevskguide.navigation.AppNavHost
import com.example.izhevskguide.navigation.Screen
import com.example.izhevskguide.ui.theme.IzhevskGuideTheme
import com.example.izhevskguide.viewmodel.MainViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IzhevskGuideTheme {
                val windowSizeClass = calculateWindowSizeClass(this)
                IzhevskGuideApp(
                    windowWidthSizeClass = windowSizeClass.widthSizeClass
                )
            }
        }
    }
}

data class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val labelRes: Int
)

data class DrawerItem(
    val route: String,
    val icon: ImageVector,
    val labelRes: Int,
    val categoryId: Int? = null
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IzhevskGuideApp(
    windowWidthSizeClass: WindowWidthSizeClass,
    viewModel: MainViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomNavItems = listOf(
        BottomNavItem(Screen.Home.route, Icons.Default.Home, R.string.nav_home),
        BottomNavItem(Screen.About.route, Icons.Default.Info, R.string.nav_about),
        BottomNavItem(Screen.Settings.route, Icons.Default.Settings, R.string.nav_settings)
    )

    val drawerItems = listOf(
        DrawerItem(Screen.Home.route, Icons.Default.Home, R.string.nav_home),
        DrawerItem(Screen.Category.createRoute(1), Icons.Default.LocalCafe, R.string.category_coffee, 1),
        DrawerItem(Screen.Category.createRoute(2), Icons.Default.Restaurant, R.string.category_restaurants, 2),
        DrawerItem(Screen.Category.createRoute(3), Icons.Default.Park, R.string.category_parks, 3),
        DrawerItem(Screen.Category.createRoute(4), Icons.Default.Museum, R.string.category_museums, 4),
        DrawerItem(Screen.Category.createRoute(5), Icons.Default.ShoppingCart, R.string.category_shopping, 5),
        DrawerItem(Screen.About.route, Icons.Default.Info, R.string.nav_about),
        DrawerItem(Screen.Settings.route, Icons.Default.Settings, R.string.nav_settings)
    )

    val onCategoryClick: (Int) -> Unit = { categoryId ->
        navController.navigate(Screen.Category.createRoute(categoryId))
    }

    val onPlaceClick: (Int) -> Unit = { placeId ->
        navController.navigate(Screen.PlaceDetail.createRoute(placeId))
    }

    val categories = viewModel.categories

    val currentScreenTitle = when {
        currentRoute == Screen.Home.route -> R.string.app_name
        currentRoute == Screen.About.route -> R.string.nav_about
        currentRoute == Screen.Settings.route -> R.string.nav_settings
        currentRoute?.startsWith("category/") == true -> {
            val categoryId = navBackStackEntry?.arguments?.getInt("categoryId") ?: 1
            DataProvider.getCategoryById(categoryId)?.nameRes ?: R.string.app_name
        }
        currentRoute?.startsWith("place/") == true -> {
            val placeId = navBackStackEntry?.arguments?.getInt("placeId") ?: 1
            DataProvider.getPlaceById(placeId)?.nameRes ?: R.string.app_name
        }
        else -> R.string.app_name
    }

    val showBackButton = currentRoute != Screen.Home.route &&
            currentRoute != Screen.About.route &&
            currentRoute != Screen.Settings.route

    when (windowWidthSizeClass) {
        WindowWidthSizeClass.Expanded -> {
            PermanentNavigationDrawer(
                drawerContent = {
                    PermanentDrawerSheet {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 24.dp)
                        )
                        drawerItems.forEach { item ->
                            NavigationDrawerItem(
                                icon = { Icon(item.icon, contentDescription = null) },
                                label = { Text(stringResource(item.labelRes)) },
                                selected = currentRoute == item.route ||
                                    (item.categoryId != null && currentRoute?.contains("category/${item.categoryId}") == true),
                                onClick = {
                                    navController.navigate(item.route) {
                                        popUpTo(Screen.Home.route)
                                        launchSingleTop = true
                                    }
                                },
                                modifier = Modifier.padding(horizontal = 12.dp)
                            )
                        }
                    }
                }
            ) {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text(stringResource(currentScreenTitle)) },
                            navigationIcon = {
                                if (showBackButton) {
                                    IconButton(onClick = { navController.popBackStack() }) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                            contentDescription = "Back",
                                            tint = MaterialTheme.colorScheme.onPrimary
                                        )
                                    }
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                ) { innerPadding ->
                    AppNavHost(
                        navController = navController,
                        categories = categories,
                        onCategoryClick = onCategoryClick,
                        onPlaceClick = onPlaceClick,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        else -> {
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    ModalDrawerSheet {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 24.dp)
                        )
                        drawerItems.forEach { item ->
                            NavigationDrawerItem(
                                icon = { Icon(item.icon, contentDescription = null) },
                                label = { Text(stringResource(item.labelRes)) },
                                selected = currentRoute == item.route ||
                                    (item.categoryId != null && currentRoute?.contains("category/${item.categoryId}") == true),
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    navController.navigate(item.route) {
                                        popUpTo(Screen.Home.route)
                                        launchSingleTop = true
                                    }
                                },
                                modifier = Modifier.padding(horizontal = 12.dp)
                            )
                        }
                    }
                }
            ) {
                BackHandler(enabled = drawerState.isOpen) {
                    scope.launch { drawerState.close() }
                }

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text(stringResource(currentScreenTitle)) },
                            navigationIcon = {
                                if (showBackButton) {
                                    IconButton(onClick = { navController.popBackStack() }) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                            contentDescription = "Back",
                                            tint = MaterialTheme.colorScheme.onPrimary
                                        )
                                    }
                                } else {
                                    IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                        Icon(
                                            imageVector = Icons.Default.Menu,
                                            contentDescription = "Menu",
                                            tint = MaterialTheme.colorScheme.onPrimary
                                        )
                                    }
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    },
                    bottomBar = {
                        NavigationBar {
                            bottomNavItems.forEach { item ->
                                NavigationBarItem(
                                    icon = { Icon(item.icon, contentDescription = null) },
                                    label = { Text(stringResource(item.labelRes)) },
                                    selected = currentRoute == item.route,
                                    onClick = {
                                        navController.navigate(item.route) {
                                            popUpTo(Screen.Home.route)
                                            launchSingleTop = true
                                        }
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    AppNavHost(
                        navController = navController,
                        categories = categories,
                        onCategoryClick = onCategoryClick,
                        onPlaceClick = onPlaceClick,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
