package com.example.soslab.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Reporte::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun reporteDao(): ReporteDao

    companion object {
        @Volatile
        private var instancia: AppDatabase? = null

        fun obtener(context: Context): AppDatabase {
            val instanciaActual: AppDatabase? = instancia
            if (instanciaActual != null) {
                return instanciaActual
            }

            return synchronized(this) {
                val instanciaSincronizada: AppDatabase? = instancia
                if (instanciaSincronizada != null) {
                    instanciaSincronizada
                } else {
                    Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "soslab.db"
                    ).build().also { baseDeDatos: AppDatabase ->
                        instancia = baseDeDatos
                    }
                }
            }
        }
    }
}
