package com.pab.dailynotes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton // Jangan lupa import ini
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NoteAdapter
    private var noteList = ArrayList<Note>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi View
        dbHelper = DatabaseHelper(this)
        recyclerView = findViewById<RecyclerView>(R.id.rvNotes)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)

        // Perhatikan tipe tombol About saya ganti jadi ImageButton di XML
        // Jika di XML kamu pakai Button biasa, ganti <ImageButton> jadi <Button>
        val btnAbout = findViewById<ImageButton>(R.id.btnAbout)

        // Inisialisasi Tombol Logout Baru
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // Set Username
        val username = intent.getStringExtra("USERNAME") ?: "User"
        val email = intent.getStringExtra("EMAIL") ?: "-" // Tangkap Email disini
        val avatarCode = intent.getStringExtra("AVATAR") ?: "1"

        tvWelcome.text = "Halo, $username!"

        // Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = NoteAdapter(noteList) { note ->
            val intent = Intent(this, AddEditActivity::class.java)
            intent.putExtra("ID", note.id)
            intent.putExtra("TITLE", note.title)
            intent.putExtra("CONTENT", note.content)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        // Aksi Tombol Tambah
        fabAdd.setOnClickListener {
            startActivity(Intent(this, AddEditActivity::class.java))
        }

        // Aksi Tombol About
        btnAbout.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            intent.putExtra("USER_NAME", username) // Kirim Username
            intent.putExtra("USER_EMAIL", email)   // Kirim Email
            intent.putExtra("USER_AVATAR", avatarCode)
            startActivity(intent)
        }

        // --- LOGIKA LOGOUT (BARU) ---
        btnLogout.setOnClickListener {
            // 1. Pindah ke halaman Login
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            // 2. Tutup halaman Main ini agar tidak bisa di-back
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        loadNotes()
    }

    private fun loadNotes() {
        noteList.clear()
        val cursor = dbHelper.getAllNotes()

        if (cursor != null && cursor.moveToFirst()) {
            do {
                val idIndex = cursor.getColumnIndex("id")
                val titleIndex = cursor.getColumnIndex("title")
                val contentIndex = cursor.getColumnIndex("content")

                if (idIndex != -1 && titleIndex != -1 && contentIndex != -1) {
                    val id = cursor.getString(idIndex)
                    val title = cursor.getString(titleIndex)
                    val content = cursor.getString(contentIndex)
                    noteList.add(Note(id, title, content))
                }
            } while (cursor.moveToNext())
        }
        cursor?.close()
        adapter.notifyDataSetChanged()
    }
}