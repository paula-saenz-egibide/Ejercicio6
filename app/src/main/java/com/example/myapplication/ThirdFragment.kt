package com.example.myapplication

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.adapter.VehiculoAdapter
import com.example.myapplication.databinding.FragmentThirdBinding


class ThirdFragment : Fragment() {

    private var _binding: FragmentThirdBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(false)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentThirdBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val main = activity as MainActivity
        //val usuario = main.usuario
        val viewModel = main.viewModel
        val usuario = viewModel.usuario
        val lista = viewModel.vehiculosDisponibles

        if (usuario == null) {
            Toast.makeText(requireContext(), getString(R.string.error_insertar_datos), Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
            return
        }


        val listaFiltrada = when {
            usuario.edad < 16 -> {
                Toast.makeText(requireContext(), getString(R.string.error_menor_16), Toast.LENGTH_SHORT).show()
                emptyList()
            }
            usuario.edad in 16..17 -> lista.filter { it.tipo.lowercase() == "moto" }
            else -> lista
        }

        if (listaFiltrada.isEmpty()) {
            Toast.makeText(requireContext(), getString(R.string.error_no_disponibles), Toast.LENGTH_SHORT).show()
        }

        val adapter = VehiculoAdapter(listaFiltrada) { vehiculo ->
            val bundle = Bundle().apply {
                putString("nombre", vehiculo.nombre)
                putString("tipo", vehiculo.tipo)
                putFloat("precio", vehiculo.precio.toFloat())
            }
            findNavController().navigate(R.id.action_ThirdFragment_to_FourthFragment, bundle)
        }

        binding.rvVehiculos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvVehiculos.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
