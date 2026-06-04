package ni.edu.uam.roomad.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface LoanDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(loan: LoanEntity)

    @Query("UPDATE prestamos SET fechaDevolucion = :fechaDevolucion WHERE id = :loanId")
    suspend fun markAsReturned(loanId: Int, fechaDevolucion: String)

    @Transaction
    @Query("SELECT * FROM prestamos WHERE fechaDevolucion IS NULL ORDER BY fechaPrestamo DESC")
    fun observeActiveLoansWithEquipment(): Flow<List<LoanWithEquipment>>

    @Transaction
    @Query("SELECT * FROM prestamos ORDER BY fechaPrestamo DESC")
    fun observeLoanHistoryWithEquipment(): Flow<List<LoanWithEquipment>>

    @Query("SELECT equipoId FROM prestamos WHERE fechaDevolucion IS NULL")
    fun observeLoanedEquipmentIds(): Flow<List<Int>>

    @Query("SELECT COUNT(*) FROM prestamos WHERE fechaDevolucion IS NULL")
    fun observeActiveLoanCount(): Flow<Int>

    @Query("SELECT COUNT(*) > 0 FROM prestamos WHERE equipoId = :equipmentId")
    suspend fun hasLoanHistory(equipmentId: Int): Boolean
}

