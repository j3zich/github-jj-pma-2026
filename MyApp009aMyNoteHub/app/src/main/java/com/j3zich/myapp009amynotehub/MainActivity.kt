package com.j3zich.myapp009amynotehub

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.j3zich.myapp009amynotehub.data.Note
import com.j3zich.myapp009amynotehub.data.NoteDao
import com.j3zich.myapp009amynotehub.data.NoteHubDatabaseInstance
import com.j3zich.myapp009amynotehub.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

	private lateinit var binding: ActivityMainBinding
	private lateinit var noteDao: NoteDao
	private lateinit var adapter: NoteAdapter

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()

		binding = ActivityMainBinding.inflate(layoutInflater)

		setContentView(binding.root)

		ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
			val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
			v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
			insets
		}

		binding.btnAddNote.setOnClickListener {
			val intent = Intent(this, AddNoteActivity::class.java)
			startActivity(intent)
		}


		noteDao = NoteHubDatabaseInstance.getDatabase(applicationContext).noteDao()

		adapter = NoteAdapter(
			onEditClick = { note ->
				val intent = Intent(this, EditNoteActivity::class.java)
				intent.putExtra("note_id", note.id)
				startActivity(intent)
			},
			onDeleteClick = { note ->
				AlertDialog.Builder(this)
					.setMessage("Opravdu chcete smazat tuto poznámku?")
					.setPositiveButton("Ano") { _, _ -> deleteNote(note) }
					.setNegativeButton("Ne", null)
					.show()
			}
		)

		binding.recyclerViewNotes.layoutManager = LinearLayoutManager(this)
		binding.recyclerViewNotes.adapter = adapter

		lifecycleScope.launch {
			noteDao.getAllNotes().collectLatest { notes ->
				adapter.submitList(notes)
			}
		}
	}

	private fun deleteNote(note: Note) {
		lifecycleScope.launch(Dispatchers.IO) {
			noteDao.delete(note)
		}
	}
}
