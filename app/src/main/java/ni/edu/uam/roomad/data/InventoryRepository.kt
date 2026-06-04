package ni.edu.uam.roomad.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import ni.edu.uam.roomad.data.local.EquipmentCategoryCount
import ni.edu.uam.roomad.data.local.EquipmentDao
import ni.edu.uam.roomad.data.local.EquipmentEntity
import ni.edu.uam.roomad.data.local.LoanDao
import ni.edu.uam.roomad.data.local.LoanEntity
import ni.edu.uam.roomad.data.local.LoanWithEquipment

class InventoryRepository(
    private val equipmentDao: EquipmentDao,
    private val loanDao: LoanDao
) {
    private val dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE

    fun observeEquipments(): Flow<List<EquipmentEntity>> = equipmentDao.observeAll()

    fun observeActiveLoans(): Flow<List<LoanWithEquipment>> = loanDao.observeActiveLoansWithEquipment()

    fun observeLoanHistory(): Flow<List<LoanWithEquipment>> = loanDao.observeLoanHistoryWithEquipment()

    fun observeLoanedEquipmentIds(): Flow<List<Int>> = loanDao.observeLoanedEquipmentIds()

    fun observeActiveLoanCount(): Flow<Int> = loanDao.observeActiveLoanCount()

    fun observeTotalEquipmentCount(): Flow<Int> = equipmentDao.observeTotalCount()

    fun observeCategoryCounts(): Flow<List<EquipmentCategoryCount>> = equipmentDao.observeCountByCategory()

    suspend fun saveEquipment(
        id: Int?,
        name: String,
        category: String,
        brand: String,
        serialNumber: String
    ) {
        val cleanName = name.trim()
        val cleanCategory = category.trim()
        val cleanBrand = brand.trim()
        val cleanSerial = serialNumber.trim()
        if (id == null) {
            equipmentDao.insert(
                EquipmentEntity(
                    nombre = cleanName,
                    categoria = cleanCategory,
                    marca = cleanBrand,
                    numeroSerie = cleanSerial,
                    disponible = true
                )
            )
            return
        }

        val existing = equipmentDao.findById(id) ?: return
        equipmentDao.update(
            existing.copy(
                nombre = cleanName,
                categoria = cleanCategory,
                marca = cleanBrand,
                numeroSerie = cleanSerial
            )
        )
    }

    suspend fun deleteEquipment(id: Int): Result<Unit> {
        val existing = equipmentDao.findById(id) ?: return Result.success(Unit)
        if (loanDao.hasLoanHistory(id)) {
            return Result.failure(
                IllegalStateException("No se puede eliminar: el equipo tiene historial de prestamos.")
            )
        }
        equipmentDao.delete(existing)
        return Result.success(Unit)
    }

    suspend fun registerLoan(
        equipmentId: Int,
        borrowerName: String,
        borrowerEmail: String,
        notes: String,
        days: Int
    ) {
        val solicitante = buildString {
            append(borrowerName.trim())
            if (borrowerEmail.isNotBlank()) append(" - ").append(borrowerEmail.trim())
            if (notes.isNotBlank()) append(" | ").append(notes.trim())
        }
        loanDao.insert(
            LoanEntity(
                equipoId = equipmentId,
                solicitante = solicitante,
                fechaPrestamo = LocalDate.now().format(dateFormatter),
                fechaDevolucion = null
            )
        )
    }

    suspend fun registerReturn(loanId: Int) {
        loanDao.markAsReturned(loanId, LocalDate.now().format(dateFormatter))
    }

    suspend fun seedIfEmpty() {
        val initialCount = equipmentDao.observeTotalCount().first()
        if (initialCount > 0) return

        equipmentDao.insert(
            EquipmentEntity(
                nombre = "Laptop Precision 5570",
                categoria = "Computacion",
                marca = "Dell",
                numeroSerie = "LP-9901",
                disponible = true
            )
        )
        equipmentDao.insert(
            EquipmentEntity(
                nombre = "Taladro Percutor Industrial",
                categoria = "Herramientas electricas",
                marca = "Makita",
                numeroSerie = "TK-8892",
                disponible = true
            )
        )
        equipmentDao.insert(
            EquipmentEntity(
                nombre = "Camara Sony Alpha A7 IV",
                categoria = "Audiovisual",
                marca = "Sony",
                numeroSerie = "CAM-092-A",
                disponible = true
            )
        )
    }
}



