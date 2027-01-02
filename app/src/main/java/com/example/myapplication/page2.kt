package com.example.myapplication

import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldLabelScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.Utilisateur.email

@Composable
fun InscripTion(onRetour:()-> Unit = {},
                onConnexion:()-> Unit = {},
                onInscrit:() -> Unit = {}
){ //remember garde ce que l'utilisateur tape
    var nom by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var mdp by remember { mutableStateOf("") }
    var erreurNom by remember { mutableStateOf("") }
    var visible by remember { mutableStateOf(false) }
    var erreurEmail by remember { mutableStateOf("") }
    var erreurMdp by remember { mutableStateOf("") }


     Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF8FAF8))
        .padding(24.dp)
        .verticalScroll(rememberScrollState())
        , verticalArrangement = Arrangement.Top
        , horizontalAlignment = Alignment.Start){

        Row(modifier = Modifier.fillMaxWidth()
            , horizontalArrangement = Arrangement.SpaceBetween
            , verticalAlignment = Alignment.CenterVertically) {

            Text(text = "DémarchesFacile"
                , fontSize = 20.sp
                , fontWeight = FontWeight.Bold
                , color = Color(0xFF0B4F3C))

            TextButton(onClick = onRetour
                , colors = ButtonDefaults
                    .textButtonColors(
                     containerColor = Color.Transparent)) {

                Text(text = "Retour"
                    , fontWeight = FontWeight.SemiBold
                    , fontSize = 14.sp
                    , color = Color(0xFF0B4F3C)
                    )
            }
        }
        Spacer(modifier = Modifier.height(48.dp))

        Text(text = "VOTRE ESPACE PERSONNEL"
            , fontSize = 11.sp
            , color = Color(0xFF0B4F3C)
            , fontWeight = FontWeight.SemiBold
            )

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Un compte,\nmoins d'incertitude."
            , fontSize = 28.sp
            , fontWeight = FontWeight.Bold
            , color = Color(0xFF182E27))

        Spacer(modifier = Modifier.height(7.dp))

        Text(text = "Préparez vos dossiers et gardez vos démarches \nà portée de main."
            , fontSize = 14.sp
            , fontWeight = FontWeight.Normal
            , color = Color(0xFF5E7067))

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(color = Color(0xFFE1EFE5), shape = RoundedCornerShape(30.dp))
            .padding(6.dp)){

            TextButton(onClick = onConnexion
                , colors = ButtonDefaults
                    .textButtonColors(containerColor = Color.Transparent, contentColor = Color(0xFF5E7067))
                , modifier = Modifier.weight(1f).fillMaxHeight()){

                Text(text = "Connexion"
                    , fontSize = 18.sp
                    , fontWeight = FontWeight.SemiBold)
            }

            TextButton(onClick = {}
                , colors = ButtonDefaults
                    .textButtonColors(containerColor = Color.White, contentColor = Color(0xFF0B4F3C))
                , modifier = Modifier.weight(1f).fillMaxHeight()) {

                Text(text = "Inscription"
                    , fontSize = 18.sp
                    , fontWeight = FontWeight.SemiBold)
            }


        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(text = "Nom complet", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = nom,//texte afficher dans le champ
            onValueChange = {nom = it},//enregistre ce que l'on tape;it est le nouveau texte
            placeholder = {Text("Nadia Kamga", color = Color.Gray)},//exemple qui disparaît dès que l'on éccrit
            singleLine = true,//garde le texte sur une seule ligne
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),//capitalization met une majuscule à chaque mot
            shape = RoundedCornerShape(16.dp),//arrondit les bords
            modifier = Modifier.fillMaxWidth(),
            isError = erreurNom != "",
            supportingText = {if (erreurNom != "") Text(erreurNom)}
        )//donne toute la largeur

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Adresse e-mail", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            placeholder = {Text("nadia.kamga@exemple.cm", color = Color.Gray)},
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),//keyboardType.Email affiche un clavier avec @
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
            isError = erreurEmail != "",
            supportingText = {if (erreurEmail != "")Text(erreurEmail)},)

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Mot de passe", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = mdp,
            onValueChange = {mdp = it},
            placeholder = {Text("\u2022".repeat(12), color = Color.Gray)},
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation =
                if(visible) VisualTransformation.None
                else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = {visible = !visible}) {
                    Icon(
                        painter = painterResource(
                            if (visible) R.drawable.baseline_visibility_off_24
                            else R.drawable.baseline_visibility_24
                        ),
                        contentDescription = "Afficher ou masquer"
                    )
                }
            },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
            isError = erreurMdp != "",
            supportingText = {if (erreurMdp != "")Text(erreurMdp)},)

        Spacer(modifier = Modifier.height(30.dp))

         val identification = remember { Identification() }
         val context = LocalContext.current

        Button(onClick = {
            erreurNom = when{
                nom.isBlank() -> "Entrez votre nom complet"
                nom.trim().split(" ").size <2 -> "Entrez le prénom et le nom"
                nom.any{ it.isDigit()} -> "Le nom ne doit pas avoir de chiffres"
                else ->""
            }
            erreurEmail =
                if (Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches())""
                else "Adresse e-mail invalide"
            erreurMdp =
                if (mdp.length >= 8)"" else "8 caractères minimum"

            if(erreurNom == "" && erreurEmail == "" && erreurMdp == ""){
                identification.inscrire(email.trim(),mdp){succes,erreur->
                    if (succes) {
                        Utilisateur.nom = nom.trim()
                        Utilisateur.email = email.trim()
                        onInscrit()
                    }else{
                        Toast.makeText(context,erreur ?:"Echec", Toast.LENGTH_LONG).show()
                    }
                }

            }

        }
            , colors = ButtonDefaults.textButtonColors(containerColor = Color(0xFF0B4F3C))
            , modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)) {

            Text(text = "Créer mon compte"
                , fontWeight = FontWeight.Bold
                , fontSize = 16.sp, color = Color.White)
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(text = "DEMONSTRATION*DONNEES FICTIVES"
            , fontSize = 12.sp
            , fontWeight = FontWeight.SemiBold
            , color = Color(0xFF5E7067), modifier = Modifier.align(Alignment.CenterHorizontally))

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Aucune donnée personnelle n'est envoyée"
            , fontSize = 12.sp
            , fontWeight = FontWeight.SemiBold
            , color = Color(0xFF5E7067), modifier = Modifier.align(Alignment.CenterHorizontally))




    }

}
@Preview
@Composable
fun InscripTionPreview(){
    InscripTion()
}