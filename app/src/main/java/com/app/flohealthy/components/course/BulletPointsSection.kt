package com.app.flohealthy.components.course

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.flohealthy.model.ContentSection
import com.app.flohealthy.ui.theme.*

@Composable
fun BulletPointsSection(section: ContentSection) {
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
            Spacer(modifier = Modifier.height(12.dp))
        }

        section.points?.forEachIndexed { index, point ->
            Row(
                modifier = Modifier.padding(vertical = 4.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(
                            PrimaryPink,
                            CircleShape
                        )
                        .padding(top = 6.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = point,
                    fontSize = 16.sp,
                    color = Gray,
                    lineHeight = 24.sp,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}