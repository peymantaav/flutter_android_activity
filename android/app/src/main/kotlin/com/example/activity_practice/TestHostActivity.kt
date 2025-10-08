package com.example.activity_practice

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class TestHostActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val token = intent.getStringExtra("TOKEN_KEY") ?: "N/A"
        val username = intent.getStringExtra("USERNAME_KEY") ?: "N/A"

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TestHostUi(
                        token = token,
                        username = username,
                        onFinishClicked = {
                            val resultIntent = Intent()
                            resultIntent.putExtra("RETURN_MESSAGE_KEY", "User successfully exited Native Compose Activity.")

                            setResult(Activity.RESULT_OK, resultIntent)

                            finish()
                        }
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        println("TEST_HOST (Compose): onDestroy called. Resources released.")
    }
}

@Composable
fun TestHostUi(token: String, username: String, onFinishClicked: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome to the Native Compose Host (Simulating Unity)",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 30.dp)
        )
        Text(
            text = "Data Received:\nToken: $token\nUser: $username",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 50.dp)
        )
        Button(
            onClick = onFinishClicked
        ) {
            Text("Finish and Send Result to Flutter")
        }
    }
}
