package com.example.fileuploader.factory

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.feature.upload.data.ContentResolverUploadFileResolver
import com.example.feature.upload.presentation.viewmodel.UploadViewModel
import com.example.fileuploader.repository.UploadDemoRepository
import kotlinx.coroutines.Dispatchers

class UploadDemoViewModelFactory(
    private val appContext: Context,
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (!modelClass.isAssignableFrom(UploadViewModel::class.java)) {
            error("Unknown ViewModel class: ${modelClass.name}")
        }

        val fileResolver = ContentResolverUploadFileResolver(
            contentResolver = appContext.contentResolver,
            ioDispatcher = Dispatchers.IO,
        )
        val repository = UploadDemoRepository()

        @Suppress("UNCHECKED_CAST")
        return UploadViewModel(
            fileResolver = fileResolver,
            uploadRepository = repository,
        ) as T
    }
}
