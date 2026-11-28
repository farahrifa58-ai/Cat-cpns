package com.example.ui.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.domain.TrialLockReason
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.ExamScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.LicenseActivationScreen
import com.example.ui.screens.ResultScreen
import com.example.ui.screens.ReviewScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.TrialExpiredScreen
import com.example.ui.theme.LocalNeuColors
import com.example.viewmodel.ExamViewModel

const val ROUTE_SPLASH = "splash"
const val ROUTE_LICENSE_ACTIVATION = "license_activation"
const val ROUTE_TRIAL_EXPIRED = "trial_expired"
const val ROUTE_DASHBOARD = "dashboard"
const val ROUTE_HISTORY = "history"
const val ROUTE_EXAM = "exam"
const val ROUTE_RESULT = "result/{resultId}"
const val ROUTE_REVIEW = "review/{resultId}"

private fun resultRoute(id: String) = "result/$id"
private fun reviewRoute(id: String) = "review/$id"

@Composable
fun CatCpnsApp(
    viewModel: ExamViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val neu = LocalNeuColors.current

    val showTopLevelNav = currentRoute == ROUTE_DASHBOARD || currentRoute == ROUTE_HISTORY

    LaunchedEffect(
        currentRoute,
        uiState.isLoading,
        uiState.requiresLicenseActivation,
        uiState.isTrialVersion,
        uiState.trialLockReason,
        uiState.isTrialHardLocked
    ) {
        if (uiState.isLoading || currentRoute == null || currentRoute == ROUTE_SPLASH) return@LaunchedEffect

        if (uiState.requiresLicenseActivation && currentRoute != ROUTE_LICENSE_ACTIVATION) {
            navController.navigate(ROUTE_LICENSE_ACTIVATION) {
                popUpTo(navController.graph.id) { inclusive = true }
                launchSingleTop = true
            }
            return@LaunchedEffect
        }

        if (uiState.isTrialVersion && currentRoute != ROUTE_TRIAL_EXPIRED) {
            val forceLockNow = uiState.trialLockReason == TrialLockReason.TIME_EXPIRED ||
                (uiState.isTrialHardLocked && (currentRoute == ROUTE_DASHBOARD || currentRoute == ROUTE_HISTORY))
            if (forceLockNow) {
                navController.navigate(ROUTE_TRIAL_EXPIRED) {
                    popUpTo(navController.graph.id) { inclusive = true }
                    launchSingleTop = true
                }
            }
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            containerColor = neu.background,
            bottomBar = {
                if (showTopLevelNav && !useRail) {
                    NavigationBar(
                        containerColor = neu.surface,
                        tonalElevation = 4.dp
                    ) {
                        NavigationBarItem(
                            selected = currentRoute == ROUTE_DASHBOARD,
                            onClick = {
                                navController.navigate(ROUTE_DASHBOARD) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentRoute == ROUTE_DASHBOARD) Icons.Rounded.Home else Icons.Outlined.Home,
                                    contentDescription = "Beranda"
                                )
                            },
                            label = { Text("Beranda") }
                        )
                        NavigationBarItem(
                            selected = currentRoute == ROUTE_HISTORY,
                            onClick = {
                                navController.navigate(ROUTE_HISTORY) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentRoute == ROUTE_HISTORY) Icons.Rounded.History else Icons.Outlined.History,
                                    contentDescription = "Riwayat"
                                )
                            },
                            label = { Text("Riwayat") }
                        )
                    }
                }
            }
        ) { innerPadding ->
            Row(modifier = Modifier.fillMaxSize()) {
                if (showTopLevelNav && useRail) {
                    NavigationRail(
                        containerColor = neu.surface,
                        modifier = Modifier.statusBarsPadding()
                    ) {
                        NavigationRailItem(
                            selected = currentRoute == ROUTE_DASHBOARD,
                            onClick = {
                                navController.navigate(ROUTE_DASHBOARD) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentRoute == ROUTE_DASHBOARD) Icons.Rounded.Home else Icons.Outlined.Home,
                                    contentDescription = "Beranda"
                                )
                            },
                            label = { Text("Beranda") }
                        )
                        NavigationRailItem(
                            selected = currentRoute == ROUTE_HISTORY,
                            onClick = {
                                navController.navigate(ROUTE_HISTORY) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentRoute == ROUTE_HISTORY) Icons.Rounded.History else Icons.Outlined.History,
                                    contentDescription = "Riwayat"
                                )
                            },
                            label = { Text("Riwayat") }
                        )
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = ROUTE_SPLASH,
                    modifier = Modifier
                        .fillMaxSize()
                        .then(
                            if (showTopLevelNav) {
                                Modifier
                                    .padding(innerPadding)
                                    .let { if (useRail) it.statusBarsPadding() else it }
                            } else {
                                Modifier
                            }
                        )
                ) {
                    composable(ROUTE_SPLASH) {
                        SplashScreen(
                            isAppLoading = uiState.isLoading,
                            onFinished = {
                                val nextRoute = when {
                                    uiState.requiresLicenseActivation -> ROUTE_LICENSE_ACTIVATION
                                    uiState.isTrialHardLocked -> ROUTE_TRIAL_EXPIRED
                                    else -> ROUTE_DASHBOARD
                                }
                                navController.navigate(nextRoute) {
                                    popUpTo(ROUTE_SPLASH) { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable(ROUTE_LICENSE_ACTIVATION) {
                        LicenseActivationScreen(
                            onActivateLicense = { code -> viewModel.activateLicense(code) },
                            onActivationSuccess = {
                                navController.navigate(ROUTE_DASHBOARD) {
                                    popUpTo(ROUTE_LICENSE_ACTIVATION) { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable(ROUTE_TRIAL_EXPIRED) {
                        TrialExpiredScreen(
                            lockReason = uiState.trialLockReason
                        )
                    }

                    composable(ROUTE_DASHBOARD) {
                        DashboardScreen(
                            uiState = uiState,
                            onToggleTheme = { viewModel.toggleTheme() },
                            onStartNewExam = {
                                viewModel.startNewExam {
                                    navController.navigate(ROUTE_EXAM) {
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onStartCategoryPractice = { category ->
                                viewModel.startCategoryPractice(category) {
                                    navController.navigate(ROUTE_EXAM) {
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onResumeExam = {
                                navController.navigate(ROUTE_EXAM) {
                                    launchSingleTop = true
                                }
                            },
                            onDiscardActiveExam = { viewModel.discardActiveExam() },
                            onResetSeenCycle = { viewModel.resetSeenRotationCycle() },
                            onOpenLatestHistory = {
                                navController.navigate(ROUTE_HISTORY) {
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable(ROUTE_HISTORY) {
                        HistoryScreen(
                            history = uiState.examHistory,
                            onOpenResult = { resultId ->
                                viewModel.loadResultForViewing(resultId)
                                navController.navigate(resultRoute(resultId))
                            },
                            onDeleteItem = { id -> viewModel.deleteHistoryItem(id) },
                            onClearAllHistory = { viewModel.clearAllHistory() }
                        )
                    }

                    composable(ROUTE_EXAM) {
                        ExamScreen(
                            examState = uiState.activeExam,
                            lastCompletedResultId = uiState.lastCompletedResultId,
                            onStartOrResumeTimer = { viewModel.startOrResumeTimer() },
                            onPauseAndSaveTimer = { viewModel.pauseAndPersistTimer() },
                            onSelectAnswer = { qId, optId -> viewModel.selectAnswer(qId, optId) },
                            onToggleDoubtful = { qId -> viewModel.toggleDoubtful(qId) },
                            onGoToQuestion = { index -> viewModel.goToQuestion(index) },
                            onNextQuestion = { viewModel.nextQuestion() },
                            onPreviousQuestion = { viewModel.previousQuestion() },
                            onSubmitExam = {
                                viewModel.submitExam(autoSubmitted = false) { resultId ->
                                    navController.navigate(resultRoute(resultId)) {
                                        popUpTo(ROUTE_EXAM) { inclusive = true }
                                    }
                                }
                            },
                            onExitToDashboard = {
                                if (uiState.isTrialHardLocked) {
                                    navController.navigate(ROUTE_TRIAL_EXPIRED) {
                                        popUpTo(navController.graph.id) { inclusive = true }
                                    }
                                } else {
                                    navController.popBackStack(ROUTE_DASHBOARD, inclusive = false)
                                }
                            },
                            onNavigateToResult = { resultId ->
                                navController.navigate(resultRoute(resultId)) {
                                    popUpTo(ROUTE_EXAM) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(
                        route = ROUTE_RESULT,
                        arguments = listOf(navArgument("resultId") { type = NavType.StringType })
                    ) { entry ->
                        val resultId = entry.arguments?.getString("resultId").orEmpty()
                        LaunchedEffect(resultId) {
                            viewModel.loadResultForViewing(resultId)
                        }
                        ResultScreen(
                            result = uiState.selectedResult,
                            autoSubmittedNotice = uiState.autoSubmittedNotice,
                            onDismissAutoNotice = { viewModel.consumeAutoSubmittedNotice() },
                            onOpenReview = { id ->
                                navController.navigate(reviewRoute(id))
                            },
                            onBackToDashboard = {
                                if (uiState.isTrialHardLocked) {
                                    navController.navigate(ROUTE_TRIAL_EXPIRED) {
                                        popUpTo(navController.graph.id) { inclusive = true }
                                    }
                                } else {
                                    navController.popBackStack(ROUTE_DASHBOARD, inclusive = false)
                                }
                            }
                        )
                    }

                    composable(
                        route = ROUTE_REVIEW,
                        arguments = listOf(navArgument("resultId") { type = NavType.StringType })
                    ) { entry ->
                        val resultId = entry.arguments?.getString("resultId").orEmpty()
                        LaunchedEffect(resultId) {
                            viewModel.loadResultForViewing(resultId)
                        }
                        ReviewScreen(
                            result = uiState.selectedResult,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
