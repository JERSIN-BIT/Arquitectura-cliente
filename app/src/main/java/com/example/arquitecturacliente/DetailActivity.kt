package com.example.arquitecturacliente

import android.graphics.Bitmap
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.toolbox.ImageRequest
import com.android.volley.toolbox.Volley

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val ivDetail = findViewById<ImageView>(R.id.ivDetailImage)
        val tvName = findViewById<TextView>(R.id.tvDetailName)
        val tvSpecies = findViewById<TextView>(R.id.tvDetailSpecies)

        val name = intent.getStringExtra("NAME") ?: "Desconocido"
        val species = intent.getStringExtra("SPECIES") ?: "Desconocida"
        val imageUrl = intent.getStringExtra("IMAGE_URL") ?: ""

        tvName.text = name
        tvSpecies.text = "Especie: $species"

        if (imageUrl.isNotEmpty()) {
            val queue = Volley.newRequestQueue(this)
            val imageRequest = ImageRequest(
                imageUrl,
                { bitmap: Bitmap ->
                    ivDetail.setImageBitmap(bitmap)
                },
                0, 0,
                ImageView.ScaleType.CENTER_CROP,
                Bitmap.Config.ARGB_8888,
                { _ -> }
            )
            queue.add(imageRequest)
        }
    }
}
