package com.app.flohealthy.model

import androidx.compose.ui.graphics.vector.ImageVector

// Data classes untuk konten edukasi
data class CourseContent(
    val id: Int,
    val title: String,
    val description: String,
    val imageIcon: ImageVector,
    val content: List<ContentSection>,
    val difficulty: String,
    val duration: String,
    val category: String
)

data class ContentSection(
    val type: ContentType,
    val title: String? = null,
    val text: String? = null,
    val imageIcon: ImageVector? = null,
    val imageResId: Int? = null,
    val points: List<String>? = null
)

enum class ContentType {
    HEADER, PARAGRAPH, IMAGE, BULLET_POINTS, QUOTE, TIP
}