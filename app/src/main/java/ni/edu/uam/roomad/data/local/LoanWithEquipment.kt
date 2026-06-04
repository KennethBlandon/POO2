package ni.edu.uam.roomad.data.local

import androidx.room.Embedded
import androidx.room.Relation

data class LoanWithEquipment(
    @Embedded val loan: LoanEntity,
    @Relation(parentColumn = "equipoId", entityColumn = "id")
    val equipment: EquipmentEntity
)

