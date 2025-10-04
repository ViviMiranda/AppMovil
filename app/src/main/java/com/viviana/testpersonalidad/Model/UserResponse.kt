package com.viviana.testpersonalidad.Model

data class UserResponse(
    val name: String = "",
    val answers: Map<Int, Int> = emptyMap()
)
