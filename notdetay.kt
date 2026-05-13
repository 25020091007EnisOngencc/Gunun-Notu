/**
 * Developer: Enis Öngenç
 * Program: Yazılım Mühendisliği
 * Açıklama: ÖDEV - Günün Notu Uygulaması / 2. Ekran (Detay ve Gösterim)
 */

package com.example.gununnotuapp // Kendi paket adını buraya yazabilirsin

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.gununnotu.R


class notdetay : AppCompatActivity() {

    private lateinit var tvNoteDisplay: TextView
    private lateinit var btnGoBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notdetay)

        tvNoteDisplay = findViewById(R.id.tvNoteDisplay)
        btnGoBack = findViewById(R.id.btnGoBack)

        // Sayfa açıldığında Intent'i yakalar
        val receivedNote = intent.getStringExtra("USER_NOTE")

        // İçindeki metni TextView'a set eder
        if (receivedNote != null) {
            tvNoteDisplay.text = receivedNote
        }

        // Yeni Not Yaz butonuna basıldığında
        btnGoBack.setOnClickListener {
            finish() // Mevcut sayfayı kapatır ve ilk sayfaya geri döner
        }
    }
}