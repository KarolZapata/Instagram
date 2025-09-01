package com.example.instagramelectiva

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val webView = view.findViewById<WebView>(R.id.webViewHome)
        webView.webViewClient = WebViewClient()
        webView.settings.javaScriptEnabled = true

        // Abre Google
        webView.loadUrl("https://www.google.com")

        return view
    }
}
