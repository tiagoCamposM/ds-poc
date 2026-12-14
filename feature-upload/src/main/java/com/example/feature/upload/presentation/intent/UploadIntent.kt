package com.example.feature.upload.presentation.intent

sealed interface UploadIntent {
    data object RequestFilePicker : UploadIntent
    data class FilesSelected(val uriStrings: List<String>) : UploadIntent
    data class RemoveFile(val fileId: String) : UploadIntent
    data class RetryUpload(val fileId: String) : UploadIntent
    data object SubmitFiles : UploadIntent
}
