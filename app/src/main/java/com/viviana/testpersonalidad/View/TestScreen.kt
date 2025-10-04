package com.viviana.testpersonalidad.View

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.viviana.testpersonalidad.ViewModel.PersonalityViewModel

@Composable
fun TestScreen(
    viewModel: PersonalityViewModel,
    onTestComplete: () -> Unit
) {
    val questions by viewModel.questions.collectAsState()
    val currentQuestionIndex = remember { mutableStateOf(0) }
    val currentAnswer = remember { mutableStateOf(3) } // Valor neutral

    if (currentQuestionIndex.value < questions.size) {
        val question = questions[currentQuestionIndex.value]

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Progress indicator
            LinearProgressIndicator(
                progress = { (currentQuestionIndex.value + 1).toFloat() / questions.size },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .padding(bottom = 24.dp)
            )

            Text(
                text = "Pregunta ${currentQuestionIndex.value + 1} de ${questions.size}",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Text(
                text = question.text,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Answer scale
            Column(
                modifier = Modifier.padding(vertical = 16.dp)
            ) {
                Text(
                    text = "¿Qué tan de acuerdo estás?",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                val options = listOf(
                    "Muy en desacuerdo" to 1,
                    "En desacuerdo" to 2,
                    "Neutral" to 3,
                    "De acuerdo" to 4,
                    "Muy de acuerdo" to 5
                )

                options.forEach { (text, value) ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        RadioButton(
                            selected = currentAnswer.value == value,
                            onClick = { currentAnswer.value = value }
                        )
                        Text(
                            text = text,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.setAnswer(question.id, currentAnswer.value)
                    currentAnswer.value = 3 // Reset to neutral

                    if (currentQuestionIndex.value < questions.size - 1) {
                        currentQuestionIndex.value++
                    } else {
                        viewModel.calculatePersonality()
                        onTestComplete()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text = if (currentQuestionIndex.value < questions.size - 1) "Siguiente" else "Finalizar",
                    fontSize = 18.sp
                )
            }
        }
    }
}