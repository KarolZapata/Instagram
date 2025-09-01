package com.example.instagramelectiva

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Cargar el HomeFragment por defecto o el FeedFragment si quieres que sea el primero
        if (savedInstanceState == null) {
            loadFragment(HomeFragment()) // puedes cambiar a FeedFragment() si quieres que abra Instagram primero
        }

        // Listener para los ítems del menú
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_feed -> loadFragment(FeedFragment())       // NUEVO botón: Feed de Instagram
                R.id.nav_home -> loadFragment(HomeFragment())
                R.id.nav_search -> loadFragment(BuscarFragment())
                R.id.nav_reels -> loadFragment(ReelsFragment())
                R.id.nav_profile -> loadFragment(PerfilFragment())
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
