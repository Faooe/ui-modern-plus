<div align="center">

# ✨ **SecureAuth – Modern Android App with Material Design 3**  
### _Praktikum Mobile Programming — Modul #7 (Extended README Version)_  

<img src="https://img.shields.io/badge/Android-Compose-3DDC84?logo=android&logoColor=white" />
<img src="https://img.shields.io/badge/Material%20Design%203-4285F4?logo=google&logoColor=white" />
<img src="https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white" />
<img src="https://img.shields.io/badge/Status-Development-green" />

</div>

---

# 📘 **Tentang Proyek**
SecureAuth adalah proyek Android berbasis **Jetpack Compose** yang menerapkan desain modern menggunakan **Material Design 3 (MD3)**.  
Aplikasi ini terdiri dari beberapa screen lengkap yang mengimplementasikan UI modern, autentikasi, biometric login, settings, hingga status keamanan.

README ini adalah **versi panjang, detail, estetik**, dan dilengkapi dengan:
✔ Checklist  
✔ Tabel fitur  
✔ Struktur arsitektur  
✔ Penjelasan tiap modul  

---

# 🌟 **Fitur Utama**

| Fitur | Deskripsi |
|------|-----------|
| 🔐 **Login Modern** | Email + password, error handling, show/hide password |
| 🆔 **Biometric Login** | Fingerprint / Face Unlock melalui `BiometricPrompt` |
| 🧾 **Create Account** | Form lengkap + validasi |
| 🏠 **Home Dashboard** | Status keamanan + quick actions + aktivitas terbaru |
| 🛡 **Security Details** | Ringkasan skor keamanan & rekomendasi |
| ⚙ **Settings Screen** | Toggle biometric, alerts, theme, wifi warning |
| 🌙 **Dark / Light Mode** | Tema dapat diganti langsung dari Settings |
| 💾 **Account Storage** | Menyimpan akun dan preferensi ke SharedPreferences |
| 🔒 **App Lock** | Auto-lock berdasarkan lifecycle (opsional) |

---

# 📋 **Checklist Implementasi (Lengkap)**

## 🎨 **1. Desain & Theme MD3**
- [x] Color.kt dibuat (primary, secondary, tertiary, error)
- [x] Typography lengkap (Display, Headline, Title, Body, Label)
- [x] Shape MD3 (rounded soft, smooth)
- [x] Theme.kt dengan light & dark mode
- [x] Dynamic color support (opsional)

## 🧩 **2. Components Reusable**
- [x] Primary Button (elevated)
- [x] Outlined button
- [x] AppCard
- [x] AppTextField
- [x] SectionHeader
- [x] TopAppBar modern

## 🔐 **3. Login Screen**
- [x] Email & Password field
- [x] Show/hide password
- [x] Error message
- [x] Biometric button
- [x] Link: Create account
- [x] OR Divider + fingerprint button
- [x] Informational cards

## 🆔 **4. Create Account Screen**
- [x] Field: name, email, password, confirm password
- [x] Validasi sederhana
- [x] Form responsif
- [x] Kartu informasi “Why create an account?”

## 🏠 **5. Home Screen**
- [x] Greeting “Hi, User 👋”
- [x] Security status card (gradient)
- [x] Quick Actions
- [x] Recent activity
- [x] Logout button

## 🛡 **6. Security Details Screen**
- [x] Security score
- [x] Status chips (good, attention, critical)
- [x] Kategori keamanan
- [x] Rekomendasi best practices

## ⚙ **7. Settings Screen**
- [x] Biometric toggle
- [x] Alerts toggle (login, new device)
- [x] Network warnings
- [x] Theme toggle (light/dark)
- [x] Delete account

## 📦 **8. Account Storage**
- [x] Save account (name, email, password)
- [x] Save biometric status
- [x] Save theme preference
- [x] Load on app start
- [x] Clear on delete account

## 🔒 **9. Biometric Integration**
- [x] Check device support
- [x] BiometricPrompt dialog
- [x] Auto login if biometric available & enabled
- [x] SecureAuthApp ViewModel binder

---

# 🗂 **Struktur Proyek**
```
app/
├── ui/
│   ├── theme/
│   │   ├── Color.kt
│   │   ├── Type.kt
│   │   ├── Shape.kt
│   │   └── Theme.kt
│   ├── components/
│   │   ├── AppButton.kt
│   │   ├── AppCard.kt
│   │   ├── AppTextField.kt
│   │   ├── SectionHeader.kt
│   │   └── TopBar.kt
│   └── screens/
│       ├── LoginScreen.kt
│       ├── CreateAccountScreen.kt
│       ├── HomeScreen.kt
│       ├── SecurityDetailsScreen.kt
│       └── SettingsScreen.kt         
│
├── data/
│   └── AccountStorage.kt
│
├── auth/
│   └── AuthViewModel.kt
│
├──biometric/
│   └── BiometricUtils.kt
│
├── navigation/
│    └── AppNavHost.kt
│
└── SecureAuthApp
```
---

# 🧠 **Arsitektur & Alur Aplikasi**

### **1. User membuka aplikasi**
Jika data akun tersimpan → tombol biometric aktif.

### **2. Login**
- Jika sukses → masuk Home
- Jika gagal → error message

### **3. Home Screen**
User dapat membuka:
- Security Details  
- Settings  
- Logout

### **4. Settings**
- Aktif/nonaktif biometric  
- Aktif/nonaktif alert  
- Aktif/nonaktif dark mode  
- Hapus akun  

### **5. Biometric Login**
Jika aktif → user bisa login tanpa password.

---

# 🔧 **Teknologi yang Digunakan**

| Teknologi | Fungsi |
|----------|--------|
| **Jetpack Compose** | UI deklaratif modern |
| **Material Design 3** | Sistem desain modern Google |
| **ViewModel** | Menyimpan state UI |
| **Navigation Compose** | Routing antar screen |
| **SharedPreferences** | Menyimpan akun |
| **BiometricPrompt** | Autentikasi fingerprint/face |
| **Kotlin** | Bahasa utama proyek |

---

# 📦 **Cara Menjalankan**
1. Clone repository ini
2. Buka di Android Studio
3. Sync Gradle
4. Jalankan di emulator / device fisik
5. Pastikan perangkat mendukung fingerprint bila ingin tes biometric

---

---

# 👤 **Developer**
**Husin Nafarin Ramadhani**  
Universitas Islam Negeri Antasari Banjarmasin – Teknologi Informasi  

---

<div align="center">

### ⭐ Terimakasihh! 😄

</div>
