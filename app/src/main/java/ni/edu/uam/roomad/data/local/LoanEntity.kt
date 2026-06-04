package ni.edu.uam.roomad.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "prestamos",
    foreignKeys = [
        ForeignKey(
            entity = Equipo::class,
            parentColumns = ["id"],
            childColumns = ["equipoId"],
            onDelete = ForeignKey.NO_ACTION,
            onUpdate = ForeignKey.CASCADE
        )
    ],
    indices = [Index("equipoId")]
)
data class Prestamo(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val equipoId: Int,
    val solicitante: String,
    val fechaPrestamo: String,
    val fechaDevolucion: String?
)

typealias LoanEntity = Prestamo

