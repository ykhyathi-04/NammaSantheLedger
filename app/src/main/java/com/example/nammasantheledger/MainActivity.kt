package com.example.nammasantheledger
import com.google.firebase.firestore.FirebaseFirestore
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
import com.example.nammasantheledger.ui.theme.NammaSantheLedgerTheme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 🔥 Firebase Test Code
        val auth = FirebaseAuth.getInstance()

        auth.createUserWithEmailAndPassword("test@gmail.com", "123456")
            .addOnSuccessListener {
                Log.d("FIREBASE", "User Created Successfully")
            }
            .addOnFailureListener {
                Log.d("FIREBASE", "Error: ${it.message}")
            }
        val db = FirebaseFirestore.getInstance()

        val transaction = hashMapOf(
            "amount" to 200,
            "category" to "food",
            "type" to "expense",
            "date" to "2026-05-05"
        )

        db.collection("transactions")
            .add(transaction)
            .addOnSuccessListener {
                Log.d("FIRESTORE", "Data added successfully")
            }
            .addOnFailureListener {
                Log.d("FIRESTORE", "Error: ${it.message}")
            }

        enableEdgeToEdge()
        setContent {
            NammaSantheLedgerTheme {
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
    NammaSantheLedgerTheme {
        Greeting("Android")
    }
}