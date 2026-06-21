package com.example.turnouber.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.turnouber.data.*
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.*

data class FinancialSummary(
    val manutencao: Double,
    val lucro: Double,
    val gastosRealizados: Double = 0.0
) {
    val saldoManutencao: Double get() = manutencao - gastosRealizados
}

data class DashboardSummary(
    val dia: FinancialSummary,
    val semana: FinancialSummary,
    val mes: FinancialSummary,
    val geral: FinancialSummary
)

class TurnoViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: TurnoRepository
    val allTurnos: LiveData<List<UberTurno>>
    val allGastos: LiveData<List<GastoManutencao>>
    val dashboardSummary: LiveData<DashboardSummary>

    init {
        val database = AppDatabase.getDatabase(application)
        repository = TurnoRepository(database.uberTurnoDao(), database.gastoManutencaoDao())
        
        allTurnos = repository.allTurnos.asLiveData()
        allGastos = repository.allGastos.asLiveData()
        
        dashboardSummary = combine(repository.allTurnos, repository.allGastos) { turnos, gastos ->
            fun getStartTimestamp(field: Int, value: Int? = null): Long {
                val cal = Calendar.getInstance()
                if (value != null) cal.set(field, value)
                else if (field == Calendar.DAY_OF_WEEK) cal.set(Calendar.DAY_OF_WEEK, cal.firstDayOfWeek)
                
                cal.set(Calendar.HOUR_OF_DAY, 0)
                cal.set(Calendar.MINUTE, 0)
                cal.set(Calendar.SECOND, 0)
                cal.set(Calendar.MILLISECOND, 0)
                return cal.timeInMillis
            }

            val startOfToday = getStartTimestamp(Calendar.HOUR_OF_DAY, 0)
            val startOfWeek = getStartTimestamp(Calendar.DAY_OF_WEEK)
            val startOfMonth = getStartTimestamp(Calendar.DAY_OF_MONTH, 1)

            fun calculate(tList: List<UberTurno>, gList: List<GastoManutencao>): FinancialSummary {
                return FinancialSummary(
                    manutencao = tList.sumOf { it.retencaoManutencao },
                    lucro = tList.sumOf { it.lucroLiquidoReal },
                    gastosRealizados = gList.sumOf { it.valor }
                )
            }

            DashboardSummary(
                dia = calculate(turnos.filter { it.timestamp >= startOfToday }, gastos.filter { it.timestamp >= startOfToday }),
                semana = calculate(turnos.filter { it.timestamp >= startOfWeek }, gastos.filter { it.timestamp >= startOfWeek }),
                mes = calculate(turnos.filter { it.timestamp >= startOfMonth }, gastos.filter { it.timestamp >= startOfMonth }),
                geral = calculate(turnos, gastos)
            )
        }.asLiveData()
    }

    fun insert(turno: UberTurno) = viewModelScope.launch { repository.insert(turno) }
    fun update(turno: UberTurno) = viewModelScope.launch { repository.update(turno) }
    fun delete(turno: UberTurno) = viewModelScope.launch { repository.delete(turno) }

    fun insertGasto(descricao: String, valor: Double) = viewModelScope.launch {
        repository.insertGasto(GastoManutencao(timestamp = System.currentTimeMillis(), descricao = descricao, valor = valor))
    }

    fun deleteGasto(gasto: GastoManutencao) = viewModelScope.launch {
        repository.deleteGasto(gasto)
    }

    suspend fun generateBackupContent(): String {
        val turnos = repository.allTurnos.first()
        val gastos = repository.allGastos.first()
        val builder = StringBuilder()
        
        builder.append("TYPE;ID_DESC;TIMESTAMP;FAT_VALOR;COMB;PERCENT_MANUT\n")
        
        turnos.forEach { 
            builder.append("TURNO;${it.identificadorTurno};${it.timestamp};${it.faturamentoBruto};${it.gastoCombustivel};${it.porcentagemManutencao}\n")
        }
        gastos.forEach {
            builder.append("GASTO;${it.descricao};${it.timestamp};${it.valor};0;0\n")
        }
        return builder.toString()
    }

    suspend fun restoreBackup(csvContent: String): Pair<Int, Int> {
        var turnosCount = 0
        var gastosCount = 0
        val lines = csvContent.split("\n")
        val currentTurnos = repository.allTurnos.first()
        val currentGastos = repository.allGastos.first()

        lines.forEach { line ->
            val parts = line.split(";")
            if (parts.size >= 6) {
                val type = parts[0]
                val desc = parts[1]
                val time = parts[2].toLongOrNull() ?: System.currentTimeMillis()
                val val1 = parts[3].toDoubleOrNull() ?: 0.0
                
                if (type == "TURNO") {
                    val val2 = parts[4].toDoubleOrNull() ?: 0.0
                    val val3 = parts[5].toDoubleOrNull() ?: 20.0
                    if (currentTurnos.none { it.identificadorTurno == desc && it.timestamp == time }) {
                        repository.insert(UberTurno(timestamp = time, identificadorTurno = desc, faturamentoBruto = val1, gastoCombustivel = val2, porcentagemManutencao = val3))
                        turnosCount++
                    }
                } else if (type == "GASTO") {
                    if (currentGastos.none { it.descricao == desc && it.timestamp == time }) {
                        repository.insertGasto(GastoManutencao(timestamp = time, descricao = desc, valor = val1))
                        gastosCount++
                    }
                }
            }
        }
        return Pair(turnosCount, gastosCount)
    }
}
