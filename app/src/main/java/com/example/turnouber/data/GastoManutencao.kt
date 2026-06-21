package com.example.turnouber.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gastos_manutencao")
data class GastoManutencao(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long,
    val descricao: String,
    val valor: Double
)
