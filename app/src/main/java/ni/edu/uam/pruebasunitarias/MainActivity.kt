package ni.edu.uam.pruebasunitarias

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ni.edu.uam.pruebasunitarias.model.Calculadora
import ni.edu.uam.pruebasunitarias.ui.theme.PruebasUnitariasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebasUnitariasTheme {
                PantallaCalculadora()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}
@Composable
fun PantallaCalculadora(){
    val calculadora = Calculadora()
    var resultado by remember { mutableStateOf("") }

    Column() {Button(
        onClick = {
            resultado=calculadora.sumar(5,3).toString()})
    {
        Text("Calcular")
    }
        Text(
            text = resultado,
            modifier = Modifier.testTag("resultado")
        )
    }

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PruebasUnitariasTheme {
        Greeting("Android")
    }
}