package com.example.arquitecturacliente

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class Ejercicio6Activity : AppCompatActivity() {

    private lateinit var rvCharacters: RecyclerView
    private lateinit var requestQueue: RequestQueue
    private val urlApi = "https://rickandmortyapi.com/api/character"
    private val characterList = mutableListOf<CharacterModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio6)

        rvCharacters = findViewById(R.id.rvCharacters)
        rvCharacters.layoutManager = LinearLayoutManager(this)
        requestQueue = Volley.newRequestQueue(this)

        cargarPersonajes()
    }

    private fun cargarPersonajes() {
        val stringRequest = StringRequest(
            Request.Method.GET, urlApi,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    val results = jsonObject.getJSONArray("results")
                    characterList.clear()

                    for (i in 0 until results.length()) {
                        val item = results.getJSONObject(i)
                        val name = item.getString("name")
                        val species = item.getString("species")
                        val image = item.getString("image")

                        characterList.add(CharacterModel(name, species, image))
                    }

                    val adapter = CharacterAdapter(this, characterList) { character ->
                        val intent = Intent(this, DetailActivity::class.java).apply {
                            putExtra("NAME", character.name)
                            putExtra("SPECIES", character.species)
                            putExtra("IMAGE_URL", character.imageUrl)
                        }
                        startActivity(intent)
                    }
                    rvCharacters.adapter = adapter

                } catch (e: Exception) {
                    Toast.makeText(this, "Error parsing: ${e.message}", Toast.LENGTH_LONG).show()
                }
            },
            { error ->
                Toast.makeText(this, "Error network: ${error.message}", Toast.LENGTH_LONG).show()
            }
        )
        requestQueue.add(stringRequest)
    }
}
