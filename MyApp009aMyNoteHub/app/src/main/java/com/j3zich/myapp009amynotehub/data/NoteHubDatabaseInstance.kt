package com.j3zich.myapp009amynotehub.data

import android.content.Context
import androidx.room3.Room
import androidx.room3.migration.Migration
import androidx.sqlite.execSQL

object NoteHubDatabaseInstance {

	@Volatile
	private var INSTANCE: NoteHubDatabase? = null

	private val MIGRATION_1_2 = Migration(1, 2) { connection ->
		connection.execSQL(
			"ALTER TABLE note_table ADD COLUMN priority TEXT NOT NULL DEFAULT 'Normální'"
		)
	}

	fun getDatabase(context: Context): NoteHubDatabase {
		return INSTANCE ?: synchronized(this) {
			val instance = Room.databaseBuilder(
				context.applicationContext,
				NoteHubDatabase::class.java,
				"notehub_database"
			)
				.addMigrations(MIGRATION_1_2)
				.build()

			INSTANCE = instance
			instance
		}
	}

}
