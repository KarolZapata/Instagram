package com.example.instagramelectiva

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment

class PerfilFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_perfil, container, false)

        val webView = view.findViewById<WebView>(R.id.webViewPerfil)
        webView.webViewClient = WebViewClient()
        webView.settings.javaScriptEnabled = true

        // Abre Instagram
        webView.loadUrl("https://www.instagram.com")

        return view
    }
}

