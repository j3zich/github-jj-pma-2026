package com.j3zich.myapp009amynotehub.data

import android.content.Context
import androidx.room3.Room

object NoteHubDatabaseInstance {

	@Volatile
	private var INSTANCE: NoteHubDatabase? = null

	fun getDatabase(context: Context): NoteHubDatabase {
		return INSTANCE ?: synchronized(this) {
			val instance = Room.databaseBuilder(
				context.applicationContext,
				NoteHubDatabase::class.java,
				"notehub_database"
			).build()

			INSTANCE = instance
			instance
		}
	}

}
