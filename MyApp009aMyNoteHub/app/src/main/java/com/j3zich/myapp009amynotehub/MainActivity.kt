package com.j3zich.myapp009amynotehub

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.j3zich.myapp009amynotehub.data.Note
import com.j3zich.myapp009amynotehub.data.NoteDao
import com.j3zich.myapp009amynotehub.data.NoteHubDatabaseInstance
import com.j3zich.myapp009amynotehub.data.PRIORITIES
import com.j3zich.myapp009amynotehub.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

	private lateinit var binding: ActivityMainBinding
	private lateinit var noteDao: NoteDao
	private lateinit var adapter: NoteAdapter
	private var filterJob: Job? = null
	private var selectedPriority = ""
	private var selectedTag = ""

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
					.setMessage(R.string.delete_confirm_message)
					.setPositiveButton(R.string.yes) { _, _ -> deleteNote(note) }
					.setNegativeButton(R.string.no, null)
					.show()
			}
		)

		binding.recyclerViewNotes.layoutManager = LinearLayoutManager(this)
		binding.recyclerViewNotes.adapter = adapter

		val priorityLabels = listOf(getString(R.string.priority_all)) + resources.getStringArray(R.array.priority_labels)
		binding.spinnerFilterPriority.adapter = ArrayAdapter(
			this,
			android.R.layout.simple_spinner_item,
			priorityLabels
		).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

		binding.spinnerFilterPriority.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
			override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
				selectedPriority = if (position == 0) "" else PRIORITIES[position - 1]
				refreshList()
			}

			override fun onNothingSelected(parent: AdapterView<*>?) {}
		}

		binding.editTextFilterTag.addTextChangedListener { text ->
			selectedTag = text?.toString() ?: ""
			refreshList()
		}

		refreshList()
	}

	private fun refreshList() {
		filterJob?.cancel()
		filterJob = lifecycleScope.launch {
			noteDao.filterNotes(selectedPriority, selectedTag).collectLatest { notes ->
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
