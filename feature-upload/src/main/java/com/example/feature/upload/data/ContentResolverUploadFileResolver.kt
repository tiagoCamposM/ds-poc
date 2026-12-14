package com.example.feature.upload.data

import android.content.ContentResolver
import android.net.Uri
import android.provider.OpenableColumns
import com.example.feature.upload.domain.UploadFileResolver
import com.example.feature.upload.domain.model.UploadFile
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class ContentResolverUploadFileResolver(
    private val contentResolver: ContentResolver,
    private val ioDispatcher: CoroutineDispatcher,
) : UploadFileResolver {

    override suspend fun resolve(uriStrings: List<String>): List<UploadFile> =
        withContext(ioDispatcher) {
            uriStrings.distinct().mapNotNull(::resolveOne)
        }

    private fun resolveOne(uriString: String): UploadFile? {
        return try {
            val uri = Uri.parse(uriString)
            var displayName = DEFAULT_FILE_NAME
            var sizeBytes: Long? = null

            contentResolver.query(
                uri,
                PROJECTION,
                null,
                null,
                null,
            )?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (nameIndex >= 0) {
                        displayName = cursor.getString(nameIndex)
                            ?.takeIf(String::isNotBlank)
                            ?: DEFAULT_FILE_NAME
                    }

                    val sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE)
                    if (sizeIndex >= 0 && !cursor.isNull(sizeIndex)) {
                        sizeBytes = cursor.getLong(sizeIndex)
                    }
                }
            }

            UploadFile(
                id = uriString,
                uri = uriString,
                displayName = displayName,
                mimeType = contentResolver.getType(uri),
                sizeBytes = sizeBytes,
            )
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            // An inaccessible or revoked document is ignored without failing other selections.
            null
        }
    }

    private companion object {
        const val DEFAULT_FILE_NAME = "Arquivo"
        val PROJECTION = arrayOf(
            OpenableColumns.DISPLAY_NAME,
            OpenableColumns.SIZE,
        )
    }
}
