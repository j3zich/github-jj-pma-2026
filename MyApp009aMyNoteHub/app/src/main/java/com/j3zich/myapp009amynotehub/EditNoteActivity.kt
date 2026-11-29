package com.j3zich.myapp009amynotehub

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.j3zich.myapp009amynotehub.data.Note
import com.j3zich.myapp009amynotehub.data.NoteDao
import com.j3zich.myapp009amynotehub.data.NoteHubDatabaseInstance
import com.j3zich.myapp009amynotehub.data.PRIORITIES
import com.j3zich.myapp009amynotehub.databinding.ActivityEditNoteBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class EditNoteActivity : AppCompatActivity() {

	private lateinit var binding: ActivityEditNoteBinding
	private lateinit var noteDao: NoteDao
	private var noteId: Int = -1

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)

		binding = ActivityEditNoteBinding.inflate(layoutInflater)
		setContentView(binding.root)

		noteDao = NoteHubDatabaseInstance.getDatabase(this).noteDao()

		noteId = intent.getIntExtra("note_id", -1)
		binding.tvNoteId.text = getString(R.string.note_id_format, noteId)

		binding.spinnerEditPriority.adapter = ArrayAdapter(
			this,
			android.R.layout.simple_spinner_item,
			resources.getStringArray(R.array.priority_labels)
		).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

		lifecycleScope.launch {
			noteDao.getAllNotes().collect { notes ->
				val note = notes.find { it.id == noteId }
				if (note != null) {
					binding.etEditTitle.setText(note.title)
					binding.etEditContent.setText(note.content)
					binding.etEditTag.setText(note.tag)
					binding.spinnerEditPriority.setSelection(PRIORITIES.indexOf(note.priority).coerceAtLeast(0))
				}
			}
		}

		binding.btnSaveChanges.setOnClickListener {
			val updatedTitle = binding.etEditTitle.text.toString()
			val updatedContent = binding.etEditContent.text.toString()
			val updatedPriority = PRIORITIES[binding.spinnerEditPriority.selectedItemPosition]
			val updatedTag = binding.etEditTag.text.toString()

			val updatedNote = Note(
				id = noteId,
				title = updatedTitle,
				content = updatedContent,
				priority = updatedPriority,
				tag = updatedTag
			)

			lifecycleScope.launch(Dispatchers.IO) {
				noteDao.update(updatedNote)
				finish()
			}
		}

	}
}
