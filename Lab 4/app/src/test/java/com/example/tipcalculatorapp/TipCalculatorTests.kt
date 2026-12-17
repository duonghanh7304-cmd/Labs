package com.example.tipcalculatorapp

import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.NumberFormat

class TipCalculatorTests {

    @Test
    fun calculateTip_defaultTipPercent() {
        val amount = 20.00
        val expectedTip = NumberFormat.getCurrencyInstance().format(3.00)
        val actualTip = calculateTip(amount = amount)
        assertEquals(expectedTip, actualTip)
    }

    @Test
    fun calculateTip_customPercentWithRoundUp() {
        val amount = 10.00
        val tipPercent = 17.5
        val expectedTip = NumberFormat.getCurrencyInstance().format(2.00)
        val actualTip = calculateTip(amount = amount, tipPercent = tipPercent, roundUp = true)
        assertEquals(expectedTip, actualTip)
    }

    @Test
    fun calculateTip_customPercentWithoutRoundUp() {
        val amount = 10.00
        val tipPercent = 17.5
        val expectedTip = NumberFormat.getCurrencyInstance().format(1.75)
        val actualTip = calculateTip(amount = amount, tipPercent = tipPercent, roundUp = false)
        assertEquals(expectedTip, actualTip)
    }
}
