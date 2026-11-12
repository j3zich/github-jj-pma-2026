package com.j3zich.myapp007bcalculator

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.j3zich.myapp007bcalculator.databinding.FragmentQuadraticBinding
import kotlin.math.sqrt

class FragmentQuadratic : Fragment() {

	override fun onCreateView(
		inflater: LayoutInflater, container: ViewGroup?,
		savedInstanceState: Bundle?
	): View? {
		return inflater.inflate(R.layout.fragment_quadratic, container, false)
	}

	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		val binding = FragmentQuadraticBinding.bind(view)

		binding.btnCalculate.setOnClickListener {
			val a = binding.etA.text.toString().toDoubleOrNull()
			val b = binding.etB.text.toString().toDoubleOrNull()
			val c = binding.etC.text.toString().toDoubleOrNull()
			if (a == null || b == null || c == null) {
				binding.tvResult.text = "Zadej a, b i c"
				return@setOnClickListener
			}
			if (a == 0.0) {
				binding.tvResult.text = "a nesmí být 0"
				return@setOnClickListener
			}

			val d = b * b - 4 * a * c
			if (d < 0) {
				binding.tvResult.text = "Nemá reálné řešení"
				return@setOnClickListener
			}

			val x1 = (-b + sqrt(d)) / (2 * a)
			val x2 = (-b - sqrt(d)) / (2 * a)
			binding.tvResult.text = if (d == 0.0) "x = %.2f".format(x1) else "x₁ = %.2f\nx₂ = %.2f".format(x1, x2)
		}
	}
}
