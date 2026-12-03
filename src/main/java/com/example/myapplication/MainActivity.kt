package com.example.myapplication

import android.R
import android.graphics.drawable.Icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.NotificationCompat
import com.example.myapplication.ui.theme.MyApplicationTheme
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BienVenue()
        }
    }
}
@Composable
fun BienVenue(){
//ici on crée un column qui prendra nos éléments pour cette page.On pouvait plutôt tout mettre dans une boxepuis on suit par column

Column(modifier = Modifier.fillMaxSize()
             .background(Color(0xFF0B4F3C)  ),
              verticalArrangement = Arrangement.Center,
              horizontalAlignment = Alignment.CenterHorizontally) {
    //ici on créer une boîte qui contiendra l'icone et ce sont les bordures de l'icone que l'on va modifier
   Box(modifier = Modifier.size(84.dp)
    .clip(RoundedCornerShape(10.dp))){
    //.clip permet de définir les angles des bordures d'une boîte
       Image(
        painter = painterResource(id = com.example.myapplication.R.drawable.icone),
        contentDescription = "LOGODémarcheFacile",
        modifier = Modifier.size(84.dp)
    )

   }
    Spacer(modifier = Modifier.height(24.dp))
    Text(text = "DémarchesFacile"
        , color = Color.White
        , fontWeight = FontWeight.Bold
        , fontSize = 29.sp  )
    Spacer(modifier = Modifier.height(16.dp))
    Text(text = "Vos démarches administratives \n simplifiées "
        , textAlign = TextAlign.Center
        , fontSize = 18.sp
        , color=Color.White)

    Spacer(modifier = Modifier.height(20.dp))

    Text(text = "Moins d’incertitude. Plus de sérénité. "
         , color = Color.White
         , textAlign = TextAlign.Center
         , fontWeight = FontWeight.Normal)

    Spacer(modifier = Modifier.height(87.dp))



        Row(modifier = Modifier.background(Color.White.copy(0.1f),RoundedCornerShape(50))
            .padding(horizontal = 16.dp, vertical = 8.dp),
           horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically) {

           Icon(
                painter = painterResource(id = com.example.myapplication.R.drawable.baseline_place_24),
                contentDescription = "LOGO PLACE",
                modifier = Modifier.size(17.dp),
                tint = Color.White
               
           )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Pensé pour Douala 3e"
                  , color = Color.White
                  , fontSize = 15.sp
                  , fontWeight = FontWeight.Medium)

        }


Spacer(modifier= Modifier.height(97.dp))

    Text(text = "DÉMONSTRATION · DONNÉES FICTIVES"
         , color = Color.White
         , fontSize = 9.sp
         , fontWeight = FontWeight.Medium)

  }
}
@Preview
@Composable
fun BienVenuePreview(){
    BienVenue()
}