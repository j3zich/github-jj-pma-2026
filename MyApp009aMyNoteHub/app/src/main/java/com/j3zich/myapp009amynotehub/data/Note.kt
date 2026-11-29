package com.j3zich.myapp009amynotehub.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

val PRIORITIES = listOf("Nízká", "Normální", "Vysoká")

@Entity(tableName = "note_table")

data class Note(
	@PrimaryKey(autoGenerate = true) val id: Int = 0,
	val title: String,
	val content: String,
	val priority: String = "Normální",
	val tag: String = ""
)
