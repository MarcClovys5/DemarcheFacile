package com.example.myapplication
//identification permet de relier le projet à firebase
//grace à cela il sera possible de créer un compte et de n'avoir plus besoin de entrer à chaque fois ses informations

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser

class Identification{
    private val auth = FirebaseAuth.getInstance()

    val utilisateurActuel: FirebaseUser?
        get() = auth.currentUser

    fun inscrire(
        email: String,
        motDePasse: String,
        onResultat: (Boolean, String?)->Unit
    ){
        auth.createUserWithEmailAndPassword(email,motDePasse)
            .addOnCompleteListener { tache -> onResultat(tache.isSuccessful,tache.exception?.message)
            }
    }

    fun connecter(
        email: String,
        motDePasse: String,
        onResultat: (Boolean, String?) -> Unit
    ){
        auth.signInWithEmailAndPassword(email,motDePasse)
            .addOnCompleteListener { tache -> onResultat(tache.isSuccessful,tache.exception?.message) }
    }
    fun deconnecter() = auth.signOut()
}
