package skyjo.vue


import javafx.animation.KeyFrame
import javafx.animation.Timeline
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.util.Duration
import skyjo.modele.Modele
import skyjo.vue.Vue


class ControleurUpdate(val modele: Modele, val vue: Vue) : EventHandler<ActionEvent> {

    private val updateInterval: Duration = Duration.seconds(2.0)

    // effectuer la mise à jour périodiquement
    private val updateTimer: Timeline = Timeline(
        KeyFrame(updateInterval, EventHandler {
            val etat = modele.getStatePartie()
            if (etat.etape != "AJOUT_DES_JOUEURS") {
                vue.initializeUI() // Appel à une méthode pour mettre à jour la vue
            }
            if (etat.etape == "PARTIE_TERMINEE") {
                modele.getScorePartie()
                val alert = Alert(Alert.AlertType.INFORMATION)
                alert.title = "La partie est terminée"
                alert.showAndWait()
            }
            println(etat)
        })
    )

    init {
        updateTimer.cycleCount = Timeline.INDEFINITE // exécute indéfiniment
        updateTimer.play() // démarrer le timer
    }

    override fun handle(event: ActionEvent?) {
        // Cette méthode peut être utilisée pour gérer des événements spécifiques si nécessaire
    }
}


/*class ControleurUpdate(val modele: Modele,val vue: Vue) : EventHandler<ActionEvent> {

    private val updateInterval: Duration = Duration.seconds(2.0)

    // effectuer la mise à jour périodiquement
    private val updateTimer: Timeline = Timeline(
        KeyFrame(updateInterval, EventHandler {
            val etat = modele.getStatePartie()
            if (etat.etape != "AJOUT_DES_JOUEURS") { vue }
            if (etat.etape == "PARTIE_TERMINEE") {
                modele.getScorePartie()
                val alert = Alert(Alert.AlertType.INFORMATION)
                alert.title ="La partie est finis"
                alert.showAndWait()
            }
            //println(etat)
        })
    )

    init {
        updateTimer.cycleCount = Timeline.INDEFINITE // exécute indéfiniment
        updateTimer.play() //démarrer le timer
    }

    override fun handle(event: ActionEvent?) {
        //Cette méthode peut être utilisée pour gérer des événements spécifiques si nécessaire")
        //Elle n'est pas utilisée pour l'actualisation périodique ici
    }
}*/

