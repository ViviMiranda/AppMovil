package com.viviana.testpersonalidad.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.viviana.testpersonalidad.Model.Dimension
import com.viviana.testpersonalidad.Model.PersonalityType
import com.viviana.testpersonalidad.Model.Question
import com.viviana.testpersonalidad.Model.UserResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PersonalityViewModel : ViewModel() {

    private val _userResponse = MutableStateFlow(UserResponse())
    val userResponse: StateFlow<UserResponse> = _userResponse.asStateFlow()

    private val _personalityResult = MutableStateFlow<PersonalityType?>(null)
    val personalityResult: StateFlow<PersonalityType?> = _personalityResult.asStateFlow()

    private val _questions = MutableStateFlow(createQuestions())
    val questions: StateFlow<List<Question>> = _questions.asStateFlow()

    fun setName(name: String) {
        _userResponse.value = _userResponse.value.copy(name = name)
    }

    fun setAnswer(questionId: Int, answer: Int) {
        val currentAnswers = _userResponse.value.answers.toMutableMap()
        currentAnswers[questionId] = answer
        _userResponse.value = _userResponse.value.copy(answers = currentAnswers)
    }

    fun calculatePersonality() {
        viewModelScope.launch {
            val answers = _userResponse.value.answers
            if (answers.size == _questions.value.size) {
                val result = analyzePersonality(answers)
                _personalityResult.value = result
            }
        }
    }

    private fun analyzePersonality(answers: Map<Int, Int>): PersonalityType {
        val dimensions = mapOf(
            Dimension.EXTROVERSION_INTROVERSION to 0,
            Dimension.SENSING_INTUITION to 0,
            Dimension.THINKING_FEELING to 0,
            Dimension.JUDGING_PERCEIVING to 0
        ).toMutableMap()

        _questions.value.forEach { question ->
            val answer = answers[question.id] ?: 3
            val score = (answer - 3) * if (question.positiveTrait) 1 else -1

            dimensions[question.dimension] = dimensions[question.dimension]!! + score
        }

        val personalityCode = buildString {
            append(if (dimensions[Dimension.EXTROVERSION_INTROVERSION]!! >= 0) "E" else "I")
            append(if (dimensions[Dimension.SENSING_INTUITION]!! >= 0) "S" else "N")
            append(if (dimensions[Dimension.THINKING_FEELING]!! >= 0) "T" else "F")
            append(if (dimensions[Dimension.JUDGING_PERCEIVING]!! >= 0) "J" else "P")
        }

        return PersonalityType.fromType(personalityCode) ?: PersonalityType.INFP
    }

    fun resetTest() {
        _userResponse.value = UserResponse()
        _personalityResult.value = null
    }

    private fun createQuestions(): List<Question> {
        return listOf(
            Question(1, "Eres energizado por el tiempo que pasas con otras personas", Dimension.EXTROVERSION_INTROVERSION, true),
            Question(2, "Prefieres tener unas pocas amistades profundas", Dimension.EXTROVERSION_INTROVERSION, false),
            Question(3, "Te sientes cómodo en eventos sociales con mucha gente", Dimension.EXTROVERSION_INTROVERSION, true),
            Question(4, "Necesitas tiempo a solas para recargar energías", Dimension.EXTROVERSION_INTROVERSION, false),

            Question(5, "Prefieres enfocarte en hechos concretos en lugar de ideas abstractas", Dimension.SENSING_INTUITION, true),
            Question(6, "Disfrutas imaginando posibilidades futuras", Dimension.SENSING_INTUITION, false),
            Question(7, "Eres práctico y te gusta trabajar con datos concretos", Dimension.SENSING_INTUITION, true),
            Question(8, "Te fascinan las teorías y conceptos complejos", Dimension.SENSING_INTUITION, false),

            Question(9, "Tomas decisiones basadas en la lógica más que en sentimientos", Dimension.THINKING_FEELING, true),
            Question(10, "Consideras importante cómo tus decisiones afectan a otros", Dimension.THINKING_FEELING, false),
            Question(11, "Valoras la justicia y equidad sobre la armonía", Dimension.THINKING_FEELING, true),
            Question(12, "Eres empático y te preocupas por los sentimientos ajenos", Dimension.THINKING_FEELING, false),

            Question(13, "Prefieres tener un plan definido", Dimension.JUDGING_PERCEIVING, true),
            Question(14, "Eres espontáneo y flexible", Dimension.JUDGING_PERCEIVING, false),
            Question(15, "Te gusta tomar decisiones rápidamente", Dimension.JUDGING_PERCEIVING, true),
            Question(16, "Prefieres mantener tus opciones abiertas", Dimension.JUDGING_PERCEIVING, false)
        )
    }
}