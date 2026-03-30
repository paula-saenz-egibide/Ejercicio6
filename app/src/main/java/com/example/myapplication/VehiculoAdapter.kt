package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemVehiculoBinding
import com.example.myapplication.modelo.Vehiculo

class VehiculoAdapter(
    private val listaVehiculos: List<Vehiculo>,
    private val onClick: (Vehiculo) -> Unit
) : RecyclerView.Adapter<VehiculoAdapter.VehiculoViewHolder>() {

    inner class VehiculoViewHolder(val binding: ItemVehiculoBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(vehiculo: Vehiculo) {
            binding.tvNombre.text = vehiculo.nombre
            binding.root.setOnClickListener { onClick(vehiculo) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VehiculoViewHolder {
        val binding = ItemVehiculoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VehiculoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VehiculoViewHolder, position: Int) {
        holder.bind(listaVehiculos[position])
    }

    override fun getItemCount(): Int = listaVehiculos.size
}