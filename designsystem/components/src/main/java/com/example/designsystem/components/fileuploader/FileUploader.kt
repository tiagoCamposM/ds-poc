package com.example.designsystem.components.fileuploader

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.R
import com.example.designsystem.core.components.DsButton
import com.example.designsystem.core.components.DsIcon
import com.example.designsystem.core.components.DsText
import kotlinx.collections.immutable.ImmutableList

/**
 * Stateless attachment uploader UI component for the Design System.
 */
@Composable
fun FileUploader(
    state: FileUploaderState,
    onIntent: (FileUploaderIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        FileUploaderHeader(
            title = state.title,
            subtitle = state.trimmedSubtitle,
        )

        FileUploaderList(
            files = state.files,
            hasFiles = state.hasFiles,
            enabled = state.enabled,
            onIntent = onIntent,
        )

        FileUploaderFooter(
            addButtonText = state.addButtonText,
            enabled = state.enabled,
            storageUsageText = state.storageUsageText,
            shouldShowStorageUsage = state.shouldShowStorageUsage,
            onIntent = onIntent,
        )
    }
}

@Composable
internal fun FileUploaderHeader(
    title: String,
    subtitle: String?,
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        DsText(
            text = title,
            style = MaterialTheme.typography.titleMedium,
        )

        subtitle?.let { text ->
            DsText(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
internal fun FileUploaderList(
    files: ImmutableList<FileUploaderItemState>,
    hasFiles: Boolean,
    enabled: Boolean,
    onIntent: (FileUploaderIntent) -> Unit,
) {
    if (hasFiles) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            files.forEachIndexed { index, file ->
                FileUploaderItem(
                    file = file,
                    enabled = enabled,
                    onRemove = { onIntent(FileUploaderIntent.RemoveFile(file.id)) },
                    onRetry = { onIntent(FileUploaderIntent.RetryUpload(file.id)) },
                )

                if (index < files.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(top = 12.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
                    )
                }
            }
        }
    }
}

@Composable
internal fun FileUploaderFooter(
    addButtonText: String?,
    enabled: Boolean,
    storageUsageText: String,
    shouldShowStorageUsage: Boolean,
    onIntent: (FileUploaderIntent) -> Unit,
) {
    val buttonLabel = addButtonText ?: stringResource(R.string.file_uploader_add_file)

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        DsButton(
            onClick = { onIntent(FileUploaderIntent.AddFiles) },
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
        ) {
            DsIcon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = null,
            )
            Spacer(modifier = Modifier.width(8.dp))
            DsText(text = buttonLabel)
        }

        if (shouldShowStorageUsage) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                DsText(
                    text = stringResource(R.string.file_uploader_space_used),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                DsText(
                    text = storageUsageText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
