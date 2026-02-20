package com.panicpal.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.panicpal.util.HapticManager
import com.panicpal.viewmodel.PanicPalViewModel
import com.panicpal.ui.screens.breathing.BreathingScreen
import com.panicpal.ui.screens.grounding.GroundingScreen
import com.panicpal.ui.screens.coldexposure.ColdExposureScreen
import com.panicpal.ui.screens.reassurance.ReassuranceScreen
import com.panicpal.ui.screens.emergency.EmergencyScreen
import com.panicpal.ui.screens.journal.JournalScreen
import com.panicpal.ui.screens.journal.LogEntryScreen
import com.panicpal.ui.screens.history.HistoryScreen
import com.panicpal.ui.screens.onboarding.OnboardingScreen
import com.panicpal.ui.screens.home.HomeScreen
import com.panicpal.ui.screens.settings.SettingsScreen
import com.panicpal.ui.screens.education.EducationScreen
import com.panicpal.ui.screens.bodyscan.BodyScanScreen
import com.panicpal.ui.screens.situations.SituationsScreen
import com.panicpal.ui.screens.checkin.CheckInScreen

object Routes {
    const val ONBOARDING = "onboarding"
    const val HOME = "home"
    const val BREATHING = "breathing"
    const val GROUNDING = "grounding"
    const val COLD_EXPOSURE = "cold_exposure"
    const val REASSURANCE = "reassurance"
    const val EMERGENCY = "emergency"
    const val JOURNAL = "journal"
    const val LOG_ENTRY = "log_entry"
    const val HISTORY = "history"
    const val SETTINGS = "settings"
    const val EDUCATION = "education"
    const val BODY_SCAN = "body_scan"
    const val SITUATIONS = "situations"
    const val CHECK_IN = "check_in"
}

@Composable
fun PanicPalNavGraph(
    navController: NavHostController,
    viewModel: PanicPalViewModel,
    hapticManager: HapticManager,
    startDestination: String
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(Routes.ONBOARDING) {
            OnboardingScreen(viewModel = viewModel, onComplete = {
                navController.navigate(Routes.HOME) { popUpTo(Routes.ONBOARDING) { inclusive = true } }
            })
        }
        composable(Routes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onNavigate = { navController.navigate(it) }
            )
        }
        composable(Routes.BREATHING) {
            BreathingScreen(
                viewModel = viewModel,
                hapticManager = hapticManager,
                onEnd = { showLog ->
                    if (showLog) navController.navigate(Routes.LOG_ENTRY)
                    else navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.GROUNDING) {
            GroundingScreen(
                hapticManager = hapticManager,
                onComplete = { showLog ->
                    if (showLog) navController.navigate(Routes.LOG_ENTRY)
                    else navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.COLD_EXPOSURE) {
            ColdExposureScreen(
                hapticManager = hapticManager,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.REASSURANCE) {
            ReassuranceScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.EMERGENCY) {
            EmergencyScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.JOURNAL) {
            JournalScreen(
                viewModel = viewModel,
                onNavigateToLog = { navController.navigate(Routes.LOG_ENTRY) },
                onNavigateToHistory = { navController.navigate(Routes.HISTORY) },
                onNavigateToCheckIn = { navController.navigate(Routes.CHECK_IN) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.LOG_ENTRY) {
            LogEntryScreen(
                viewModel = viewModel,
                onSaved = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.HISTORY) {
            HistoryScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onNavigateToEmergency = { navController.navigate(Routes.EMERGENCY) }
            )
        }
        composable(Routes.EDUCATION) {
            EducationScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.BODY_SCAN) {
            BodyScanScreen(
                hapticManager = hapticManager,
                onComplete = { showLog ->
                    if (showLog) navController.navigate(Routes.LOG_ENTRY)
                    else navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.SITUATIONS) {
            SituationsScreen(
                onNavigateToBreathing = { navController.navigate(Routes.BREATHING) },
                onNavigateToGrounding = { navController.navigate(Routes.GROUNDING) },
                onNavigateToColdExposure = { navController.navigate(Routes.COLD_EXPOSURE) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.CHECK_IN) {
            CheckInScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
