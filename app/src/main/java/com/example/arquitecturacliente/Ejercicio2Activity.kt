package com.example.arquitecturacliente

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class Ejercicio2Activity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etCorreo: EditText
    private lateinit var tvResultado: TextView
    private lateinit var requestQueue: RequestQueue
    private val url = "https://jsonplaceholder.typicode.com/posts"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio2)

        etNombre = findViewById(R.id.etNombre)
        etCorreo = findViewById(R.id.etCorreo)
        tvResultado = findViewById(R.id.tvResultadoEj2)
        val btnPost = findViewById<Button>(R.id.btnPost)
        requestQueue = Volley.newRequestQueue(this)

        btnPost.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val correo = etCorreo.text.toString().trim()

            if (nombre.isEmpty() || correo.isEmpty()) {
                tvResultado.text = "Por favor complete ambos campos"
                return@setOnClickListener
            }

            crearUsuario(nombre, correo)
        }
    }

    private fun crearUsuario(nombre: String, correo: String) {
        val jsonBody = JSONObject().apply {
            put("title", nombre)
            put("body", correo)
            put("userId", 1)
        }

        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, url, jsonBody,
            { response ->
                try {
                    val id = response.optInt("id", -1)
                    val title = response.optString("title", "")
                    tvResultado.text = "¡Usuario creado con ID: $id!\nTítulo: $title\n\nRespuesta JSON:\n$response"
                } catch (e: Exception) {
                    tvResultado.text = "Error al procesar respuesta: ${e.message}"
                }
            },
            { error ->
                tvResultado.text = "Error POST: ${error.message}"
            }
        )

        requestQueue.add(jsonObjectRequest)
    }
}
