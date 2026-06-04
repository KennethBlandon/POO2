package ni.edu.uam.roomad.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Equipo::class, Prestamo::class],
    version = 1,
    exportSchema = false
)
abstract class RoomAdDatabase : RoomDatabase() {
    abstract fun equipmentDao(): EquipmentDao
    abstract fun loanDao(): LoanDao

    companion object {
        @Volatile
        private var INSTANCE: RoomAdDatabase? = null

        fun getInstance(context: Context): RoomAdDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    RoomAdDatabase::class.java,
                    "roomad.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}

