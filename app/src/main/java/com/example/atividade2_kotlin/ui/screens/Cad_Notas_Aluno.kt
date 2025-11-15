package com.example.atividade2_kotlin.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.atividade2_kotlin.ui.navigation.Routes

@Composable
fun CadScreen(modifier:Modifier=Modifier,navController:NavHostController) {
    var nome by remember { mutableStateOf("") }
    var nota1 by remember { mutableStateOf("") }
    var nota2 by remember { mutableStateOf("") }
    var nota3 by remember { mutableStateOf("") }
    val isDataValid = nome.isNotBlank() && nota1.toFloatOrNull() !=null && nota2.toFloatOrNull() !=null && nota3.toFloatOrNull() !=null

    Card(modifier=Modifier.fillMaxWidth()){
        Column(modifier=Modifier
            .padding(16.dp)
            .fillMaxWidth(), horizontalAlignment=Alignment.CenterHorizontally, verticalArrangement=Arrangement.spacedBy(16.dp)){
            Text("Calculadora de Média",style=MaterialTheme.typography.headlineMedium, color=Color.Blue,fontWeight=FontWeight.Bold)
            OutlinedTextField(value=nome,onValueChange={nome=it},label={Text("Nome")},modifier= Modifier.fillMaxWidth())
            OutlinedTextField(value=nota1, onValueChange={nota1=it}, label={Text("Nota 1")},modifier= Modifier.fillMaxWidth())
            OutlinedTextField(value=nota2, onValueChange={nota2=it}, label={Text("Nota 2")},modifier= Modifier.fillMaxWidth())
            OutlinedTextField(value=nota3, onValueChange={nota3=it}, label={Text("Nota 3")},modifier= Modifier.fillMaxWidth())
            Button(onClick = {if (isDataValid){
                val nomeAluno=nome
                val nota1=nota1.toFloat()
                val nota2=nota2.toFloat()
                val nota3=nota3.toFloat()
                val route= Routes.buildMediaRoute(nomeAluno,nota1,nota2,nota3)
                navController.navigate(route)
            } }, enabled=isDataValid) { Text("Calcular Media") }
        }
    }
}