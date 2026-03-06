package skyjo.controleur

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Button
import skyjo.serveur.Carte
import java.util.*
//
//class ControleurRetourneCarte(val card: Carte, val button: Button) : EventHandler<ActionEvent> {
//
//    override fun handle(event: ActionEvent?) {
//        card.retournerCarte = !card.retournerCarte
//        updateButton(button, card)
//    }
//
//    private fun updateButton(button: Button, card: Carte) {
//        if (card.retournerCarte) {
//            button.text = card.valeur
//            button.style = """
//                -fx-background-color: ${getColorCode(card.couleur)};
//                -fx-text-fill: white;
//                -fx-background-radius: 3;
//                -fx-border-radius: 5;
//                -fx-font-size: 10px;
//                -fx-font-weight: bold;
//                -fx-text-fill: black;
//            """.trimIndent()
//        } else {
//            button.text = ""
//            button.style = """
//                -fx-background-color: blue;
//                -fx-background-radius: 10;
//                -fx-border-radius: 10;
//            """.trimIndent()
//        }
//    }
//
//    private fun getColorCode(couleur: String): String {
//        return when (couleur.lowercase(Locale.getDefault())) {
//            "red" -> "red"
//            "yellow" -> "yellow"
//            "green" -> "green"
//            "purple" -> "purple"
//            "blue" -> "blue"
//            else -> "grey"
//        }
//    }
//}
