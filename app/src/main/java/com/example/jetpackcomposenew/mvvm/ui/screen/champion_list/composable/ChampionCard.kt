package com.example.jetpackcomposenew.mvvm.ui.screen.champion_list.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ChampionCard() {

    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ChampionCardPrev() {
    ChampionCard()
}