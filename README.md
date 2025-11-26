<div align="center">

# 🌟 **SecureAuth – Modern UI with Material Design 3**  
### _Praktikum Mobile Programming – Modul #7_

<img src="https://img.shields.io/badge/Android-Compose-3DDC84?logo=android&logoColor=white" />
<img src="https://img.shields.io/badge/Material%20Design%203-4285F4?logo=google&logoColor=white" />
<img src="https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white" />

</div>

---

## 🎨 **Tentang Proyek**
Proyek ini mengimplementasikan **Desain UI Modern** menggunakan **Material Design 3 + Jetpack Compose**.  
Dibuat sebagai bagian dari Praktikum Mobile Programming untuk membangun aplikasi **SecureAuth**, yaitu aplikasi autentikasi modern dengan biometric, dashboard keamanan, serta layar pengaturan yang interaktif.

---

## ✨ **Fitur Utama**
### 🔒 **1. Autentikasi Modern**
- Login dengan Email & Password  
- Login menggunakan **Fingerprint / Face (BiometricPrompt)**  
- Validasi input, pesan error elegan  

### 🆕 **2. Create Account**
- Form lengkap (name, email, password, confirm password)  
- Desain bersih dan responsif  
- Navigasi mulus kembali ke Login  

### 🏠 **3. Home Dashboard**
- Greeting personal: _“Hi, Alex 👋”_  
- Status keamanan (UI gradient + icon shield)  
- Quick Actions  
- Recent Activity  

### 🛡 **4. Security Details Screen**
- Ringkasan skor keamanan  
- Status chips (Good / Attention / Critical)  
- Daftar kategori keamanan  

### ⚙️ **5. Settings Screen**
- Toggle biometric  
- Toggle alerts & notifikasi  
- Toggle Light/Dark Mode  
- Reset/Delete Account  

### 🌙 **6. Light / Dark Mode**
- Diatur dari Settings  
- Disimpan ke SharedPreferences  

---

## 🗂 **Struktur Proyek**
```
app/
└── ui/
    ├── theme/
    │   ├── Color.kt
    │   ├── Type.kt
    │   ├── Shape.kt
    │   └── Theme.kt
    ├── components/
    │   ├── AppButton.kt
    │   ├── AppCard.kt
    │   ├── AppTextField.kt
    │   ├── SectionHeader.kt
    │   └── TopBar.kt
    ├── screens/
    │   ├── LoginScreen.kt
    │   ├── CreateAccountScreen.kt
    │   ├── HomeScreen.kt
    │   ├── SecurityDetailsScreen.kt
    │   └── SettingsScreen.kt
    └── navigation/
        └── AppNavHost.kt
```

---

## 🚀 **Teknologi yang Digunakan**
| Teknologi | Deskripsi |
|----------|-----------|
| **Jetpack Compose** | UI deklaratif modern untuk Android |
| **Material Design 3** | Sistem desain baru Google |
| **Navigation Compose** | Navigasi antar screen |
| **BiometricPrompt API** | Fingerprint/Face Authentication |
| **SharedPreferences** | Penyimpanan akun & pengaturan |

---

## 🧭 **Alur Penggunaan**
1. User membuka aplikasi → tampil **LoginScreen**  
2. Jika belum punya akun → buat akun di **CreateAccountScreen**  
3. Setelah daftar → muncul dialog biometric untuk keamanan  
4. Setelah login → masuk ke **Home Dashboard**  
5. User dapat membuka:  
   - **Security Details**  
   - **Settings**  
6. Dari Settings, user dapat:  
   - Mengaktifkan biometric  
   - Mengubah tema (Dark/Light)  
   - Menghapus akun  
7. Jika biometric aktif → app bisa login otomatis

---

## 🧑‍💻 **Developer**
**Husin Nafarin Ramadhani**  
Universitas Islam Negeri Antasari Banjarmasin – Teknologi Informasi  

---

<div align="center">

### ⭐ Jangan lupa kasih star kalau kamu upload ke GitHub ya!

</div>
