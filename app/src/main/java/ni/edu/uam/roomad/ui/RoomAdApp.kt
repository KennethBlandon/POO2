package ni.edu.uam.roomad.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import ni.edu.uam.roomad.data.local.EquipmentEntity
import ni.edu.uam.roomad.domain.LoanRules

@Composable
fun RoomAdApp(viewModel: MainViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackBarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.message) {
        val message = state.message ?: return@LaunchedEffect
        snackBarHostState.showSnackbar(message)
        viewModel.dismissMessage()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackBarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Text(
                text = "ROOMAD - Gestion de Inventario",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )
            PrimaryTabRow(selectedTabIndex = state.selectedTab) {
                Tab(
                    selected = state.selectedTab == 0,
                    onClick = { viewModel.selectTab(0) },
                    text = { Text("Equipos") }
                )
                Tab(
                    selected = state.selectedTab == 1,
                    onClick = { viewModel.selectTab(1) },
                    text = { Text("Prestamos") }
                )
                Tab(
                    selected = state.selectedTab == 2,
                    onClick = { viewModel.selectTab(2) },
                    text = { Text("Reportes") }
                )
            }

            when (state.selectedTab) {
                0 -> EquipmentScreen(state, viewModel)
                1 -> LoanScreen(state, viewModel)
                else -> ReportsScreen(state)
            }
        }
    }
}

@Composable
private fun EquipmentScreen(state: MainUiState, viewModel: MainViewModel) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (state.editingEquipmentId == null) "Registrar equipo" else "Editar equipo",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedTextField(
                        value = state.equipmentName,
                        onValueChange = viewModel::onEquipmentNameChange,
                        label = { Text("Nombre") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = state.equipmentCategory,
                        onValueChange = viewModel::onEquipmentCategoryChange,
                        label = { Text("Categoria") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = state.equipmentBrand,
                        onValueChange = viewModel::onEquipmentBrandChange,
                        label = { Text("Marca") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = state.equipmentSerial,
                        onValueChange = viewModel::onEquipmentSerialChange,
                        label = { Text("Numero de serie") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = viewModel::saveEquipment) {
                            Text(if (state.editingEquipmentId == null) "Guardar" else "Actualizar")
                        }
                        if (state.editingEquipmentId != null) {
                            OutlinedButton(onClick = viewModel::cancelEquipmentEdition) {
                                Text("Cancelar")
                            }
                        }
                    }
                }
            }
        }

        items(state.equipments, key = { it.id }) { equipment ->
            EquipmentItem(
                equipment = equipment,
                isLoaned = equipment.id in state.loanedEquipmentIds,
                onEdit = { viewModel.editEquipment(equipment) },
                onDelete = { viewModel.deleteEquipment(equipment.id) }
            )
        }
    }
}

@Composable
private fun EquipmentItem(
    equipment: EquipmentEntity,
    isLoaned: Boolean,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = equipment.categoria.uppercase(Locale.getDefault()), style = MaterialTheme.typography.labelMedium)
                AssistChip(
                    onClick = {},
                    label = { Text(if (isLoaned) "Prestado" else "Disponible") }
                )
            }
            Text(text = equipment.nombre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(text = "Marca: ${equipment.marca}", style = MaterialTheme.typography.bodySmall)
            Text(text = "Serie: ${equipment.numeroSerie}", style = MaterialTheme.typography.bodySmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = onEdit) { Text("Editar") }
                TextButton(onClick = onDelete) { Text("Eliminar") }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LoanScreen(state: MainUiState, viewModel: MainViewModel) {
    val availableEquipments = remember(state.equipments, state.loanedEquipmentIds) {
        state.equipments.filterNot { it.id in state.loanedEquipmentIds }
    }
    var expanded by remember { mutableStateOf(false) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Registrar prestamo", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

                    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                        OutlinedTextField(
                            value = availableEquipments.firstOrNull { it.id == state.selectedEquipmentIdForLoan }?.nombre
                                ?: "Sin equipos disponibles",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Equipo") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                            modifier = Modifier
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                                .fillMaxWidth()
                        )
                        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                            availableEquipments.forEach { equipment ->
                                DropdownMenuItem(
                                    text = { Text("${equipment.nombre} (${equipment.numeroSerie})") },
                                    onClick = {
                                        viewModel.onSelectedEquipmentForLoanChange(equipment.id)
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = state.borrowerName,
                        onValueChange = viewModel::onBorrowerNameChange,
                        label = { Text("Nombre del solicitante") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = state.borrowerEmail,
                        onValueChange = viewModel::onBorrowerEmailChange,
                        label = { Text("Correo del solicitante") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = state.loanDays,
                        onValueChange = viewModel::onLoanDaysChange,
                        label = { Text("Dias de prestamo") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = state.loanNotes,
                        onValueChange = viewModel::onLoanNotesChange,
                        label = { Text("Observaciones") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(onClick = viewModel::saveLoan, modifier = Modifier.fillMaxWidth()) {
                        Text("Confirmar prestamo")
                    }
                }
            }
        }

        item {
            Text("Prestamos activos", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }

        items(state.activeLoans, key = { it.loan.id }) { loan ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(loan.equipment.nombre, fontWeight = FontWeight.Bold)
                    Text("Solicitante: ${loan.loan.solicitante}")
                    Text("Fecha de prestamo: ${loan.loan.fechaPrestamo}")
                    OutlinedButton(onClick = { viewModel.registerReturn(loan.loan.id) }) {
                        Text("Registrar devolucion")
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text("Historial", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            HorizontalDivider(modifier = Modifier.padding(top = 4.dp))
        }

        items(state.loanHistory.take(10), key = { it.loan.id }) { loan ->
            Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                Text("${loan.equipment.nombre} - ${loan.loan.solicitante}")
                Text(
                    text = "Salida: ${loan.loan.fechaPrestamo} | Devolucion: ${loan.loan.fechaDevolucion ?: "Pendiente"}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            HorizontalDivider()
        }
    }
}

@Composable
private fun ReportsScreen(state: MainUiState) {
    val availableCount = LoanRules.availableEquipments(state.totalEquipments, state.activeLoanCount)
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Resumen", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Total de equipos: ${state.totalEquipments}")
                    Text("Equipos disponibles: $availableCount")
                    Text("Equipos prestados: ${state.activeLoanCount}")
                }
            }
        }

        item {
            Text("Equipos por categoria", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }

        items(state.categoryCounts, key = { it.category }) { item ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(item.category)
                    Text(item.count.toString(), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}






