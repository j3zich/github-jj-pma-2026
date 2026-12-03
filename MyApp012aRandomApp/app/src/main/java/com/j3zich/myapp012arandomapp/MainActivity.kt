package com.j3zich.myapp012arandomapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.j3zich.myapp012arandomapp.databinding.ActivityMainBinding
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

	private lateinit var binding: ActivityMainBinding

	private var secretNumber = 0

	private var attempts = 0

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)

		binding = ActivityMainBinding.inflate(layoutInflater)
		setContentView(binding.root)

		newNumber()

		binding.btnCheck.setOnClickListener {
			val guessText = binding.etGuess.text.toString()

			val guess = guessText.toIntOrNull()

			if (guess == null) {
				Toast.makeText(this, "Musíš zadat číslo!", Toast.LENGTH_SHORT).show()
				return@setOnClickListener
			}

			if (guess !in 1..10) {
				Toast.makeText(this, "Zadej číslo od 1 do 10!", Toast.LENGTH_SHORT).show()
				return@setOnClickListener
			}

			attempts++

			when {
				guess == secretNumber -> {
					Toast.makeText(
						this,
						"Správně :-) Počet pokusů: $attempts",
						Toast.LENGTH_SHORT
					).show()
					newNumber()
					attempts = 0
				}
				guess < secretNumber -> {
					Toast.makeText(this, "Vedle! Zkus větší číslo.", Toast.LENGTH_SHORT).show()
				}
				else -> {
					Toast.makeText(this, "Vedle! Zkus menší číslo.", Toast.LENGTH_SHORT).show()
				}
			}

			binding.etGuess.text.clear()
		}
	}

	private fun newNumber() {
		secretNumber = Random.nextInt(1, 11)
	}
}
