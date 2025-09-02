package com.app.flohealthy.components.course

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.flohealthy.model.ContentSection
import com.app.flohealthy.ui.theme.*

@Composable
fun ParagraphSection(section: ContentSection) {
    Column(
        modifier = Modifier.padding(20.dp)
    ) {
        section.title?.let { title ->
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkPink
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        section.text?.let { text ->
            Text(
                text = text,
                fontSize = 16.sp,
                color = Gray,
                lineHeight = 24.sp,
                textAlign = TextAlign.Justify
            )
        }
    }
}