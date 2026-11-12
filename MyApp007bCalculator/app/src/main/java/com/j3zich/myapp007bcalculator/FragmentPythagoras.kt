package com.j3zich.myapp007bcalculator

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.j3zich.myapp007bcalculator.databinding.FragmentPythagorasBinding
import kotlin.math.hypot

class FragmentPythagoras : Fragment() {

	override fun onCreateView(
		inflater: LayoutInflater, container: ViewGroup?,
		savedInstanceState: Bundle?
	): View? {
		return inflater.inflate(R.layout.fragment_pythagoras, container, false)
	}

	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		val binding = FragmentPythagorasBinding.bind(view)

		binding.btnCalculate.setOnClickListener {
			val a = binding.etA.text.toString().toDoubleOrNull()
			val b = binding.etB.text.toString().toDoubleOrNull()
			if (a == null || b == null) {
				binding.tvResult.text = "Zadej obě odvěsny"
				return@setOnClickListener
			}

			binding.tvResult.text = "c = %.2f".format(hypot(a, b))
		}
	}
}
