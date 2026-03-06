package skyjo.vue

import javafx.event.ActionEvent
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.TextField
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import javafx.stage.Stage
import kotlinx.coroutines.runBlocking
import skyjo.controleur.*
import skyjo.modele.Modele
import skyjo.serveur.Serveur

class Rejoindre_Partie(var primaryStage: Stage): HBox() {
    val textbox = TextField()
    val textJoueur = TextField()
    val ip = TextField()
    init {
        val text = Label()
        val serveur = Serveur()
        val modele = Modele()
        val vue = Vue()
        val choix = Label()
        choix.text = "Choisissez le serveur(1,2,3)"
        ip.promptText = "Numéro du serveur"
        runBlocking { text.text = "${serveur.getIdParties()}" }
        val text2 = Label()
        text2.text = "Votre nom de joueur"
        val buttonQuitter = Button("Quitter")
        val buttonRejoindre_Partie = Button("Rejoindre Partie")
        text.text = "Veuillez entrer l'id de la partie que vous souhaitez rejoindre"
        textbox.promptText = "L'id de la partie";
        textJoueur.promptText = "Votre nom";
        val vBox = VBox(10.0)

        vBox.children.addAll(choix,ip,text2, textJoueur, text, textbox, buttonQuitter, buttonRejoindre_Partie)
        vBox.alignment = Pos.CENTER
        this.children.add(vBox)
        this.alignment = Pos.CENTER
        val controleurRejoindrePartiee = Controleur_Rejoindre_Partie(this,modele)
        val controleurChangeVue = ControleurChangeVue(primaryStage,vue)
        buttonRejoindre_Partie.addEventHandler(ActionEvent.ACTION, controleurRejoindrePartiee)
        buttonRejoindre_Partie.addEventHandler(ActionEvent.ACTION,controleurChangeVue)
        val controleurRetourAccueil = ControleurRetourAccueil(primaryStage)
        buttonQuitter.addEventHandler(ActionEvent.ACTION,controleurRetourAccueil)
    }
}