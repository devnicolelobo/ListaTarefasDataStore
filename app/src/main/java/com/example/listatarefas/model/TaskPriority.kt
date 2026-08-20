package com.example.listatarefas.model

import androidx.compose.ui.graphics.Color

// Prioridades disponíveis e cores usadas nos cards da lista.
enum class TaskPriority(
    val label: String,
    val accent: Color,
    val badgeBackground: Color,
    val badgeText: Color,
) {
    ALTA(
        label = "Alta",
        accent = Color(0xFFE53935),
        badgeBackground = Color(0xFFFFEBEE),
        badgeText = Color(0xFFC62828),
    ),
    MEDIA(
        label = "Média",
        accent = Color(0xFFFB8C00),
        badgeBackground = Color(0xFFFFF3E0),
        badgeText = Color(0xFFE65100),
    ),
    BAIXA(
        label = "Baixa",
        accent = Color(0xFF43A047),
        badgeBackground = Color(0xFFE8F5E9),
        badgeText = Color(0xFF2E7D32),
    );

    companion object {
        fun fromText(raw: String): TaskPriority? {
            return when (raw.trim().lowercase().replace("é", "e")) {
                "alta" -> ALTA
                "media" -> MEDIA
                "baixa" -> BAIXA
                else -> null
            }
        }
    }
}
