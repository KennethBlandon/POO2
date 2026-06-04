package ni.edu.uam.roomad.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ni.edu.uam.roomad.data.InventoryRepository
import ni.edu.uam.roomad.data.local.EquipmentCategoryCount
import ni.edu.uam.roomad.data.local.EquipmentEntity
import ni.edu.uam.roomad.data.local.LoanWithEquipment

data class MainUiState(
    val equipments: List<EquipmentEntity> = emptyList(),
    val activeLoans: List<LoanWithEquipment> = emptyList(),
    val loanHistory: List<LoanWithEquipment> = emptyList(),
    val loanedEquipmentIds: Set<Int> = emptySet(),
    val categoryCounts: List<EquipmentCategoryCount> = emptyList(),
    val totalEquipments: Int = 0,
    val activeLoanCount: Int = 0,
    val selectedTab: Int = 0,
    val editingEquipmentId: Int? = null,
    val equipmentName: String = "",
    val equipmentCategory: String = "",
    val equipmentBrand: String = "",
    val equipmentSerial: String = "",
    val selectedEquipmentIdForLoan: Int? = null,
    val borrowerName: String = "",
    val borrowerEmail: String = "",
    val loanNotes: String = "",
    val loanDays: String = "7",
    val message: String? = null
)

class MainViewModel(
    private val repository: InventoryRepository
) : ViewModel() {

    private data class InventorySnapshot(
        val equipments: List<EquipmentEntity> = emptyList(),
        val loanedEquipmentIds: List<Int> = emptyList(),
        val categoryCounts: List<EquipmentCategoryCount> = emptyList(),
        val totalEquipments: Int = 0
    )

    private data class LoanSnapshot(
        val activeLoans: List<LoanWithEquipment> = emptyList(),
        val loanHistory: List<LoanWithEquipment> = emptyList(),
        val activeLoanCount: Int = 0
    )

    private data class DataSnapshot(
        val equipments: List<EquipmentEntity> = emptyList(),
        val activeLoans: List<LoanWithEquipment> = emptyList(),
        val loanHistory: List<LoanWithEquipment> = emptyList(),
        val loanedEquipmentIds: List<Int> = emptyList(),
        val categoryCounts: List<EquipmentCategoryCount> = emptyList(),
        val totalEquipments: Int = 0,
        val activeLoanCount: Int = 0
    )

    private val formState = MutableStateFlow(MainUiState())

    private val inventoryState = combine(
        repository.observeEquipments(),
        repository.observeLoanedEquipmentIds(),
        repository.observeCategoryCounts(),
        repository.observeTotalEquipmentCount()
    ) { equipments, loanedIds, categories, total ->
        InventorySnapshot(
            equipments = equipments,
            loanedEquipmentIds = loanedIds,
            categoryCounts = categories,
            totalEquipments = total
        )
    }

    private val loanState = combine(
        repository.observeActiveLoans(),
        repository.observeLoanHistory(),
        repository.observeActiveLoanCount()
    ) { activeLoans, history, activeCount ->
        LoanSnapshot(
            activeLoans = activeLoans,
            loanHistory = history,
            activeLoanCount = activeCount
        )
    }

    private val dataState = combine(
        inventoryState,
        loanState
    ) { inventory, loan ->
        DataSnapshot(
            equipments = inventory.equipments,
            activeLoans = loan.activeLoans,
            loanHistory = loan.loanHistory,
            loanedEquipmentIds = inventory.loanedEquipmentIds,
            categoryCounts = inventory.categoryCounts,
            totalEquipments = inventory.totalEquipments,
            activeLoanCount = loan.activeLoanCount
        )
    }

    val uiState: StateFlow<MainUiState> = combine(
        formState,
        dataState
    ) { current, data ->

        val selectedForLoan = current.selectedEquipmentIdForLoan
            ?: data.equipments.firstOrNull { it.id !in data.loanedEquipmentIds }?.id

        current.copy(
            equipments = data.equipments,
            activeLoans = data.activeLoans,
            loanHistory = data.loanHistory,
            loanedEquipmentIds = data.loanedEquipmentIds.toSet(),
            categoryCounts = data.categoryCounts,
            totalEquipments = data.totalEquipments,
            activeLoanCount = data.activeLoanCount,
            selectedEquipmentIdForLoan = selectedForLoan
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MainUiState()
    )

    init {
        viewModelScope.launch {
            repository.seedIfEmpty()
        }
    }

    fun selectTab(index: Int) {
        formState.update { it.copy(selectedTab = index) }
    }

    fun onEquipmentNameChange(value: String) {
        formState.update { it.copy(equipmentName = value) }
    }

    fun onEquipmentCategoryChange(value: String) {
        formState.update { it.copy(equipmentCategory = value) }
    }

    fun onEquipmentSerialChange(value: String) {
        formState.update { it.copy(equipmentSerial = value) }
    }

    fun onEquipmentBrandChange(value: String) {
        formState.update { it.copy(equipmentBrand = value) }
    }

    fun editEquipment(equipment: EquipmentEntity) {
        formState.update {
            it.copy(
                editingEquipmentId = equipment.id,
                equipmentName = equipment.nombre,
                equipmentCategory = equipment.categoria,
                equipmentBrand = equipment.marca,
                equipmentSerial = equipment.numeroSerie,
                selectedTab = 0
            )
        }
    }

    fun cancelEquipmentEdition() {
        formState.update {
            it.copy(
                editingEquipmentId = null,
                equipmentName = "",
                equipmentCategory = "",
                equipmentBrand = "",
                equipmentSerial = ""
            )
        }
    }

    fun saveEquipment() {
        val state = uiState.value
        if (state.equipmentName.isBlank() || state.equipmentCategory.isBlank() || state.equipmentBrand.isBlank() || state.equipmentSerial.isBlank()) {
            postMessage("Completa nombre, categoria, marca y numero de serie.")
            return
        }
        viewModelScope.launch {
            repository.saveEquipment(
                id = state.editingEquipmentId,
                name = state.equipmentName,
                category = state.equipmentCategory,
                brand = state.equipmentBrand,
                serialNumber = state.equipmentSerial
            )
            formState.update {
                it.copy(
                    editingEquipmentId = null,
                    equipmentName = "",
                    equipmentCategory = "",
                    equipmentBrand = "",
                    equipmentSerial = "",
                    message = if (state.editingEquipmentId == null) {
                        "Equipo registrado."
                    } else {
                        "Equipo actualizado."
                    }
                )
            }
        }
    }

    fun deleteEquipment(id: Int) {
        viewModelScope.launch {
            val result = repository.deleteEquipment(id)
            postMessage(result.exceptionOrNull()?.message ?: "Equipo eliminado.")
        }
    }

    fun onSelectedEquipmentForLoanChange(id: Int) {
        formState.update { it.copy(selectedEquipmentIdForLoan = id) }
    }

    fun onBorrowerNameChange(value: String) {
        formState.update { it.copy(borrowerName = value) }
    }

    fun onBorrowerEmailChange(value: String) {
        formState.update { it.copy(borrowerEmail = value) }
    }

    fun onLoanDaysChange(value: String) {
        formState.update { it.copy(loanDays = value) }
    }

    fun onLoanNotesChange(value: String) {
        formState.update { it.copy(loanNotes = value) }
    }

    fun saveLoan() {
        val state = uiState.value
        val selectedEquipmentId = state.selectedEquipmentIdForLoan
        val days = state.loanDays.toIntOrNull()
        if (selectedEquipmentId == null) {
            postMessage("No hay equipos disponibles para prestar.")
            return
        }
        if (state.borrowerName.isBlank() || state.borrowerEmail.isBlank()) {
            postMessage("Completa el nombre y correo del solicitante.")
            return
        }
        if (days == null || days <= 0) {
            postMessage("Indica un numero de dias valido.")
            return
        }
        viewModelScope.launch {
            repository.registerLoan(
                equipmentId = selectedEquipmentId,
                borrowerName = state.borrowerName,
                borrowerEmail = state.borrowerEmail,
                notes = state.loanNotes,
                days = days
            )
            formState.update {
                it.copy(
                    borrowerName = "",
                    borrowerEmail = "",
                    loanNotes = "",
                    loanDays = "7",
                    message = "Prestamo registrado."
                )
            }
        }
    }

    fun registerReturn(loanId: Int) {
        viewModelScope.launch {
            repository.registerReturn(loanId)
            postMessage("Devolucion registrada.")
        }
    }

    fun dismissMessage() {
        formState.update { it.copy(message = null) }
    }

    private fun postMessage(value: String) {
        formState.update { it.copy(message = value) }
    }
}

class MainViewModelFactory(
    private val repository: InventoryRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
    }
}


