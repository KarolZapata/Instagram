package com.example.instagramelectiva

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FeedFragment : Fragment() {

    private lateinit var rvPosts: RecyclerView
    private lateinit var postsAdapter: PostsAdapter
    private lateinit var listaDePosts: List<Post>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflar el layout del fragment
        val view = inflater.inflate(R.layout.fragment_feed, container, false)

        // Inicializar RecyclerView
        rvPosts = view.findViewById(R.id.rv_posts)
        rvPosts.layoutManager = LinearLayoutManager(requireContext())

        // Crear lista de ejemplo de publicaciones
        listaDePosts = listOf(
            Post("Usuario1", "https://picsum.photos/500/300?random=1", "¡Qué foto!"),
            Post("Usuario2", "https://picsum.photos/500/300?random=2", "Amo este lugar"),
            Post("Usuario3", "https://picsum.photos/500/300?random=3", "Buen día a todos"),
            Post("Usuario4", "https://picsum.photos/500/300?random=4", "Momentos felices")
        )

        // Inicializar el adapter
        postsAdapter = PostsAdapter(listaDePosts)
        rvPosts.adapter = postsAdapter

        return view
    }
}
