package com.example.feature.upload.presentation.state

import androidx.compose.runtime.Immutable
import com.example.feature.upload.presentation.viewmodel.UploadFileStatus

@Immutable
data class UploadFileUiState(
    val id: String,
    val name: String,
    val sizeBytes: Long? = null,
    val status: UploadFileStatus,
    val progress: Float? = null,
    val errorMessage: String? = null,
) {
    val isUploaded: Boolean get() = status == UploadFileStatus.Uploaded
    val isFailed: Boolean get() = status == UploadFileStatus.Failed
    val isUploading: Boolean get() = status == UploadFileStatus.Uploading
    val isPending: Boolean get() = status == UploadFileStatus.Pending
}
