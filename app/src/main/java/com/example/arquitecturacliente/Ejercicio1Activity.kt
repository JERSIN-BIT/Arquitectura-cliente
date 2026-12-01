package com.example.arquitecturacliente

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONArray

class Ejercicio1Activity : AppCompatActivity() {

    private lateinit var tvResultado: TextView
    private lateinit var requestQueue: RequestQueue
    private val url = "https://jsonplaceholder.typicode.com/users"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio1)

        tvResultado = findViewById(R.id.tvResultadoEj1)
        val btnGet = findViewById<Button>(R.id.btnGetUsers)
        requestQueue = Volley.newRequestQueue(this)

        btnGet.setOnClickListener {
            tvResultado.text = "Consultando usuarios...\n"
            obtenerUsuarios()
        }
    }

    private fun obtenerUsuarios() {
        val stringRequest = StringRequest(
            Request.Method.GET, url,
            { response ->
                try {
                    val jsonArray = JSONArray(response)
                    val nombresBuilder = StringBuilder("Nombres de usuarios:\n\n")
                    for (i in 0 until jsonArray.length()) {
                        val user = jsonArray.getJSONObject(i)
                        val nombre = user.getString("name")
                        val email = user.getString("email")
                        nombresBuilder.append("- $nombre ($email)\n")
                    }
                    tvResultado.text = nombresBuilder.toString()
                } catch (e: Exception) {
                    tvResultado.text = "Error al parsear JSON: ${e.message}"
                }
            },
            { error ->
                tvResultado.text = "Error en la petición: ${error.message}"
            }
        )
        requestQueue.add(stringRequest)
    }
}
