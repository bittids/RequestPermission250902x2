package com.example.requestcamerapermission250720x2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.requestcamerapermission250720x2.ui.theme.RequestCameraPermission250720x2Theme

class MainActivity : ComponentActivity() {

    val toastDuration = Toast.LENGTH_LONG
    val cActivity = this
    val requestPermission: RequestPermission = RequestPermission()
    // this code is the copilot answer in
    //https://www.bing.com/search?q=android+componentactivity+request+permission+example&form=QBLH&sp=-1&ghc=1&lq=0&pq=android+componentactivity+request+permission+example&sc=6-52&qs=n&sk=&cvid=FC893D5D8A044C4BBA9AE6C6D297E508

    val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted)
            {
                // Permission granted
                Toast.makeText(this, "Permission granted !", toastDuration).show()
            } else
            {
                // Permission denied
                Toast.makeText(this, "Permission denied!", toastDuration).show()
            }
        }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RequestCameraPermission250720x2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    requestPermission.funRequestPermission(cActivity, requestPermissionLauncher)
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
    RequestCameraPermission250720x2Theme {
        Greeting("Android")
    }
}