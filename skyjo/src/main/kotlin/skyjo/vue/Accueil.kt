package skyjo.vue

import javafx.event.ActionEvent
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import javafx.stage.Stage
import skyjo.controleur.ControleurChangeVue
import skyjo.controleur.ControleurQuitterFenetre

class Accueil(primaryStage: Stage) : HBox() {

    init {
        val vueNP = Creation_partie(primaryStage)
        val vueRP = Rejoindre_Partie(primaryStage)
        val buttonQuitter = Button("Quitter")
        val buttonNouvellePartie = Button("Nouvelle Partie")
        val buttonRejoindre = Button("Rejoindre une partie")
        val vBox = VBox(10.0)
        vBox.children.addAll(buttonQuitter, buttonNouvellePartie, buttonRejoindre)
        vBox.alignment = Pos.CENTER
        this.children.add(vBox)
        this.alignment = Pos.CENTER
        val controleurChangeVueNP = ControleurChangeVue(primaryStage,vueNP)
        val controleurChangeVueRP = ControleurChangeVue(primaryStage,vueRP)
        buttonNouvellePartie.addEventHandler(ActionEvent.ACTION,controleurChangeVueNP)
        buttonRejoindre.addEventHandler(ActionEvent.ACTION,controleurChangeVueRP)
        val controleurQuitterFenetre = ControleurQuitterFenetre(primaryStage)
        buttonQuitter.addEventHandler(ActionEvent.ACTION,controleurQuitterFenetre)

    }
}