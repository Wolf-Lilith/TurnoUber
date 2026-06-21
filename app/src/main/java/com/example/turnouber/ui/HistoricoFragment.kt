package com.example.turnouber.ui

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.turnouber.data.GastoManutencao
import com.example.turnouber.data.UberTurno
import com.example.turnouber.databinding.FragmentHistoricoBinding
import com.example.turnouber.viewmodel.TurnoViewModel
import com.google.android.material.tabs.TabLayout
import kotlinx.coroutines.launch

class HistoricoFragment : Fragment() {

    private var _binding: FragmentHistoricoBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TurnoViewModel by viewModels()

    private lateinit var turnoAdapter: TurnoAdapter
    private lateinit var gastoAdapter: GastoAdapter

    private val importLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.data?.let { uri -> readBackupFromUri(uri) }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHistoricoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupAdapters()
        setupTabs()

        viewModel.allTurnos.observe(viewLifecycleOwner) { if (binding.tabLayout.selectedTabPosition == 0) turnoAdapter.submitList(it) }
        viewModel.allGastos.observe(viewLifecycleOwner) { if (binding.tabLayout.selectedTabPosition == 1) gastoAdapter.submitList(it) }

        binding.btnBackup.setOnClickListener { exportBackup() }
        binding.btnImportar.setOnClickListener { importLauncher.launch(Intent(Intent.ACTION_GET_CONTENT).apply { type = "*/*" }) }
    }

    private fun setupAdapters() {
        turnoAdapter = TurnoAdapter(
            onEdit = { showEditTurnoDialog(it) },
            onDelete = { t -> showConfirm("Excluir Turno", "Apagar ${t.identificadorTurno}?") { viewModel.delete(t) } }
        )
        gastoAdapter = GastoAdapter { g ->
            showConfirm("Excluir Gasto", "Apagar ${g.descricao}?") { viewModel.deleteGasto(g) }
        }
        binding.rvHistorico.adapter = turnoAdapter
    }

    private fun setupTabs() {
        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                if (tab?.position == 0) {
                    binding.rvHistorico.adapter = turnoAdapter
                    turnoAdapter.submitList(viewModel.allTurnos.value)
                } else {
                    binding.rvHistorico.adapter = gastoAdapter
                    gastoAdapter.submitList(viewModel.allGastos.value)
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun showConfirm(title: String, msg: String, onConfirm: () -> Unit) {
        AlertDialog.Builder(requireContext()).setTitle(title).setMessage(msg)
            .setPositiveButton("Sim") { _, _ -> onConfirm() }.setNegativeButton("Não", null).show()
    }

    private fun exportBackup() {
        lifecycleScope.launch {
            val content = viewModel.generateBackupContent()
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, content)
            }
            startActivity(Intent.createChooser(intent, "Exportar Backup"))
        }
    }

    private fun readBackupFromUri(uri: Uri) {
        lifecycleScope.launch {
            try {
                val content = requireContext().contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
                if (content != null) {
                    val (t, g) = viewModel.restoreBackup(content)
                    Toast.makeText(requireContext(), "Restaurado: $t turnos e $g gastos", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Erro ao importar", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showEditTurnoDialog(turno: UberTurno) {
        val builder = AlertDialog.Builder(requireContext()).setTitle("Editar Turno")
        val layout = LinearLayout(requireContext()).apply { 
            orientation = LinearLayout.VERTICAL
            setPadding(60, 40, 60, 10)
        }
        val etFat = EditText(requireContext()).apply { 
            hint = "Faturamento"; setText(turno.faturamentoBruto.toString())
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        }
        val etComb = EditText(requireContext()).apply { 
            hint = "Combustível"; setText(turno.gastoCombustivel.toString())
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        }
        layout.addView(etFat); layout.addView(etComb)
        builder.setView(layout).setPositiveButton("Salvar") { _, _ ->
            val f = etFat.text.toString().toDoubleOrNull() ?: turno.faturamentoBruto
            val c = etComb.text.toString().toDoubleOrNull() ?: turno.gastoCombustivel
            viewModel.update(turno.copy(faturamentoBruto = f, gastoCombustivel = c))
        }.setNegativeButton("Cancelar", null).show()
    }

    override fun onDestroyView() { super.onDestroyView() ; _binding = null }
}
