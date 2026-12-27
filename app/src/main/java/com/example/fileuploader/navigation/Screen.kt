package com.example.fileuploader.navigation

sealed interface Screen {
    data object Main : Screen
    data object FileUploader : Screen
    data object AddAddress : Screen
    data object EditAddress : Screen
    data object BottomSheet : Screen
    data object ErrorScreen : Screen
    data object Chart : Screen
    data object CalendarDemo : Screen
    data object CreditCard : Screen
}
