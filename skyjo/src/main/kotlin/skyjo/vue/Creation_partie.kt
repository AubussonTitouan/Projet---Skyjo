package skyjo.vue

import javafx.application.Application
import javafx.event.ActionEvent
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.TextArea
import javafx.scene.control.TextField
import javafx.scene.input.MouseEvent
import javafx.scene.layout.*
import javafx.scene.paint.Color
import javafx.scene.text.Font
import javafx.scene.text.Text
import javafx.stage.Stage
import skyjo.modele.Modele
import skyjo.controleur.ControleurChangeVue
import skyjo.controleur.Controleur_Creation_Partie

class Creation_partie(primaryStage: Stage) : HBox(){
    val textbox = TextField()
    val text_nbJoueur = TextField()
    val ip = TextField()
    init {
        val modele = Modele()
        val vue = Vue()
        val text = Label()
        val choix = Label()
        choix.text = "Choisissez le serveur(1,2,3)"
        ip.promptText = "Numéro du serveur"
        text.text = "Veuillez entrer votre nom"
        text.font = Font("Arial", 20.0)
        text.textFill = Color.WHITE
        val text2 = Label()
        text2.font = Font("Arial", 20.0)
        text2.textFill = Color.WHITE
        text2.text = "Veuillez entrer un nombre de joueur"

        val buttonQuitter = Button("Quitter")
        val buttonNouvellePartie = Button("Nouvelle Partie")

        buttonQuitter.style = "-fx-background-color: #ff6666; -fx-text-fill: white; -fx-font-size: 16px;"
        buttonNouvellePartie.style = "-fx-background-color: #66cc66; -fx-text-fill: white; -fx-font-size: 16px;"
        textbox.promptText = "Votre nom";
        text_nbJoueur.promptText = "Nombre de joueur"

        buttonQuitter.addEventHandler(MouseEvent.MOUSE_ENTERED) { buttonQuitter.style = "-fx-background-color: #ff3333; -fx-text-fill: white; -fx-font-size: 16px;" }
        buttonQuitter.addEventHandler(MouseEvent.MOUSE_EXITED) { buttonQuitter.style = "-fx-background-color: #ff6666; -fx-text-fill: white; -fx-font-size: 16px;" }

        buttonNouvellePartie.addEventHandler(MouseEvent.MOUSE_ENTERED) { buttonNouvellePartie.style = "-fx-background-color: #33cc33; -fx-text-fill: white; -fx-font-size: 16px;" }
        buttonNouvellePartie.addEventHandler(MouseEvent.MOUSE_EXITED) { buttonNouvellePartie.style = "-fx-background-color: #66cc66; -fx-text-fill: white; -fx-font-size: 16px;" }
        val vBox = VBox(10.0)
        vBox.alignment = Pos.CENTER
        vBox.padding = Insets(20.0)
        vBox.background = Background(BackgroundFill(Color.rgb(50, 50, 50, 0.8), CornerRadii.EMPTY, Insets.EMPTY))


        vBox.children.addAll(choix,ip,text2,text_nbJoueur,text,textbox, buttonQuitter, buttonNouvellePartie)
        vBox.alignment = Pos.CENTER
        this.children.add(vBox)
        this.alignment = Pos.CENTER
        val controleurCreationPartie = Controleur_Creation_Partie(this,modele)
        val controleurChangeVue = ControleurChangeVue(primaryStage,vue)
        buttonNouvellePartie.addEventHandler(ActionEvent.ACTION,controleurCreationPartie)
        buttonNouvellePartie.addEventHandler(ActionEvent.ACTION,controleurChangeVue)
    }

}