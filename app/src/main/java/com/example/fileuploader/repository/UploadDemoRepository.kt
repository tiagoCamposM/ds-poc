package com.example.fileuploader.repository

import com.example.feature.upload.domain.UploadRepository
import com.example.feature.upload.domain.model.UploadFile
import kotlinx.coroutines.delay
import java.io.IOException
import java.util.concurrent.ConcurrentHashMap
import kotlin.time.Duration.Companion.milliseconds

private const val UPLOAD_DELAY_MILLIS = 1400L

/**
 * Repositório de demonstração para a POC.
 *
 * Regra determinística de teste:
 * - 1ª tentativa (attempt == 1): SEMPRE falha para demonstrar a UI de erro e o botão de retry.
 * - 2ª tentativa em diante (attempt >= 2): Conclui com SUCESSO.
 */
class UploadDemoRepository : UploadRepository {

    private val attemptsByFileId = ConcurrentHashMap<String, Int>()

    override suspend fun upload(file: UploadFile) {
        delay(UPLOAD_DELAY_MILLIS.milliseconds)

        val attempt = attemptsByFileId.compute(file.id) { _, previous ->
            (previous ?: 0) + 1
        } ?: 1

        // A primeira tentativa de qualquer arquivo sempre falhará para permitir testar a UI de erro e o botão de retry.
        if (attempt == 1) {
            throw IOException("Falha no envio")
        }
    }
}
