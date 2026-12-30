package com.example.myapplication


import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val VertFonce = Color(0xFF0B4F3C)
private val Gris = Color(0xFF5E7067)

/** Un lieu fictif : x et y donnent sa place sur la carte (de -1 à 1). */
data class Lieu(
    val nom: String,
    val categorie: String,
    val adresse: String,
    val destination: String,   // texte envoyé à Google Maps
    val x: Float,
    val y: Float
)

private val lieux = listOf(
    Lieu("Centre d'état civil de Logbaba", "État civil",
        "12, avenue des Palmiers, Douala 3e", "Logbaba, Douala", -0.1f, 0.1f),
    Lieu("Centre d'identification (fictif)", "Identification",
        "Ndogpassi, Douala 3e", "Ndogpassi, Douala", 0.7f, -0.2f),
    Lieu("Service judiciaire (fictif)", "Judiciaire",
        "Logbaba, Douala 3e", "Logbaba, Douala", -0.6f, 0.75f)
)

@Composable
fun AdminIstration(onRetour: () -> Unit = {}) {
    val choisi = remember { mutableStateOf(0) }
    val lieu = lieux[choisi.value]
    val contexte = LocalContext.current

    Scaffold(
        containerColor = Color(0xFFF8FAF8)
    ) { marges ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(marges)
                .verticalScroll(rememberScrollState())
                .padding(16.dp), horizontalAlignment = Alignment.Start
        ) {
            Text("DOUALA 3e · DONNÉES FICTIVES"
                , fontSize = 15.sp
                , fontWeight = FontWeight.SemiBold
                , color = Gris)
            Spacer(modifier = Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onRetour) {
                    Icon(painter = painterResource(id = R.drawable.baseline_navigate_before_24)
                        , contentDescription = "retour"
                        , tint = Color(0xFF0B4F3C)
                        , modifier = Modifier.size(32.dp))
                }

                Spacer(Modifier.width(8.dp))
                Text("À proximité", fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text("Administrations et services de votre commune",
                fontSize = 16.sp
                , color = Gris
                , fontWeight = FontWeight.SemiBold)

            Spacer(Modifier.height(14.dp))

            // Carte illustrative
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(360.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFD5E6DA))
            ) {
                Canvas(Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    val rue = 14.dp.toPx()
                    listOf(0.33f, 0.66f).forEach {
                        drawLine(Color.White, Offset(w * it, 0f), Offset(w * it, h), rue)
                    }
                    listOf(0.27f, 0.70f).forEach {
                        drawLine(Color.White, Offset(0f, h * it), Offset(w, h * it), rue)
                    }
                    drawLine(Color.White, Offset(0f, h * 0.95f), Offset(w, h * 0.35f), rue)
                }

                Text("3 services", fontSize = 12.sp,
                    modifier = Modifier
                        .padding(12.dp)
                        .background(Color.White, RoundedCornerShape(20.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp))

                lieux.forEachIndexed { index, l ->
                    val actif = index == choisi.value
                    Column(
                        modifier = Modifier
                            .align(BiasAlignment(l.x, l.y))
                            .clip(RoundedCornerShape(24.dp))
                            .background(if (actif) VertFonce else Color.White)
                            .clickable { choisi.value = index }
                            .padding(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(painterResource(R.drawable.baseline_place_24), l.nom,
                            tint = if (actif) Color.White else VertFonce)
                        Text("${index + 1}", fontSize = 11.sp,
                            color = if (actif) Color.White else VertFonce)
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))

            Text("Carte illustrative · lieux fictifs", fontSize = 14.sp, color = Gris)
            Spacer(Modifier.height(16.dp))

            Column (modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(Color.White, shape = RoundedCornerShape(15.dp)).padding(12.dp)){
                // Détails du lieu choisi
                Text(lieu.categorie, fontSize = 16.sp, color = VertFonce,
                    modifier = Modifier
                        .background(Color(0xFFE3F0EB), RoundedCornerShape(20.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp))
                Spacer(Modifier.height(10.dp))
                Text(lieu.nom, fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
               Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                   Icon(painter = painterResource(id = R.drawable.baseline_place_24)
                       , contentDescription = ""
                       , tint = Color(0xFF0B4F3C)
                       , modifier = Modifier.size(18.dp))
                   Text(lieu.adresse, fontSize = 16.sp, color = Gris)
               }
                Spacer(modifier = Modifier.height(8.dp))

                Row(modifier = Modifier.fillMaxWidth(),horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(painter = painterResource(id = R.drawable.baseline_access_time_filled_24)
                        , contentDescription = ""
                        , tint = Color(0xFF0B4F3C)
                        , modifier = Modifier.size(16.dp))

                    Text("Lun.–ven. · 7 h 30 – 16 h 30", fontSize = 16.sp, color = Gris)

                }


            }
            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {
                    // Lien Google Maps : aucune clé API
                    val lien = Uri.parse(
                        "https://www.google.com/maps/dir/?api=1&destination=" +
                                Uri.encode(lieu.destination)
                    )
                    try {
                        contexte.startActivity(Intent(Intent.ACTION_VIEW, lien))
                    } catch (e: ActivityNotFoundException) {
                        Toast.makeText(contexte, "Impossible d'ouvrir la carte",
                            Toast.LENGTH_SHORT).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = VertFonce),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("Voir l'itinéraire", fontSize = 18.sp
                    , fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview
@Composable
fun AdminIstrationPreview() {
    AdminIstration ()
}
