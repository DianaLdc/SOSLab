package com.example.soslab.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReporteDao {
    @Insert
    suspend fun insertar(reporte: Reporte): Long

    @Query("SELECT * FROM reportes ORDER BY fechaHora DESC")
    fun observarTodos(): Flow<List<Reporte>>

    @Query("SELECT * FROM reportes WHERE id = :id LIMIT 1")
    fun observarPorId(id: Long): Flow<Reporte?>

    @Query("SELECT * FROM reportes WHERE id IN (:ids) ORDER BY fechaHora DESC")
    fun observarPorIds(ids: List<Long>): Flow<List<Reporte>>

    @Query(
        "SELECT COUNT(*) FROM reportes " +
                "WHERE laboratorio = :laboratorio " +
                "AND equipo = :equipo " +
                "AND falla = :falla " +
                "AND detalle = :detalle"
    )
    suspend fun contarReporteIgual(
        laboratorio: String,
        equipo: String,
        falla: String,
        detalle: String
    ): Int

    @Query("UPDATE reportes SET estado = :estado WHERE id = :id")
    suspend fun actualizarEstado(id: Long, estado: String)
}
