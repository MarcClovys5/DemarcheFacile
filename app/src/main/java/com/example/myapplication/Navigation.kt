package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay

private data class OngletBas(val route: String, val titre: String, val icone: Int)

private val ongletsBas = listOf(
    OngletBas("accueil", "Accueil", R.drawable.baseline_home_24),
    OngletBas("documents", "Documents", R.drawable.baseline_description_24),
    OngletBas("demarches", "Démarches", R.drawable.baseline_folder_24),
    OngletBas("favoris", "Favoris", R.drawable.baseline_favorite_border_24),
    OngletBas("profil", "Profil", R.drawable.baseline_person_24)
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val entree = navController.currentBackStackEntryAsState()
    val route = entree.value?.destination?.route

    // Pages sans barre du bas
    val sansBarre = listOf(null, "bienvenue", "decouverte", "inscription")

    Scaffold(
        bottomBar = {
            if (route !in sansBarre) BarreNavigation(navController, route)
        }
    ) { marges ->
        NavHost(
            navController = navController,
            startDestination = "bienvenue",
            modifier = Modifier
                .padding(marges)
                .consumeWindowInsets(marges)
        ) {
            composable("bienvenue") {
                LaunchedEffect(Unit) {
                    delay(3000)
                    navController.navigate("decouverte") {
                        popUpTo("bienvenue") { inclusive = true }
                    }
                }
                BienVenue()
            }
            composable("decouverte") {
                DecouVerte(onCommencer = { navController.navigate("inscription") })
            }
            composable("inscription") {
                InscripTion(
                    onRetour = { navController.popBackStack() },
                    onInscrit = {
                        navController.navigate("accueil") {
                            popUpTo("decouverte") { inclusive = true }
                        }
                    }
                )
            }
            composable("accueil") {
                Accueil(
                    prenom = Utilisateur.prenom,
                    onAdministration = { navController.navigate("documents") },
                    onNotifications = { navController.navigate("notifications") }
                )
            }
            composable("documents") {
                // Page provisoire : mets la vraie page Documents ici
                Column (Modifier.fillMaxSize().padding(16.dp)) {
                    Text("Documents", fontSize = 28.sp)
                    Text("Liste des documents : à venir")
                    Spacer(Modifier.height(16.dp))
                    TextButton(onClick = { navController.navigate("administration") }) {
                        Text("Administrations à proximité")
                    }
                }
            }
            composable("administration") {
                AdminIstration(onRetour = { navController.popBackStack() })
            }
            composable("profil") {
                Profil(onModifier = { navController.navigate("modifier") },
                    navController = navController
                )
            }
            composable("modifier") {
                ModifierProfil(onRetour = { navController.popBackStack() })
            }
            composable("notifications") { PageBientot("Notifications") }
            composable("demarches") { PageBientot("Mes démarches") }
            composable("favoris") { PageBientot("Favoris") }
        }
    }
}

@Composable
fun BarreNavigation(navController: NavHostController, route: String?) {
    val vert = Color(0xFF0B4F3C)

    Column {
        HorizontalDivider(color = Color(0xFFE0E6E4))
        NavigationBar(containerColor = Color.White) {
            ongletsBas.forEach { onglet ->
                // Onglet surligné aussi sur ses sous-pages
                val actif = route == onglet.route ||
                        (route == "administration" && onglet.route == "documents") ||
                        (route == "modifier" && onglet.route == "profil")

                NavigationBarItem(
                    selected = actif,
                    onClick = {
                        if (route != onglet.route) {
                            navController.navigate(onglet.route) {
                                //remonte jusqu'a la destinationde départ du graphe
                                popUpTo(navController.graph.findStartDestination().id){
                                    saveState = true
                                }
                                //pour eviter de créer plusieurs instances de la même page
                                launchSingleTop = true
                                //pour restaurer l'état précédent de la page
                                restoreState = true
                            }
                        }
                    },
                    icon = { Icon(painterResource(onglet.icone), null) },
                    label = { Text(onglet.titre, fontSize = 10.sp, maxLines = 1) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = vert,
                        selectedTextColor = vert,
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = Color.Transparent
                    )
                )
            }
        }
    }
}

@Composable
fun PageBientot(titre: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("$titre : page à venir")
    }
}
