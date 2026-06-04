package ni.edu.uam.roomad.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface EquipmentDao {
    @Query("SELECT * FROM equipos ORDER BY nombre")
    fun observeAll(): Flow<List<EquipmentEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(equipment: EquipmentEntity)

    @Update
    suspend fun update(equipment: EquipmentEntity)

    @Delete
    suspend fun delete(equipment: EquipmentEntity)

    @Query("SELECT * FROM equipos WHERE id = :id LIMIT 1")
    suspend fun findById(id: Int): EquipmentEntity?

    @Query("SELECT COUNT(*) FROM equipos")
    fun observeTotalCount(): Flow<Int>

    @Query(
        """
        SELECT categoria AS category, COUNT(id) AS count
        FROM equipos
        GROUP BY categoria
        ORDER BY count DESC
        """
    )
    fun observeCountByCategory(): Flow<List<EquipmentCategoryCount>>
}

