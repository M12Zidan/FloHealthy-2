@file:OptIn(ExperimentalMaterial3Api::class)
package com.app.flohealthy.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.app.flohealthy.model.UserProfile
import com.app.flohealthy.navigation.Screen
import com.app.flohealthy.ui.theme.*
import com.app.flohealthy.util.UserPreferenceManager
import kotlinx.coroutines.flow.Flow


data class Course(
    val id: Int,
    val title: String,
    val description: String,
    val icon: ImageVector,
    val color: Color,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navHostController: NavHostController
) {
    val context = LocalContext.current
    val preferenceManager = remember { UserPreferenceManager(context) }
    val userProfile by preferenceManager.userProfileFlow.collectAsState(initial = UserProfile(
        uuid = "",
        username = "",
        fullName = "",
        email = "",
        dateOfBirth = "",
        gender = "",
        profileImageRes = 0
    ))
    val userName = userProfile.fullName.ifEmpty { "Pengguna" }
    val courses = remember {
        listOf(
            Course(
                id = 1,
                title = "Apa Itu Menstruasi",
                description = "Mengenal tentang Menstruasi",
                icon = Icons.Default.MenuBook,
                color = PrimaryPink,
                onClick = {
                    navHostController.navigate(Screen.Education.createRoute(1))
                }
            ),
            Course(
                id = 2,
                title = "Dampak Negatif",
                description = "Dampak Negatif Tidak Menjaga Kebersihan",
                icon = Icons.Default.Accessibility,
                color = SecondaryPink,
                onClick = {
                    navHostController.navigate(Screen.Education.createRoute(2))
                }
            ),
            Course(
                id = 3,
                title = "Sarana Kebersihan Saat Menstruasi",
                description = "Sarana kebersihan saat menstruasi",
                icon = Icons.Default.Sanitizer,
                color = DarkPink,
                onClick = {
                    navHostController.navigate(Screen.Education.createRoute(3))
                }
            ),
            Course(
                id = 4,
                title = "Menjaga Kebersihan Saat Menstruasi",
                description = "Panduan menjaga kebersihan selama menstruasi",
                icon = Icons.Default.Favorite,
                color = PrimaryPink,
                onClick = {
                    navHostController.navigate(Screen.Education.createRoute(4))
                }
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Top Section with Welcome Message
        WelcomeSection(userName = userName)

        // App Description Section
        AppDescriptionSection()

        // Courses Grid Section
        CoursesSection(
            courses = courses,
        )

    }
}

@Composable
private fun WelcomeSection(userName: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = White.copy(alpha = 0.95f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Selamat Datang! 👋",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = DarkPink,
                textAlign = TextAlign.Center
            )

            Text(
                text = userName,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = PrimaryPink,
                modifier = Modifier.padding(top = 4.dp)
            )

            Text(
                text = "Mari belajar lebih banyak tentang kesehatan reproduksi",
                fontSize = 16.sp,
                color = Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
private fun AppDescriptionSection() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = White.copy(alpha = 0.90f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(PrimaryPink)
                    .alignByBaseline()
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = "Tentang Aplikasi",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkPink,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "Aplikasi edukasi menstruasi ini dirancang khusus untuk memberikan informasi yang akurat, komprehensif, dan mudah dipahami tentang kesehatan reproduksi wanita. Dapatkan pengetahuan yang tepat untuk menjaga kesehatan Anda.",
                    fontSize = 14.sp,
                    color = Gray,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
private fun CoursesSection(
    courses: List<Course>,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Pilih Materi Pembelajaran",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = DarkPink,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.height(380.dp) // Fixed height to prevent scroll conflicts
        ) {
            items(courses) { course ->
                CourseCard(
                    course = course,
                    onClick = { course.onClick() }
                )
            }
        }
    }
}

@Composable
private fun CourseCard(
    course: Course,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(30.dp))
                    .background(course.color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = course.icon,
                    contentDescription = course.title,
                    modifier = Modifier.size(32.dp),
                    tint = course.color
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = course.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkPink,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = course.description,
                fontSize = 12.sp,
                color = Gray,
                textAlign = TextAlign.Center,
                lineHeight = 16.sp
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Preview Home Screen"
)
@Composable
fun PreviewHomeScreen() {
    val navHostController = rememberNavController()

    HomeScreen(
        navHostController = navHostController
    )
}