# Profil Mahasiswa

Aplikasi Android untuk menampilkan profil mahasiswa, informasi akademik, kontak, tentang saya, dan data nilai.

## Identitas Mahasiswa

- Nama: Siti Komariyatul Hasanah
- NIM: 23083000049
- Program Studi: Sistem Informasi
- Fakultas: Teknologi Informasi
- Universitas: Universitas Merdeka Malang
- Semester: 6

## Screenshot

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/screenshot-profile-main.jpeg" width="220" alt="Profil utama"><br>Profil Utama</td>
    <td align="center"><img src="docs/screenshots/screenshot-profile-stats.jpeg" width="220" alt="Statistik akademik"><br>Statistik Akademik</td>
    <td align="center"><img src="docs/screenshots/screenshot-profile-edit.jpeg" width="220" alt="Edit kontak"><br>Edit Kontak</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/screenshot-profile-detail.jpeg" width="220" alt="Detail profil"><br>Detail Profil</td>
    <td align="center"><img src="docs/screenshots/screenshot-profile-grades.jpeg" width="220" alt="Data nilai"><br>Data Nilai</td>
  </tr>
</table>

## Fitur

- Avatar mahasiswa dengan badge semester
- Informasi akademik lengkap
- Informasi kontak mahasiswa
- Tentang Saya
- Edit kontak sederhana
- Detail profil yang bisa ditampilkan atau disembunyikan
- Data nilai mata kuliah dan IP sementara

## Teknologi

- Kotlin
- Jetpack Compose
- Material Design 3
- Android Gradle Plugin 7.2.1
- Gradle Wrapper

## Cara Menjalankan

1. Buka folder project ini di Android Studio.
2. Tunggu proses Gradle Sync selesai.
3. Jalankan aplikasi dengan tombol Run.

## Build Manual

```powershell
$env:JAVA_HOME='C:\Program Files\Java\jdk-17'
.\gradlew.bat :app:assembleDebug
```
