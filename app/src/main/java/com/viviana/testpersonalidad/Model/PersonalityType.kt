package com.viviana.testpersonalidad.Model

enum class PersonalityType(
    val type: String,
    val fullName: String,
    val color: Long,
    val category: String
) {
    INTJ("INTJ", "Arquitecto", 0xFF3A86FF, "Analistas"),
    INTP("INTP", "Lógico", 0xFF3A86FF, "Analistas"),
    ENTJ("ENTJ", "Comandante", 0xFF3A86FF, "Analistas"),
    ENTP("ENTP", "Innovador", 0xFF3A86FF, "Analistas"),

    INFJ("INFJ", "Abogado", 0xFFFF006E, "Diplomáticos"),
    INFP("INFP", "Mediador", 0xFFFF006E, "Diplomáticos"),
    ENFJ("ENFJ", "Protagonista", 0xFFFF006E, "Diplomáticos"),
    ENFP("ENFP", "Activista", 0xFFFF006E, "Diplomáticos"),

    ISTJ("ISTJ", "Logístico", 0xFFFB5607, "Centinelas"),
    ISFJ("ISFJ", "Defensor", 0xFFFB5607, "Centinelas"),
    ESTJ("ESTJ", "Ejecutivo", 0xFFFB5607, "Centinelas"),
    ESFJ("ESFJ", "Cónsul", 0xFFFB5607, "Centinelas"),

    ISTP("ISTP", "Virtuoso", 0xFF8338EC, "Exploradores"),
    ISFP("ISFP", "Aventurero", 0xFF8338EC, "Exploradores"),
    ESTP("ESTP", "Emprendedor", 0xFF8338EC, "Exploradores"),
    ESFP("ESFP", "Animador", 0xFF8338EC, "Exploradores");

    companion object {
        fun fromType(type: String): PersonalityType? {
            return values().find { it.type == type }
        }
    }
}