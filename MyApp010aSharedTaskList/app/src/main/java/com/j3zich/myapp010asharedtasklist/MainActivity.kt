package com.j3zich.myapp010asharedtasklist

import android.app.DatePickerDialog
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.j3zich.myapp010asharedtasklist.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {

	private lateinit var binding: ActivityMainBinding
	private lateinit var db: FirebaseFirestore
	private lateinit var adapter: TaskAdapter

	private val collectionName = "tasks_2026"
	private var previousTasks: List<Task> = emptyList()
	private var selectedDeadline: Long = 0L


	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		binding = ActivityMainBinding.inflate(layoutInflater)
		setContentView(binding.root)

		db = Firebase.firestore

		adapter = TaskAdapter(
			tasks = emptyList(),
			onChecked = { task -> toggleCompleted(task) },
			onDelete = { task -> deleteTask(task) }
		)

		binding.recyclerViewTasks.adapter = adapter
		binding.recyclerViewTasks.layoutManager = LinearLayoutManager(this)

		binding.buttonDeadline.setOnClickListener {
			pickDeadline()
		}

		binding.buttonAdd.setOnClickListener {
			val title = binding.inputTask.text.toString().trim()
			if (title.isNotEmpty()) {
				addTask(title)
				binding.inputTask.text.clear()
				selectedDeadline = 0L
				binding.buttonDeadline.text = "Termín: nenastaven"
			}
		}

		requestNotificationPermission()
		createNotificationChannel()
		listenForTasks()
	}

	private fun addTask(title: String) {
		val task = Task(title = title, completed = false, deadline = selectedDeadline)
		db.collection(collectionName).add(task)
	}

	private fun pickDeadline() {
		val calendar = Calendar.getInstance()
		DatePickerDialog(
			this,
			{ _, year, month, day ->
				calendar.set(year, month, day)
				selectedDeadline = calendar.timeInMillis
				binding.buttonDeadline.text = "Termín: " +
					SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(calendar.time)
			},
			calendar.get(Calendar.YEAR),
			calendar.get(Calendar.MONTH),
			calendar.get(Calendar.DAY_OF_MONTH)
		).show()
	}

	private fun toggleCompleted(task: Task) {
		db.collection(collectionName)
			.whereEqualTo("title", task.title)
			.get()
			.addOnSuccessListener { docs ->
				for (doc in docs) {
					db.collection(collectionName)
						.document(doc.id)
						.update("completed", !task.completed)
				}
			}
	}

	private fun deleteTask(task: Task) {
		db.collection(collectionName)
			.whereEqualTo("title", task.title)
			.get()
			.addOnSuccessListener { docs ->
				for (doc in docs) {
					db.collection(collectionName)
						.document(doc.id)
						.delete()
				}
			}
	}

	private fun listenForTasks() {
		db.collection(collectionName)
			.addSnapshotListener { snapshots, _ ->

				val taskList = snapshots?.toObjects(Task::class.java) ?: emptyList()

				detectChanges(previousTasks, taskList)

				previousTasks = taskList

				adapter.submitList(taskList)
			}
	}

	private fun createNotificationChannel() {
		val channel = NotificationChannel(
			"tasks_channel",
			"Task Notifications",
			NotificationManager.IMPORTANCE_DEFAULT
		)

		val manager = getSystemService(NotificationManager::class.java)
		manager.createNotificationChannel(channel)
	}

	private fun showNotification(title: String, message: String) {

		if (ActivityCompat.checkSelfPermission(
				this,
				android.Manifest.permission.POST_NOTIFICATIONS
			) != PackageManager.PERMISSION_GRANTED
		) {
			return
		}

		val builder = NotificationCompat.Builder(this, "tasks_channel")
			.setSmallIcon(R.drawable.ic_launcher_foreground)
			.setContentTitle(title)
			.setContentText(message)
			.setPriority(NotificationCompat.PRIORITY_DEFAULT)

		with(NotificationManagerCompat.from(this)) {
			notify(System.currentTimeMillis().toInt(), builder.build())
		}
	}

	private fun detectChanges(oldList: List<Task>, newList: List<Task>) {

		newList.forEach { newTask ->

			val oldTask = oldList.find { it.title == newTask.title }

			if (oldTask != null && !oldTask.completed && newTask.completed) {
				showNotification(
					"Úkol dokončen",
					"Úkol „${newTask.title}“ byl označen jako hotový."
				)
			}
		}
	}

	@RequiresApi(Build.VERSION_CODES.TIRAMISU)
	private fun requestNotificationPermission() {
		if (ActivityCompat.checkSelfPermission(
				this,
				android.Manifest.permission.POST_NOTIFICATIONS
			) != PackageManager.PERMISSION_GRANTED
		) {
			ActivityCompat.requestPermissions(
				this,
				arrayOf(android.Manifest.permission.POST_NOTIFICATIONS),
				1001
			)
		}
	}
}
