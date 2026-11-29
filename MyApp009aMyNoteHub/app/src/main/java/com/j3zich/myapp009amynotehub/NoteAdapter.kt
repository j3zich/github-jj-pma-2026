package com.j3zich.myapp009amynotehub

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.j3zich.myapp009amynotehub.data.Note
import com.j3zich.myapp009amynotehub.data.PRIORITIES
import com.j3zich.myapp009amynotehub.databinding.ItemNoteBinding

class NoteAdapter(
	private val onEditClick: (Note) -> Unit,
	private val onDeleteClick: (Note) -> Unit
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

	private var notes: List<Note> = emptyList()

	class NoteViewHolder(val binding: ItemNoteBinding) :
		RecyclerView.ViewHolder(binding.root)

	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
		val binding = ItemNoteBinding.inflate(
			LayoutInflater.from(parent.context), parent, false
		)
		return NoteViewHolder(binding)
	}

	override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
		val currentNote = notes[position]
		val context = holder.binding.root.context
		val priorityLabel = PRIORITIES.indexOf(currentNote.priority).coerceAtLeast(0)
			.let { context.resources.getStringArray(R.array.priority_labels)[it] }

		holder.binding.tvNoteTitle.text = currentNote.title
		holder.binding.tvNoteContent.text = currentNote.content
		holder.binding.tvNotePriority.text = context.getString(R.string.note_priority_format, priorityLabel)
		holder.binding.tvNoteTag.text = context.getString(
			R.string.note_tag_format,
			currentNote.tag.ifEmpty { context.getString(R.string.no_tag) }
		)

		holder.binding.ivEdit.setOnClickListener {
			onEditClick(currentNote)
		}

		holder.binding.ivDelete.setOnClickListener {
			onDeleteClick(currentNote)
		}
	}

	override fun getItemCount(): Int = notes.size

	fun submitList(newNotes: List<Note>) {
		notes = newNotes
		notifyDataSetChanged()
	}
}
