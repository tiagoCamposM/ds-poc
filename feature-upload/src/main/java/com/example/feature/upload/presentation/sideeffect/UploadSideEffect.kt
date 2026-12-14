package com.example.feature.upload.presentation.sideeffect

sealed interface UploadSideEffect {
    data object LaunchFilePicker : UploadSideEffect
    data class ShowMessage(val message: String) : UploadSideEffect
}
