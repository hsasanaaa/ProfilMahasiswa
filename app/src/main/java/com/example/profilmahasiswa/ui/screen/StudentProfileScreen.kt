package com.example.profilmahasiswa.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Business
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profilmahasiswa.R
import com.example.profilmahasiswa.model.StudentProfile
import com.example.profilmahasiswa.ui.theme.ProfilMahasiswaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentProfileScreen(modifier: Modifier = Modifier) {
    val resourceProfile = studentProfileFromResources()
    var showDetail by rememberSaveable { mutableStateOf(false) }
    var showGrades by rememberSaveable { mutableStateOf(false) }
    var isEditingContact by rememberSaveable { mutableStateOf(false) }
    var editCount by rememberSaveable { mutableStateOf(0) }

    var email by rememberSaveable(resourceProfile.email) { mutableStateOf(resourceProfile.email) }
    var phone by rememberSaveable(resourceProfile.phone) { mutableStateOf(resourceProfile.phone) }
    var address by rememberSaveable(resourceProfile.address) { mutableStateOf(resourceProfile.address) }
    val profile = resourceProfile.copy(email = email, phone = phone, address = address)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.profile_title), fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.smallTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { ProfileHeader(profile) }
            item {
                ProfileCard(title = stringResource(R.string.academic_information)) {
                    InfoRow(Icons.Rounded.Badge, stringResource(R.string.student_id), profile.studentId)
                    InfoRow(Icons.Rounded.School, stringResource(R.string.study_program), profile.studyProgram)
                    InfoRow(Icons.Rounded.Business, stringResource(R.string.faculty), profile.faculty)
                    InfoRow(Icons.Rounded.School, stringResource(R.string.university), profile.university)
                    InfoRow(Icons.Rounded.Badge, stringResource(R.string.semester), profile.semester)
                }
            }
            item {
                ContactInfoCard(
                    profile = profile,
                    isEditing = isEditingContact,
                    onEmailChange = { email = it },
                    onPhoneChange = { phone = it },
                    onAddressChange = { address = it }
                )
            }
            item { AcademicStatsCard(profile.semester) }
            item {
                ProfileCard(title = stringResource(R.string.about_me)) {
                    Text(
                        text = profile.biography,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            item {
                Button(
                    onClick = {
                        editCount++
                        isEditingContact = !isEditingContact
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = if (isEditingContact) Icons.Rounded.Close else Icons.Rounded.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = if (isEditingContact) "Selesai Edit" else "Edit Kontak")
                }
                Text(
                    text = "Tombol edit diklik $editCount kali",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
            item {
                Button(
                    onClick = { showDetail = !showDetail },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(
                            if (showDetail) R.string.hide_profile_detail else R.string.view_profile_detail
                        )
                    )
                }
            }
            item {
                AnimatedVisibility(visible = showDetail) {
                    ProfileCard(title = stringResource(R.string.profile_title)) {
                        Text(
                            text = "${profile.name}\n${profile.studentId}\n${profile.studyProgram}\n${profile.faculty}\n${profile.university}\nSemester ${profile.semester}\n${profile.email}\n${profile.phone}\n${profile.address}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
            item {
                Button(
                    onClick = { showGrades = !showGrades },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Assessment,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = if (showGrades) "Sembunyikan Data Nilai" else "Lihat Data Nilai")
                }
            }
            item {
                AnimatedVisibility(visible = showGrades) {
                    GradeSection(profile)
                }
            }
            item {
                Text(
                    text = stringResource(R.string.assignment_identity),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun ProfileHeader(profile: StudentProfile) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Box(
                modifier = Modifier
                    .size(118.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .border(3.dp, MaterialTheme.colorScheme.primary, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.AccountCircle,
                    contentDescription = stringResource(R.string.profile_photo_description),
                    modifier = Modifier.size(78.dp),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
                    .border(2.dp, MaterialTheme.colorScheme.background, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "6",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Text(
            text = profile.name,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = "NIM: ${profile.studentId}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = profile.studyProgram,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun ContactInfoCard(
    profile: StudentProfile,
    isEditing: Boolean,
    onEmailChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onAddressChange: (String) -> Unit
) {
    ProfileCard(title = stringResource(R.string.contact_information)) {
        if (isEditing) {
            EditableInfoRow(Icons.Rounded.Email, stringResource(R.string.email), profile.email, onEmailChange)
            EditableInfoRow(Icons.Rounded.Phone, stringResource(R.string.phone), profile.phone, onPhoneChange)
            EditableInfoRow(Icons.Rounded.LocationOn, stringResource(R.string.address), profile.address, onAddressChange)
        } else {
            InfoRow(Icons.Rounded.Email, stringResource(R.string.email), profile.email)
            InfoRow(Icons.Rounded.Phone, stringResource(R.string.phone), profile.phone)
            InfoRow(Icons.Rounded.LocationOn, stringResource(R.string.address), profile.address)
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun EditableInfoRow(
    icon: ImageVector,
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f),
            label = { Text(text = label) },
            singleLine = label != stringResource(R.string.address)
        )
    }
}

@Composable
private fun AcademicStatsCard(semester: String) {
    ProfileCard(title = "Statistik Akademik") {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatItem(
                modifier = Modifier.weight(1f),
                value = "3.75",
                label = "IPK",
                color = MaterialTheme.colorScheme.primary
            )
            StatItem(
                modifier = Modifier.weight(1f),
                value = "120",
                label = "SKS",
                color = MaterialTheme.colorScheme.tertiary
            )
            StatItem(
                modifier = Modifier.weight(1f),
                value = semester,
                label = stringResource(R.string.semester),
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

@Composable
private fun StatItem(
    modifier: Modifier = Modifier,
    value: String,
    label: String,
    color: Color
) {
    Column(
        modifier = modifier
            .background(color = color.copy(alpha = 0.1f), shape = RoundedCornerShape(12.dp))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = color)
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun GradeSection(profile: StudentProfile) {
    val grades = listOf(
        CourseGrade("SI401", "Pemrograman Mobile", 85, "A"),
        CourseGrade("SI402", "Basis Data Lanjut", 78, "B+"),
        CourseGrade("SI403", "Analisis Proses Bisnis", 83, "A-"),
        CourseGrade("SI404", "Manajemen Proyek TI", 88, "A"),
        CourseGrade("SI405", "Sistem Informasi Enterprise", 74, "B"),
        CourseGrade("SI406", "Statistika", 81, "A-")
    )
    val temporaryGpa = calculateTemporaryGpa(grades)

    ProfileCard(title = "Data Nilai") {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = profile.studentId, fontWeight = FontWeight.SemiBold)
            Text(text = profile.name, fontWeight = FontWeight.SemiBold)
            Text(text = "Semester ${profile.semester}", fontWeight = FontWeight.SemiBold)
        }
        GradeTableHeader()
        grades.forEach { grade -> GradeRow(grade) }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.secondaryContainer, RoundedCornerShape(12.dp))
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "IP Sementara", fontWeight = FontWeight.SemiBold)
            Text(
                text = String.format("%.2f", temporaryGpa),
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun GradeTableHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 10.dp)
    ) {
        GradeCell("Kode", 1.3f, MaterialTheme.colorScheme.onPrimary, FontWeight.Bold)
        GradeCell("Mata Kuliah", 2.8f, MaterialTheme.colorScheme.onPrimary, FontWeight.Bold)
        GradeCell("Nilai", 1f, MaterialTheme.colorScheme.onPrimary, FontWeight.Bold)
        GradeCell("Huruf", 1f, MaterialTheme.colorScheme.onPrimary, FontWeight.Bold)
    }
}

@Composable
private fun GradeRow(grade: CourseGrade) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        GradeCell(grade.code, 1.3f, MaterialTheme.colorScheme.onSurfaceVariant)
        GradeCell(grade.name, 2.8f, MaterialTheme.colorScheme.onSurface)
        GradeCell(grade.score.toString(), 1f, MaterialTheme.colorScheme.onSurface)
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(4.dp))
                .background(gradeColor(grade.letter))
                .padding(vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(text = grade.letter, color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun RowScope.GradeCell(
    text: String,
    weight: Float,
    color: Color,
    fontWeight: FontWeight = FontWeight.Normal
) {
    Text(
        text = text,
        modifier = Modifier.weight(weight),
        color = color,
        fontWeight = fontWeight,
        style = MaterialTheme.typography.bodySmall,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun ProfileCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            content = {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                content()
            }
        )
    }
}

@Composable
private fun InfoRow(
    icon: ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun studentProfileFromResources(): StudentProfile {
    return StudentProfile(
        name = stringResource(R.string.student_name_value),
        studentId = stringResource(R.string.student_id_value),
        studyProgram = stringResource(R.string.study_program_value),
        faculty = stringResource(R.string.faculty_value),
        university = stringResource(R.string.university_value),
        semester = stringResource(R.string.semester_value),
        email = stringResource(R.string.email_value),
        phone = stringResource(R.string.phone_value),
        address = stringResource(R.string.address_value),
        biography = stringResource(R.string.about_me_value)
    )
}

private data class CourseGrade(
    val code: String,
    val name: String,
    val score: Int,
    val letter: String
)

private fun calculateTemporaryGpa(grades: List<CourseGrade>): Double {
    if (grades.isEmpty()) return 0.0
    val total = grades.sumOf { grade ->
        when {
            grade.score >= 85 -> 4.0
            grade.score >= 80 -> 3.7
            grade.score >= 75 -> 3.3
            grade.score >= 70 -> 3.0
            grade.score >= 65 -> 2.7
            grade.score >= 60 -> 2.3
            grade.score >= 55 -> 2.0
            grade.score >= 40 -> 1.0
            else -> 0.0
        }
    }
    return total / grades.size
}

private fun gradeColor(letter: String): Color {
    return when (letter) {
        "A" -> Color(0xFF4CAF50)
        "A-" -> Color(0xFF8BC34A)
        "B+" -> Color(0xFFCDDC39)
        "B" -> Color(0xFFFFC107)
        "B-" -> Color(0xFFFF9800)
        "C+" -> Color(0xFFFF5722)
        "C" -> Color(0xFF795548)
        else -> Color(0xFFD32F2F)
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun StudentProfileScreenPreview() {
    ProfilMahasiswaTheme {
        StudentProfileScreen()
    }
}
