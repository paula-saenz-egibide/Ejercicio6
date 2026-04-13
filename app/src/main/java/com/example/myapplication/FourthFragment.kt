package com.example.myapplication

import android.os.Bundle
import android.view.*
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class FourthFragment : Fragment() {

    private var nombre: String? = null
    private var tipo: String? = null
    private var precio: Float = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)

        arguments?.let {
            nombre = it.getString("nombre")
            tipo = it.getString("tipo")
            precio = it.getFloat("precio")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_fourth, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvTipo = view.findViewById<TextView>(R.id.tvTipo)
        val tvNombre = view.findViewById<TextView>(R.id.tvNombre)
        val tvPrecio = view.findViewById<TextView>(R.id.tvPrecio)
        val btnComprar = view.findViewById<Button>(R.id.btnComprar)

        tvTipo.text = getString(R.string.tipo_vehiculo, tipo ?: "")
        tvNombre.text = getString(R.string.nombre_vehiculo, nombre ?: "")
        tvPrecio.text = getString(R.string.precio_vehiculo, precio.toString())

        btnComprar.setOnClickListener {
            comprarVehiculo()
        }
    }

    private fun comprarVehiculo() {
        val main = activity as MainActivity
        nombre?.let { main.viewModel.comprarVehiculo(it) }
        Toast.makeText(requireContext(), getString(R.string.toast_comprado, nombre), Toast.LENGTH_SHORT).show()

        findNavController().navigate(R.id.FirstFragment)
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menu_fragment4, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId) {
            R.id.menu_comprar4 -> {
                comprarVehiculo()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
