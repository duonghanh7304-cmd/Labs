package com.example.dicerollerapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dicerollerapp.ui.theme.DiceRollerAppTheme

@Composable
fun DiceRollerScreen(
    modifier: Modifier = Modifier,
    viewModel: DiceRollerViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    DiceWithButtonAndImage(
        diceUiState = uiState,
        onRollClick = { viewModel.rollDice() },
        modifier = modifier,
    )
}

@Composable
fun DiceWithButtonAndImage(
    diceUiState: DiceUiState,
    onRollClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Image(
            painter = painterResource(id = diceUiState.diceImageRes),
            contentDescription = stringResource(
                id = R.string.dice_content_description,
                diceUiState.diceValue,
            ),
            modifier = Modifier.size(200.dp),
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onRollClick,
        ) {
            Text(
                text = stringResource(id = R.string.roll),
                fontSize = 24.sp,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DiceWithButtonAndImagePreview() {
    DiceRollerAppTheme {
        DiceWithButtonAndImage(
            diceUiState = DiceUiState(diceValue = 1, diceImageRes = R.drawable.dice_1),
            onRollClick = {},
        )
    }
}
