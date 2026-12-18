package com.example.designsystem.components.fileuploader

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.R
import com.example.designsystem.core.components.DsIcon
import com.example.designsystem.core.components.DsIconButton
import com.example.designsystem.core.components.DsText

@Composable
internal fun FileUploaderItem(
    file: FileUploaderItemState,
    enabled: Boolean,
    onRemove: () -> Unit,
    onRetry: () -> Unit,
) {
    val successColor = colorResource(R.color.file_uploader_success)
    val statusText = resolveStatusText(file)
    val statusColor = resolveStatusColor(file.status, successColor)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        FileItemName(fileName = file.fileName)

        FileItemStatusRow(
            file = file,
            enabled = enabled,
            statusText = statusText,
            statusColor = statusColor,
            successColor = successColor,
            onRemove = onRemove,
            onRetry = onRetry,
        )

        FileItemProgressBar(
            show = file.showProgressBar,
            progress = file.progress,
        )
    }
}

@Composable
private fun FileItemName(fileName: String) {
    DsText(
        text = fileName,
        style = MaterialTheme.typography.bodyMedium,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun FileItemStatusRow(
    file: FileUploaderItemState,
    enabled: Boolean,
    statusText: String,
    statusColor: Color,
    successColor: Color,
    onRemove: () -> Unit,
    onRetry: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.weight(1f, fill = false),
        ) {
            FileItemStatusIcon(
                isUploaded = file.isUploaded,
                isFailed = file.isFailed,
                successColor = successColor,
            )
            DsText(
                text = statusText,
                color = statusColor,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        FileItemActions(
            file = file,
            enabled = enabled,
            onRemove = onRemove,
            onRetry = onRetry,
        )
    }
}

@Composable
private fun FileItemStatusIcon(
    isUploaded: Boolean,
    isFailed: Boolean,
    successColor: Color,
) {
    when {
        isUploaded -> {
            DsIcon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = successColor,
                modifier = Modifier.size(16.dp),
            )
        }
        isFailed -> {
            DsIcon(
                imageVector = Icons.Default.Warning,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(16.dp),
            )
        }
        else -> {}
    }
}

@Composable
private fun FileItemActions(
    file: FileUploaderItemState,
    enabled: Boolean,
    onRemove: () -> Unit,
    onRetry: () -> Unit,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        if (file.showSpinner) {
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(end = 4.dp)
                    .size(16.dp),
                strokeWidth = 2.dp,
            )
        }

        if (file.showRetryButton) {
            DsIconButton(
                onClick = onRetry,
                enabled = enabled,
                modifier = Modifier.size(24.dp),
            ) {
                DsIcon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = stringResource(
                        R.string.file_uploader_retry_file,
                        file.fileName,
                    ),
                    modifier = Modifier.size(18.dp),
                )
            }
        }

        DsIconButton(
            onClick = onRemove,
            enabled = enabled,
            modifier = Modifier.size(24.dp),
        ) {
            DsIcon(
                imageVector = Icons.Default.Delete,
                contentDescription = stringResource(
                    R.string.file_uploader_remove_file,
                    file.fileName,
                ),
                modifier = Modifier.size(18.dp),
            )
        }
    }
}

@Composable
private fun FileItemProgressBar(
    show: Boolean,
    progress: Float?,
) {
    AnimatedVisibility(
        visible = show,
        enter = fadeIn(),
        exit = fadeOut(),
    ) {
        progress?.let { progressValue ->
            LinearProgressIndicator(
                progress = { progressValue },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp),
            )
        }
    }
}

@Composable
private fun resolveStatusText(file: FileUploaderItemState): String {
    return when (file.status) {
        FileUploaderItemStatus.Pending -> stringResource(R.string.file_uploader_pending)
        FileUploaderItemStatus.Uploading -> stringResource(R.string.file_uploader_uploading)
        FileUploaderItemStatus.Uploaded -> stringResource(R.string.file_uploader_uploaded)
        FileUploaderItemStatus.Failed -> file.errorMessage
            ?: stringResource(R.string.file_uploader_failed)
    }
}

@Composable
private fun resolveStatusColor(status: FileUploaderItemStatus, successColor: Color): Color {
    return when (status) {
        FileUploaderItemStatus.Pending -> MaterialTheme.colorScheme.onSurfaceVariant
        FileUploaderItemStatus.Uploading -> MaterialTheme.colorScheme.primary
        FileUploaderItemStatus.Uploaded -> successColor
        FileUploaderItemStatus.Failed -> MaterialTheme.colorScheme.error
    }
}
