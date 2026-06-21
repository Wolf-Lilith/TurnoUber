package com.example.turnouber.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.turnouber.data.GastoManutencao
import com.example.turnouber.databinding.ItemGastoBinding
import java.text.NumberFormat
import java.util.*

class GastoAdapter(private val onDelete: (GastoManutencao) -> Unit) : 
    ListAdapter<GastoManutencao, GastoAdapter.GastoViewHolder>(GastoDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GastoViewHolder {
        val binding = ItemGastoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GastoViewHolder(binding, onDelete)
    }

    override fun onBindViewHolder(holder: GastoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class GastoViewHolder(private val binding: ItemGastoBinding, private val onDelete: (GastoManutencao) -> Unit) : 
        RecyclerView.ViewHolder(binding.root) {
        fun bind(gasto: GastoManutencao) {
            val currencyFormat = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
            binding.tvGastoDesc.text = gasto.descricao
            binding.tvGastoValor.text = "- ${currencyFormat.format(gasto.valor)}"
            binding.btnDeleteGasto.setOnClickListener { onDelete(gasto) }
        }
    }

    class GastoDiffCallback : DiffUtil.ItemCallback<GastoManutencao>() {
        override fun areItemsTheSame(oldItem: GastoManutencao, newItem: GastoManutencao): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: GastoManutencao, newItem: GastoManutencao): Boolean = oldItem == newItem
    }
}
