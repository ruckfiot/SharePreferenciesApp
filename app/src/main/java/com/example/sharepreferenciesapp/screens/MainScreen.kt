package com.example.sharepreferenciesapp.screens

import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sharepreferenciesapp.ui.theme.Purple80
import com.example.sharepreferenciesapp.ui.theme.PurpleGrey40

@Preview

@Composable
fun MainScreen(
    onNameSaved: (String) -> Unit = {}
) {
    var name by remember { mutableStateOf("") }
    val onNameChange = { text: String ->
        name = text
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color= PurpleGrey40),
        verticalArrangement = Arrangement.spacedBy(
            space = 35.dp,
            alignment = Alignment.CenterVertically
        ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Name : $name",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        TextField(
            value = name,
            onValueChange = onNameChange
        )
        Button(
            onClick = {onNameSaved(name)},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFEF3DFA),
            )
        ) {
            Text(
                "Save Nom",
                fontSize = 28.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }

}