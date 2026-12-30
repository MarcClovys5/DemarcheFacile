package com.example.myapplication
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf

object Utilisateur {
    var nom by mutableStateOf("Nadia Kamga")

    var email by mutableStateOf("nadia.kamga@exemple.cm")
    var quartier by mutableStateOf("")
    val prenom: String
        get() = nom.substringBefore(" ")
}