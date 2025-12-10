package fr.yakantech.cooktok

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import fr.yakantech.cooktok.data.entities.RawData
import fr.yakantech.cooktok.database.RawDataDatabase
import fr.yakantech.cooktok.ui.theme.CookTokTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rawDataDatabase = RawDataDatabase.getDatabase(this)
        val newRawData = RawData(description = "Ceci est un test blablabla", speechText = "voilà ce que la personne dit", url = "tiktok.com");
        lifecycleScope.launch {
            rawDataDatabase.rawDataDao().insert(newRawData)
            val allRows = rawDataDatabase.rawDataDao().getAllRawData()
            allRows.forEach { Log.d("DB_DEBUG", it.toString()) }
        }
        enableEdgeToEdge()
        setContent {
            CookTokTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CookTokTheme {
        Greeting("Android")
    }
}