package com.example.turnouber.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "uber_turnos")
data class UberTurno(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long,
    val identificadorTurno: String,
    val faturamentoBruto: Double,
    val gastoCombustivel: Double,
    val porcentagemManutencao: Double
) {
    val retencaoManutencao: Double
        get() = faturamentoBruto * (porcentagemManutencao / 100)

    val custoTotal: Double
        get() = gastoCombustivel + retencaoManutencao

    val lucroLiquidoReal: Double
        get() = faturamentoBruto - custoTotal
}
