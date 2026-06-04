# ROOMAD - Gestion de Inventario y Prestamos

Aplicacion Android desarrollada con Jetpack Compose + Room para administrar equipos tecnologicos en laboratorio.

## Funcionalidades implementadas

- Arquitectura MVVM con `ViewModel` y `StateFlow`.
- Persistencia local con Room (`EquipmentEntity` y `LoanEntity`).
- Relacion entre entidades con `LoanWithEquipment`.
- CRUD de equipos (crear, actualizar, eliminar, consultar).
- Gestion de prestamos y devoluciones.
- Consultas de historial y reportes:
  - equipos disponibles,
  - equipos prestados,
  - cantidad de equipos por categoria.

## Estructura principal

- `app/src/main/java/ni/edu/uam/roomad/data/local/`: entidades, DAOs y base de datos Room.
- `app/src/main/java/ni/edu/uam/roomad/data/InventoryRepository.kt`: repositorio con reglas de negocio.
- `app/src/main/java/ni/edu/uam/roomad/ui/MainViewModel.kt`: estado y acciones con `StateFlow`.
- `app/src/main/java/ni/edu/uam/roomad/ui/RoomAdApp.kt`: interfaz en Compose.

## Ejecutar

1. Abrir el proyecto en Android Studio.
2. Esperar sincronizacion de Gradle.
3. Ejecutar el modulo `app` en un emulador o dispositivo.

## Pruebas unitarias

```powershell
Set-Location "C:\Users\Kenne\AndroidStudioProjects\ROOMAD"
.\gradlew.bat testDebugUnitTest
```

Nota: si no hay conexion a internet, Gradle puede fallar al descargar la distribucion o dependencias la primera vez.

