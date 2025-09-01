package com.example.instagramelectiva

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import androidx.fragment.app.Fragment

class BuscarFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_buscar, container, false)

        val webView = view.findViewById<WebView>(R.id.webViewBuscar)
        webView.webViewClient = WebViewClient()
        webView.settings.javaScriptEnabled = true

        val btnBuscar = view.findViewById<Button>(R.id.btnBuscar)
        btnBuscar.setOnClickListener {
            webView.loadUrl("https://www.facebook.com")
        }

        return view
    }
}
