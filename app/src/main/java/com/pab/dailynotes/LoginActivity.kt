package com.pab.dailynotes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    lateinit var dbHelper: DatabaseHelper
    var selectedAvatar = "1" // Default pilihan avatar nomor 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        dbHelper = DatabaseHelper(this)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etEmail = findViewById<EditText>(R.id.etEmail)

        // Inisialisasi Gambar Avatar
        val imgAv1 = findViewById<ImageView>(R.id.imgAvatar1)
        val imgAv2 = findViewById<ImageView>(R.id.imgAvatar2)
        val imgAv3 = findViewById<ImageView>(R.id.imgAvatar3)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        // LOGIKA PILIH AVATAR (Klik Gambar)
        imgAv1.setOnClickListener {
            selectedAvatar = "1"
            // Ubah tampilan: Avatar 1 terang, lainnya redup
            imgAv1.alpha = 1.0f
            imgAv2.alpha = 0.5f
            imgAv3.alpha = 0.5f
        }
        imgAv2.setOnClickListener {
            selectedAvatar = "2"
            imgAv2.alpha = 1.0f
            imgAv1.alpha = 0.5f
            imgAv3.alpha = 0.5f
        }
        imgAv3.setOnClickListener {
            selectedAvatar = "3"
            imgAv3.alpha = 1.0f
            imgAv1.alpha = 0.5f
            imgAv2.alpha = 0.5f
        }

        // --- REGISTER ---
        btnRegister.setOnClickListener {
            val user = etUsername.text.toString().trim()
            val pass = etPassword.text.toString().trim()
            val email = etEmail.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Isi semua data!", Toast.LENGTH_SHORT).show()
            } else {
                // Simpan user beserta avatar yang dipilih
                val success = dbHelper.registerUser(user, pass, email, selectedAvatar)
                if (success) {
                    Toast.makeText(this, "Registrasi Berhasil!", Toast.LENGTH_SHORT).show()
                    etPassword.setText("")
                } else {
                    Toast.makeText(this, "Username sudah dipakai!", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // --- LOGIN ---
        btnLogin.setOnClickListener {
            val user = etUsername.text.toString().trim()
            val pass = etPassword.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Isi Username & Password", Toast.LENGTH_SHORT).show()
            } else {
                if (dbHelper.checkLogin(user, pass)) {
                    val email = dbHelper.getUserEmail(user)
                    val avatar = dbHelper.getUserAvatar(user) // Ambil Avatar dari DB

                    val intent = Intent(this, MainActivity::class.java)
                    intent.putExtra("USERNAME", user)
                    intent.putExtra("EMAIL", email)
                    intent.putExtra("AVATAR", avatar) // Kirim Avatar ke Main
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, "Login Gagal", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}