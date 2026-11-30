package com.quizchallenge.ui.controllers

import javafx.fxml.FXML
import javafx.fxml.FXMLLoader
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.ProgressBar
import javafx.scene.image.ImageView
import javafx.stage.Stage

class GameController {

    @FXML lateinit var imgLogo: ImageView
    @FXML lateinit var lblJugador: Label
    @FXML lateinit var lblCategoria: Label
    @FXML lateinit var lblProgres: Label
    @FXML lateinit var pbProgres: ProgressBar
    @FXML lateinit var lblPuntuacio: Label
    @FXML lateinit var lblEnunciat: Label
    @FXML lateinit var btnOpcio0: Button
    @FXML lateinit var btnOpcio1: Button
    @FXML lateinit var btnOpcio2: Button
    @FXML lateinit var btnOpcio3: Button
    @FXML lateinit var lblFeedback: Label
    @FXML lateinit var btnSortir: Button
    @FXML lateinit var btnSeguent: Button

    private val botonsOpcions by lazy { listOf(btnOpcio0, btnOpcio1, btnOpcio2, btnOpcio3) }

    @FXML
    fun initialize() {
        btnSeguent.isDisable = true
        // Aquí Manel inicialitzarà la partida i carregarà la primera pregunta
    }

    @FXML fun handleOpcio0() = seleccionarOpcio(0)
    @FXML fun handleOpcio1() = seleccionarOpcio(1)
    @FXML fun handleOpcio2() = seleccionarOpcio(2)
    @FXML fun handleOpcio3() = seleccionarOpcio(3)

    private fun seleccionarOpcio(index: Int) {
        println("Opció seleccionada: $index")
        btnSeguent.isDisable = false
        // Aquí Manel validarà la resposta amb la lògica del joc
    }

    /** Mètodes d'ajuda visual perquè la lògica pugui pintar encerts/errors */
    fun marcarResultatVisual(indexSeleccionat: Int, indexCorrecte: Int) {
        botonsOpcions.forEach { it.isDisable = true }
        botonsOpcions[indexCorrecte].styleClass.add("option-correct")
        if (indexSeleccionat != indexCorrecte) {
            botonsOpcions[indexSeleccionat].styleClass.add("option-wrong")
        }
    }

    fun reiniciarEstilsOpcions() {
        botonsOpcions.forEach { btn ->
            btn.isDisable = false
            btn.styleClass.removeAll("option-correct", "option-wrong")
        }
        lblFeedback.text = ""
        btnSeguent.isDisable = true
    }

    @FXML
    fun handleSeguentPregunta() {
        reiniciarEstilsOpcions()
        // Aquí Manel avançarà a la següent pregunta o mostrarà el resum final
    }

    @FXML
    fun handleSortirMenu() {
        val stage = btnSortir.scene.window as Stage
        val fxmlLoader = FXMLLoader(javaClass.getResource("/views/menu.fxml"))
        stage.scene = Scene(fxmlLoader.load(), 1920.0, 1080.0)
    }
}