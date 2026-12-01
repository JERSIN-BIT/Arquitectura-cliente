package com.example.arquitecturacliente

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class Ejercicio4Activity : AppCompatActivity() {

    private lateinit var tvResultado: TextView
    private lateinit var requestQueue: RequestQueue
    private val url = "https://jsonplaceholder.typicode.com/posts/1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio4)

        tvResultado = findViewById(R.id.tvResultadoEj4)
        val btnDelete = findViewById<Button>(R.id.btnDelete)
        requestQueue = Volley.newRequestQueue(this)

        btnDelete.setOnClickListener {
            tvResultado.text = "Eliminando recurso...\n"
            eliminarRecurso()
        }
    }

    private fun eliminarRecurso() {
        val stringRequest = object : StringRequest(
            Request.Method.DELETE, url,
            { response ->
                tvResultado.text = "Usuario eliminado correctamente.\nRespuesta: $response (Código HTTP 200/204 esperado)"
            },
            { error ->
                tvResultado.text = "Error al eliminar: ${error.message}"
            }
        ) {}

        requestQueue.add(stringRequest)
    }
}
