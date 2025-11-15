package com.example.atividade2_kotlin.data

import kotlinx.serialization.Serializable

@Serializable
data class Aluno(val nome:String, val nota1:Float, val nota2:Float, val nota3:Float)