package com.example.gachadegatos.ui.favorites

import com.example.gachadegatos.R
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.gachadegatos.data.model.CatImage

class FavoritesAdapter(
    private var cats: List<CatImage>
) : RecyclerView.Adapter<FavoritesAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imgFavoriteCat)
    }

    fun updateList(newCats: List<CatImage>) {
        cats = newCats
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_favorite_cat, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = cats.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Glide.with(holder.itemView.context)
            .load(cats[position].url)
            .into(holder.image)
    }
}
