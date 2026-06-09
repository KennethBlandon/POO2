package ni.edu.uam.aplicacionpruebasunitarias

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class TareaScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testCampoTituloAceptaTexto() {
        composeTestRule.onNodeWithTag("campoTitulo").performTextInput("Texto de prueba")
        composeTestRule.onNodeWithTag("campoTitulo").assertTextContains("Texto de prueba")
    }

    @Test
    fun testCampoDescripcionAceptaTexto() {
        composeTestRule.onNodeWithTag("campoDescripcion").performTextInput("Descripción de prueba")
        composeTestRule.onNodeWithTag("campoDescripcion")
            .assertTextContains("Descripción de prueba")
    }

    @Test
    fun testAgregarTareaApareceEnPantalla() {
        composeTestRule.onNodeWithTag("campoTitulo").performTextInput("Tarea 1")
        composeTestRule.onNodeWithTag("campoDescripcion").performTextInput("Es tarea")
        composeTestRule.onNodeWithText("Agregar Tarea").performClick()

        // Validar que aparece en la lista
        composeTestRule.onNodeWithText("Tarea 1").assertIsDisplayed()
        composeTestRule.onNodeWithText("Es tarea").assertIsDisplayed()
    }

    @Test
    fun testEliminarTareaDesapareceDeLista() {
        composeTestRule.onNodeWithTag("campoTitulo").performTextInput("Tarea eliminar")
        composeTestRule.onNodeWithTag("campoDescripcion").performTextInput("Desc")
        composeTestRule.onNodeWithText("Agregar Tarea").performClick()

        composeTestRule.onNodeWithText("Eliminar").performClick()

        composeTestRule.onNodeWithText("Tarea eliminar").assertDoesNotExist()
    }

    @Test
    fun testMarcarCompletadaMueveALaLista() {
        composeTestRule.onNodeWithTag("campoTitulo").performTextInput("Tarea pendiente")
        composeTestRule.onNodeWithTag("campoDescripcion").performTextInput("Desc")
        composeTestRule.onNodeWithText("Agregar Tarea").performClick()

        // Marcar como completada
        composeTestRule.onNodeWithText("Marcar completada").performClick()

        // Validar que ya no está en pendientes
        composeTestRule.onNodeWithText("Pendiente").assertDoesNotExist()

        // Validar que aparece en completadas
        composeTestRule.onNodeWithText("Completada").assertIsDisplayed()
    }
}