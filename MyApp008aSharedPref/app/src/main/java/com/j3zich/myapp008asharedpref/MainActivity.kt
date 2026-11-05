package com.j3zich.myapp008asharedpref // Zkontrolujte svůj balíček!

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.j3zich.myapp008asharedpref.R
import com.j3zich.myapp008asharedpref.SettingsFragment

class MainActivity : AppCompatActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContentView(R.layout.activity_main)

		// Pokud se aplikace zapíná poprvé, načteme SettingsFragment
		if (savedInstanceState == null) {
			supportFragmentManager.beginTransaction()
				.replace(R.id.fragmentContainer, SettingsFragment())
				.commit()
		}
	}
}
