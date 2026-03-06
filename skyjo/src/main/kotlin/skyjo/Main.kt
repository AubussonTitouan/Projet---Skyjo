package skyjo

import javafx.application.Application
import javafx.scene.Scene
import javafx.stage.Screen
import javafx.stage.Stage
import skyjo.modele.Modele
import skyjo.vue.Accueil
import skyjo.vue.Deck

class Main: Application() {
    override fun start(primaryStage: Stage) {
        val vue = Accueil(primaryStage)
        val modele = Modele()
        val screenBounds = Screen.getPrimary().visualBounds
        var scene = Scene(vue,screenBounds.width, screenBounds.height)
        primaryStage.title = "SKYJO"
        primaryStage.scene = scene
        primaryStage.toFront()
        primaryStage.isFullScreen = true    // fenêtre au premier plan
        primaryStage.isMaximized = true     // toute la page
        primaryStage.isResizable = true     // pas redimentionnable
        primaryStage.show()
    }
}

fun main() {
    Application.launch(Main::class.java)
}