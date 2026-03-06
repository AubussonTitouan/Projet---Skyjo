package skyjo.controleur

import javafx.scene.layout.Pane
import javafx.stage.Stage
import javafx.event.ActionEvent
import javafx.event.EventHandler

class ControleurQuitterFenetre(var primaryStage: Stage) : EventHandler<ActionEvent> {

    override fun handle(p0: ActionEvent?) {
        primaryStage.close()
    }
}
