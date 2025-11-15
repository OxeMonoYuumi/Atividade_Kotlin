package com.example.atividade2_kotlin.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.atividade2_kotlin.data.Aluno

@Composable
fun MediaScreen(modifier:Modifier=Modifier,navController:NavHostController,aluno:Aluno) {
    var n1=aluno.nota1
    var n2=aluno.nota2
    var n3=aluno.nota3
    var media = (n1+n2+n3)/3

    Column(modifier=Modifier.padding(16.dp).fillMaxWidth(),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
        Text(text="Média Obtida",style=MaterialTheme.typography.headlineMedium,fontWeight=FontWeight.Bold)
        Spacer(modifier=Modifier.height(40.dp))
        Text(text="Aluno: ${aluno.nome}",style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text="Nota 1 = ${aluno.nota1}")
        Spacer(modifier = Modifier.height(8.dp))
        Text(text="Nota 2 = ${aluno.nota2}")
        Spacer(modifier = Modifier.height(8.dp))
        Text(text="Nota 3 = ${aluno.nota3}")
        Spacer(modifier = Modifier.height(8.dp))
        Text(text="Media = ${media}")
        Spacer(modifier = Modifier.height(16.dp))
        if(media<6.0){
            Text(text="Reprovado")
        } else if(media>6.0 && media <9.0){
            Text(text="Aprovado")
        } else if(media>9.0){
            Text(text="Ótimo Aproveitamento")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {navController.popBackStack()  }) { Text("Voltar") }
    }
}