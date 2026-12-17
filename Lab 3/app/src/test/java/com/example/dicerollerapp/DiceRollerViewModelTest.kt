package com.example.dicerollerapp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class DiceRollerViewModelTest {

    private lateinit var viewModel: DiceRollerViewModel

    @Before
    fun setUp() {
        viewModel = DiceRollerViewModel()
    }

    @Test
    fun initialState_isDiceOne() {
        val currentState = viewModel.uiState.value
        assertEquals(1, currentState.diceValue)
        assertEquals(R.drawable.dice_1, currentState.diceImageRes)
    }

    @Test
    fun rollDice_updatesUiStateWithValueBetween1And6() {
        viewModel.rollDice()
        val currentState = viewModel.uiState.value
        assertTrue("Dice value should be between 1 and 6", currentState.diceValue in 1..6)
    }
}
