package com.viviana.testpersonalidad.View

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.viviana.testpersonalidad.R
import com.viviana.testpersonalidad.ViewModel.PersonalityViewModel

@Composable
fun ResultsScreen(
    viewModel: PersonalityViewModel,
    onRestartTest: () -> Unit
) {
    val userResponse by viewModel.userResponse.collectAsState()
    val personalityResult by viewModel.personalityResult.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (personalityResult != null) {
            val personality = personalityResult!!

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(personality.color)
                )
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Imagen (debes agregar tus propias imágenes al drawable)
                    Image(
                        painter = painterResource(id = getImageResource(personality.type)),
                        contentDescription = personality.fullName,
                        modifier = Modifier
                            .size(120.dp)
                            .padding(bottom = 16.dp),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        text = "¡Felicidades ${userResponse.name}!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Text(
                        text = "Tu tipo de personalidad es",
                        fontSize = 16.sp,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )

                    Text(
                        text = personality.type,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Text(
                        text = personality.fullName,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Text(
                        text = "Categoría: ${personality.category}",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.9f),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Text(
                text = getPersonalityDescription(personality.type),
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            Button(
                onClick = onRestartTest,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Realizar otro test", fontSize = 18.sp)
            }
        } else {
            CircularProgressIndicator()
            Text("Calculando tu personalidad...", modifier = Modifier.padding(top = 16.dp))
        }
    }
}

// Función auxiliar para obtener la imagen según el tipo de personalidad
private fun getImageResource(personalityType: String): Int {
    return when (personalityType) {
        "INTJ" -> R.drawable.intj
        "INTP" -> R.drawable.intp
        "ENTJ" -> R.drawable.entj
        "ENTP" -> R.drawable.entp
        "INFJ" -> R.drawable.infj
        "INFP" -> R.drawable.infp
        "ENFJ" -> R.drawable.enfj
        "ENFP" -> R.drawable.enfp
        "ISTJ" -> R.drawable.istj
        "ISFJ" -> R.drawable.isfj
        "ESTJ" -> R.drawable.estj
        "ESFJ" -> R.drawable.esfj
        "ISTP" -> R.drawable.istp
        "ISFP" -> R.drawable.isfp
        "ESTP" -> R.drawable.estp
        "ESFP" -> R.drawable.esfp
        else -> R.drawable.mbti
    }
}

// Función para obtener descripción según el tipo
private fun getPersonalityDescription(type: String): String {
    return when (type) {
        "INTJ" -> "Eres estratégico, innovador y tienes una mente analítica. Planificas meticulosamente y buscas la eficiencia en todo lo que haces."
        "INTP" -> "Eres lógico, original y creativo. Te encanta explorar teorías e ideas, y siempre buscas entender cómo funcionan las cosas."
        "ENTJ" -> "Eres un líder nato, decidido y emprendedor. Eficiente en la organización y siempre buscas mejorar sistemas y procesos."
        "ENTP" -> "Eres ingenioso, curioso y te encantan los debates. Siempre ves nuevas posibilidades y desafías el status quo."
        "INFJ" -> "Eres empático, visionario y comprometido con tus valores. Buscas significado y conexión profunda en todo lo que haces."
        "INFP" -> "Eres idealista, creativo y guiado por tus valores. Siempre buscas ayudar a otros y hacer del mundo un lugar mejor."
        "ENFJ" -> "Eres carismático, inspirador y te preocupas genuinamente por los demás. Naturalmente percibes las emociones de otros."
        "ENFP" -> "Eres entusiasta, creativo y sociable. Siempre ves el potencial en las personas y situaciones, y amas explorar nuevas ideas."
        "ISTJ" -> "Eres práctico, responsable y meticuloso. Valoras la tradición, el orden y siempre cumples con tus compromisos."
        "ISFJ" -> "Eres protector, dedicado y muy observador. Siempre estás dispuesto a ayudar a otros y valoras la armonía en tus relaciones."
        "ESTJ" -> "Eres organizado, honesto y dedicado. Te gusta seguir las reglas y asegurarte de que los demás también lo hagan."
        "ESFJ" -> "Eres sociable, servicial y consciente. Siempre buscas crear armonía y te preocupas profundamente por el bienestar de los demás."
        "ISTP" -> "Eres flexible, lógico y práctico. Te gusta entender cómo funcionan las cosas y resolver problemas de manera eficiente."
        "ISFP" -> "Eres artístico, amable y flexible. Vives el momento presente y valoras la belleza y la armonía en tu entorno."
        "ESTP" -> "Eres energético, perceptivo y disfrutas del riesgo. Eres excelente en situaciones de crisis y te adaptas rápidamente."
        "ESFP" -> "Eres espontáneo, entusiasta y te encanta divertirte. Traes energía y alegría a cualquier situación social."
        else -> "Tu personalidad es única y especial. Este test es solo una guía para entender mejor tus preferencias naturales."
    }
}