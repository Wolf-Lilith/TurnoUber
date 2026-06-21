package com.example.turnouber.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface UberTurnoDao {
    @Insert
    suspend fun insert(turno: UberTurno)

    @Update
    suspend fun update(turno: UberTurno)

    @Delete
    suspend fun delete(turno: UberTurno)

    @Query("SELECT * FROM uber_turnos ORDER BY timestamp DESC")
    fun getAllTurnos(): Flow<List<UberTurno>>

    @Query("SELECT TOTAL(faturamentoBruto * (porcentagemManutencao / 100)) FROM uber_turnos")
    fun getTotalManutencao(): Flow<Double>

    @Query("SELECT TOTAL(faturamentoBruto - (gastoCombustivel + (faturamentoBruto * (porcentagemManutencao / 100)))) FROM uber_turnos")
    fun getTotalLucroLiquido(): Flow<Double>
}
