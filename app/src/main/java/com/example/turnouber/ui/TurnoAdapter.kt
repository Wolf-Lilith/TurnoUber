package com.example.turnouber.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.widget.PopupMenu
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.turnouber.data.UberTurno
import com.example.turnouber.databinding.ItemTurnoBinding
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

class TurnoAdapter(
    private val onEdit: (UberTurno) -> Unit,
    private val onDelete: (UberTurno) -> Unit
) : ListAdapter<UberTurno, TurnoAdapter.TurnoViewHolder>(TurnoDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TurnoViewHolder {
        val binding = ItemTurnoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TurnoViewHolder(binding, onEdit, onDelete)
    }

    override fun onBindViewHolder(holder: TurnoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class TurnoViewHolder(
        private val binding: ItemTurnoBinding,
        private val onEdit: (UberTurno) -> Unit,
        private val onDelete: (UberTurno) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        private val currencyFormat = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
        private val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("pt", "BR"))

        fun bind(turno: UberTurno) {
            binding.tvItemIdentificador.text = turno.identificadorTurno
            binding.tvItemData.text = dateFormat.format(Date(turno.timestamp))
            binding.tvItemFaturamento.text = currencyFormat.format(turno.faturamentoBruto)
            binding.tvItemCusto.text = "- ${currencyFormat.format(turno.custoTotal)}"
            binding.tvItemLucro.text = currencyFormat.format(turno.lucroLiquidoReal)

            binding.btnMenu.setOnClickListener { view ->
                val popup = PopupMenu(view.context, view)
                popup.menu.add("Editar")
                popup.menu.add("Apagar")
                popup.setOnMenuItemClickListener { item ->
                    when (item.title) {
                        "Editar" -> onEdit(turno)
                        "Apagar" -> onDelete(turno)
                    }
                    true
                }
                popup.show()
            }
        }
    }

    class TurnoDiffCallback : DiffUtil.ItemCallback<UberTurno>() {
        override fun areItemsTheSame(oldItem: UberTurno, newItem: UberTurno): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: UberTurno, newItem: UberTurno): Boolean {
            return oldItem == newItem
        }
    }
}
