package proyectoa.com.proyectoaejemploestado

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

class PantallaInicial : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
            ) {
                explicacion()
            }
        }
    }
}

@Composable
fun explicacion(){
    val context = LocalContext.current
    Column (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("La aplicación permite calcular el importe de un beneficio económico a partir de un importe base y un porcentaje introducidos por el usuario. Utiliza Jetpack Compose y manejo de estados para actualizar el resultado automáticamente al cambiar los datos. Ofrece distintas opciones de redondeo del beneficio mediante interruptores, permitiendo solo una activa a la vez. El resultado se muestra formateado y puede copiarse fácilmente al portapapeles.")
        Button(onClick = {
            val intent = Intent(context, MainActivity::class.java)
            context.startActivity(intent)
        }) {
            Text("Siguiente")
        }
    }
}