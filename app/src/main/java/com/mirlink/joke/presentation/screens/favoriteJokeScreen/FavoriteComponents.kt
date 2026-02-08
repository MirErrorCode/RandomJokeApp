package com.mirlink.joke.presentation.screens.favoriteJokeScreen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mirlink.joke.R
import com.mirlink.joke.domain.model.Joke


@Composable
fun FavoriteItem(
    joke: Joke,
    onDeleteClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, color = Color.White)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = joke.id.toString(), color = Color.Gray)
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = joke.setup,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = "->${joke.punchline}",
            fontStyle = FontStyle.Normal,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )
        IconButton(
            onClick = {
                onDeleteClick()
            },
        ) {
            Icon(
                painter = painterResource(R.drawable.delete_icon),
                contentDescription = "delete",
                tint = Color.Red
            )
        }
    }
}