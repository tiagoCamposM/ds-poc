package com.example.feature.upload.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.extensions.updateState
import com.example.feature.upload.domain.UploadFileResolver
import com.example.feature.upload.domain.UploadRepository
import com.example.feature.upload.domain.model.UploadFile
import com.example.feature.upload.presentation.intent.UploadIntent
import com.example.feature.upload.presentation.sideeffect.UploadSideEffect
import com.example.feature.upload.presentation.state.UploadFileUiState
import com.example.feature.upload.presentation.state.UploadUiState
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class UploadViewModel(
    private val fileResolver: UploadFileResolver,
    private val uploadRepository: UploadRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(UploadUiState())
    val uiState: StateFlow<UploadUiState> = _uiState.asStateFlow()

    private val _sideEffect = Channel<UploadSideEffect>(Channel.BUFFERED)
    val sideEffect: Flow<UploadSideEffect> = _sideEffect.receiveAsFlow()

    private val filesById = mutableMapOf<String, UploadFile>()
    private val uploadJobs = mutableMapOf<String, Job>()

    fun onIntent(intent: UploadIntent) {
        when (intent) {
            UploadIntent.RequestFilePicker -> onRequestFilePicker()
            is UploadIntent.FilesSelected -> addFiles(intent.uriStrings)
            is UploadIntent.RemoveFile -> removeFile(intent.fileId)
            is UploadIntent.RetryUpload -> retryUpload(intent.fileId)
            UploadIntent.SubmitFiles -> onSubmitFiles()
        }
    }

    private fun onRequestFilePicker() {
        _sideEffect.trySend(UploadSideEffect.LaunchFilePicker)
    }

    private fun onSubmitFiles() {
        val files = _uiState.value.files
        val uploadedFiles = files.filter { it.status == UploadFileStatus.Uploaded }

        val message = when {
            uploadedFiles.isNotEmpty() -> {
                val names = uploadedFiles.joinToString(", ") { it.name }
                "Arquivos enviados: $names"
            }
            files.isNotEmpty() -> {
                val names = files.joinToString(", ") { it.name }
                "Arquivos em processamento enviados: $names"
            }
            else -> {
                "Nenhum arquivo para enviar."
            }
        }

        _sideEffect.trySend(UploadSideEffect.ShowMessage(message))
    }

    private fun addFiles(uriStrings: List<String>) {
        if (uriStrings.isEmpty()) return

        viewModelScope.launch {
            val resolvedFiles = try {
                fileResolver.resolve(uriStrings)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                _sideEffect.trySend(UploadSideEffect.ShowMessage("Erro ao ler arquivos selecionados"))
                return@launch
            }

            val existingIds = _uiState.value.files
                .mapTo(mutableSetOf()) { it.id }

            val newFiles = resolvedFiles
                .distinctBy { it.id }
                .filterNot { it.id in existingIds }

            if (newFiles.isEmpty()) return@launch

            filesById.putAll(newFiles.associateBy { it.id })
            _uiState.updateState { current ->
                val newItems = newFiles.map { file ->
                    UploadFileUiState(
                        id = file.id,
                        name = file.displayName,
                        sizeBytes = file.sizeBytes,
                        status = UploadFileStatus.Pending,
                    )
                }
                current.copy(files = (current.files + newItems).toPersistentList())
            }

            newFiles.forEach(::startUpload)
        }
    }

    private fun removeFile(fileId: String) {
        uploadJobs.remove(fileId)?.cancel()
        filesById.remove(fileId)

        _uiState.updateState { current ->
            current.copy(
                files = current.files
                    .filterNot { it.id == fileId }
                    .toPersistentList(),
            )
        }
    }

    private fun retryUpload(fileId: String) {
        filesById[fileId]?.let(::startUpload)
    }

    private fun startUpload(file: UploadFile) {
        if (uploadJobs[file.id]?.isActive == true) return

        val job = viewModelScope.launch(start = CoroutineStart.LAZY) {
            updateFileStatus(file.id, UploadFileStatus.Uploading)

            try {
                uploadRepository.upload(file)
                updateFileStatus(file.id, UploadFileStatus.Uploaded)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (e: Exception) {
                updateFileStatus(
                    fileId = file.id,
                    status = UploadFileStatus.Failed,
                    errorMessage = e.localizedMessage,
                )
            }
        }

        uploadJobs[file.id] = job
        job.invokeOnCompletion {
            if (uploadJobs[file.id] === job) {
                uploadJobs.remove(file.id)
            }
        }
        job.start()
    }

    private fun updateFileStatus(
        fileId: String,
        status: UploadFileStatus,
        errorMessage: String? = null,
    ) {
        _uiState.updateState { current ->
            val updatedFiles = current.files.map { file ->
                if (file.id == fileId) {
                    file.copy(status = status, errorMessage = errorMessage)
                } else {
                    file
                }
            }.toPersistentList()

            current.copy(files = updatedFiles)
        }
    }
}
