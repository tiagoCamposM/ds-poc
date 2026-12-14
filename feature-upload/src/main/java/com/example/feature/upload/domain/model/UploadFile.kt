package com.example.feature.upload.domain.model

/** Feature-level file representation. The URI is kept opaque outside the data layer. */
data class UploadFile(
    val id: String,
    val uri: String,
    val displayName: String,
    val mimeType: String?,
    val sizeBytes: Long?,
)
