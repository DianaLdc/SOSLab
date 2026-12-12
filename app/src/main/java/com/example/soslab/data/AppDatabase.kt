package com.example.soslab.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [Reporte::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun reporteDao(): ReporteDao

    companion object {
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    "ALTER TABLE reportes ADD COLUMN laboratorio TEXT NOT NULL DEFAULT ''"
                )
            }
        }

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
                    )
                        .addMigrations(MIGRATION_1_2)
                        .build()
                        .also { baseDeDatos: AppDatabase ->
                            instancia = baseDeDatos
                        }
                }
            }
        }
    }
}
