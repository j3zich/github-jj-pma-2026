package com.j3zich.myapp009amynotehub.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

val PRIORITIES = listOf("Low", "Normal", "High")

@Entity(tableName = "note_table")

data class Note(
	@PrimaryKey(autoGenerate = true) val id: Int = 0,
	val title: String,
	val content: String,
	val priority: String = "Normal",
	val tag: String = ""
)
