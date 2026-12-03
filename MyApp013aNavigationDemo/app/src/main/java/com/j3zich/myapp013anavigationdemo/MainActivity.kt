package com.j3zich.myapp013anavigationdemo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.j3zich.myapp013anavigationdemo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

	private lateinit var binding: ActivityMainBinding
	private lateinit var navController: NavController
	private lateinit var appBarConfiguration: AppBarConfiguration

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)

		binding = ActivityMainBinding.inflate(layoutInflater)
		setContentView(binding.root)

		val navHost = supportFragmentManager
			.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
		navController = navHost.navController

		setSupportActionBar(binding.toolbar)

		appBarConfiguration = AppBarConfiguration(
			setOf(
				R.id.homeFragment,
				R.id.profileFragment,
				R.id.settingsFragment,
				R.id.aboutFragment
			),
			binding.drawerLayout
		)

		setupActionBarWithNavController(navController, appBarConfiguration)
		binding.bottomNav.setupWithNavController(navController)
		binding.drawerNav.setupWithNavController(navController)
	}

	override fun onSupportNavigateUp(): Boolean {
		return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
	}
}
