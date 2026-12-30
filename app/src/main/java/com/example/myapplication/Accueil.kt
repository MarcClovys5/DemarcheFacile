package com.example.myapplication

import android.graphics.ColorFilter
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalDensity
import kotlinx.coroutines.launch

@Composable
fun Accueil(prenom: String = "Nadia",demarche: Demarche? = null,nombreNotifications: Int = 0,onNotifications:() -> Unit = {},onAdministration:() -> Unit = {} ) {
    /* les val ici sont la pour permettre de relier le bouton glisser et le row suivant*/
    val defilement = rememberScrollState()
    val portee = rememberCoroutineScope ()
    val pas = with(LocalDensity.current){130.dp.roundToPx()}

    
Scaffold( containerColor = Color(0xFFDCE5DE)) {marges -> Column(modifier = Modifier
    .fillMaxSize()
    .background(color = Color(0xFFF8FAF8))
    .padding(marges)
    .verticalScroll(rememberScrollState())
    .padding(16.dp)
    , verticalArrangement = Arrangement.Top
    , horizontalAlignment = Alignment.Start) {

    Text(text = "DOUALA 3e - DONNEES FICTIVES"
        , fontSize = 15.sp
        , fontWeight = FontWeight.SemiBold
        , color = Color(0xFF5E7067))

    Spacer(modifier = Modifier.height(18.dp))
    //dans le row qui suit on va mettre du text et un bouton cloche pour les notifications

    Row(modifier = Modifier.fillMaxWidth()
        , horizontalArrangement = Arrangement.SpaceBetween
        , verticalAlignment = Alignment.CenterVertically) {

        Text(text = "Bonjour, $prenom"
            , fontSize = 35.sp
            , fontWeight = FontWeight.SemiBold)

        //badgeBox pour afficher le point rouge dans le bouton
        BadgedBox(badge = {if (nombreNotifications > 0){
            Badge(containerColor = Color(0xFFAC303C), modifier = Modifier.size(8.dp).offset(-5.dp,5.dp)){} } }) {
            Button(onClick = onNotifications
                , contentPadding = PaddingValues(0.dp), shape = CircleShape
                , modifier = Modifier
                    .width(45.dp)
                    .height(45.dp)
                , colors = ButtonDefaults.textButtonColors(containerColor = Color.White, contentColor = Color(0xFF0B4F3C))) {

                Icon(painter = painterResource(id = R.drawable.baseline_notifications_none_24)
                    , contentDescription = "cloche"
                    , modifier = Modifier.size(25.dp))}


        }

    }

    Spacer(modifier = Modifier.height(6.dp))

    Text(text = "Un pas de plus, en toute confiance."
        , fontSize = 18.sp
        , fontWeight = FontWeight.Medium
        , color = Color(0xFF5E7067))

    Spacer(modifier = Modifier.height(8.dp))


    BarreRecherche()//appel de la fonction BarreRecherche()

    Spacer(modifier = Modifier.height(12.dp))
//dans la column qui suit  on crée un grand espace de couleur vert qui contient du text et un Row
    Column (modifier = Modifier
        .fillMaxWidth()
        .height(140.dp)
        .background(Color(0xFF0B4F3C), shape = RoundedCornerShape(20.dp))
        .padding(14.dp)){
        Text(text = "Vos demarches,\n en toute simplicité."
            , fontSize = 30.sp
            , fontWeight = FontWeight.Bold, color = Color.White)

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = "consultez les documents"
                , fontSize = 16.sp
                , fontWeight = FontWeight.Medium
                , color = Color.White
                , modifier = Modifier.weight(1f)
            )

            IconButton(onClick = {}) {

                Icon(painter = painterResource(id = R.drawable.baseline_arrow_forward_ios_24)
                    , contentDescription = "flèche"
                    , tint = Color.White
                    , modifier = Modifier.size(25.dp))
            }
        }

    }

    Spacer(modifier = Modifier.height(10.dp))

//pour faire une banière qui defile
    Row(modifier = Modifier.fillMaxWidth()
        , horizontalArrangement = Arrangement.SpaceBetween
        , verticalAlignment = Alignment.CenterVertically) {

        Text(text = "Explorer par catégorie"
            , fontSize = 24.sp
            , fontWeight = FontWeight.SemiBold)

        TextButton (onClick = {
            portee.launch {
                //defilement connait la position actuelle (value) et la position maximale(maxValue)
                if(defilement.value >= defilement.maxValue)
                    //fait glisser en douceur .C'est une opération qui prend du temps,on la lance avec portee.launch
                    defilement.animateScrollTo(0)//retour au debut
                else
                    //pas est la distance d'un clic, convertie en pixels
                    defilement.animateScrollTo(defilement.value + pas)
            }
        }, contentPadding = PaddingValues(0.dp)
        ) {
            //contentPadding nous permettra de renvoyer le text vers l'autre bout
            Text(text = "Glisser"
                , fontSize = 16.sp
                , fontWeight = FontWeight.SemiBold
                , color = Color(0xFF0B4F3C))

            Spacer(modifier = Modifier.width(2.dp))

            Icon(painter = painterResource(id = R.drawable.baseline_arrow_forward_24)
                , contentDescription = "une flèche"
                , tint = Color(0xFF0B4F3C)
                , modifier = Modifier.size(18.dp))
        }


    }

    Spacer(modifier = Modifier.height(4.dp))

    // pour faire un row cliquable ici on combine column et une icone et sur la column on ajoute .clickable()

    Row(modifier = Modifier.fillMaxWidth().horizontalScroll(defilement)
        , horizontalArrangement = Arrangement.spacedBy(15.dp)) {
//pour rendre tout cliquable on utilise clickable()
        Column(modifier = Modifier
            .width(115.dp)
            .height(80.dp)
            .clip(shape = RoundedCornerShape(15.dp))
            .background(color = Color.White)
            .clickable(onClick = {})
            , verticalArrangement = Arrangement.Center
            , horizontalAlignment = Alignment.CenterHorizontally) {

            Image(painter = painterResource(id = R.drawable.feuille3)
                , contentDescription = "feuille", colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color(0xFF0B4F3C))
                , modifier = Modifier.size(28.dp))

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "Etat civil", fontWeight = FontWeight.Medium)
        }

        Column(modifier = Modifier
            .width(115.dp)
            .height(80.dp)
            .clip(shape = RoundedCornerShape(15.dp))
            .background(color = Color.White)
            .clickable(onClick = {})
            , verticalArrangement = Arrangement.Center
            , horizontalAlignment = Alignment.CenterHorizontally) {

            Image(painter = painterResource(id = R.drawable.cni)
                , contentDescription = "feuille", colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color(0xFF0B4F3C))
                , modifier = Modifier.size(35.dp))

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "Identification", fontWeight = FontWeight.Medium)
        }

        Column(modifier = Modifier
            .width(115.dp)
            .height(80.dp)
            .clip(shape = RoundedCornerShape(15.dp))
            .background(color = Color.White)
            .clickable(onClick = {})
            , verticalArrangement = Arrangement.Center
            , horizontalAlignment = Alignment.CenterHorizontally) {

            Image(painter = painterResource(id = R.drawable.balance)
                , contentDescription = "feuille", colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color(0xFF0B4F3C))
                , modifier = Modifier.size(28.dp))

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "Judiciaire", fontWeight = FontWeight.Medium)
        }

        Column(modifier = Modifier
            .width(115.dp)
            .height(80.dp)
            .clip(shape = RoundedCornerShape(15.dp))
            .background(color = Color.White)
            .clickable(onClick = {})
            , verticalArrangement = Arrangement.Center
            , horizontalAlignment = Alignment.CenterHorizontally) {

            Image(painter = painterResource(id = R.drawable.admin)
                , contentDescription = "feuille", colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color(0xFF0B4F3C))
                , modifier = Modifier.size(28.dp))

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "Administratif", fontWeight = FontWeight.Medium)
        }


    }

    Spacer(modifier = Modifier.height(12.dp))

    //Row pour ajouter du text et un textbutton toutvoir

    Row(modifier = Modifier.fillMaxWidth()
        , horizontalArrangement = Arrangement.SpaceBetween
        , verticalAlignment = Alignment.CenterVertically) {

        Text(text = "Documents populaires"
            , fontSize = 24.sp
            , fontWeight = FontWeight.SemiBold)

        TextButton(onClick = {}, contentPadding = PaddingValues(0.dp)) {
            Text(text = "Tout voir"
                , fontWeight = FontWeight.SemiBold, color = Color(0xFF0B4F3C))
        }
    }
