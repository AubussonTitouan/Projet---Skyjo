package skyjo.controleur

import javafx.event.ActionEvent
import javafx.event.EventHandler
import kotlinx.coroutines.runBlocking
import skyjo.modele.Modele
import skyjo.serveur.Serveur
import skyjo.vue.ControleurUpdate
import skyjo.vue.Creation_partie
import skyjo.vue.Rejoindre_Partie
import skyjo.vue.Vue

class Controleur_Rejoindre_Partie(val vue: Rejoindre_Partie,val modele: Modele) : EventHandler<ActionEvent> {

    override fun handle(event: ActionEvent) {
        val txt =vue.textJoueur.text
        val idpartie = vue.textbox.text.toInt()
        val ip = vue.ip.text.toInt()
        if (ip == 1) {
            Serveur().ip = "172.26.82.18"
        }
        if (ip ==2) {
            Serveur().ip = "172.26.82.13"
        } else {
            Serveur().ip = "172.26.82.23"
        }

        val joueur = modele.newJoueur(txt)
        modele.rejoinspartie(idpartie,joueur.idJoueur)
        modele.getStatePartie()
        val vue = Vue()
        val controleurUpdate = ControleurUpdate(modele,vue)
        println("Partie Rejointe")
    }
}