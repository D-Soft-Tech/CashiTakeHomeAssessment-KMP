package com.adebayo.cashitakehomeassessment.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adebayo.cashitakehomeassessment.R
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.adebayo.cashitakehomeassessment.presentation.uiUtils.UiUtil.getIcon

@Composable
fun AppTextInputField(
    text: String,
    hint: String,
    leadingIconImageVector: ImageVector,
    modifier: Modifier = Modifier,
    textType: KeyboardType = KeyboardType.Text,
    onTextChanged: (newText: String) -> Unit
) {
    OutlinedTextField(
        value = text,
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(20.dp))
            .border(1.dp, Color.Transparent, RoundedCornerShape(8.dp))
            .padding(horizontal = 5.dp, vertical = 5.dp),
        onValueChange = {
            onTextChanged.invoke(it)
        },
        leadingIcon = {
            Icon(
                imageVector = leadingIconImageVector,
                contentDescription = hint,
                tint = Color.Gray
            )
        },
        placeholder = {
            Text(text = hint)
        },
        shape = RoundedCornerShape(20.dp),
        keyboardOptions = KeyboardOptions(keyboardType = textType),
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.Transparent,
            focusedContainerColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent, // Removes underline
            focusedIndicatorColor = Color.Transparent,   // Removes underline
            cursorColor = Color.Black,
            focusedLabelColor = Color.Gray,
            unfocusedLabelColor = Color.Gray
        ),
        singleLine = true
    )
}

@Composable
@Preview(showBackground = true)
fun TextInputFieldPreview(modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        modifier = modifier.padding(10.dp)
    ) {
        var text by remember { mutableStateOf("") }
        AppTextInputField(
            text,
            "Recipient's Email",
            Icons.Default.Email,
            Modifier,
            KeyboardType.Number
        ) {
            text = it
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectCurrencyDropdown(
    modifier: Modifier = Modifier,
    selectedOption: SupportedCurrency = SupportedCurrency.USD,
    onItemSelected: (SupportedCurrency) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
    ) {
        OutlinedTextField(
            value = selectedOption.fullName,
            onValueChange = {},
            readOnly = true,
            modifier = modifier
                .fillMaxWidth()
                .menuAnchor(),
            label = { Text(stringResource(R.string.currency)) },
            leadingIcon = {
                Icon(
                    painter = painterResource(selectedOption.getIcon()), // Your money bag icon
                    contentDescription = null,
                    tint = Color.Gray,
                    modifier = modifier.size(25.dp)
                )
            },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Gray,
                unfocusedBorderColor = Color.LightGray,
                focusedLabelColor = Color.Gray,
                cursorColor = Color.Gray,
                // Set the container color directly in colors
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White
            )
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            SupportedCurrency.entries.forEach {
                DropdownMenuItem(
                    text = { Text(it.fullName) },
                    onClick = {
                        onItemSelected.invoke(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun SelectCurrencyDropdownPreview(modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        modifier = modifier.padding(10.dp)
    ) {
        var selectedCurrency by remember { mutableStateOf(SupportedCurrency.USD) }

        SelectCurrencyDropdown(Modifier, selectedCurrency) {
            selectedCurrency = it
        }
    }
}