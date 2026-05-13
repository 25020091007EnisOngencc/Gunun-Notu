/**
 * Developer: Enis Öngenç
 * Program: Yazılım Mühendisliği
 * Açıklama: ÖDEV - Günün Notu Uygulaması / 1. Ekran (Veri Girişi)
 */

package com.example.gununnotuapp // Kendi paket adını buraya yazabilirsin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.gununnotu.R

class MainActivity : AppCompatActivity() {

    private lateinit var etDailyNote: EditText
    private lateinit var btnSaveNote: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etDailyNote = findViewById(R.id.etDailyNote)
        btnSaveNote = findViewById(R.id.btnSaveNote)

        // Butona tıklandığında çalışacak mantık
        btnSaveNote.setOnClickListener {
            val noteText = etDailyNote.text.toString().trim()

            if (noteText.isNotEmpty()) {
                // EditText içindeki metni alır ve Intent ile 2. ekrana gönderir
                val intent = Intent(this, notdetay::class.java)
                intent.putExtra("USER_NOTE", noteText)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Lütfen bir not girin!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}