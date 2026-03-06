package skyjo.controleur

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.stage.Stage
import skyjo.vue.Accueil

class ControleurRetourAccueil(val primaryStage: Stage) : EventHandler<ActionEvent> {
    override fun handle(event: ActionEvent?) {
        primaryStage.scene.root = Accueil(primaryStage)
    }
}
