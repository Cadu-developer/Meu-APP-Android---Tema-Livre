package com.example.myapplication
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val editEntrada = findViewById<EditText>(R.id.editEntrada)
        val btnDisparar = findViewById<Button>(R.id.btnDisparar)

        btnDisparar.setOnClickListener {

            val filme = editEntrada.text.toString().trim()

            if (filme.isEmpty()) {

                Toast.makeText(
                    this,
                    "Digite o nome de um filme!",
                    Toast.LENGTH_SHORT
                ).show()

                txtResultado.text = "Nenhum filme digitado 😅"

            } else {

                txtResultado.text =
                    "🎥 Filme encontrado!\nVocê pesquisou: $filme\n🍿 Prepare a pipoca!"

                Toast.makeText(
                    this,
                    "Pesquisa realizada com sucesso!",
                    Toast.LENGTH_SHORT
                ).show()

                editEntrada.text.clear()
            }
        }
    }
}