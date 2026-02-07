package com.pab.dailynotes

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddEditActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private var noteId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit)

        dbHelper = DatabaseHelper(this)
        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        // Cek apakah ini mode Edit atau Tambah Baru
        noteId = intent.getStringExtra("ID")
        if (noteId != null) {
            etTitle.setText(intent.getStringExtra("TITLE"))
            etContent.setText(intent.getStringExtra("CONTENT"))
            btnDelete.visibility = View.VISIBLE // Munculkan tombol hapus jika mode edit
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString()
            val content = etContent.text.toString()

            if (noteId == null) {
                dbHelper.addNote(title, content)
                Toast.makeText(this, "Berhasil Disimpan", Toast.LENGTH_SHORT).show()
            } else {
                dbHelper.updateNote(noteId!!, title, content)
                Toast.makeText(this, "Berhasil Diupdate", Toast.LENGTH_SHORT).show()
            }
            finish() // Kembali ke menu utama
        }

        btnDelete.setOnClickListener {
            if (noteId != null) {
                dbHelper.deleteNote(noteId!!)
                Toast.makeText(this, "Berhasil Dihapus", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}