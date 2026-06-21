package com.example.turnouber.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [UberTurno::class, GastoManutencao::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun uberTurnoDao(): UberTurnoDao
    abstract fun gastoManutencaoDao(): GastoManutencaoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "turno_uber_database"
                )
                .fallbackToDestructiveMigration() // Simples para desenvolvimento, limpa o banco se a versão mudar
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
