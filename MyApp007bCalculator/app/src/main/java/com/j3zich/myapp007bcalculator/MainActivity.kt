package com.j3zich.myapp007bcalculator

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.j3zich.myapp007bcalculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

	private lateinit var binding: ActivityMainBinding

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)

		binding = ActivityMainBinding.inflate(layoutInflater)
		setContentView(binding.root)

		if (savedInstanceState == null) {
			show(FragmentPythagoras())
		}

		binding.btnPythagoras.setOnClickListener { show(FragmentPythagoras()) }
		binding.btnCircle.setOnClickListener { show(FragmentCircle()) }
		binding.btnQuadratic.setOnClickListener { show(FragmentQuadratic()) }
	}

	private fun show(fragment: Fragment) {
		supportFragmentManager.beginTransaction()
			.replace(R.id.fragmentContainer, fragment)
			.commit()
	}
}
