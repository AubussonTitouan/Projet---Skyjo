package skyjo.controleur

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.fxml.FXMLLoader
import javafx.scene.Scene
import javafx.scene.layout.Pane
import javafx.stage.Stage
import skyjo.Main
import skyjo.main
import skyjo.vue.Creation_partie

class ControleurChangeVue(var primaryStage : Stage,val vueCible: Pane) : EventHandler<ActionEvent> {

    override fun handle(event: ActionEvent) {
        val nouvelleVue = vueCible
        val scene = Scene(nouvelleVue, 850.0, 750.0)
        primaryStage.isMaximized = true     // toute la page
        primaryStage.isResizable = false    // pas redimentionnable
        primaryStage.scene = scene
    }
}