package ni.edu.uam.roomad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import ni.edu.uam.roomad.data.InventoryRepository
import ni.edu.uam.roomad.data.local.RoomAdDatabase
import ni.edu.uam.roomad.ui.MainViewModel
import ni.edu.uam.roomad.ui.MainViewModelFactory
import ni.edu.uam.roomad.ui.RoomAdApp
import ni.edu.uam.roomad.ui.theme.ROOMADTheme

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels {
        val db = RoomAdDatabase.getInstance(applicationContext)
        MainViewModelFactory(
            InventoryRepository(
                equipmentDao = db.equipmentDao(),
                loanDao = db.loanDao()
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ROOMADTheme {
                RoomAdApp(viewModel = viewModel)
            }
        }
    }
}
