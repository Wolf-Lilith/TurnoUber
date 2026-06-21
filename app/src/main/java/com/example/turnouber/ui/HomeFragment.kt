package com.example.turnouber.ui

import android.app.AlertDialog
import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.turnouber.databinding.FragmentHomeBinding
import com.example.turnouber.databinding.LayoutDashboardCardBinding
import com.example.turnouber.viewmodel.FinancialSummary
import com.example.turnouber.viewmodel.TurnoViewModel
import java.text.NumberFormat
import java.util.*

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TurnoViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.dashboardSummary.observe(viewLifecycleOwner) { summary ->
            updateCard(binding.cardDia, "Hoje", summary.dia)
            updateCard(binding.cardSemana, "Esta Semana", summary.semana)
            updateCard(binding.cardMes, "Este Mês", summary.mes)
            updateCard(binding.cardGeral, "Total Geral", summary.geral)
        }

        binding.btnRegistrarGasto.setOnClickListener {
            showGastoDialog()
        }
    }

    private fun updateCard(cardBinding: LayoutDashboardCardBinding, title: String, data: FinancialSummary) {
        val currencyFormat = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
        cardBinding.tvCardTitle.text = title
        cardBinding.tvManutencaoValue.text = currencyFormat.format(data.manutencao)
        cardBinding.tvLucroValue.text = currencyFormat.format(data.lucro)
        cardBinding.tvSaldoValue.text = currencyFormat.format(data.saldoManutencao)
    }

    private fun showGastoDialog() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Novo Gasto de Manutenção")
        
        val layout = LinearLayout(requireContext())
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(60, 40, 60, 10)

        val etDesc = EditText(requireContext())
        etDesc.hint = "Descrição (ex: Troca de Óleo)"
        layout.addView(etDesc)

        val etValor = EditText(requireContext())
        etValor.hint = "Valor (R$)"
        etValor.inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        layout.addView(etValor)

        builder.setView(layout)
        builder.setPositiveButton("Registrar") { _, _ ->
            val desc = etDesc.text.toString()
            val valor = etValor.text.toString().toDoubleOrNull() ?: 0.0
            if (desc.isNotBlank() && valor > 0) {
                viewModel.insertGasto(desc, valor)
                Toast.makeText(requireContext(), "Gasto registrado!", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Cancelar", null)
        builder.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
