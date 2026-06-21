package com.example.turnouber.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GastoManutencaoDao {
    @Insert
    suspend fun insert(gasto: GastoManutencao)

    @Query("SELECT * FROM gastos_manutencao ORDER BY timestamp DESC")
    fun getAllGastos(): Flow<List<GastoManutencao>>

    @Delete
    suspend fun delete(gasto: GastoManutencao)
}
