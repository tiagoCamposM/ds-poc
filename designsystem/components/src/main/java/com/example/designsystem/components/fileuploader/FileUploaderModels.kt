package com.example.designsystem.components.fileuploader

import androidx.compose.runtime.Immutable
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

/**
 * Immutable public state contract for the stateless [FileUploader] component.
 * Designed for Design System usage across multiple teams.
 *
 * Contains ZERO business logic, platform Uris, or ViewModel references.
 */
@Immutable
data class FileUploaderState(
    /** Mandatory title for the component header. */
    val title: String,
    val subtitle: String? = null,
    val files: ImmutableList<FileUploaderItemState> = persistentListOf(),
    val enabled: Boolean = true,
    /** Null uses the component's localized default label. */
    val addButtonText: String? = null,
    val usedSizeText: String? = null,
    val maxSizeText: String? = null,
) {
    val trimmedSubtitle: String? get() = subtitle?.takeIf { it.isNotBlank() }
    val hasSubtitle: Boolean get() = trimmedSubtitle != null
    val hasFiles: Boolean get() = files.isNotEmpty()
    val storageUsageText: String get() = listOfNotNull(usedSizeText, maxSizeText).joinToString(" / ")

    /** Determines whether storage usage info should be rendered below the add button. */
    val shouldShowStorageUsage: Boolean
        get() = hasFiles && (usedSizeText != null || maxSizeText != null)
}

@Immutable
data class FileUploaderItemState(
    val id: String,
    val fileName: String,
    val status: FileUploaderItemStatus,
    val progress: Float? = null,
    val errorMessage: String? = null,
    val showSpinner: Boolean = false,
    val showRetryButton: Boolean = false,
    val showProgressBar: Boolean = false,
) {
    val isUploaded: Boolean get() = status == FileUploaderItemStatus.Uploaded
    val isFailed: Boolean get() = status == FileUploaderItemStatus.Failed
    val isUploading: Boolean get() = status == FileUploaderItemStatus.Uploading
    val isPending: Boolean get() = status == FileUploaderItemStatus.Pending
}

enum class FileUploaderItemStatus {
    Pending,
    Uploading,
    Uploaded,
    Failed,
}

/** UI intents emitted by the component; business logic and upload behavior stay in the feature module. */
sealed interface FileUploaderIntent {
    data object AddFiles : FileUploaderIntent
    data class RemoveFile(val fileId: String) : FileUploaderIntent
    data class RetryUpload(val fileId: String) : FileUploaderIntent
}
