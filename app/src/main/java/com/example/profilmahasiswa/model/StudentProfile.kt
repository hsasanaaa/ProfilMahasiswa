package com.example.profilmahasiswa.model

data class StudentProfile(
    val name: String,
    val studentId: String,
    val studyProgram: String,
    val faculty: String,
    val university: String,
    val semester: String,
    val email: String,
    val phone: String,
    val address: String,
    val biography: String
)

