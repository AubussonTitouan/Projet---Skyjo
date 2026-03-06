package skyjo.controleur

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Button
import kotlinx.coroutines.runBlocking
import skyjo.modele.Modele
import skyjo.serveur.Serveur
import skyjo.vue.ControleurUpdate
import skyjo.vue.Creation_partie
import skyjo.vue.Vue

class Controleur_Creation_Partie(val vue: Creation_partie,val modele: Modele) : EventHandler<ActionEvent> {

    override fun handle(event: ActionEvent) {
        val txt =vue.textbox.text
        val nbJoueur = vue.text_nbJoueur.text.toInt()
        val ip = vue.ip.text.toInt()
        if (ip == 1) {
            Serveur().ip = "172.26.82.18"
        }
        if (ip ==2) {
            Serveur().ip = "172.26.82.13"
        } else {
            Serveur().ip = "172.26.82.23"
        }

        modele.newJoueur(txt)
        modele.createNewPartie(nbJoueur)
        val vue = Vue()
        val controleurUpdate = ControleurUpdate(modele,vue)
        println("Partie Créée ")
        println(modele.idPartie)
    }
}