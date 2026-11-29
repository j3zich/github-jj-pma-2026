package com.j3zich.myapp009amynotehub.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
	@Insert
	suspend fun insert(note: Note)

	@Query("SELECT * FROM note_table ORDER BY id DESC")
	fun getAllNotes(): Flow<List<Note>>

	@Query("""
		SELECT * FROM note_table
		WHERE (:priority = '' OR priority = :priority)
		  AND (:tag = '' OR tag LIKE '%' || :tag || '%')
		ORDER BY id DESC
	""")
	fun filterNotes(priority: String, tag: String): Flow<List<Note>>

	@Update
	suspend fun update(note: Note)

	@Delete
	suspend fun delete(note: Note)
}
