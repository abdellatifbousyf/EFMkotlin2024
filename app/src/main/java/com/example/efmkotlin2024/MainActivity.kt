package com.example.efmkotlin2024

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.efmkotlin2024.ui.theme.EFMkotlin2024Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

// EX2
fun main(){
    print("entez votre nom et prenome ")
    val name = readLine() ?: ""
    println("vous etes $name")

}
//EX3
//3
class User (val name: String, val prenom: String){
    val email : String
            get() = prenom.lowercase()+"."+name.lowercase()+"@gmail.com"

}



