package com.j3zich.myapp011aimagetoapp

import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.j3zich.myapp011aimagetoapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

	private lateinit var binding: ActivityMainBinding

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)

		binding = ActivityMainBinding.inflate(layoutInflater)
		setContentView(binding.root)

		val getContent = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
			uri?.let { selectedUri ->
				binding.ivImage.setImageURI(selectedUri)
			}
		}

		binding.btnTakeImage.setOnClickListener {
			getContent.launch("image/*")
		}
	}
}
