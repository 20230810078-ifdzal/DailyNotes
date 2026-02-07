package com.pab.dailynotes

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Profil Pengguna"

        val imgProfile = findViewById<ImageView>(R.id.imgProfile)
        val tvNama = findViewById<TextView>(R.id.tvName)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)

        // Ambil Data
        val username = intent.getStringExtra("USER_NAME")
        val email = intent.getStringExtra("USER_EMAIL")
        val avatarCode = intent.getStringExtra("USER_AVATAR")

        // Tampilkan Teks
        tvNama.text = username
        tvEmail.text = email

        // LOGIKA GANTI GAMBAR PROFIL
        // Pastikan nama gambar di drawable kamu sesuai (avatar_1, avatar_2, dst)
        when (avatarCode) {
            "1" -> imgProfile.setImageResource(R.drawable.avatar1) // Ganti avatar_1
            "2" -> imgProfile.setImageResource(R.drawable.avatar2) // Ganti avatar_2
            "3" -> imgProfile.setImageResource(R.drawable.avatar3) // Ganti avatar_3
            else -> imgProfile.setImageResource(R.drawable.ic_launcher_background) // Default
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}