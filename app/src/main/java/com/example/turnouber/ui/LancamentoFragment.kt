package com.example.turnouber.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.turnouber.data.UberTurno
import com.example.turnouber.databinding.FragmentLancamentoBinding
import com.example.turnouber.viewmodel.TurnoViewModel
import java.text.SimpleDateFormat
import java.util.*

class LancamentoFragment : Fragment() {

    private var _binding: FragmentLancamentoBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TurnoViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLancamentoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val turnos = (1..10).map { it.toString() }
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, turnos)
        binding.etIdentificador.setAdapter(adapter)

        binding.btnSalvar.setOnClickListener {
            salvarTurno()
        }
    }

    private fun salvarTurno() {
        val numeroTurno = binding.etIdentificador.text.toString()
        val faturamento = binding.etFaturamento.text.toString().toDoubleOrNull() ?: 0.0
        val combustivel = binding.etCombustivel.text.toString().toDoubleOrNull() ?: 0.0
        val manutencaoPercent = binding.etManutencao.text.toString().toDoubleOrNull() ?: 20.0

        if (numeroTurno.isBlank()) {
            Toast.makeText(requireContext(), "Selecione o número do turno", Toast.LENGTH_SHORT).show()
            return
        }

        val dateFormat = SimpleDateFormat("dd/MM", Locale("pt", "BR"))
        val dataFormatada = dateFormat.format(Date())
        val identificadorCompleto = "Turno $numeroTurno - $dataFormatada"

        val novoTurno = UberTurno(
            timestamp = System.currentTimeMillis(),
            identificadorTurno = identificadorCompleto,
            faturamentoBruto = faturamento,
            gastoCombustivel = combustivel,
            porcentagemManutencao = manutencaoPercent
        )

        viewModel.insert(novoTurno)
        
        Toast.makeText(requireContext(), "Turno salvo com sucesso!", Toast.LENGTH_SHORT).show()
        limparCampos()
    }

    private fun limparCampos() {
        binding.etIdentificador.text?.clear()
        binding.etFaturamento.text?.clear()
        binding.etCombustivel.text?.clear()
        binding.etManutencao.setText("20")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
