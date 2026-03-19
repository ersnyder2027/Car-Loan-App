package com.example.carloancalculator

import android.R
import android.os.Bundle
import android.widget.RadioGroup
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.carloancalculator.ui.theme.CarLoanCalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CarLoanCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculatorScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier, carViewModel: CarViewModel = viewModel()){
    /*
    var purchasePrice by remember { mutableStateOf("") }
    var downPayment by remember { mutableStateOf("") }
    var annualInterest by remember {mutableFloatStateOf(0.0f) }
    var loanLength by remember { mutableStateOf("12")}
    var P by remember { mutableStateOf(0.0) }
     */

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize().padding(16.dp)
    ){
        Text(
            text = "Car Loan Calculator",
            fontSize = 30.sp,
            textAlign = TextAlign.Center
        )
        Image(
            painter = painterResource(id = R.drawable.pink_car),
            contentDescription = "Pink Car",
            modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
        )
        TextField(
            value = carViewModel.purchasePrice,
            onValueChange = { carViewModel.purchasePrice = it },
            singleLine = true,
            placeholder = { Text("Purchase Price") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.width(200.dp)
        )
        TextField(
            value = carViewModel.downPayment,
            onValueChange = { carViewModel.downPayment = it },
            singleLine = true,
            placeholder = { Text("Down Payment") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.width(200.dp).height(50.dp)
        )
        Text(
            text = "Annual Interest Rate",
            fontSize = 24.sp,
            textAlign = TextAlign.Center
        )
        InterestSlider(
            interestValue = carViewModel.annualInterest,
            onChange = { carViewModel.annualInterest = it }
        )
        Row(

        ){
            RadioGroup(
                radioOptions = listOf("12", "24", "36", "48"),
                selectedOption = carViewModel.loanLength,
                onSelect = { carViewModel.loanLength = it }
            )
        }
        Button(
            onClick = {
                carViewModel.P = CalculateMonthlyPayment(carViewModel.purchasePrice, carViewModel.downPayment, carViewModel.annualInterest, carViewModel.loanLength)
            },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFC0CB)
            )
        ){
            Text("Compute")
        }
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ){
            Text(
                text = "Monthly Payment: ",
                fontSize = 24.sp
            )
            Text(
                text = String.format("%.2f", carViewModel.P),
                fontSize = 24.sp
            )
        }
    }
}

@Composable
fun RadioGroup(
    radioOptions: List<String>,
    selectedOption: String,
    onSelect: (String) -> Unit
){
    Column {
        Text("Length of Loan (months)?")
        radioOptions.chunked(2).forEach { rowOptions ->
            Row {
                rowOptions.forEach { option ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.selectable(
                                selected = selectedOption == option,
                                onClick = { onSelect(option) },
                                role = Role.RadioButton
                            )
                            .padding(8.dp)
                            .weight(1f)
                    ){
                        RadioButton(
                            selected = selectedOption == option,
                            onClick = null,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(text = option)
                    }
                }
            }
        }
    }
}

@Composable
fun InterestSlider(interestValue: Float, onChange: (Float) -> Unit){
    Slider(
        value = interestValue,
        onValueChange = {
            onChange(it)
        },
        valueRange = 0f..100f,
        modifier = Modifier.padding(horizontal = 30.dp)
    )
    Text(
        text = "%.1f".format(interestValue),
        fontSize = 30.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

fun CalculateMonthlyPayment(purchasePrice: String, downPayment: String, annualInterest: Float, loanLength: String): Double{
    val price = purchasePrice.toFloatOrNull() ?: 0f
    val down = downPayment.toFloatOrNull() ?: 0f
    val n = loanLength.toIntOrNull() ?: 12
    val L = price - down
    val mr = (annualInterest / 100) / 12

    val P = L * (mr * Math.pow((1 + mr).toDouble(), n.toDouble())) / (Math.pow((1 + mr).toDouble(), n.toDouble()) - 1)
    return P
}