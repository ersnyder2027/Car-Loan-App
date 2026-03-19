package com.example.carloancalculator

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CarViewModel : ViewModel() {

    var purchasePrice by mutableStateOf("")

    var downPayment by mutableStateOf("")

    var annualInterest by mutableFloatStateOf(0.0f)

    var loanLength by mutableStateOf("12")

    var P by mutableStateOf(0.0)

}