package com.example.myapplication

import androidx.compose.foundation.ScrollState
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun Profil(onModifier: ()-> Unit = {},
           navController: NavHostController ){
    val rappels = remember { mutableStateOf(true) }

    Scaffold(containerColor =  Color(0xFFF8FAF8)
    ) { marges->
        //ici on définit les spécificités de la page
        Column(modifier = Modifier.fillMaxSize()
            .padding(marges)
            .padding(22.dp)
            .verticalScroll(rememberScrollState())
            , verticalArrangement = Arrangement.Top
            , horizontalAlignment = Alignment.Start){

            Text(text = "DOUALA 3e · DONNÉES FICTIVES"
                , fontSize = 15.sp
                , fontWeight = FontWeight.SemiBold
                , color = Color.Gray)

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = "Mon profil"
                , fontSize = 35.sp
                , fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(30.dp))
//ici on créer un grand espace vert
            Column(modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0B4F3C), shape = RoundedCornerShape(25.dp))
                .padding(16.dp)) {

                Text(text = "MON ESPACE PERSONNEL"
                    , fontSize = 11.sp
                    , fontWeight = FontWeight.Normal
                    , color = Color.White)

                Spacer(modifier = Modifier.height(10.dp))

                Text(text = "${Utilisateur.nom}"
                    , fontSize = 25.sp
                    , fontWeight = FontWeight.SemiBold
                    , color = Color.White)

                Spacer(modifier = Modifier.height(10.dp))

                Text(text = "${Utilisateur.email}"
                    , color = Color.White)

                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier = Modifier.fillMaxWidth()) {

                    Icon(painter = painterResource(id = R.drawable.baseline_place_24)
                        , contentDescription = ""
                        , tint = Color.White
                        , modifier = Modifier.size(20.dp))

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(Utilisateur.quartier.ifBlank { "Quartier non renseigneé" }
                        , fontSize = 13.sp
                        , color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
//bouton modifier mes informations
           TextButton(onClick = onModifier) {
               Text(text = "Modifier mes informations"
                   , fontWeight = FontWeight.Bold
                   , color =  Color(0xFF0B4F3C))
           }

            Spacer(modifier = Modifier.height(18.dp))

            Text(text = "Préférences"
                , fontSize = 20.sp
                , fontWeight = FontWeight.SemiBold)

            Spacer(modifier = Modifier.height(12.dp))
//ici on reserve un espace qui aura une couleur blanche
            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.White, shape = RoundedCornerShape(25.dp))
                .padding(16.dp)
                , verticalArrangement = Arrangement.Center
                , horizontalAlignment = Alignment.CenterHorizontally) {

                Row(modifier = Modifier.fillMaxWidth()
                    , verticalAlignment = Alignment.CenterVertically) {
                    Icon(painter = painterResource(id = R.drawable.baseline_notifications_none_24)
                        , contentDescription = ""
                        , tint = Color(0xFF0B4F3C))

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Rappels et notifications", fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(text = "Pour ne rien oublier"
                            , fontSize = 12.sp
                            , color = Color.Gray)
                    }
//bouton cliquable
                    Switch(
                        checked = rappels.value,
                        onCheckedChange = {rappels.value = it},
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = Color(0xFF0B4F3C),
                            checkedThumbColor = Color.White
                        )
                    )


                }
                Spacer(modifier = Modifier.height(15.dp))
                HorizontalDivider(Modifier.padding(start = 48.dp))
                Spacer(modifier = Modifier.height(15.dp))

                Row(modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape = RoundedCornerShape(25.dp))
                    .clickable(onClick ={})
                    , verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_language_24),
                        contentDescription = "",
                        tint = Color(0xFF0B4F3C)
                    )

                    Spacer(modifier = Modifier.width(12.dp))
