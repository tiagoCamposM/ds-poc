package com.example.feature.upload.presentation.state

import androidx.compose.runtime.Immutable
import com.example.feature.upload.presentation.viewmodel.UploadFileStatus
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class UploadUiState(
    val files: ImmutableList<UploadFileUiState> = persistentListOf(),
    val maxSizeBytes: Long = 4 * 1024 * 1024L,
    val enabled: Boolean = true,
) {
    val isSubmitEnabled: Boolean
        get() = files.isNotEmpty() && files.all { it.status == UploadFileStatus.Uploaded } && enabled
}
