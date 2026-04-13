package com.example.myapplication

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.modelo.Usuario
import com.example.myapplication.modelo.Vehiculo
import com.google.android.material.snackbar.Snackbar
import androidx.activity.viewModels
import com.example.myapplication.modelo.MainViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var appBarConfiguration: AppBarConfiguration

    // Variable global del usuario
   /* var usuario: Usuario? = null
    val vehiculosDisponibles = listOf(
        Vehiculo("Seat Ibiza", "coche", 12000.0),
        Vehiculo("Audi A3", "coche", 25000.0),
        Vehiculo("BMW Serie 1", "coche", 30000.0),
        Vehiculo("Yamaha MT-07", "moto", 7000.0),
        Vehiculo("Honda CBR500R", "moto", 6500.0),
        Vehiculo("Kawasaki Ninja 400", "moto", 6000.0)
    )
    val vehiculosComprados = mutableListOf<String>()

    */
    val viewModel: MainViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val navController = findNavController(R.id.nav_host_fragment_content_main)
        appBarConfiguration = AppBarConfiguration(navController.graph)
        setupActionBarWithNavController(navController, appBarConfiguration)

    }

   /* override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }*/

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> true
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}