//ici on crée un Row qui contiendra une boxe un column et une icone
    Row(modifier = Modifier
        .fillMaxWidth()
        .clip(shape = RoundedCornerShape(16.dp))
        .background(color = Color.White)
        .clickable(onClick = {})
        .padding(10.dp)
        , verticalAlignment = Alignment.CenterVertically) {

        Box(modifier = Modifier.size(45.dp).background(color = Color(0xFFE4EBE5), shape = RoundedCornerShape(12.dp)
        ), contentAlignment = Alignment.Center){
            Image(painter = painterResource(id = R.drawable.feuille3)
                , contentDescription = "", colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color(0xFF0B4F3C))
                , modifier = Modifier.size(25.dp))
        }

        Spacer(modifier = Modifier.width(12.dp))
//weight(1f) permet de prendre l'espace restant et ici ça va renvoyer la flèce de l'autre coté
        Column(modifier = Modifier.weight(1f)) {

            Text(text = "Acte de naissance", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Text(text = "Etat civil - 1500 FCFA", fontSize = 12.sp, color = Color.Gray)
        }

        Icon(painter = painterResource(id = R.drawable.baseline_arrow_forward_ios_24)
            , contentDescription = ""
            , tint = Color.Gray
            , modifier = Modifier.size(16.dp))
    }

    Spacer(modifier = Modifier.height(14.dp))

