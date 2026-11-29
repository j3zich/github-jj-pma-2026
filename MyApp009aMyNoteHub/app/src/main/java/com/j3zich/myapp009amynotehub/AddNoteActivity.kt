package com.j3zich.myapp009amynotehub

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.j3zich.myapp009amynotehub.data.Note
import com.j3zich.myapp009amynotehub.data.NoteHubDatabaseInstance
import com.j3zich.myapp009amynotehub.data.PRIORITIES
import com.j3zich.myapp009amynotehub.databinding.ActivityAddNoteBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AddNoteActivity : AppCompatActivity() {

	private lateinit var binding: ActivityAddNoteBinding

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)

		binding = ActivityAddNoteBinding.inflate(layoutInflater)
		setContentView(binding.root)

		val db = NoteHubDatabaseInstance.getDatabase(this)
		val noteDao = db.noteDao()

		binding.spinnerPriority.adapter = ArrayAdapter(
			this,
			android.R.layout.simple_spinner_item,
			resources.getStringArray(R.array.priority_labels)
		).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
		binding.spinnerPriority.setSelection(1)

		binding.btnSaveNote.setOnClickListener {
			val title = binding.editTextTitle.text.toString()
			val content = binding.editTextContent.text.toString()
			val priority = PRIORITIES[binding.spinnerPriority.selectedItemPosition]
			val tag = binding.editTextTag.text.toString()

			if (title.isEmpty() || content.isEmpty()) {
				Toast.makeText(this, R.string.fill_title_and_content, Toast.LENGTH_SHORT).show()
				return@setOnClickListener
			}

			val note = Note(title = title, content = content, priority = priority, tag = tag)

			CoroutineScope(Dispatchers.IO).launch {
				noteDao.insert(note)
				finish()
			}
		}

	}
}
