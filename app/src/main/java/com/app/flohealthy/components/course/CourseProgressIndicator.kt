package com.app.flohealthy.components.course

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.flohealthy.ui.theme.*

@Composable
fun CourseProgressIndicator(
    currentSection: Int,
    totalSections: Int,
    modifier: Modifier = Modifier
) {
    val progress = (currentSection + 1).toFloat() / totalSections.toFloat()
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(500),
        label = "progress"
    )

    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CircularProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier.size(22.dp),
                color = PrimaryPink,
                strokeWidth = 3.dp,
                trackColor = LightPink,
            )

            Spacer(modifier = Modifier.width(14.dp))

            Text(
                text = "${currentSection + 1}/$totalSections",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = DarkPink
            )
        }
    }
}