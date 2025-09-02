@file:OptIn(ExperimentalMaterial3Api::class)
package com.app.flohealthy.screen

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.app.flohealthy.components.course.BulletPointsSection
import com.app.flohealthy.components.course.CourseHeaderCard
import com.app.flohealthy.components.course.CourseProgressIndicator
import com.app.flohealthy.components.course.HeaderSection
import com.app.flohealthy.components.course.ImageSection
import com.app.flohealthy.components.course.ParagraphSection
import com.app.flohealthy.components.course.QuoteSection
import com.app.flohealthy.components.course.TipSection
import com.app.flohealthy.model.ContentSection
import com.app.flohealthy.model.ContentType
import com.app.flohealthy.model.CourseContent
import com.app.flohealthy.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun EducationScreen(
    courseContent: CourseContent,
    navHostController: NavHostController
) {
    var currentSectionIndex by remember { mutableIntStateOf(0) }
    val listState = rememberLazyListState()

    // Animasi untuk background gradient
    val infiniteTransition = rememberInfiniteTransition(label = "background")
    val gradientOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "gradient"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = BackgroundGradient,
                    startY = gradientOffset * 300f,
                    endY = (gradientOffset * 300f) + 1200f
                )
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top App Bar
            CourseTopAppBar(
                title = courseContent.title,
                navHostController = navHostController
            )


            // Content Sections
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 32.dp)
            ) {

                item {
                    CourseHeaderCard(
                        course = courseContent,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                    )
                }

                itemsIndexed(
                    items = courseContent.content,
                    key = { index, _ -> index }
                ) { index, section ->
                    // Animasi slide in untuk setiap section
                    var isVisible by remember { mutableStateOf(false) }

                    LaunchedEffect(index) {
                        delay(index * 100L) // Delay bertahap untuk setiap item
                        isVisible = true
                    }

                    AnimatedVisibility(
                        visible = isVisible,
                        enter = slideInHorizontally(
                            initialOffsetX = { it },
                            animationSpec = tween(600, easing = FastOutSlowInEasing)
                        ) + fadeIn(
                            animationSpec = tween(600)
                        ),
                        exit = slideOutHorizontally() + fadeOut()
                    ) {
                        ContentSectionCard(
                            section = section,
                            index = index,
                            isActive = currentSectionIndex == index,
                            onClick = { currentSectionIndex = index }
                        )
                    }
                }
            }
        }

        // Progress Indicator
        CourseProgressIndicator(
            currentSection = currentSectionIndex,
            totalSections = courseContent.content.size,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        )
    }
}

@Composable
fun CourseTopAppBar(
    title: String,
    navHostController: NavHostController
) {
    var isPressed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            ),
        colors = CardDefaults.cardColors(
            containerColor = White
        ),
        shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Back Button dengan animasi
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        if (isPressed) LightPink
                        else LightPink.copy(alpha = 0.3f)
                    )
                    .clickable(
                        interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                        indication = null
                    ) {
                        isPressed = true
                        navHostController.popBackStack()
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = DarkPink,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Title dengan animasi typing
            AnimatedTitle(title = title)
        }
    }
}

@Composable
fun AnimatedTitle(title: String) {
    var displayedText by remember { mutableStateOf("") }

    LaunchedEffect(title) {
        displayedText = ""
        title.forEachIndexed { index, char ->
            delay(50)
            displayedText = title.substring(0, index + 1)
        }
    }

    Text(
        text = displayedText,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = DarkPink,
        maxLines = 1
    )
}


@Composable
fun CourseInfoChip(
    icon: ImageVector,
    text: String,
    color: Color
) {
    Row(
        modifier = Modifier
            .background(
                color.copy(alpha = 0.1f),
                RoundedCornerShape(20.dp)
            )
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = text,
            fontSize = 12.sp,
            color = color,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun ContentSectionCard(
    section: ContentSection,
    index: Int,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val animatedElevation by animateDpAsState(
        targetValue = if (isActive) 12.dp else 4.dp,
        animationSpec = tween(300),
        label = "elevation"
    )

    val animatedScale by animateFloatAsState(
        targetValue = if (isActive) 1.02f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "scale"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer(
                scaleX = animatedScale,
                scaleY = animatedScale
            )
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (isActive) LightPink else White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = animatedElevation),
        shape = RoundedCornerShape(16.dp)
    ) {
        when (section.type) {
            ContentType.HEADER -> HeaderSection(section)
            ContentType.PARAGRAPH -> ParagraphSection(section)
            ContentType.IMAGE -> ImageSection(section)
            ContentType.BULLET_POINTS -> BulletPointsSection(section)
            ContentType.QUOTE -> QuoteSection(section)
            ContentType.TIP -> TipSection(section)
        }
    }
}



// Sample data untuk preview
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun EducationScreenPreview() {
    val navHostController = rememberNavController()
    val sampleCourse = CourseContent(
        id = 1,
        title = "Belajar Jetpack Compose",
        description = "Pelajari cara membuat UI Android modern dengan Jetpack Compose. Kursus ini akan mengajarkan konsep dasar hingga teknik lanjutan.",
        imageIcon = Icons.Default.School,
        difficulty = "Pemula",
        duration = "2 jam",
        category = "Android Development",
        content = listOf(
            ContentSection(
                type = ContentType.HEADER,
                title = "Pengenalan Jetpack Compose",
                text = "Jetpack Compose adalah toolkit UI modern Android untuk membangun antarmuka pengguna native.",
                imageIcon = Icons.Default.Android
            ),
            ContentSection(
                type = ContentType.PARAGRAPH,
                title = "Apa itu Compose?",
                text = "Compose menyederhanakan dan mempercepat pengembangan UI di Android dengan lebih sedikit kode, tools yang powerful, dan API Kotlin yang intuitif."
            ),
            ContentSection(
                type = ContentType.IMAGE,
                title = "Arsitektur Compose",
                imageIcon = Icons.Default.Architecture
            ),
            ContentSection(
                type = ContentType.BULLET_POINTS,
                title = "Keunggulan Compose:",
                points = listOf(
                    "Declarative UI - Deskripsikan UI berdasarkan state",
                    "Less Code - Tulis lebih sedikit kode dibanding View system",
                    "Intuitive - API yang mudah dipahami dan dipelajari",
                    "Accelerated Development - Kompatibel dengan semua kode existing"
                )
            ),
            ContentSection(
                type = ContentType.QUOTE,
                text = "Compose membuat pengembangan Android UI menjadi lebih menyenangkan dan produktif",
                title = "Android Team"
            ),
            ContentSection(
                type = ContentType.TIP,
                text = "Mulai dengan komponen sederhana seperti Text dan Button sebelum mempelajari layout yang kompleks."
            )
        )
    )

    MaterialTheme {
        EducationScreen(
            courseContent = sampleCourse,
            navHostController = navHostController
        )
    }
}