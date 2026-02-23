package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    ,
                color = MaterialTheme.colorScheme.background
            ){
            LemonadeTheme {
                lemonApp()
                }
            }
        }
    }
}

@Preview
@Composable
fun lemonApp(){

    Column (
        modifier = Modifier
    ){
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp)
                .background(Color.Yellow)
        ) {
            Text(
                text = "Lemonade",
                fontWeight = FontWeight.Black,
                fontSize = 25.sp

            )
        }
        showLemon(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .wrapContentSize(Alignment.Center)
        )
    }
}


@Composable
fun showLemon(modifier: Modifier = Modifier){

    var clicksActuales by remember {mutableStateOf(0)}
    var clicsNecesarios by remember {mutableStateOf(0)}
    var result by remember { mutableStateOf(1) }

    val imageResource = when(result) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }
    val textResource = when(result){
        1 -> R.string.selectLemon
        2 -> R.string.squeezeLemon
        3 -> R.string.drinkLemon
        else -> R.string.restartLemon
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        val forma = RoundedCornerShape(26.dp)

        Button(
            onClick = {
                when (result){
                    1 -> {
                        result = 2
                        clicsNecesarios = (1..6).random()
                        clicksActuales = 0
                    }
                    2 -> {
                        clicksActuales++
                        if(clicksActuales == clicsNecesarios)
                            result = 3
                    }
                    3 -> result = 4
                    4 -> result = 1
                }
            },
            shape = forma,
            contentPadding = PaddingValues(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFC8E6C9)
            )
        ) {
            Image(
                painter = painterResource(imageResource),
                contentDescription = null,
                modifier = Modifier.clip(forma)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(textResource),
            color = Color.Blue,
            fontSize = 20.sp,
            fontWeight = FontWeight.Black
        )

    }

}
