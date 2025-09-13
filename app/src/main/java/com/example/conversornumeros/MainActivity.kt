package com.example.conversornumeros

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import kotlin.math.abs
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.conversornumeros.ui.theme.ConversorNumerosTheme

class MainActivity : AppCompatActivity() {

    private lateinit var inputDecimal: EditText
    private lateinit var btnConvertir: Button
    private lateinit var txtBinario: TextView
    private lateinit var txtOctal: TextView
    private lateinit var txtHexadecimal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputDecimal = findViewById(R.id.inputDecimal)
        btnConvertir = findViewById(R.id.btnConvertir)
        txtBinario = findViewById(R.id.txtBinario)
        txtOctal = findViewById(R.id.txtOctal)
        txtHexadecimal = findViewById(R.id.txtHexadecimal)

        btnConvertir.setOnClickListener {
            val numeroStr = inputDecimal.text.toString().trim()
            if (numeroStr.isEmpty()) {
                Toast.makeText(this, "Ingrese un número", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            //parsea a Int de forma segura
            val numero = numeroStr.toIntOrNull()
            if (numero == null) {
                Toast.makeText(this, "Número inválido (usa solo números enteros)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            //manejar negativos
            val isNegative = numero <0
            val absNum = abs(numero)

            val binario = Integer.toBinaryString(absNum)
            val octal = Integer.toOctalString(absNum)
            val hexadecimal = Integer.toHexString(absNum).uppercase()

            val signo = if (isNegative) "-" else ""

            txtBinario.text = "Binario: $signo$binario"
            txtOctal.text = "Octal: $signo$octal"
            txtHexadecimal.text = "Hexadecimal: $signo$hexadecimal"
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

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ConversorNumerosTheme {
        Greeting("Android")
    }
}