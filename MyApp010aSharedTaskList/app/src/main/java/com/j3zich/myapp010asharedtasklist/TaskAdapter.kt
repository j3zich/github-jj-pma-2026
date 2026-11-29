package com.j3zich.myapp010asharedtasklist

import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.ViewGroup
import com.j3zich.myapp010asharedtasklist.databinding.ItemTaskBinding
import java.text.SimpleDateFormat
import java.util.Locale

class TaskAdapter(
	private var tasks: List<Task>,
	private val onChecked: (Task) -> Unit,  // zavolá se při kliknutí na checkbox
	private val onDelete: (Task) -> Unit     // zavolá se při kliknutí na ikonu smazání
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

	inner class TaskViewHolder(val binding: ItemTaskBinding) :
		RecyclerView.ViewHolder(binding.root)

	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
		val binding = ItemTaskBinding.inflate(
			LayoutInflater.from(parent.context), parent, false
		)
		return TaskViewHolder(binding)
	}

	override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
		val task = tasks[position]

		holder.binding.textTitle.text = task.title

		holder.binding.textDeadline.text = if (task.deadline > 0) {
			SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(task.deadline)
		} else ""

		holder.binding.checkCompleted.setOnCheckedChangeListener(null)

		holder.binding.checkCompleted.isChecked = task.completed

		holder.binding.checkCompleted.setOnCheckedChangeListener { _, _ ->
			onChecked(task)
		}

		holder.binding.imageDelete.setOnClickListener {
			onDelete(task)
		}
	}

	override fun getItemCount() = tasks.size

	fun submitList(newList: List<Task>) {
		tasks = newList
		notifyDataSetChanged()
	}
}
