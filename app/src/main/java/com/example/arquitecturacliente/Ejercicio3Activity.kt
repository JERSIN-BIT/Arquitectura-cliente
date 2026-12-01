package com.example.arquitecturacliente

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class Ejercicio3Activity : AppCompatActivity() {

    private lateinit var tvResultado: TextView
    private lateinit var requestQueue: RequestQueue
    private val url = "https://jsonplaceholder.typicode.com/posts/1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio3)

        tvResultado = findViewById(R.id.tvResultadoEj3)
        val btnPut = findViewById<Button>(R.id.btnPut)
        val btnPatch = findViewById<Button>(R.id.btnPatch)
        requestQueue = Volley.newRequestQueue(this)

        btnPut.setOnClickListener {
            tvResultado.text = "Ejecutando PUT (reemplazo total)...\n"
            enviarPut()
        }

        btnPatch.setOnClickListener {
            tvResultado.text = "Ejecutando PATCH (modificación parcial)...\n"
            enviarPatch()
        }
    }

    private fun enviarPut() {
        val jsonBody = JSONObject().apply {
            put("id", 1)
            put("title", "Título Actualizado por PUT")
            put("body", "Este post ha sido completamente reemplazado mediante PUT.")
            put("userId", 1)
        }

        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.PUT, url, jsonBody,
            { response ->
                tvResultado.text = "PUT Exitoso:\n$response"
            },
            { error ->
                tvResultado.text = "Error PUT: ${error.message}"
            }
        )
        requestQueue.add(jsonObjectRequest)
    }

    private fun enviarPatch() {
        val jsonBody = JSONObject().apply {
            put("title", "Título Modificado por PATCH")
        }

        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.PATCH, url, jsonBody,
            { response ->
                tvResultado.text = "PATCH Exitoso:\n$response"
            },
            { error ->
                tvResultado.text = "Error PATCH: ${error.message}"
            }
        )
        requestQueue.add(jsonObjectRequest)
    }
}
