package com.example.myapplication

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.databinding.FragmentFirstBinding

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        /*val main = activity as MainActivity
        val usuario = main.usuario*/
        val main = activity as MainActivity
        val viewModel = main.viewModel
        val usuario = viewModel.usuario

        val texto = StringBuilder()

        if (usuario != null) {
            texto.append(
                getString(
                    R.string.bienvenida_usuario,
                    usuario.nombre,
                    usuario.apellidos
                )
            )
        } else {
            texto.append(getString(R.string.bienvenida))
        }

        if (viewModel.vehiculosComprados.isNotEmpty()) {
            texto.append("\n")
            texto.append(getString(R.string.vehiculos_comprados_titulo))
            texto.append("\n")

            viewModel.vehiculosComprados.forEach {
                texto.append(getString(R.string.vehiculo_item, it))
                texto.append("\n")
            }
        }

        binding.tvBienvenida.text = texto.toString()

        binding.btnInsertarDatos.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }

        binding.btnComprar.setOnClickListener {
            if (usuario == null) {
                Toast.makeText(requireContext(), getString(R.string.toast_insertar_datos), Toast.LENGTH_SHORT).show()
            } else {
                findNavController().navigate(R.id.action_FirstFragment_to_ThirdFragment)
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        menu.clear()
        inflater.inflate(R.menu.menu_fragment1, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val main = activity as MainActivity
        val viewModel = main.viewModel

        return when (item.itemId) {
            R.id.menu_insertar -> {
                findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
                true
            }
            R.id.menu_comprar -> {
                if (viewModel.usuario == null) {
                    Toast.makeText(requireContext(), getString(R.string.toast_insertar_datos), Toast.LENGTH_SHORT).show()
                } else {
                    findNavController().navigate(R.id.action_FirstFragment_to_ThirdFragment)
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
