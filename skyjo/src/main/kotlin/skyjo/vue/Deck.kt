package skyjo.vue


import javafx.geometry.Insets
import javafx.geometry.Orientation
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.layout.FlowPane
import javafx.scene.layout.GridPane
import javafx.scene.layout.StackPane
import javafx.scene.layout.TilePane
import javafx.scene.paint.Color
import javafx.scene.shape.Rectangle
import skyjo.serveur.Carte


class Deck(cartes: List<List<Carte>>) : GridPane() { // implrter valeur des cartes
    init {
        hgap = 3.0
        vgap = 3.0
        padding = Insets(3.0)
        //style = "-fx-background-color: white"

        for (i in 0 until 3) {
            for (j in 0 until 4) {
                val rectangle = Button("8")
                rectangle.setPrefSize(40.0, 70.0)
                //rectangle.style = "-fx-background-color: blue; -fx-text-fill: white;"

                rectangle.style = """
                    -fx-background-color: blue; 
                    -fx-text-fill: white; 
                    -fx-background-radius: 10; 
                    -fx-border-radius: 10;
                """.trimIndent()
                add(rectangle, j, i)
                setMargin(rectangle, Insets(10.0))
            }
        }


        fun createCardButton(card: Carte, colIndex: Int, rowIndex: Int): Button {
            return Button().apply {
                text = ""
                style = "-fx-background-color: blue; -fx-text-fill: white; -fx-background-radius: 3; -fx-border-radius: 5;"
                setPrefSize(25.0, 35.0)

                userData  = Pair(colIndex, rowIndex)

                //onAction = ControleurRetourneCarte(card, this)
            }
        }
    }
}
