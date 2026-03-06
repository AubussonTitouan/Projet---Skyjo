package skyjo.vue

import javafx.geometry.Insets
import javafx.geometry.Orientation
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.layout.*
import skyjo.modele.Modele

class Vue : HBox() {

    private val gridPaneLeft = VBox()
    private var gridPaneCentre = BorderPane()
    private val gridPaneTop = FlowPane(Orientation.HORIZONTAL)
    private val gridPaneRight = VBox()
    private val gridPaneBottom = FlowPane(Orientation.HORIZONTAL)

    val buttonAnnuler = Button("Annuler")
    val buttonValider = Button("Valider")

    private val modele = Modele()

    init {
        style = "-fx-background-color: #D3D3D3;"
        initializeUI()
    }

    fun initializeUI() {
        setupDecks()
        setupCenterPane()
        setupButtons()

        val leftColumnContainer = VBox(gridPaneLeft)
        VBox.setVgrow(gridPaneLeft, Priority.ALWAYS)
        leftColumnContainer.spacing = 10.0
        leftColumnContainer.alignment = Pos.CENTER

        val centerColumn = VBox(gridPaneTop, gridPaneCentre, gridPaneBottom)
        HBox.setHgrow(centerColumn, Priority.ALWAYS)
        centerColumn.spacing = 10.0

        val rightColumnContainer = VBox(gridPaneRight)
        VBox.setVgrow(gridPaneRight, Priority.ALWAYS)
        rightColumnContainer.spacing = 10.0
        rightColumnContainer.alignment = Pos.CENTER

        children.addAll(leftColumnContainer, centerColumn, rightColumnContainer)
    }

    private fun setupDecks() {
        println("----------------------------------")
        val maxPlayers = modele.getStatePartie().plateaux
        println(maxPlayers)
        println("la partie contient : ")
        println(modele.getPlateauxAsCartes())
        println("----------------------------------")
        println("")

        when (6) {
            2 -> setupForTwoPlayers()
            3 -> setupForThreePlayers()
            4 -> setupForFourPlayers()
            5 -> setupForFivePlayers()
            6 -> setupForSixPlayers()
            7 -> setupForSevenPlayers()
            else -> setupForEightPlayers()
        }
    }

    fun setupForTwoPlayers() {
        setupLeftColumn()
        setupTopPane()
    }

    fun setupForThreePlayers() {
        setupLeftColumn()
        setupRightColumn()
        setupTopPane()
    }

    fun setupForFourPlayers() {
        setupLeftColumn()
        setupRightColumn()
        setupTopPane()
        setupCenterPane()
    }

    fun setupForFivePlayers() {
        setupLeftColumn()
        setupRightColumn()
        setupTopPane()
        setupBottomPane()
    }

    fun setupForSixPlayers() {
        setupLeftColumn()
        setupRightColumn()
        setupTopPane()
        setupBottomPane()
        setupCenterPane()
    }

    fun setupForSevenPlayers() {
        setupLeftColumn()
        setupRightColumn()
        setupTopPane()
        setupBottomPane()
        setupCenterPane()
    }

    fun setupForEightPlayers() {
        setupLeftColumn()
        setupRightColumn()
        setupTopPane()
        setupBottomPane()
        setupCenterPane()
    }

    private fun setupLeftColumn() {
        val deck = Deck(modele.partie.plateaux[0].colonnes)
        val vBox = VBox(deck)
        vBox.spacing = 30.0
        vBox.alignment = Pos.CENTER
        VBox.setVgrow(deck, Priority.ALWAYS)
        gridPaneLeft.children.add(vBox)
    }

    private fun setupRightColumn() {
        val deck = Deck(modele.partie.plateaux[0].colonnes)
        val vBox = VBox(deck)
        vBox.spacing = 30.0
        vBox.alignment = Pos.CENTER
        VBox.setVgrow(deck, Priority.ALWAYS)
        gridPaneRight.children.add(vBox)
    }

    private fun setupTopPane() {
        val deck = Deck(modele.partie.plateaux[0].colonnes)
        val centeredDeck = StackPane(deck)
        centeredDeck.alignment = Pos.CENTER
        gridPaneTop.children.add(centeredDeck)
        GridPane.setHalignment(centeredDeck, javafx.geometry.HPos.CENTER)
        gridPaneTop.alignment = Pos.CENTER
        gridPaneTop.padding = Insets(10.0)
        gridPaneTop.hgap = 30.0
        gridPaneTop.vgap = 30.0
    }

    private fun setupBottomPane() {
        val deck = Deck(modele.partie.plateaux[0].colonnes)
        gridPaneBottom.children.add(deck)
        gridPaneBottom.alignment = Pos.BOTTOM_CENTER
        gridPaneBottom.padding = Insets(10.0)
        gridPaneBottom.hgap = 30.0
        gridPaneBottom.vgap = 30.0
    }

    private fun setupCenterPane() {
        var cpt = 0
        for (el in modele.partie.plateaux.indices) {
            if (modele.partie.plateaux[el].idJoueur == modele.idJoueur) {
                cpt = el
                break
            }
        }
        val deck = Deck(modele.partie.plateaux[cpt].colonnes)
        val middleColumn = VBox()
        middleColumn.children.add(deck)
        middleColumn.alignment = Pos.CENTER

        val borderPaneCentre = BorderPane()
        borderPaneCentre.center = middleColumn

        gridPaneCentre.center = borderPaneCentre
    }

    private fun setupButtons() {
        val leftCenterColumn = VBox(10.0)
        leftCenterColumn.alignment = Pos.CENTER

        val defausse = Button("")
        defausse.prefWidth = 160.0
        defausse.prefHeight = 250.0
        defausse.style = """-fx-background-color: AQUAMARINE; -fx-text-fill: white; -fx-background-radius: 10; -fx-border-radius: 10;"""
        val defausseLabel = Label("Defausse")
        leftCenterColumn.children.addAll(defausseLabel, defausse, buttonAnnuler)

        val rightCenterColumn = VBox(10.0)
        rightCenterColumn.alignment = Pos.CENTER

        val piocheLabel = Label("Pioche")
        val pioche = Button("")
        pioche.prefWidth = 160.0
        pioche.prefHeight = 250.0
        pioche.style = """-fx-background-color: CORNFLOWERBLUE; -fx-text-fill: white; -fx-background-radius: 10; -fx-border-radius: 10;"""
        rightCenterColumn.children.addAll(piocheLabel, pioche, buttonValider)

        gridPaneCentre.right = rightCenterColumn
        gridPaneCentre.left = leftCenterColumn
    }
}
