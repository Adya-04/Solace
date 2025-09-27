package com.example.solace

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.solace.ui.theme.SolaceTheme
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.fitness.Fitness
import com.google.android.gms.fitness.FitnessOptions
import com.google.android.gms.fitness.data.DataType
import com.google.android.gms.fitness.request.DataReadRequest
import java.util.Calendar
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {

    private val fitnessOptions = FitnessOptions.builder()
        .addDataType(DataType.TYPE_STEP_COUNT_DELTA, FitnessOptions.ACCESS_READ)
        .addDataType(DataType.TYPE_HEART_RATE_BPM, FitnessOptions.ACCESS_READ)
        .build()
    private val FITNESS_REQUEST_CODE = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        checkAndSignIn()

        setContent {
            SolaceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    FitDataScreen()
                    SolaceApp()
                }
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == FITNESS_REQUEST_CODE) {
            val account = GoogleSignIn.getAccountForExtension(this, fitnessOptions)
            if (GoogleSignIn.hasPermissions(account, fitnessOptions)) {
                fetchFitData(account)
            } else {
                Toast.makeText(this, "Google Fit permission denied", Toast.LENGTH_SHORT).show()
            }
        }
    }

    /** Check if the user is signed in and request Google Fit permissions if needed */
    private fun checkAndSignIn() {
        val account = GoogleSignIn.getAccountForExtension(this, fitnessOptions)
        if (!GoogleSignIn.hasPermissions(account, fitnessOptions)) {
            GoogleSignIn.requestPermissions(
                this,
                FITNESS_REQUEST_CODE,
                account,
                fitnessOptions
            )
        } else {
            fetchFitData(account)
        }
    }

    private fun fetchFitData(account: com.google.android.gms.auth.api.signin.GoogleSignInAccount) {
        val cal = Calendar.getInstance()
        val endTime = cal.timeInMillis
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val startTime = cal.timeInMillis

        val readRequest = DataReadRequest.Builder()
            .read(DataType.TYPE_STEP_COUNT_DELTA)
            .read(DataType.TYPE_HEART_RATE_BPM)
            .setTimeRange(startTime, endTime, TimeUnit.MILLISECONDS)
            .build()

        Fitness.getHistoryClient(this, account)
            .readData(readRequest)
            .addOnSuccessListener { response ->
                var steps = 0
                var heartRate = 0.0
                response.dataSets.forEach { dataSet ->
                    dataSet.dataPoints.forEach { dp ->
                        when (dp.dataType.name) {
                            DataType.TYPE_STEP_COUNT_DELTA.name -> steps += dp.getValue(dp.dataType.fields[0])
                                .asInt()

                            DataType.TYPE_HEART_RATE_BPM.name -> heartRate =
                                dp.getValue(dp.dataType.fields[0]).asFloat().toDouble()
                        }
                    }
                }
                Log.d("FitData", "Steps: $steps, HeartRate: $heartRate")
                FitDataScreen.steps.value = steps
                FitDataScreen.heartRate.value = heartRate
            }
            .addOnFailureListener { e ->
                Log.e("FitData", "Error reading Google Fit data", e)
            }
    }
}

@Composable
fun SolaceApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "main_screen"
    ) {
        composable("main_screen") {
            MainScreen(
                onFabClick = { navController.navigate("chat_screen") }
            )
        }
        composable("chat_screen") {
            ChatPage(messages = emptyList()) {
                navController.popBackStack() // back action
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
    SolaceTheme {
        Greeting("Android")
    }
}