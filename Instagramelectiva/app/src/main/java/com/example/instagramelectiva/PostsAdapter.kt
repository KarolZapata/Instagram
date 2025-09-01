package com.example.instagramelectiva

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class PostsAdapter(private val posts: List<Post>) :
    RecyclerView.Adapter<PostsAdapter.PostViewHolder>() {

    inner class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val usuario: TextView = itemView.findViewById(R.id.tvUsuario)
        val imagenPost: ImageView = itemView.findViewById(R.id.ivImagenPost)
        val descripcion: TextView = itemView.findViewById(R.id.tvDescripcion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.usuario.text = post.usuario
        holder.descripcion.text = post.descripcion

        // Cargar imagen desde URL usando Glide
        Glide.with(holder.itemView.context)
            .load(post.imagenUrl)
            .into(holder.imagenPost)
    }

    override fun getItemCount(): Int = posts.size
}
