package ni.edu.uam.aplicacionpruebasunitarias

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.systemBars
import ni.edu.uam.aplicacionpruebasunitarias.controller.TareaController
import ni.edu.uam.aplicacionpruebasunitarias.ui.theme.AplicacionPruebasUnitariasTheme
import ni.edu.uam.aplicacionpruebasunitarias.view.TareaScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Instancia del controlador
        val controller = TareaController()

        setContent {
            AplicacionPruebasUnitariasTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    contentWindowInsets = WindowInsets.systemBars
                ) { paddingValues ->
                    TareaScreen(controller = controller,paddingValues= paddingValues)
                }
            }
        }
    }
}
