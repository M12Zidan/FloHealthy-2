
@file:OptIn(ExperimentalMaterial3Api::class)

package com.app.flohealthy.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.app.flohealthy.model.UserProfile
import com.app.flohealthy.navigation.Screen
import com.app.flohealthy.ui.theme.*
import com.app.flohealthy.util.UserPreferenceManager
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch


// Data class untuk profile item
data class ProfileItem(
    val label: String,
    val value: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(

    navHostController: NavHostController
) {
    var showLogoutDialog by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val preferenceManager = remember { UserPreferenceManager(context) }
    val userProfile by preferenceManager.userProfileFlow.collectAsState(
        initial = UserProfile("", "", "", "", "","")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Header Section with Profile Picture
        ProfileHeaderSection(
            userProfile = userProfile,
            onEditProfile = {}
        )

        // Profile Information Cards
        ProfileInformationSection(userProfile = userProfile)

        // Settings Section
        SettingsSection()

        // Logout Button
        LogoutSection(
            onLogoutClick = { showLogoutDialog = true }
        )

        // Bottom spacing
        Spacer(modifier = Modifier.height(32.dp))
    }

    // Logout Confirmation Dialog
    if (showLogoutDialog) {
        LogoutDialog(
            onConfirm = {
                showLogoutDialog = false
                coroutineScope.launch {
                    preferenceManager.clearUserProfile()
                    navHostController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            },
            onDismiss = { showLogoutDialog = false }
        )
    }
}

@Composable
private fun ProfileHeaderSection(
    userProfile: UserProfile,
    onEditProfile: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = White.copy(alpha = 0.95f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Profile Picture
            Box(
                contentAlignment = Alignment.BottomEnd
            ) {
                if (userProfile.profileImageRes != null) {
                    Image(
                        painter = painterResource(id = userProfile.profileImageRes),
                        contentDescription = "Profile Picture",
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    // Default profile picture with initials
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(
                                brush = Brush.radialGradient(
                                    colors = listOf(
                                        SecondaryPink,
                                        PrimaryPink
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        val initials = userProfile.fullName
                            .split(" ")
                            .filter { it.isNotBlank() }
                            .let { parts ->
                                when {
                                    parts.size >= 2 -> {
                                        // Ambil huruf pertama dari dua kata pertama
                                        "${parts[0].firstOrNull()?.uppercaseChar() ?: ""}${parts[1].firstOrNull()?.uppercaseChar() ?: ""}"
                                    }
                                    parts.size == 1 -> {
                                        // Jika hanya satu kata, ambil dua huruf pertama
                                        parts[0]
                                            .take(2)
                                            .uppercase()
                                    }
                                    else -> "UN"
                                }
                            }

                        Text(
                            text = initials,
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            color = White
                        )

                    }
                }

                // Edit button
//                FloatingActionButton(
//                    onClick = onEditProfile,
//                    modifier = Modifier.size(36.dp),
//                    containerColor = PrimaryPink,
//                    contentColor = White
//                ) {
//                    Icon(
//                        imageVector = Icons.Default.Edit,
//                        contentDescription = "Edit Profile",
//                        modifier = Modifier.size(18.dp)
//                    )
//                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // User Name
            Text(
                text = userProfile.fullName,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = DarkPink,
                textAlign = TextAlign.Center
            )

            // Username
            Text(
                text = "@${userProfile.username}",
                fontSize = 16.sp,
                color = Gray,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
private fun ProfileInformationSection(userProfile: UserProfile) {
    val profileItems = listOf(
        ProfileItem("Username", userProfile.username, Icons.Default.Person),
        ProfileItem("Nama Lengkap", userProfile.fullName, Icons.Default.Badge),
        ProfileItem("Email", userProfile.email, Icons.Default.Email),
        ProfileItem("Tanggal Lahir", userProfile.dateOfBirth, Icons.Default.Cake),
        ProfileItem("Jenis Kelamin", userProfile.gender, Icons.Default.Wc)
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = White.copy(alpha = 0.90f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Informasi Pribadi",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkPink,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            profileItems.forEachIndexed { index, item ->
                ProfileInfoItem(item = item)
                if (index < profileItems.size - 1) {
                    Divider(
                        color = LightGray,
                        thickness = 0.5.dp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ProfileInfoItem(item: ProfileItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(LightPink),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.label,
                tint = PrimaryPink,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = item.label,
                fontSize = 12.sp,
                color = Gray,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = item.value,
                fontSize = 16.sp,
                color = DarkPink,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}

@Composable
private fun SettingsSection() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = White.copy(alpha = 0.90f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Pengaturan",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkPink,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            SettingItem(
                icon = Icons.Default.Notifications,
                title = "Notifikasi",
                subtitle = "Atur pengingat dan notifikasi"
            )

            Divider(
                color = LightGray,
                thickness = 0.5.dp,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            SettingItem(
                icon = Icons.Default.Security,
                title = "Privasi & Keamanan",
                subtitle = "Kelola data dan keamanan akun"
            )

            Divider(
                color = LightGray,
                thickness = 0.5.dp,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            SettingItem(
                icon = Icons.Default.Help,
                title = "Bantuan & Dukungan",
                subtitle = "FAQ dan kontak dukungan"
            )
        }
    }
}

@Composable
private fun SettingItem(
    icon: ImageVector,
    title: String,
    subtitle: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(LightPink),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = PrimaryPink,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                color = DarkPink,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Gray,
                modifier = Modifier.padding(top = 2.dp)
            )
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = "Navigate",
            tint = Gray,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun LogoutSection(onLogoutClick: () -> Unit) {
    Button(
        onClick = onLogoutClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = PrimaryPink
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Logout,
            contentDescription = "Logout",
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Keluar dari Akun",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun LogoutDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Konfirmasi Keluar",
                fontWeight = FontWeight.Bold,
                color = DarkPink
            )
        },
        text = {
            Text(
                text = "Apakah Anda yakin ingin keluar dari akun?",
                color = Gray
            )
        },
        confirmButton = {
            TextButton(
                onClick = onConfirm,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = PrimaryPink
                )
            ) {
                Text("Keluar", fontWeight = FontWeight.SemiBold)
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = Gray
                )
            ) {
                Text("Batal")
            }
        },
        shape = RoundedCornerShape(20.dp),
        containerColor = White
    )
}