package com.example.turnouber.data

import kotlinx.coroutines.flow.Flow

class TurnoRepository(
    private val uberTurnoDao: UberTurnoDao,
    private val gastoDao: GastoManutencaoDao
) {
    val allTurnos: Flow<List<UberTurno>> = uberTurnoDao.getAllTurnos()
    val allGastos: Flow<List<GastoManutencao>> = gastoDao.getAllGastos()

    suspend fun insert(turno: UberTurno) {
        uberTurnoDao.insert(turno)
    }

    suspend fun update(turno: UberTurno) {
        uberTurnoDao.update(turno)
    }

    suspend fun delete(turno: UberTurno) {
        uberTurnoDao.delete(turno)
    }

    suspend fun insertGasto(gasto: GastoManutencao) {
        gastoDao.insert(gasto)
    }

    suspend fun deleteGasto(gasto: GastoManutencao) {
        gastoDao.delete(gasto)
    }
}
