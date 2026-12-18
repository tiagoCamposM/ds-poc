package com.example.designsystem.core.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.designsystem.core.tokens.DsSpacing

@Preview(showBackground = true, name = "DsText Preview")
@Composable
private fun DsTextPreview() {
    MaterialTheme {
        Column(
            modifier = Modifier.padding(DsSpacing.md),
            verticalArrangement = Arrangement.spacedBy(DsSpacing.xs)
        ) {
            DsText(text = "Default DsText")
            DsText(
                text = "Primary Styled DsText",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Preview(showBackground = true, name = "DsButton Preview")
@Composable
private fun DsButtonPreview() {
    MaterialTheme {
        Column(
            modifier = Modifier.padding(DsSpacing.md),
            verticalArrangement = Arrangement.spacedBy(DsSpacing.xs)
        ) {
            DsButton(onClick = {}) {
                DsText("Primary DsButton")
            }
            DsOutlinedButton(onClick = {}) {
                DsText("Outlined DsButton")
            }
            DsTextButton(onClick = {}) {
                DsText("Text DsButton")
            }
            DsIconButton(onClick = {}) {
                DsIcon(imageVector = Icons.Default.Close, contentDescription = "Close")
            }
        }
    }
}

@Preview(showBackground = true, name = "DsOutlinedTextField Preview")
@Composable
private fun DsOutlinedTextFieldPreview() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(DsSpacing.md),
            verticalArrangement = Arrangement.spacedBy(DsSpacing.md)
        ) {
            var normalText by remember { mutableStateOf("Valid input") }
            DsOutlinedTextField(
                value = normalText,
                onValueChange = { normalText = it },
                label = { DsText("Email Address") },
                leadingIcon = { DsIcon(imageVector = Icons.Default.Email, contentDescription = null) },
                singleLine = true
            )

            var errorText by remember { mutableStateOf("invalid-email") }
            DsOutlinedTextField(
                value = errorText,
                onValueChange = { errorText = it },
                label = { DsText("Email Address") },
                isError = true,
                errorMessage = "Please enter a valid email address",
                singleLine = true
            )

            DsOutlinedTextField(
                value = "Disabled text",
                onValueChange = {},
                enabled = false,
                label = { DsText("Disabled Field") }
            )
        }
    }
}

@Preview(showBackground = true, name = "DsCheckBox Preview")
@Composable
private fun DsCheckBoxPreview() {
    MaterialTheme {
        Row(
            modifier = Modifier.padding(DsSpacing.md),
            horizontalArrangement = Arrangement.spacedBy(DsSpacing.xs),
            verticalAlignment = Alignment.CenterVertically
        ) {
            var checked by remember { mutableStateOf(true) }
            DsCheckBox(
                checked = checked,
                onCheckedChange = { checked = it }
            )
            DsText("Option Label")
        }
    }
}

@Preview(showBackground = true, name = "DsIcon Preview")
@Composable
private fun DsIconPreview() {
    MaterialTheme {
        Column(
            modifier = Modifier.padding(DsSpacing.md),
            verticalArrangement = Arrangement.spacedBy(DsSpacing.xs)
        ) {
            DsIcon(
                imageVector = Icons.Default.Check,
                contentDescription = "Check Icon",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Preview(showBackground = true, name = "DsShimmer Preview")
@Composable
private fun DsShimmerPreview() {
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .dsShimmer()
        )
    }
}
