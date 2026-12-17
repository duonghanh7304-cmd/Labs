package com.example.dicerollerapp

import androidx.annotation.DrawableRes
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class DiceUiState(
    val diceValue: Int = 1,
    @get:DrawableRes val diceImageRes: Int = R.drawable.dice_1
)

class DiceRollerViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DiceUiState())
    val uiState: StateFlow<DiceUiState> = _uiState.asStateFlow()

    fun rollDice() {
        val randomValue = (1..6).random()
        val imageRes = getDiceImageResource(randomValue)
        _uiState.update {
            it.copy(
                diceValue = randomValue,
                diceImageRes = imageRes
            )
        }
    }

    fun roll() {
        rollDice()
    }

    fun getDiceImageResource(value: Int): Int {
        return when (value) {
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            6 -> R.drawable.dice_6
            else -> R.drawable.dice_1
        }
    }
}