//on crée un Row qui contiendra une boxe un column et une icone
    Row(modifier = Modifier
        .fillMaxWidth()
        .clip(shape = RoundedCornerShape(16.dp))
        .background(color = Color.White)
        .clickable(onClick = {})
        .padding(10.dp)
        , verticalAlignment = Alignment.CenterVertically) {

        Box(modifier = Modifier.size(45.dp).background(color = Color(0xFFE4EBE5), shape = RoundedCornerShape(12.dp)
        ), contentAlignment = Alignment.Center){
            Image(painter = painterResource(id = R.drawable.cni)
                , contentDescription = "", colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color(0xFF0B4F3C))
                , modifier = Modifier.size(35.dp))
        }

        Spacer(modifier = Modifier.width(12.dp))
//weight(1f) permet de prendre l'espace restant et ici ça va renvoyer la flèce de l'autre coté
        Column(modifier = Modifier.weight(1f)) {

            Text(text = "Carte nationale d'identité", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Text(text = "Identification - 10 000 FCFA", fontSize = 12.sp, color = Color.Gray)
        }

        Icon(painter = painterResource(id = R.drawable.baseline_arrow_forward_ios_24)
            , contentDescription = ""
            , tint = Color.Gray
            , modifier = Modifier.size(16.dp))
    }

    Spacer(modifier = Modifier.height(6.dp))

    Text(text = "Reprendre ma démarche"
        , fontSize = 24.sp
        , fontWeight = FontWeight.SemiBold)

    Spacer(modifier = Modifier.height(10.dp))


