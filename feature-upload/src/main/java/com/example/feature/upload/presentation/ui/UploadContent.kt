package com.example.feature.upload.presentation.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.designsystem.components.fileuploader.FileUploader
import com.example.designsystem.components.fileuploader.FileUploaderIntent
import com.example.designsystem.components.fileuploader.FileUploaderState
import com.example.designsystem.components.scaffold.FormScreenScaffold
import com.example.feature.upload.R
import com.example.feature.upload.presentation.intent.UploadIntent

@Composable
fun UploadContent(
    componentState: FileUploaderState,
    isSubmitEnabled: Boolean,
    onIntent: (UploadIntent) -> Unit,
    onComponentIntent: (FileUploaderIntent) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    FormScreenScaffold(
        onBack = onBack,
        actionButtonText = stringResource(R.string.upload_screen_submit_button),
        onActionClick = { onIntent(UploadIntent.SubmitFiles) },
        isActionEnabled = isSubmitEnabled,
        modifier = modifier,
    ) {
        FileUploader(
            state = componentState,
            onIntent = onComponentIntent,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
