package com.app.flohealthy.components.course

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.flohealthy.model.ContentSection
import com.app.flohealthy.ui.theme.*

@Composable
fun TipSection(section: ContentSection) {
    Row(
        modifier = Modifier.padding(20.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Lightbulb,
            contentDescription = "Tip",
            tint = PrimaryPink,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = "💡 Tips",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = DarkPink
            )

            section.text?.let { text ->
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = text,
                    fontSize = 14.sp,
                    color = Gray,
                    lineHeight = 20.sp
                )
            }
        }
    }
}