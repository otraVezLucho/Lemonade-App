package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Lemonade(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                            .wrapContentSize(Alignment.Center)
                    )
                }
            }
        }
    }
}


/*
Para modificar el radio del borde de un composable en Jetpack Compose, no hay un Modifier.borderRadius()
directo como podrías encontrar en CSS [2]. En su lugar, logras bordes redondeados principalmente a través de dos
mecanismos:

1.Usando Modifier.clip() en combinación con una Shape: Esta es la forma más común y flexible.
Defines una forma (como RoundedCornerShape) y luego recortas el contenido del composable a esa forma.
Cualquier cosa que se dibuje después, como un fondo o un borde, respetará ese recorte.

2.Usando Modifier.border()
en combinación con una Shape: Si solo quieres un borde visible con esquinas redondeadas sin afectar el fondo del
contenido interior de la misma manera que clip, border también acepta una Shape.

*/


/* ESTE CODIGO FUE LA PRIMERA VERSION MUY LARGA SIN REUTILIZAR CODIGO
@Composable
fun Lemonade(modifier: Modifier = Modifier){
    var curretStep by remember { mutableStateOf(1) }
    var squeezeCount by remember {mutableStateOf((1..6).random()) } // esta variable recuerda el numero aleatorio
    var clickCounter by remember { mutableStateOf(0)} //  Esta variable cuenta el numero de clicks hechos
    when(curretStep){
        1 -> Column (
                modifier = modifier,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Image(
                    painter = painterResource(R.drawable.lemon_tree),
                    contentDescription = stringResource(R.string.lemon_tree),
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp)) // Siempre va antes del background
                        .background(Color(0xFFC1EAD0))
                        .clickable {
                            curretStep = 2
                        }
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    stringResource(R.string.select_a_lemon),
                    fontSize = 18.sp

                )
            }

        2 -> Column (
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Image(
                painter = painterResource(R.drawable.lemon_squeeze),
                contentDescription = stringResource(R.string.lemon),
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp)) // Siempre va antes del background
                    .background(Color(0xFFC1EAD0))
                    .clickable {
                        clickCounter++

                        if (clickCounter == squeezeCount) {
                            curretStep = 3
                            clickCounter = 0
                            squeezeCount = (1..6).random()
                        }


                    }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                stringResource(R.string.keep_tapping_the_lemon_to_squeeze_it),
                fontSize = 18.sp

            )
        }

        3 -> Column (
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Image(
                painter = painterResource(R.drawable.lemon_drink),
                contentDescription = stringResource(R.string.glass_of_lemonade),
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp)) // Siempre va antes del background
                    .background(Color(0xFFC1EAD0))
                    .clickable {
                        curretStep = 4
                    }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                stringResource(R.string.tap_the_lemonade_to_drink_it),
                fontSize = 18.sp

            )
        }

        4 -> Column (
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Image(
                painter = painterResource(R.drawable.lemon_restart),
                contentDescription = stringResource(R.string.empty_glass),
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp)) // Siempre va antes del background
                    .background(Color(0xFFC1EAD0))
                    .clickable {
                        curretStep = 1
                    }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                stringResource(R.string.tap_the_empty_glass_to_start_again),
                fontSize = 18.sp

            )
        }


    }
}
*/


// ESTE CODIGO ESTA REFACTORIZADO HACIEDOLO MUCHO MAS CORTO
data class StepInfo(
    // Si no defino estos atributos no se van a guardar en ningun lugar
    var imagen:Int,
    var imageDescription: Int,
    var texto: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Lemonade(modifier: Modifier = Modifier) {

    var steps by remember { mutableStateOf(1) }
    var squezeeTimes by remember { mutableStateOf((1..5).random()) }
    var clickCounter by remember { mutableStateOf(0) }


    Scaffold(
        topBar = { // Se utiliza el componente CenterAlignedTopAppBar para crear la barra superior
            CenterAlignedTopAppBar(

                title = {
                    Text(
                        text = "Lemonade",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.largeTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        Surface( // Configuracion de la superficie donde se va a mostrar el contenido
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .wrapContentSize(Alignment.Center)
                .background(MaterialTheme.colorScheme.tertiaryContainer),
            color = MaterialTheme.colorScheme.background
        ) {

            val stepInfo = when (steps){

                1 -> StepInfo(
                    imagen =  R.drawable.lemon_tree,
                    imageDescription = R.string.lemon_tree,
                    texto = R.string.select_a_lemon
                )
                2 -> StepInfo(
                    imagen =  R.drawable.lemon_squeeze,
                    imageDescription = R.string.lemon,
                    texto = R.string.keep_tapping_the_lemon_to_squeeze_it
                )
                3 -> StepInfo(
                    imagen =  R.drawable.lemon_drink,
                    imageDescription = R.string.glass_of_lemonade,
                    texto = R.string.tap_the_lemonade_to_drink_it
                )
                else -> StepInfo(
                    imagen =  R.drawable.lemon_restart,
                    imageDescription = R.string.empty_glass,
                    texto = R.string.tap_the_empty_glass_to_start_again
                )

            }

            Column (
                modifier = modifier,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Image(
                    painter = painterResource(stepInfo.imagen),
                    contentDescription = stringResource(stepInfo.imageDescription),
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp)) // Siempre va antes del background
                        .background(Color(0xFFC1EAD0))
                        .clickable {
                            when (steps) {
                                1 -> steps = 2
                                2 -> {
                                    clickCounter++
                                    if (clickCounter == squezeeTimes){
                                        steps = 3
                                        clickCounter = 0
                                        squezeeTimes = (1..5).random()
                                    }
                                }
                                3 -> steps = 4
                                4 -> steps = 1

                            }
                        }
                        .wrapContentSize()
                )
                Spacer(modifier = Modifier.height(32.dp))
                Text(
                    stringResource(stepInfo.texto),
                    fontSize = 18.sp

                )
            }

        }
    }

}

@Preview(showBackground = true,
    showSystemUi = true)
@Composable
fun GreetingPreview() {
    LemonadeTheme {
        Lemonade(modifier = Modifier)
    }
}