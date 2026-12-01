package com.example.arquitecturacliente

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class Ejercicio7Activity : AppCompatActivity() {

    private lateinit var tvResultado: TextView
    private lateinit var requestQueue: RequestQueue
    private val urlBase = "http://10.0.2.2:3000/libros"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio7)

        tvResultado = findViewById(R.id.tvResultadoEj7)
        requestQueue = Volley.newRequestQueue(this)

        findViewById<Button>(R.id.btnGetLibros).setOnClickListener { obtenerLibros() }
        findViewById<Button>(R.id.btnPostLibro).setOnClickListener { agregarLibro() }
        findViewById<Button>(R.id.btnPutLibro).setOnClickListener { actualizarLibroPut(1) }
        findViewById<Button>(R.id.btnPatchLibro).setOnClickListener { actualizarLibroPatch(1) }
        findViewById<Button>(R.id.btnDeleteLibro).setOnClickListener { eliminarLibro(1) }
    }

    private fun obtenerLibros() {
        tvResultado.text = "Consultando GET /libros...\n"
        val request = StringRequest(
            Request.Method.GET, urlBase,
            { response ->
                tvResultado.text = "GET Exitoso:\n$response"
            },
            { error ->
                tvResultado.text = "Error GET (¿Servidor local json-server activo en puerto 3000?): ${error.message}"
            }
        )
        requestQueue.add(request)
    }

    private fun agregarLibro() {
        tvResultado.text = "Enviando POST /libros...\n"
        val jsonBody = JSONObject().apply {
            put("titulo", "Clean Code")
            put("autor", "Robert C. Martin")
            put("paginas", 464)
        }
        val request = JsonObjectRequest(
            Request.Method.POST, urlBase, jsonBody,
            { response ->
                tvResultado.text = "POST Exitoso (Libro creado):\n$response"
            },
            { error ->
                tvResultado.text = "Error POST: ${error.message}"
            }
        )
        requestQueue.add(request)
    }

    private fun actualizarLibroPut(id: Int) {
        tvResultado.text = "Enviando PUT /libros/$id...\n"
        val jsonBody = JSONObject().apply {
            put("id", id)
            put("titulo", "Arquitectura Limpia (Actualizado)")
            put("autor", "Robert C. Martin")
            put("paginas", 432)
        }
        val request = JsonObjectRequest(
            Request.Method.PUT, "$urlBase/$id", jsonBody,
            { response ->
                tvResultado.text = "PUT Exitoso (Libro reemplazado):\n$response"
            },
            { error ->
                tvResultado.text = "Error PUT: ${error.message}"
            }
        )
        requestQueue.add(request)
    }

    private fun actualizarLibroPatch(id: Int) {
        tvResultado.text = "Enviando PATCH /libros/$id...\n"
        val jsonBody = JSONObject().apply {
            put("titulo", "Título Modificado con PATCH")
        }
        val request = JsonObjectRequest(
            Request.Method.PATCH, "$urlBase/$id", jsonBody,
            { response ->
                tvResultado.text = "PATCH Exitoso (Campo modificado):\n$response"
            },
            { error ->
                tvResultado.text = "Error PATCH: ${error.message}"
            }
        )
        requestQueue.add(request)
    }

    private fun eliminarLibro(id: Int) {
        tvResultado.text = "Enviando DELETE /libros/$id...\n"
        val request = StringRequest(
            Request.Method.DELETE, "$urlBase/$id",
            { response ->
                tvResultado.text = "DELETE Exitoso: Libro $id eliminado. Respuesta: $response"
            },
            { error ->
                tvResultado.text = "Error DELETE: ${error.message}"
            }
        )
        requestQueue.add(request)
    }
}
