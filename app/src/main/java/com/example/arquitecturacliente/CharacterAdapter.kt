package com.example.arquitecturacliente

import android.content.Context
import android.graphics.Bitmap
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.toolbox.ImageRequest
import com.android.volley.toolbox.Volley

class CharacterAdapter(
    private val context: Context,
    private val characters: List<CharacterModel>,
    private val onClick: (CharacterModel) -> Unit
) : RecyclerView.Adapter<CharacterAdapter.CharacterViewHolder>() {

    private val requestQueue = Volley.newRequestQueue(context)

    class CharacterViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivImage: ImageView = view.findViewById(R.id.ivItemImage)
        val tvName: TextView = view.findViewById(R.id.tvItemName)
        val tvSpecies: TextView = view.findViewById(R.id.tvItemSpecies)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CharacterViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_character, parent, false)
        return CharacterViewHolder(view)
    }

    override fun onBindViewHolder(holder: CharacterViewHolder, position: Int) {
        val character = characters[position]
        holder.tvName.text = character.name
        holder.tvSpecies.text = character.species

        // Reset image placeholder while loading
        holder.ivImage.setImageBitmap(null)

        val imageRequest = ImageRequest(
            character.imageUrl,
            { bitmap: Bitmap ->
                holder.ivImage.setImageBitmap(bitmap)
            },
            0, 0,
            ImageView.ScaleType.CENTER_CROP,
            Bitmap.Config.ARGB_8888,
            { _ -> }
        )
        requestQueue.add(imageRequest)

        holder.itemView.setOnClickListener {
            onClick(character)
        }
    }

    override fun getItemCount(): Int = characters.size
}
