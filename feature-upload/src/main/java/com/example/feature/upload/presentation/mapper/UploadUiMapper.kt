package com.example.feature.upload.presentation.mapper

import com.example.designsystem.components.fileuploader.FileUploaderItemState
import com.example.designsystem.components.fileuploader.FileUploaderItemStatus
import com.example.designsystem.components.fileuploader.FileUploaderState
import com.example.feature.upload.presentation.viewmodel.UploadFileStatus
import com.example.feature.upload.presentation.state.UploadUiState
import kotlinx.collections.immutable.toPersistentList
import java.util.Locale

fun UploadUiState.toFileUploaderState(
    title: String,
    subtitle: String? = null,
): FileUploaderState {
    val totalBytes = files.sumOf { it.sizeBytes ?: 0L }
    val usedSizeText = formatSizeBytes(totalBytes)
    val maxSizeText = formatSizeBytes(maxSizeBytes)

    return FileUploaderState(
        title = title,
        subtitle = subtitle,
        enabled = enabled,
        usedSizeText = usedSizeText,
        maxSizeText = maxSizeText,
        files = files.map { file ->
            val showSpinner = file.status == UploadFileStatus.Uploading && file.progress == null
            val showRetryButton = file.status == UploadFileStatus.Failed
            val showProgressBar = file.status == UploadFileStatus.Uploading && file.progress != null

            FileUploaderItemState(
                id = file.id,
                fileName = file.name,
                status = file.status.toComponentStatus(),
                progress = file.progress,
                errorMessage = file.errorMessage,
                showSpinner = showSpinner,
                showRetryButton = showRetryButton,
                showProgressBar = showProgressBar,
            )
        }.toPersistentList(),
    )
}

private fun formatSizeBytes(bytes: Long): String {
    if (bytes <= 0) return "0.0 MB"
    val kb = bytes / 1024.0
    val mb = kb / 1024.0
    return when {
        mb >= 1.0 -> String.format(Locale.getDefault(), "%.1f MB", mb)
        else -> String.format(Locale.getDefault(), "%.0f KB", kb)
    }
}

private fun UploadFileStatus.toComponentStatus(): FileUploaderItemStatus =
    when (this) {
        UploadFileStatus.Pending -> FileUploaderItemStatus.Pending
        UploadFileStatus.Uploading -> FileUploaderItemStatus.Uploading
        UploadFileStatus.Uploaded -> FileUploaderItemStatus.Uploaded
        UploadFileStatus.Failed -> FileUploaderItemStatus.Failed
    }
