package com.example.arquitecturacliente

import android.graphics.Bitmap
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.ImageRequest
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class Ejercicio5Activity : AppCompatActivity() {

    private lateinit var ivCharacter: ImageView
    private lateinit var tvInfo: TextView
    private lateinit var requestQueue: RequestQueue
    private val urlApi = "https://rickandmortyapi.com/api/character"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio5)

        ivCharacter = findViewById(R.id.ivCharacter)
        tvInfo = findViewById(R.id.tvCharacterInfo)
        val btnCargar = findViewById<Button>(R.id.btnCargarRick)
        requestQueue = Volley.newRequestQueue(this)

        btnCargar.setOnClickListener {
            tvInfo.text = "Cargando personaje..."
            obtenerPrimerPersonaje()
        }
    }

    private fun obtenerPrimerPersonaje() {
        val stringRequest = StringRequest(
            Request.Method.GET, urlApi,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    val results = jsonObject.getJSONArray("results")
                    if (results.length() > 0) {
                        val firstCharacter = results.getJSONObject(0)
                        val name = firstCharacter.getString("name")
                        val species = firstCharacter.getString("species")
                        val imageUrl = firstCharacter.getString("image")

                        tvInfo.text = "Nombre: $name\nEspecie: $species"
                        descargarImagen(imageUrl)
                    }
                } catch (e: Exception) {
                    tvInfo.text = "Error al parsear: ${e.message}"
                }
            },
            { error ->
                tvInfo.text = "Error GET: ${error.message}"
            }
        )
        requestQueue.add(stringRequest)
    }

    private fun descargarImagen(imageUrl: String) {
        val imageRequest = ImageRequest(
            imageUrl,
            { bitmap: Bitmap ->
                ivCharacter.setImageBitmap(bitmap)
            },
            0, 0,
            ImageView.ScaleType.CENTER_CROP,
            Bitmap.Config.ARGB_8888,
            { error ->
                tvInfo.append("\nError al descargar imagen: ${error.message}")
            }
        )
        requestQueue.add(imageRequest)
    }
}