//le weight de modifier permet de repousser tous les élements restants vers le bout
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Langue de l'application", fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(
                            text = "Français", fontSize = 12.sp, color = Color.Gray
                        )
                    }
                    Icon(painter = painterResource(id = R.drawable.baseline_arrow_forward_ios_24)
                        , contentDescription = ""
                        , tint = Color(0xFF0B4F3C), modifier = Modifier.size(20.dp))
                }

                Spacer(modifier = Modifier.height(15.dp))
                HorizontalDivider(Modifier.padding(start = 48.dp))
                Spacer(modifier = Modifier.height(15.dp))

                Row(modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape = RoundedCornerShape(25.dp))
                    .clickable(onClick ={})
                    , verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_verified_user_24),
                        contentDescription = "",
                        tint = Color(0xFF0B4F3C)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Confidentialité", fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(
                            text = "Vos données restent sous votre contrôle", fontSize = 12.sp, color = Color.Gray
                        )
                    }
                    Icon(painter = painterResource(id = R.drawable.baseline_arrow_forward_ios_24)
                        , contentDescription = ""
                        , tint = Color(0xFF0B4F3C), modifier = Modifier.size(20.dp))
                }
            }

            Spacer(modifier = Modifier.height(25.dp))
//espace blanc
            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.White, shape = RoundedCornerShape(25.dp))
                .padding(16.dp)
                , verticalArrangement = Arrangement.Center
                , horizontalAlignment = Alignment.CenterHorizontally) {

                Row(modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape = RoundedCornerShape(25.dp))
                    .clickable(onClick = {})
                    , verticalAlignment = Alignment.CenterVertically) {

                    Icon(painter = painterResource(id = R.drawable.baseline_help_outline_24)
                        , contentDescription = ""
                        , tint = Color(0xFF0B4F3C))

                    Spacer(modifier = Modifier.width(15.dp))

                    Text(text = "Aide et assistance"
                        , fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))

                    Icon(painter = painterResource(id = R.drawable.baseline_arrow_forward_ios_24)
                        , contentDescription = ""
                        , tint = Color(0xFF0B4F3C)
                        , modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.height(15.dp))
                HorizontalDivider(modifier = Modifier.padding(start = 48.dp))
                Spacer(modifier = Modifier.height(15.dp))

                Row(modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape = RoundedCornerShape(25.dp))
                    .clickable(onClick = {})
                    , verticalAlignment = Alignment.CenterVertically) {

                    Text(text = "A propos de DémarchesFacile"
                        , modifier = Modifier
                            .weight(1f)
                            .padding(start = 40.dp))

                    Icon(painter = painterResource(id = R.drawable.baseline_arrow_forward_ios_24), contentDescription = ""
                        , tint = Color(0xFF0B4F3C)
                        , modifier = Modifier.size(20.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth()
                , horizontalArrangement = Arrangement.SpaceBetween
                , verticalAlignment = Alignment.CenterVertically
                ) {

                TextButton(onClick = {
                    //on réinitialise les données des utilisateurs
                    Utilisateur.nom = ""
                    Utilisateur.email = ""
                    Utilisateur.quartier = ""
                    //retour à la première page
                    navController.navigate("bienvenue"){
                        popUpTo(0){
                            inclusive = true
                        }
                    }
                }
                    ) {
                    Text(text = "Se déconnecter"
                        , fontWeight = FontWeight.SemiBold
                        , color = Color(0xFFAC303C))
                }

                Text(text = "Version de démonstration 1.0"
                    , fontSize = 11.sp
                    , fontWeight = FontWeight.SemiBold
                    , color = Color.Gray)
            }

        }
    }
}
//ici on créer un visuel modifier mes informations de connexion
@Composable
fun ModifierProfil(onRetour : () -> Unit = {}){
    val nom = remember { mutableStateOf(Utilisateur.nom) }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        OutlinedTextField(
            value = nom.value,
            onValueChange = {nom.value = it},
            label = {Text("Nom complet")}
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            Utilisateur.nom = nom.value.trim()
            onRetour()
        }) {Text("Enregistrer") }
    }
}

@Preview
@Composable
fun ProfilPreview(){
    val navController = rememberNavController()
    //navController factice pour que ca donne
    Profil(
        onModifier = {},
        navController = navController
    )
}