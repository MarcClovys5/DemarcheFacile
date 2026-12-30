package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DecouVerte(onCommencer:()-> Unit = {}){
    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF8FAF8))
        .padding(24.dp)
        .verticalScroll(rememberScrollState())
    , verticalArrangement = Arrangement.Top
    , horizontalAlignment = Alignment.CenterHorizontally){
/*le row est la pouur nous permettre les éléments sur l'horizontal
fillmaxWidth() permet d'occuper toute la largeur disponible
spaceBetween permet de faire l'espace entre les éléments du row genre il met les éléments au bout de l'espace disponible
 */
        Row(modifier = Modifier
            .fillMaxWidth()
            , horizontalArrangement = Arrangement.SpaceBetween
            , verticalAlignment = Alignment.CenterVertically
        ){
            Text(text = "DémarchesFacile"
            , fontSize = 20.sp
            , fontWeight = FontWeight.Bold
            , color = Color(0xFF0B4F3C))


             TextButton(onClick = {}
                /*color=ButtonDefaults.textButtonColors() permet de colorier la zone du bouton
                containerColor permet de donner la couleur proprement dit*/
            , colors = ButtonDefaults.textButtonColors(
                containerColor = Color.Transparent
            )) {
                Text(text = "Passer"
                , fontSize = 14.sp
                , fontWeight = FontWeight.SemiBold
                , color = Color(0xFF0B4F3C))
            }

        }

        Spacer(modifier = Modifier.height(30.dp))

        Box(modifier = Modifier
            .height(280.dp)
            .width(370.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(color = Color(0xFFE1EFE5))
            .padding(16.dp)){

            Box(modifier = Modifier
                .height(30.dp)
                .width(205.dp)
                .clip(RoundedCornerShape(38.dp))
                .background(color = Color.White)
                .padding(8.dp)
                ){
                Text(text = "VOTRE DOSSIER, EN CLAIR"
                , fontSize = 12.sp
                , fontWeight = FontWeight.Bold
                , color = Color(0xFF0B4F3C))

            }


            Box(modifier = Modifier
                .align(Alignment.Center)
                .padding(top = 30.dp)
                .height(165.dp)
                .width(250.dp)
                .background(color = Color.White, shape = RoundedCornerShape(16.dp))){
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp),
                    //Arrangement.spacedBy() permet de définir l'espace entre les elements du row
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    Image(painter = painterResource(id = R.drawable.feuille2),
                        contentDescription = "image d'une feuille ",
                        modifier = Modifier.size(30.dp),
                        //colorFilter permet de colorier une image
                        colorFilter = ColorFilter.tint(Color(0xFF0B4F3C))
                        )

                    Text(text = "Acte de naissance"
                    , fontSize =16.sp
                    , fontWeight = FontWeight.SemiBold)

                }

                Text(text = "Chaque pièce trouve sa place."
                , modifier = Modifier.padding(start = 14.dp, top= 58.dp)
                , Color(0xFF8A9A96)
                , fontSize = 10 .sp)

//ici on créer un Column qui contiendra des Row pour les puces
                Column(modifier = Modifier
                    .fillMaxWidth().padding(start = 16.dp, top = 85.dp)
                , verticalArrangement = Arrangement.spacedBy(10.dp)
                , horizontalAlignment = Alignment.CenterHorizontally) {

                    Row(modifier = Modifier
                        .fillMaxWidth()
                    , horizontalArrangement = Arrangement.spacedBy(10.dp)
                    , verticalAlignment = Alignment.CenterVertically) {

                        Icon(painter = painterResource(id = R.drawable.baseline_check_24)
                        , contentDescription = "un juste"
                        , modifier = Modifier
                            .size(13.dp)
                        , tint = Color(0xFF0B4F3C)

                        )

                        Spacer(modifier = Modifier
                            .height(5.dp)
                            .fillMaxWidth(0.55f)
                            .background(color = Color(0xFFE1EFE5), shape = RoundedCornerShape(2.dp))

                        )


                    }

                    Row(modifier = Modifier
                        .fillMaxWidth()
                        , horizontalArrangement = Arrangement.spacedBy(10.dp)
                        , verticalAlignment = Alignment.CenterVertically) {

                        Icon(painter = painterResource(id = R.drawable.baseline_check_24)
                            , contentDescription = "un juste"
                            , modifier = Modifier
                                .size(13.dp)
                            , tint = Color(0xFF0B4F3C)

                        )

                        Spacer(modifier = Modifier
                            .height(5.dp)
                            .fillMaxWidth(0.45f)
                            .background(color = Color(0xFFE1EFE5), shape = RoundedCornerShape(2.dp))

                        )




                    }

                    Row(modifier = Modifier
                        .fillMaxWidth()
                        , horizontalArrangement = Arrangement.spacedBy(10.dp)
                        , verticalAlignment = Alignment.CenterVertically) {

                        Icon(painter = painterResource(id = R.drawable.baseline_check_24)
                            , contentDescription = "un juste"
                            , modifier = Modifier
                                .size(13.dp)
                            , tint = Color(0xFF0B4F3C)

                        )

                        Spacer(modifier = Modifier
                            .height(5.dp)
                            .fillMaxWidth(0.35f)
                            .background(color = Color(0xFFE1EFE5), shape = RoundedCornerShape(2.dp))

                        )


                    }

                }
/*tout d'abord on définit une boxe qui contiendra l'étiquette
* puis on utilise d'abord align(Alignement.BottomEnd) pour le fixer à la fin
* puis on ajoute un offset pour gérer les décalages
* offset prend en paramètre x et y
* x positif pour décaler à droite et négatif pour la gauche
* y positif pour monter et négatif pour descendre
* et enfin on ajoute height pour la hauteur et width pour la largeur
* et background pour la couleur et aussi les bordures gâce à shape */
                Box(modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = (22).dp, y = 15.dp)
                    .height(34.dp)
                    .width(165.dp)
                    .background(Color(0xFF0B4F3C), shape = RoundedCornerShape(38.dp))
                    ){

                    Text(text = "Tout est prêt"
                        , fontSize = 14.sp
                        , fontWeight = FontWeight.Normal
                        , color = Color.White
                        , modifier = Modifier
                            .padding(start = 14.dp).align(Alignment.CenterStart)

                        )
                }

            }

        }

        Spacer(modifier = Modifier.height(22.dp))

        Column(modifier = Modifier.fillMaxWidth()
        , verticalArrangement = Arrangement.Center
        , horizontalAlignment = Alignment.CenterHorizontally) {

            Text(text = "Vos démarches,\n un pas à la fois."
                , fontWeight = FontWeight.Bold
                , fontSize = 30.sp)

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Les bonnes informations au bon moment, \n sans déplacements inutiles"
                , color = Color(0xFF8A9A96)
                , textAlign = TextAlign.Center
                , fontSize = 16.sp )

        }
        Spacer(modifier = Modifier.height(30.dp))
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(start =16.dp)
        , verticalArrangement = Arrangement.spacedBy(20.dp)
        , horizontalAlignment = Alignment.CenterHorizontally){

            Row(modifier = Modifier.fillMaxWidth()
                , horizontalArrangement = Arrangement.spacedBy(10.dp)
                , verticalAlignment = Alignment.CenterVertically) {

                Icon(painter = painterResource(id = R.drawable.baseline_search_24)
                    , contentDescription = "recherche"
                    , tint =Color(0xFF0B4F3C)
                 )

                Text(text = "Trouvez les bonnes informations"
                , fontSize = 16.sp)

            }

            Row(modifier = Modifier.fillMaxWidth()
                , horizontalArrangement = Arrangement.spacedBy(10.dp)
                , verticalAlignment = Alignment.CenterVertically) {

                Icon(painter = painterResource(id = R.drawable.baseline_check_24)
                    , contentDescription = "recherche"
                    , tint =Color(0xFF0B4F3C)
                )

                Text(text = "Préparez un dossier complet"
                    , fontSize = 16.sp)

            }

            Row(modifier = Modifier.fillMaxWidth()
                , horizontalArrangement = Arrangement.spacedBy(10.dp)
                , verticalAlignment = Alignment.CenterVertically) {

                Icon(painter = painterResource(id = R.drawable.baseline_place_24)
                    , contentDescription = "recherche"
                    , tint =Color(0xFF0B4F3C)
                )

                Text(text = "Repérez le service à proximité"
                    , fontSize = 16.sp)

            }



    }

        Spacer(modifier = Modifier.height(40.dp))
//POUR centrer les boxes ici on doit définir un alignement avec la valeur de Arrangement
        Row(modifier = Modifier.fillMaxWidth()
            , horizontalArrangement = Arrangement.spacedBy(10.dp, alignment = Alignment.CenterHorizontally)
            , verticalAlignment = Alignment.CenterVertically) {

            Box(modifier = Modifier
                .width(40.dp)
                .height(6.dp)
                .background(Color(0xFF0B4F3C), shape = RoundedCornerShape(20.dp)))

            Box(modifier= Modifier
                .width(6.dp)
                .height(6.dp)
                .background(Color(0xFFD3D3D3), shape = RoundedCornerShape(30.dp)))
            Box(modifier= Modifier
                .width(6.dp)
                .height(6.dp)
                .background(Color(0xFFD3D3D3), shape = RoundedCornerShape(30.dp)))

        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick =onCommencer, colors = ButtonDefaults.textButtonColors(
            containerColor = Color(0xFF0B4F3C)
        ) , modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            ) {

            Text(text = "Commencer"
                , fontSize = 16.sp
                , color = Color.White)
        }



    }
}
@Preview
@Composable
fun DecouVertePreview(){
    DecouVerte()
}