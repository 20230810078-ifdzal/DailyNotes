package com.pab.dailynotes

// PENTING: Harus "data class", bukan class biasa.
// Ini mendefinisikan bahwa Note punya 3 data: id, title, dan content
data class Note(val id: String, val title: String, val content: String)