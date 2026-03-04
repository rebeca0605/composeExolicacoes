package com.aulasandriod.composeaula

import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aulasandriod.composeaula.ui.theme.ComposeAulaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeAulaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TesteEstadosScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun TesteEstadosScreen(modifier: Modifier = Modifier) {
    var backgroundColor by remember {
        mutableStateOf(Color(189, 247, 255, 255))
    }
    Column(
        modifier = modifier
            .background(backgroundColor)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var nome by remember {
            mutableStateOf("")
        }

        var idade by remember {
            mutableStateOf("")
        }

        var email by remember {
            mutableStateOf("sla@email.com")
        }

        var jCompose by remember {
            mutableStateOf(false)
        }

        var xml by remember {
            mutableStateOf(false)
        }

        var sOperacional by remember {
            mutableStateOf("")
        }

        TextField(
            value = nome,
            onValueChange = { novoValor ->
                nome = novoValor
            },
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words
            ),
            placeholder = {
                Text(text = "Digite seu nome")
            },
//            label = {
//                Text(text = "Nome completo")
//            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Person Icon",
                    tint = Color(73, 140, 145, 255)
                )
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Icon",
                    tint = Color(73, 140, 145, 255)
                )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = idade,
            onValueChange = { novoValor ->
                idade = novoValor
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//            label = {
//                Text(text = "Idade")
//            },
            placeholder = {
                Text(text = "Digite sua idade")
            },

            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Person Icon",
                    tint = Color(73, 140, 145, 255)
                )
            },

            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Icon",
                    tint = Color(73, 140, 145, 255)
                )
            },

            colors = TextFieldDefaults.colors(
                focusedTextColor = Color(143, 183, 190, 255),
                unfocusedTextColor = Color(77, 154, 159, 255),
                unfocusedPlaceholderColor = Color(112, 161, 169, 255)
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            singleLine = true,
            modifier = Modifier,
            label = {
                Text(text = "Email")
            },
            placeholder = {
                Text(text = "Digite seu email")
            },

            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Person Icon",
                    tint = Color(73, 140, 145, 255)
                )
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Icon",
                    tint = Color(73, 140, 145, 255)
                )
            },
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = jCompose,
                onCheckedChange = {
                    jCompose = it
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(77, 154, 159, 255),
                    uncheckedColor = Color( 143, 183, 190, 255)
                )
            )

            Text(text = "Jetpack Compose")

        }

        Row(
            modifier = Modifier
            .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = xml,
                onCheckedChange = {
                    xml = it
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(77, 154, 159, 255),
                    uncheckedColor = Color( 143, 183, 190, 255)
                )
            )

            Text(text = "XML")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = sOperacional == "ios",
                onClick = {
                    sOperacional = "ios"
                }
            )

            Text(text = "IOS")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = sOperacional == "android",
                onClick = {
                    sOperacional = "android"
                }
            )

            Text(text = "Android")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = sOperacional == "wPhone",
                onClick = {
                    sOperacional = "wPhone"
                }
            )

            Text(text = "Windows Phone")
        }

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {backgroundColor = Color(76, 113, 115, 255) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(77, 154, 159, 255),
                    contentColor = Color(255, 255, 255, 255)
                ),
                border = BorderStroke(2.dp, color = Color(51, 103, 107, 255))
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Star icon"
                )
                Text(text = "Color 1")
            }

            OutlinedButton(
                onClick = { backgroundColor = Color(189, 247, 255, 255)},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(77, 154, 159, 255),
                    contentColor = Color(255, 255, 255, 255)
                ),
                border = BorderStroke(2.dp, color = Color(51, 103, 107, 255))
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Star icon"
                )
                Text(text = "Color 2")
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            var favoritado by remember {
                mutableStateOf(false)
            }

            if (favoritado){
                Icon(
                    modifier = Modifier.clickable{
                        favoritado = false
                    },
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Favorite Icon",
                    tint = Color(73, 140, 145, 255)
                )
            } else {

                Icon(
                    modifier = Modifier.clickable{
                        favoritado = true
                    },
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite Border Icon",
                    tint = Color(73, 140, 145, 255)
                )
            }

        }

    }
}
