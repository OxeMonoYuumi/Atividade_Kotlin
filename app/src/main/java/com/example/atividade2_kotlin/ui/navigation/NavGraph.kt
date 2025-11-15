package com.example.atividade2_kotlin.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.atividade2_kotlin.data.Aluno
import com.example.atividade2_kotlin.ui.screens.CadScreen
import com.example.atividade2_kotlin.ui.screens.MediaScreen

object Routes {
    const val CAD="cadastro"
    const val MEDIA="media"

    const val ARG_ALUNO_NOME="nome"
    const val ARG_ALUNO_NOTA1="aluno_nota1"
    const val ARG_ALUNO_NOTA2="aluno_nota2"
    const val ARG_ALUNO_NOTA3="aluno_nota3"

    const val MEDIA_COMPLETO = "$MEDIA/{$ARG_ALUNO_NOME}/{$ARG_ALUNO_NOTA1}/{$ARG_ALUNO_NOTA2}/{$ARG_ALUNO_NOTA3}"

    fun buildMediaRoute(nome:String,nota1:Float,nota2:Float,nota3:Float):String{
        return "$MEDIA/$nome/$nota1/$nota2/$nota3"
    }
}

@Composable
fun AppNavGraph(){
    val navController = rememberNavController()

    NavHost(navController=navController,startDestination=Routes.CAD){
        composable(route=Routes.CAD){
            CadScreen(navController = navController)
        }
        composable(
            route=Routes.MEDIA_COMPLETO,
            arguments= listOf(
                navArgument(Routes.ARG_ALUNO_NOME) {type=NavType.StringType},
                navArgument(Routes.ARG_ALUNO_NOTA1) {type=NavType.FloatType},
                navArgument(Routes.ARG_ALUNO_NOTA2) {type=NavType.FloatType},
                navArgument(Routes.ARG_ALUNO_NOTA3) {type=NavType.FloatType}
            )){ backStackEntry ->
            val nome=backStackEntry.arguments?.getString(Routes.ARG_ALUNO_NOME)
            val nota1=backStackEntry.arguments?.getFloat(Routes.ARG_ALUNO_NOTA1)
            val nota2=backStackEntry.arguments?.getFloat(Routes.ARG_ALUNO_NOTA2)
            val nota3=backStackEntry.arguments?.getFloat(Routes.ARG_ALUNO_NOTA3)

            val aluno = if(nome !=null && nota1 !=null && nota2 !=null && nota3 !=null) Aluno(nome,nota1,nota2,nota3) else Aluno("Erro de Rota",0.0f,0.0f,0.0f)
            MediaScreen(navController=navController, aluno=aluno)
        }
    }
}