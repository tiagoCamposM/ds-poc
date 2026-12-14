package com.example.feature.upload.domain

import com.example.feature.upload.domain.model.UploadFile

/** Converts platform document references into the feature's file model. */
fun interface UploadFileResolver {
    suspend fun resolve(uriStrings: List<String>): List<UploadFile>
}
