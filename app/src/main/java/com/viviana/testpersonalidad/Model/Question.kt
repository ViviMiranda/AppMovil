package com.viviana.testpersonalidad.Model

data class Question(
    val id: Int,
    val text: String,
    val dimension: Dimension,
    val positiveTrait: Boolean
)

enum class Dimension {
    EXTROVERSION_INTROVERSION,
    SENSING_INTUITION,
    THINKING_FEELING,
    JUDGING_PERCEIVING
}
