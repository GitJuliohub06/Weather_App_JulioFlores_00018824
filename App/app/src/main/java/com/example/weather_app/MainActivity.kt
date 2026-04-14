package com.example.weather_app

import android.R
import android.os.Bundle
import android.text.Layout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weather_app.ui.theme.Weather_AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            WeeklyInfo()
            //MainInfo("San Salvador", "25°C", "65%", "12 km/h", "10%")

        }
    }
}

@Composable
//Una de las pantallas -----------------------------------------------------------------------------------------------------------
fun MainInfo(ciudad: String, temperatura: String, HUM: String, Viento: String, LLuvia: String , modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush. verticalGradient(
                    colors = listOf( Color(0xFF72EAFF),
                        Color(0xFF72C2FF),
                        Color(0xFF003888)
                    )
                )
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            ciudad,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            fontSize = 35.sp,

            )


        Text(
            temperatura,
            fontSize = 65.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White

        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            "🧭",
            fontSize = 85.sp,
        )

        Spacer(modifier = Modifier.height(15.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f),
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.padding(15.dp)

        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "HUM",
                        color = Color.White.copy(alpha = 0.4f)

                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        HUM,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White

                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    Text(
                        "VIENTO",
                        color = Color.White.copy(alpha = 0.4f)

                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        Viento,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White

                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    Text(
                        "LLUVIA",
                        color = Color.White.copy(alpha = 0.4f)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        LLuvia,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = Color.White

                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(color = Color.White),
            contentAlignment = Alignment.Center
        ){
            Text(
                "ACTUALIZAR",
                fontWeight = FontWeight.Bold,
                color = Color.Blue,
                modifier = Modifier.padding(15.dp)


            )
        }


    }
}

@Composable
fun ResumenSemanal(dia: String, Emoji: String, max_temperatura: String, min_temperatura: String){


    Row(
        modifier = Modifier.
        fillMaxWidth().
        padding(16.dp)
        ,
        horizontalArrangement = Arrangement.SpaceBetween

    ) {
        Text(
            dia,
            color = Color.White,
            fontSize = 17.sp
        )

        Text(
            Emoji,
            fontSize = 17.sp
        )


        Row() {
            Text(
            max_temperatura,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp
            )

            Text(
                " / ${min_temperatura}",
                color = Color.White.copy(alpha = 0.5f),
                fontSize = 17.sp
            )
        }


    }

}


@Composable
fun Pronostico_horas (hora: String, emoji: String, temperatura: String){

    Column(verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            hora,
            color = Color.White
        )

        Text(
            emoji
        )

        Text(
            temperatura,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }

}



@Composable

//Segunda pantalla---------------------------------------------------------
fun WeeklyInfo(){

    Column(modifier = Modifier
        .fillMaxSize()
        .background(
            brush = Brush. verticalGradient(
                colors = listOf(
                    Color(0xFFA0B5EB),
                    Color(0xFFEA52F8),
                    Color(0xFF0066FF)

                )

            )

        )) {


        Column(modifier = Modifier.
        padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
         ) {
            Text(
            "El Salvador",
            fontWeight = FontWeight.Bold,
            color = Color.White,
            fontSize = 33.sp
            )
            Text("25°C",
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontSize = 65.sp
            )

            Text("Soleado",
                color = Color.White.copy(alpha = 0.65f),
                fontSize = 20.sp
            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "PRONOSTICO POR HORAS",
            modifier = Modifier.padding(horizontal = 16.dp),
            color = Color.White.copy(alpha = 0.5f)
        )

        Row(modifier = Modifier.fillMaxWidth()
            .padding(horizontal = 30.dp)
            .padding(vertical = 15.dp),
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            Pronostico_horas("Ahora", "🌞", "25°C")
            Pronostico_horas("14:00", "🌞", "26°C")
            Pronostico_horas("16:00", "🌤️", "24°C")
            Pronostico_horas("18:00", "🌥️", "22°C")
            Pronostico_horas("20:00", "🌛", "20°C")
        }

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f),
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.padding(15.dp)

        ){
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "DETALLES",
                    color = Color.White.copy(alpha=0.6f)
                )

                Row(modifier = Modifier.fillMaxWidth().
                padding(vertical = 7.dp),
                horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "Humedad",
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 15.sp
                        )
                        Text(
                            "65%",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "Viento",
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 15.sp
                        )
                        Text(
                            "12km/h",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                }

                Row(modifier = Modifier.fillMaxWidth().
                padding(vertical = 7.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "Presión",
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 15.sp
                        )
                        Text(
                            "1012hPa",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "UV",
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 15.sp
                        )
                        Text(
                            "5",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                }

            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "PRONOSTICO POR HORAS",
            color = Color.White.copy(alpha = 0.6f),
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f),
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.padding(15.dp)

        ){
            Column(modifier = Modifier.fillMaxSize()
            .padding(16.dp),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {

                ResumenSemanal("Lun", "🌞", "28°C", "22°C")
                LineaSuave()
                ResumenSemanal("Mar", "🌥️", "27°C", "21°C")
                LineaSuave()
                ResumenSemanal("Mie", "🌦️", "25°C", "17°C")
                LineaSuave()
                ResumenSemanal("Jue", "🧟", "37°C", "07°C")
                LineaSuave()
                ResumenSemanal("Vie", "⛈️", "18°C", "10°C")


            }
        }


    }





}

@Preview(showBackground = true)
@Composable
fun PreviewPage() {

WeeklyInfo()
}

@Composable
fun LineaSuave() {
    //ayuda de chatsito ;D
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 32.dp),
        color = Color.White.copy(alpha = 0.25f),
        thickness = 1.dp
    )
}