CarteDemarche(demarche)

    Spacer(modifier = Modifier.height(8.dp))

  }


 }
}
/*
//fonction pour la bottomBar
@Composable
fun BarreBas(depart: Int = 0){
    val  vert = Color(0xFF0B4F3C) //couleur défini une fois et réutilisée
    val elements = listOf(
        //liste de paire
        "Accueil" to R.drawable.baseline_home_24,
        "Documents" to R.drawable.baseline_description_24,
        "Démarches" to R.drawable.baseline_folder_24,
        "Favoris" to R.drawable.baseline_favorite_border_24,
        "Profil" to R.drawable.baseline_person_24
    )
    //choisi  contient le numéro de l'onglet actif à partir de 0 (0 = Accueil, 4 = Profil)
    //mutableStateOf() permet de redessiner la barre quand ce numéro change
    //remember conserve la valeur entre deux dessins.
    var choisi by remember { mutableStateOf(depart) }
    Column {
        //place la ligne au-dessus de la barre
        HorizontalDivider(color = Color(0xFFE0E6E4))//ligne de séparation
        //la barre, qui répartit les onglets à largeur égale.
        NavigationBar(containerColor = Color.White) {

            //parcours la liste et crée un onglet par élément, avec son numéro(index) et sa paire(titre,icone) pour éviter d'ecrire 5fois la même code
            elements.forEachIndexed { index, (titre,icone) -> NavigationBarItem(
                selected = choisi == index,//vrai pour l'onglet actif
                onClick = {choisi = index},//au clic, cet onglet devient actif.
                icon = {Icon(painterResource(icone), contentDescription = "")},//l'image
                label = {Text(titre, fontSize = 10.sp, maxLines = 1)},//le texte
                //cache la pastille derrière l'icone
                colors = NavigationBarItemDefaults.colors(
                    //couleur de l'onglet sélectionné
                    selectedIconColor = vert,
                    selectedTextColor = vert,
                    //couleur de l'onglet non selectionné
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = Color.Transparent
                )


            )//fin de NavigationBarItem
            }//fin de forEachIndexed
        }//fin de NavigationBar
    }//fin de Column
}*/

//fonction pour faire la recherche et la barre de recherche
@Composable
fun BarreRecherche(){
    val texte = remember { mutableStateOf("") }//garde ce que l'utilisateur tape, vide au départ

    TextField(//la zone de saisie
        value = texte.value,//affiche le texte gardé en mémoire
        onValueChange = {texte.value = it},// à chaque lettre tapée, it (le nouveau texte) est enregistré.sans cette ligne rien ne s'écrirait
        placeholder = {Text("Quel document recherchez-vous ?"//texte gris qui disparaît dès qu'on tape
            , fontSize = 14.sp
            ,color = Color(0xFF5E7067)
            ,maxLines = 1)
        },
        leadingIcon = {//icone à gauche
            Icon(
                painterResource(R.drawable.baseline_search_24)
                , contentDescription = "Recherche"
                , tint = Color(0xFF0B4F3C)
            )
        },
        singleLine = true,//le texte reste sur une seule ligne
        shape = RoundedCornerShape(28.dp),//arrindit fortement les bords
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFFEDF2EF),//couleur de fond, quand on écrit dans le champ
            unfocusedContainerColor = Color(0xFFEDF2EF),//couleur quand on n'y est pas
            focusedIndicatorColor = Color.Transparent,//cache le trait de soulignement de TextField
            unfocusedIndicatorColor = Color.Transparent
        ),
        modifier = Modifier.fillMaxWidth() //prend toute la largeur
    )
}
//on va definir une fonction pour modeliser la jauge et voir l'historique des documents et leur avancement
data class Demarche(val titre: String, val progression: Int)//modèle d'une démarche:son nom et son avancement de 0 à 100
@Composable
fun CarteDemarche(demarche:Demarche?,onclick:()-> Unit  ={}){
    val vert = Color(0xFF0B4F3C)

    if (demarche == null){
        Text("Vous n'avez aucun document pour l'instant", color = Color.Gray)
        return

    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFFE1EFE5))
            .clickable{onclick()}
            .padding(12.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween) {
            Text(demarche.titre, fontWeight = FontWeight.SemiBold, color = vert)
            Text("${demarche.progression} %",//insère ma valeur dans le text
                fontWeight = FontWeight.SemiBold, color = vert)
        }

        Spacer(Modifier.height(10.dp))

        LinearProgressIndicator(
            progress = {demarche.progression / 100f },
            color = vert,//partie remplie en couleur
            trackColor = Color.White,//le reste
            modifier = Modifier.fillMaxWidth().height(8.dp)
        )


    }
}

@Preview
@Composable
fun AccueilPreview(){
    Accueil()
}