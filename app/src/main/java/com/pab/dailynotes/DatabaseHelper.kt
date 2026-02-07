package com.pab.dailynotes

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// Versi database naik jadi 4
class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "NotesDB", null, 4) {

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL("CREATE TABLE notes (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, content TEXT)")
        // Tabel Users: Kolom NIM diganti jadi AVATAR
        db?.execSQL("CREATE TABLE users (username TEXT PRIMARY KEY, password TEXT, email TEXT, avatar TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS notes")
        db?.execSQL("DROP TABLE IF EXISTS users")
        onCreate(db)
    }

    // --- CRUD CATATAN (TETAP) ---
    fun addNote(title: String, content: String): Long {
        val values = ContentValues()
        values.put("title", title)
        values.put("content", content)
        return writableDatabase.insert("notes", null, values)
    }

    fun getAllNotes(): Cursor {
        return readableDatabase.rawQuery("SELECT * FROM notes ORDER BY id DESC", null)
    }

    fun updateNote(id: String, title: String, content: String): Int {
        val values = ContentValues()
        values.put("title", title)
        values.put("content", content)
        return writableDatabase.update("notes", values, "id=?", arrayOf(id))
    }

    fun deleteNote(id: String): Int {
        return writableDatabase.delete("notes", "id=?", arrayOf(id))
    }

    // --- USER (UPDATE) ---

    // Register simpan Avatar (String kode)
    fun registerUser(user: String, pass: String, email: String, avatar: String): Boolean {
        val values = ContentValues()
        values.put("username", user)
        values.put("password", pass)
        values.put("email", email)
        values.put("avatar", avatar) // Simpan kode avatar (misal: "1", "2", "3")

        val result = writableDatabase.insert("users", null, values)
        return result != -1L
    }

    fun checkLogin(user: String, pass: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM users WHERE username=? AND password=?", arrayOf(user, pass))
        val result = cursor.count > 0
        cursor.close()
        return result
    }

    fun getUserEmail(user: String): String {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT email FROM users WHERE username=?", arrayOf(user))
        var email = "-"
        if (cursor.moveToFirst()) email = cursor.getString(0)
        cursor.close()
        return email
    }

    // Ambil Data Avatar
    fun getUserAvatar(user: String): String {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT avatar FROM users WHERE username=?", arrayOf(user))
        var avatar = "1" // Default avatar 1
        if (cursor.moveToFirst()) avatar = cursor.getString(0)
        cursor.close()
        return avatar
    }
}