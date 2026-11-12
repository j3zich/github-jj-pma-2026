package com.j3zich.myapp007bcalculator

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.j3zich.myapp007bcalculator.databinding.FragmentCircleBinding
import kotlin.math.PI

class FragmentCircle : Fragment() {

	override fun onCreateView(
		inflater: LayoutInflater, container: ViewGroup?,
		savedInstanceState: Bundle?
	): View? {
		return inflater.inflate(R.layout.fragment_circle, container, false)
	}

	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		val binding = FragmentCircleBinding.bind(view)

		binding.btnCalculate.setOnClickListener {
			val r = binding.etRadius.text.toString().toDoubleOrNull()
			if (r == null) {
				binding.tvResult.text = "Zadej poloměr"
				return@setOnClickListener
			}

			binding.tvResult.text = "o = %.2f\nS = %.2f".format(2 * PI * r, PI * r * r)
		}
	}
}
