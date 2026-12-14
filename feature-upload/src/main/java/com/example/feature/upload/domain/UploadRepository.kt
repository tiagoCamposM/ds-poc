package com.example.feature.upload.domain

import com.example.feature.upload.domain.model.UploadFile

/** Upload boundary owned by the feature. Replace with the real data implementation. */
fun interface UploadRepository {
    suspend fun upload(file: UploadFile)
}
