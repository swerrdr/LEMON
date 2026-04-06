package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeApp()
        }
    }
}

enum class LemonadeState {
    SELECTION,
    SQUEEZING,
    DRINK,
    RESTART
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonadeApp() {
    var currentState by remember { mutableStateOf(LemonadeState.SELECTION) }
    var squeezeCount by remember { mutableIntStateOf(0) }

    fun handleTap() {
        when (currentState) {
            LemonadeState.SELECTION -> {
                squeezeCount = Random.nextInt(2, 15)
                currentState = LemonadeState.SQUEEZING
            }
            LemonadeState.SQUEEZING -> {
                if (squeezeCount > 1) {
                    squeezeCount--
                } else {
                    currentState = LemonadeState.DRINK
                }
            }
            LemonadeState.DRINK -> {
                currentState = LemonadeState.RESTART
            }
            LemonadeState.RESTART -> {
                currentState = LemonadeState.SELECTION
            }
        }
    }

    val (imageRes, textRes) = when (currentState) {
        LemonadeState.SELECTION -> Pair(R.drawable.lemon_tree, R.string.tap_lemon_tree)
        LemonadeState.SQUEEZING -> Pair(R.drawable.lemon_squeeze, R.string.keep_tapping_lemon)
        LemonadeState.DRINK -> Pair(R.drawable.lemon_drink, R.string.tap_lemonade)
        LemonadeState.RESTART -> Pair(R.drawable.lemon_restart, R.string.tap_empty_glass)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Lemonade",
                        fontSize = 24.sp,
                        color = Color(0xFF5D4037)
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFFFFF176)
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        color = Color(0xFFFFFFCC),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(16.dp)
                    .clickable { handleTap() },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = when (currentState) {
                        LemonadeState.SELECTION -> "Lemon tree"
                        LemonadeState.SQUEEZING -> "Lemon to squeeze"
                        LemonadeState.DRINK -> "Glass of lemonade"
                        LemonadeState.RESTART -> "Empty glass"
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(textRes),
                fontSize = 18.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            if (currentState == LemonadeState.SQUEEZING) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Нажатий осталось: $squeezeCount",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LemonadeAppPreview() {
    LemonadeApp()
}