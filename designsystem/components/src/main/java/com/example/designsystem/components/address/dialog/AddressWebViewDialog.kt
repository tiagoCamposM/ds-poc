package com.example.designsystem.components.address.dialog

import android.annotation.SuppressLint
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import com.example.designsystem.components.R
import com.example.designsystem.core.components.DsIcon
import com.example.designsystem.core.components.DsIconButton
import com.example.designsystem.core.components.DsText

private const val DIALOG_HEIGHT_FRACTION = 0.85f
private const val DIALOG_CORNER_RADIUS_DP = 16
private const val DIALOG_PADDING_DP = 12
private const val CORREIOS_CEP_URL = "https://buscacepinter.correios.com.br/app/endereco/index.php"

@Composable
fun AddressWebViewDialog(
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(DIALOG_HEIGHT_FRACTION),
            shape = RoundedCornerShape(DIALOG_CORNER_RADIUS_DP.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(DIALOG_PADDING_DP.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    DsText(
                        text = stringResource(R.string.ds_address_webview_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                    DsIconButton(onClick = onDismiss) {
                        DsIcon(
                            imageVector = Icons.Default.Close,
                            contentDescription = stringResource(R.string.ds_address_close)
                        )
                    }
                }
                HorizontalDivider()
                @SuppressLint("SetJavaScriptEnabled")
                AndroidView(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    factory = { context ->
                        WebView(context).apply {
                            webViewClient = WebViewClient()
                            settings.javaScriptEnabled = true
                            loadUrl(CORREIOS_CEP_URL)
                        }
                    }
                )
            }
        }
    }
}
