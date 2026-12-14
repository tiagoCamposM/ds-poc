package com.example.feature.upload.presentation.ui

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.designsystem.components.fileuploader.FileUploaderIntent
import com.example.feature.upload.R
import com.example.feature.upload.presentation.intent.UploadIntent.FilesSelected
import com.example.feature.upload.presentation.intent.UploadIntent.RemoveFile
import com.example.feature.upload.presentation.intent.UploadIntent.RetryUpload
import com.example.feature.upload.presentation.mapper.toFileUploaderState
import com.example.feature.upload.presentation.sideeffect.UploadSideEffect
import com.example.feature.upload.presentation.viewmodel.UploadViewModel

@Composable
fun UploadScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    viewModel: UploadViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val documentPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments(),
    ) { selectedUris: List<Uri> ->
        if (selectedUris.isNotEmpty()) {
            selectedUris.forEach { uri ->
                try {
                    context.contentResolver.takePersistableUriPermission(
                        uri,
                        Intent.FLAG_GRANT_READ_URI_PERMISSION,
                    )
                } catch (_: SecurityException) {
                    // Some document providers do not provide persistable URI grants.
                }
            }
            viewModel.onIntent(FilesSelected(selectedUris.map(Uri::toString)))
        }
    }

    LaunchedEffect(viewModel) {
        viewModel.sideEffect.collect { sideEffect ->
            when (sideEffect) {
                is UploadSideEffect.ShowMessage -> {
                    Toast.makeText(context, sideEffect.message, Toast.LENGTH_SHORT).show()
                }
                else -> {}
            }
        }
    }

    val title = stringResource(R.string.upload_screen_nav_title)
    val componentState = remember(uiState) {
        uiState.toFileUploaderState(title = title)
    }

    UploadContent(
        componentState = componentState,
        isSubmitEnabled = uiState.isSubmitEnabled,
        onIntent = viewModel::onIntent,
        onComponentIntent = { componentIntent ->
            when (componentIntent) {
                FileUploaderIntent.AddFiles -> {
                    documentPicker.launch(arrayOf("*/*"))
                }
                is FileUploaderIntent.RemoveFile -> {
                    viewModel.onIntent(RemoveFile(componentIntent.fileId))
                }
                is FileUploaderIntent.RetryUpload -> {
                    viewModel.onIntent(RetryUpload(componentIntent.fileId))
                }
            }
        },
        onBack = onBack,
        modifier = modifier,
    )
}
