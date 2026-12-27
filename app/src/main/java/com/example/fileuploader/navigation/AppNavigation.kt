package com.example.fileuploader.navigation

import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import com.example.feature.address.domain.model.AddressStubs
import com.example.feature.address.presentation.ui.AddressScreen
import com.example.feature.address.presentation.viewmodel.AddressViewModel
import com.example.feature.bottomsheet.presentation.ui.BottomSheetScreen
import com.example.feature.bottomsheet.presentation.viewmodel.BottomSheetFeatureViewModel
import com.example.feature.calendar.presentation.ui.CalendarFeatureScreen
import com.example.feature.calendar.presentation.viewmodel.CalendarFeatureViewModel
import com.example.feature.chart.presentation.ui.ChartScreen
import com.example.feature.chart.presentation.viewmodel.ChartFeatureViewModel
import com.example.feature.creditcard.presentation.ui.CreditCardFeatureScreen
import com.example.feature.creditcard.presentation.viewmodel.CreditCardFeatureViewModel
import com.example.feature.error.presentation.ui.ErrorScreen
import com.example.feature.error.presentation.viewmodel.ErrorFeatureViewModel
import com.example.feature.upload.presentation.ui.UploadScreen
import com.example.feature.upload.presentation.viewmodel.UploadViewModel
import com.example.fileuploader.factory.AddressDemoViewModelFactory
import com.example.fileuploader.factory.ChartDemoViewModelFactory
import com.example.fileuploader.factory.UploadDemoViewModelFactory
import com.example.fileuploader.ui.MainScreen

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val activity = context as ComponentActivity
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Main) }

    when (currentScreen) {
        Screen.Main -> {
            MainScreen(
                onNavigateToFileUploader = { currentScreen = Screen.FileUploader },
                onNavigateToAddAddress = { currentScreen = Screen.AddAddress },
                onNavigateToEditAddress = { currentScreen = Screen.EditAddress },
                onNavigateToBottomSheet = { currentScreen = Screen.BottomSheet },
                onNavigateToErrorScreen = { currentScreen = Screen.ErrorScreen },
                onNavigateToChart = { currentScreen = Screen.Chart },
                onNavigateToCalendarDemo = { currentScreen = Screen.CalendarDemo },
                onNavigateToCreditCard = { currentScreen = Screen.CreditCard },
                modifier = modifier.fillMaxSize(),
            )
        }
        Screen.FileUploader -> {
            val uploadViewModel = remember(context) {
                ViewModelProvider(
                    activity,
                    UploadDemoViewModelFactory(context.applicationContext),
                )[UploadViewModel::class.java]
            }
            UploadScreen(
                viewModel = uploadViewModel,
                onBack = { currentScreen = Screen.Main },
                modifier = modifier.fillMaxSize(),
            )
        }
        Screen.AddAddress -> {
            val addAddressViewModel = remember(context) {
                ViewModelProvider(
                    activity,
                    AddressDemoViewModelFactory(context.applicationContext, AddressStubs.Empty),
                )[AddressViewModel::class.java]
            }
            AddressScreen(
                viewModel = addAddressViewModel,
                onBack = { currentScreen = Screen.Main },
                modifier = modifier.fillMaxSize(),
            )
        }
        Screen.EditAddress -> {
            val editAddressViewModel = remember(context) {
                ViewModelProvider(
                    activity,
                    AddressDemoViewModelFactory(context.applicationContext, AddressStubs.DefaultEditSample),
                )[AddressViewModel::class.java]
            }
            AddressScreen(
                viewModel = editAddressViewModel,
                onBack = { currentScreen = Screen.Main },
                modifier = modifier.fillMaxSize(),
            )
        }
        Screen.BottomSheet -> {
            val bottomSheetViewModel = remember(activity) {
                ViewModelProvider(activity)[BottomSheetFeatureViewModel::class.java]
            }
            BottomSheetScreen(
                viewModel = bottomSheetViewModel,
                onBack = { currentScreen = Screen.Main },
                modifier = modifier.fillMaxSize(),
            )
        }
        Screen.ErrorScreen -> {
            val errorViewModel = remember(activity) {
                ViewModelProvider(activity)[ErrorFeatureViewModel::class.java]
            }
            ErrorScreen(
                viewModel = errorViewModel,
                onBack = { currentScreen = Screen.Main },
                modifier = modifier.fillMaxSize(),
            )
        }
        Screen.Chart -> {
            val chartViewModel = remember(context) {
                ViewModelProvider(
                    activity,
                    ChartDemoViewModelFactory(context.applicationContext),
                )[ChartFeatureViewModel::class.java]
            }
            ChartScreen(
                viewModel = chartViewModel,
                onBack = { currentScreen = Screen.Main },
                modifier = modifier.fillMaxSize(),
            )
        }
        Screen.CalendarDemo -> {
            val calendarViewModel = remember(activity) {
                ViewModelProvider(activity)[CalendarFeatureViewModel::class.java]
            }
            CalendarFeatureScreen(
                viewModel = calendarViewModel,
                onBack = { currentScreen = Screen.Main },
                modifier = modifier.fillMaxSize(),
            )
        }
        Screen.CreditCard -> {
            val creditCardViewModel = remember(activity) {
                ViewModelProvider(activity)[CreditCardFeatureViewModel::class.java]
            }
            CreditCardFeatureScreen(
                viewModel = creditCardViewModel,
                onBack = { currentScreen = Screen.Main },
                modifier = modifier.fillMaxSize(),
            )
        }
    }
}
