# 🎣 FishCast — Marine Weather & Smart Angling Companion

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0+-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Clean Architecture](https://img.shields.io/badge/Architecture-Clean_%2B_MVVM-009688?style=for-the-badge)](https://developer.android.com/topic/architecture)
[![API](https://img.shields.io/badge/API-Open--Meteo-FF6F00?style=for-the-badge)](https://open-meteo.com/)
[![Target SDK](https://img.shields.io/badge/Target_SDK-36-green?style=for-the-badge)](https://developer.android.com)
[![Offline Ready](https://img.shields.io/badge/Assets-100%25_Offline_Ready-blueviolet?style=for-the-badge)](#ensiklopedia-ikan-dan-panduan-tackle-lengkap)

> **FishCast** adalah aplikasi Android berbasis modern (*Jetpack Compose*) yang dirancang khusus untuk komunitas pemancing laut (*anglers*) dan nelayan di Indonesia. Aplikasi ini menggabungkan data telemetri cuaca dan oseanografi laut *real-time* dengan algoritma cerdas penghitungan indeks memancing (*Fishing Score*), panduan peranti pancing (*tackle guide*), serta ensiklopedia ikan laut nusantara terlengkap dengan foto asli autentik yang dapat diakses 100% secara *offline*.

---

## 📑 Daftar Isi
1. [Fitur Utama](#-fitur-utama)
2. [Arsitektur & Desain Sistem](#-arsitektur--desain-sistem)
3. [Teknologi & Dependensi](#-teknologi--dependensi)
4. [Struktur Direktori Proyek](#-struktur-direktori-proyek)
5. [Sumber Data & Integrasi API](#-sumber-data--integrasi-api)
6. [Algoritma Fishing Score Index](#-algoritma-fishing-score-index)
7. [Daftar Spot Mancing & Ensiklopedia Ikan](#-daftar-spot-mancing--ensiklopedia-ikan)
8. [Panduan Instalasi & Menjalankan Aplikasi](#-panduan-instalasi--menjalankan-aplikasi)
9. [Standar Desain & UI/UX](#-standar-desain--uiux)

---

## 🌟 Fitur Utama

### 1. 🌊 Prakiraan Cuaca & Oseanografi Laut Real-Time (*Marine Weather*)
* **Kondisi Cuaca Maritim**: Menampilkan suhu udara, kelembaban, kondisi cuaca (kode WMO), arah angin, dan kecepatan angin (km/h & knot).
* **Telemetri Gelombang & Arus**: Tinggi gelombang laut (*wave height*), periode gelombang (*wave period*), arah gelombang (*wave direction*), dan kecepatan arus laut (*ocean currents*).
* **Prakiraan Per Jam (*Hourly Forecast*)**: Grafik horizontal prakiraan cuaca, suhu, angin, dan tinggi ombak per jam untuk perencanaan waktu melaut yang aman.

### 2. 🎯 Skor Peluang Memancing Cerdas (*Smart Fishing Index*)
* Algoritma evaluasi berbasis domain (*domain-driven scoring*) yang menganalisis kombinasi kecepatan angin, tinggi gelombang, stabilitas suhu, dan cuaca.
* Menghasilkan skor 0–100 dengan indikator status:
  * **Sangat Bagus (EXCELLENT)**: Peluang sambaran ikan maksimal & kondisi laut aman.
  * **Cukup Baik (GOOD)**: Kondisi kondusif dengan persiapan alat yang sesuai.
  * **Kurang / Waspada (POOR)**: Cuaca ekstrem, ombak tinggi, atau arus tidak bersahabat.
* Rincian bobot faktor (*Factor Breakdown*) untuk transparansi analisis bagi pemancing.

### 3. 📍 38 Spot Mancing Pilihan di Seluruh Indonesia
* Mencakup 8 region strategis maritim Indonesia:
  * **Jawa**: Kepulauan Seribu, Selat Sunda & Krakatau, Ujung Kulon & Binuangeun, Pelabuhan Ratu, Karimunjawa, Pacitan, Banyuwangi & Selat Bali.
  * **Sumatera**: Pulau Weh (Sabang), Mentawai, Kepulauan Riau & Natuna, Belitung, Krui & Pesisir Barat.
  * **Bali & Nusa Tenggara**: Nusa Penida & Ceningan, Labuan Bajo & Komodo, Pulau Alor, Sumba, Rote Ndao.
  * **Kalimantan**: Kepulauan Derawan & Maratua, Balikpapan Selat Makassar, Muara Badak.
  * **Sulawesi**: Teluk Manado & Bunaken, Wakatobi, Kepulauan Togean, Takabonerate & Selayar, Spermonde Makassar.
  * **Maluku**: Banda Neira, Teluk Ambon, Morotai (Halmahera Utara), Kepulauan Kei.
  * **Papua**: Raja Ampat (Misool & Dampier), Teluk Cenderawasih (Nabire), Biak Numfor, Fakfak & Kaimana.
* Dilengkapi koordinat GPS presisi, tipe habitat laut (tubiran karang, palung samudra, muara mangrove), serta rekomendasi ikan target lokal.

### 4. 🐟 Ensiklopedia Ikan & Panduan Tackle Lengkap (23 Spesies Nusantara)
* **100% Foto Asli Autentik**: Seluruh gambar ikan merupakan dokumentasi fotografi asli (bukan ilustrasi atau gambar acak), disimpan di dalam aset lokal untuk loading instan tanpa konsumsi kuota.
* **Informasi Biologi & Habitat**: Nama lokal, nama ilmiah (*scientific name*), kedalaman air, waktu aktif terbaik, dan umpan rekomendasi.
* **Panduan Sportfishing Komprehensif**:
  * Tingkat kekuatan tarikan (*Fight Power* 1–5 ⭐).
  * Tingkat kesulitan (*Difficulty Level*) & tingkat agresivitas ikan.
  * Spesifikasi peranti pancing (*Tackle Guide*: rating PE joran, ukuran reel, drag rating, kekuatan leader).
  * Teknik mancing terbaik (*Popping*, *Heavy/Slow Jigging*, *Trolling*, *Casting*, *Bottom Fishing*).
  * *Pro Tips* khusus dari kapten dan pemancing profesional nusantara.
  * Informasi musim puncak (*Peak Season*) dan nilai kuliner (*Culinary Rating*).

### 5. 💎 Tampilan Desain Modern "Executive Banking-Grade"
* **Desain Mewah & Rapi**: Terinspirasi dari estetika aplikasi finansial terkemuka (Mandiri Livin / BCA), menggunakan *glassmorphism*, kartu kedalaman bervolume, dan aksen *cyan-teal-gold*.
* **Rule of Eights (8pt Grid System)**: Semua margin, padding, dan ukuran elemen mengikuti kelipatan 8dp/pt untuk konsistensi tata letak yang presisi.
* **Sistem Tema Dinamis Terpadu**: Sinkronisasi sempurna antara *Light Mode* dan *Dark Mode* tanpa masalah warna bertabrakan, didukung `LocalIsDarkTheme`.
* **Dock Bottom Navigation**: Navbar mengambang (*floating dock*) dengan sudut membulat elegan dan integrasi `WindowInsets` yang rapi tanpa terpotong tombol navigasi sistem.
* **Splash Screen Beranimasi**: Terintegrasi dengan `androidx.core:core-splashscreen` resmi Android 12+, disinkronkan dengan kesiapan data ViewModel agar transisi mulus tanpa kedip.
* **Bilingual Support**: Mendukung Bahasa Indonesia dan Bahasa Inggris secara dinamis melalui pengaturan preferensi aplikasi.

---

## 🏗 Arsitektur & Desain Sistem

Aplikasi ini dibangun menggunakan arsitektur **Clean Architecture** yang dikombinasikan dengan pola **MVVM (Model-View-ViewModel)** dan aliran data satu arah (*Unidirectional Data Flow*):

```mermaid
flowchart TD
    subgraph UI_Layer ["UI Layer (Presentation)"]
        Activity["MainActivity"]
        NavHost["FishCastNavHost"]
        Screens["Screens\n(HomeScreen, WeatherDetailScreen,\nFishEncyclopediaScreen, FishDetailScreen, SettingsScreen)"]
        ViewModels["ViewModels\n(HomeViewModel, WeatherDetailViewModel,\nFishEncyclopediaViewModel, SettingsViewModel)"]
    end

    subgraph Domain_Layer ["Domain Layer (Business Logic)"]
        UseCases["Use Cases\n(CalculateFishingScoreUseCase)"]
        DomainModels["Domain Models\n(WeatherInfo, MarineInfo, Fish, FishingScore, LocationInfo)"]
        RepositoryInterfaces["Repository Interfaces\n(WeatherRepository, FishRepository)"]
    end

    subgraph Data_Layer ["Data Layer (Data Source & Infrastructure)"]
        RepoImpl["Repository Implementations\n(WeatherRepositoryImpl, FishRepositoryImpl)"]
        ApiService["Remote API Service\n(WeatherApiService, MarineApiService)"]
        AssetSource["Local Asset Data Source\n(FishJsonAssetDataSource)"]
        UserPrefs["UserPreferencesManager\n(SharedPreferences)"]
    end

    subgraph External ["External Services"]
        OpenMeteo["Open-Meteo Weather & Marine API"]
        LocalAssets["assets/fish_data.json\nassets/fish_images/*.jpg"]
    end

    Screens --> ViewModels
    ViewModels --> UseCases
    ViewModels --> RepositoryInterfaces
    UseCases --> DomainModels
    UseCases --> RepositoryInterfaces
    RepoImpl --> RepositoryInterfaces
    RepoImpl --> ApiService
    RepoImpl --> AssetSource
    RepoImpl --> UserPrefs
    ApiService --> OpenMeteo
    AssetSource --> LocalAssets
```

### Pemisahan Tanggung Jawab:
1. **`data/`**:
   - Menangani komunikasi jaringan dengan Open-Meteo API melalui Retrofit 2.
   - Parsing berkas lokal `fish_data.json` dan pemuatan aset gambar `fish_images/`.
   - Implementasi repository dan pemetaan DTO (*Data Transfer Object*) ke model domain.
2. **`domain/`**:
   - Model murni Kotlin bebas dari dependensi framework Android.
   - Logika bisnis utama, termasuk kalkulasi skor memancing di `CalculateFishingScoreUseCase`.
   - Kontrak interface repository.
3. **`ui/`**:
   - Komponen deklaratif Jetpack Compose (*Material 3*).
   - Pengelolaan state UI (*StateFlow*) di masing-masing ViewModel.
   - Sistem tema dan navigasi terpusat.
4. **`utils/`**:
   - Utilitas pembantu seperti `WeatherCodeMapper`, `LocaleHelper`, dan kelas wrapper `Resource<T>`.

---

## 🛠 Teknologi & Dependensi

* **Bahasa Pemrograman**: [Kotlin 2.0+](https://kotlinlang.org/)
* **UI Toolkit**: [Jetpack Compose (BOM)](https://developer.android.com/jetpack/compose) dengan [Material Design 3](https://m3.material.io/)
* **Arsitektur**: Clean Architecture + MVVM + StateFlow / Coroutines
* **Navigasi**: [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
* **Networking**:
  * [Retrofit 2](https://square.github.io/retrofit/) & [Gson Converter](https://github.com/google/gson)
  * [OkHttp 3](https://square.github.io/okhttp/) & Logging Interceptor
* **Pemuatan Gambar**: [Coil Compose](https://coil-kt.github.io/coil/compose/) (Mendukung memuat aset internal `file:///android_asset/`)
* **Splash Screen**: [AndroidX Core SplashScreen API](https://developer.android.com/develop/ui/views/launch/splash-screen)
* **Target & Kompilasi SDK**:
  * `minSdk`: **24** (Android 7.0 Nougat)
  * `targetSdk` / `compileSdk`: **36** (Android 15+)
  * `Java Compatibility`: Java 11

---

## 📂 Struktur Direktori Proyek

```
FishCast/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── assets/
│   │   │   │   ├── fish_data.json           # Basis data 23 spesies ikan
│   │   │   │   └── fish_images/             # 23 foto asli autentik (.jpg)
│   │   │   ├── java/com/donald/fishcast/
│   │   │   │   ├── data/
│   │   │   │   │   ├── api/                 # Retrofit Interfaces & ApiClient
│   │   │   │   │   │   └── model/           # DTO Weather & Marine API
│   │   │   │   │   ├── local/               # Asset DataSource & Preference Manager
│   │   │   │   │   └── repository/          # Repository Implementations
│   │   │   │   ├── domain/
│   │   │   │   │   ├── model/               # Entitas Domain & FishGuideHelper
│   │   │   │   │   ├── repository/          # Interface Kontrak Repository
│   │   │   │   │   └── usecase/             # CalculateFishingScoreUseCase
│   │   │   │   ├── ui/
│   │   │   │   │   ├── components/          # BottomBar, Cards, Headers, Widgets
│   │   │   │   │   ├── navigation/          # Navigation Graph & Destinasi
│   │   │   │   │   ├── screens/             # Home, Weather, Guide, Detail, Settings
│   │   │   │   │   └── theme/               # Palet Warna, Tipografi, Style
│   │   │   │   ├── utils/                   # WeatherCodeMapper, LocaleHelper, Resource
│   │   │   │   └── MainActivity.kt          # Single Activity Entry Point
│   │   │   └── res/                         # Vector drawables, icon peluncur, strings
│   │   └── build.gradle.kts
│   └── proguard-rules.pro
├── gradle/
│   └── libs.versions.toml                   # Version Catalog Gradle
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## 🌐 Sumber Data & Integrasi API

Aplikasi ini menggunakan **Open-Meteo API** (gratis, tanpa API key berbayar, akurat, dan berlatensi rendah):

1. **Weather Forecast API** (`https://api.open-meteo.com/v1/forecast`):
   * Mengambil data cuaca darat dan pesisir: suhu udara, kelembaban, kecepatan angin (10m), arah angin, dan kode cuaca WMO.
2. **Marine Forecast API** (`https://marine-api.open-meteo.com/v1/marine`):
   * Mengambil data oseanografi spesifik: tinggi gelombang signifikan, arah gelombang, periode gelombang, dan kecepatan arus laut.
3. **Local Fish Database & Assets** (`file:///android_asset/`):
   * Berkas [fish_data.json](file:///d:/UKK/FishCast/app/src/main/assets/fish_data.json) memuat spesifikasi biologi lengkap.
   * Direktori [fish_images/](file:///d:/UKK/FishCast/app/src/main/assets/fish_images/) menyimpan 23 gambar ikan resolusi tinggi.

---

## 🧮 Algoritma Fishing Score Index

Perhitungan skor memancing diatur dalam `CalculateFishingScoreUseCase`:

| Parameter Oseanografi / Cuaca | Kondisi Optimal (Skor Maks) | Kondisi Sedang | Kondisi Buruk (Skor Min) |
|:---|:---:|:---:|:---:|
| **Kecepatan Angin (*Wind Speed*)** | < 15 km/h (**30 Poin**) | 15 – 25 km/h (**15 Poin**) | > 25 km/h (**5 Poin**) |
| **Tinggi Gelombang (*Wave Height*)** | < 1.0 m (**30 Poin**) | 1.0 – 1.8 m (**15 Poin**) | > 1.8 m (**5 Poin**) |
| **Kondisi Cuaca (*WMO Weather Code*)** | Cerah / Berawan Sebagian (**20 Poin**) | - | Hujan Lebat / Badai (**10 Poin**) |
| **Suhu Udara & Permukaan Laut** | 25.0°C – 30.0°C (**20 Poin**) | - | < 25°C atau > 30°C (**10 Poin**) |

* **Total Skor Maksimal**: **100 Poin**
* **Status Evaluasi**:
  * $\ge 90$: **EXCELLENT** (Sangat Bagus)
  * $70 - 89$: **GOOD** (Bagus)
  * $< 70$: **POOR** (Kurang Bagus / Waspada)

---

## 🐟 Daftar Ikan dalam Ensiklopedia

| No | Nama Populer Indonesia | Nama Bahasa Inggris | Nama Ilmiah | Fight Power |
|:---:|:---|:---|:---|:---:|
| 1 | **Kuwe Gerong (GT Monster)** | Giant Trevally (GT) | *Caranx ignobilis* | ⭐⭐⭐⭐⭐ |
| 2 | **Tuna Sirip Kuning** | Yellowfin Tuna | *Thunnus albacares* | ⭐⭐⭐⭐⭐ |
| 3 | **Marlin Hitam** | Black Marlin | *Istiompax indica* | ⭐⭐⭐⭐⭐ |
| 4 | **Ikan Layaran** | Sailfish | *Istiophorus platypterus* | ⭐⭐⭐⭐⭐ |
| 5 | **Tuna Gigi Anjing** | Dogtooth Tuna | *Gymnosarda unicolor* | ⭐⭐⭐⭐⭐ |
| 6 | **Kerapu Kertang** | Giant Grouper | *Epinephelus lanceolatus* | ⭐⭐⭐⭐⭐ |
| 7 | **Ikan Barakuda** | Great Barracuda | *Sphyraena barracuda* | ⭐⭐⭐⭐ |
| 8 | **Ikan Tenggiri** | Spanish Mackerel | *Scomberomorus commerson* | ⭐⭐⭐⭐ |
| 9 | **Lemadang (Dorado)** | Mahi-Mahi | *Coryphaena hippurus* | ⭐⭐⭐⭐ |
| 10 | **Kakap Putih (Barramundi)** | Barramundi | *Lates calcarifer* | ⭐⭐⭐⭐ |
| 11 | **Ikan Wahoo** | Wahoo | *Acanthocybium solandri* | ⭐⭐⭐⭐ |
| 12 | **Kuwe Bluefin** | Bluefin Trevally | *Caranx melampygus* | ⭐⭐⭐⭐ |
| 13 | **Kakap Bakau** | Mangrove Jack | *Lutjanus argentimaculatus* | ⭐⭐⭐⭐ |
| 14 | **Ikan Cakalang** | Skipjack Tuna | *Katsuwonus pelamis* | ⭐⭐⭐⭐ |
| 15 | **Ikan Talang-talang** | Queenfish / Talang | *Scomberoides commersonnianus*| ⭐⭐⭐⭐ |
| 16 | **Kakap Merah** | Red Snapper | *Lutjanus campechanus* | ⭐⭐⭐ |
| 17 | **Kerapu Lumpur / Karang**| Grouper | *Epinephelus coioides* | ⭐⭐⭐ |
| 18 | **Kerapu Sunu** | Leopard Coral Trout | *Plectropomus leopardus* | ⭐⭐⭐ |
| 19 | **Ikan Tongkol Komo** | Kawakawa | *Euthynnus affinis* | ⭐⭐⭐ |
| 20 | **Bawal Hitam** | Black Pomfret | *Parastromateus niger* | ⭐⭐⭐ |
| 21 | **Bawal Putih** | Silver Pomfret | *Pampus argenteus* | ⭐⭐⭐ |
| 22 | **Ikan Ekor Kuning** | Yellowtail Fusilier | *Caesio cuning* | ⭐⭐ |
| 23 | **Ikan Baronang Lingkis** | White-spotted Rabbitfish | *Siganus canaliculatus* | ⭐⭐ |

---

## 🚀 Panduan Instalasi & Menjalankan Aplikasi

### Kebutuhan Perangkat Lunak:
* **Android Studio**: Ladybug / Meerkat (2024.2+) atau versi lebih baru.
* **JDK**: OpenJDK versi 11 atau 17.
* **Android SDK**: Platform SDK 36 (dengan Build-Tools 36.x).
* **Perangkat / Emulator**: Android OS 7.0 (API 24) ke atas.

### Langkah-langkah Build:
1. **Clone Repositori**:
   ```bash
   git clone https://github.com/<username>/FishCast.git
   cd FishCast
   ```

2. **Buka Proyek di Android Studio**:
   * Pilih menu **Open** dan arahkan ke folder `FishCast`.
   * Tunggu hingga proses *Gradle Sync* selesai.

3. **Kompilasi via Command Line (Terminal)**:
   * **Windows**:
     ```powershell
     .\gradlew.bat assembleDebug
     ```
   * **Linux / macOS**:
     ```bash
     ./gradlew assembleDebug
     ```

4. **Jalankan ke Perangkat / Emulator**:
   * Klik tombol **Run** (ikon segitiga hijau) pada Android Studio, atau jalankan perintah:
     ```bash
     .\gradlew.bat installDebug
     ```

---

## 🎨 Standar Desain & UI/UX

* **Prinsip Rule of Eights**: Seluruh tata letak (`padding`, `spacer`, `corner radius`, `elevation`) diatur menggunakan kelipatan 8 (`8dp`, `16dp`, `24dp`, `32dp`).
* **Visual Hierarchy**: Kontras tipografi yang tegas antara judul semibold/bold dengan teks deskripsi yang mudah dibaca.
* **Adaptive Theme Support**:
  * **Dark Mode**: Latar belakang *Deep Navy Obsidian* (`#0A1118`) dipadukan dengan permukaan kartu semi-transparan dan aksen *Cyan Glow* (`#00E5FF`).
  * **Light Mode**: Latar belakang *Executive Pure Cloud* (`#F6F8FB`) dengan kartu putih ber-elevasi halus dan bayangan alami.
* **Accessibility & Responsiveness**: Kompatibel dengan berbagai resolusi layar ponsel dari layar standar hingga *flagship* rasio 20:9.

---

## 📄 Lisensi & Hak Cipta

Proyek ini dikembangkan sebagai aplikasi prakiraan cuaca maritim dan panduan mancing cerdas untuk perairan Indonesia. 

Hak Cipta © 2026 **Donald** & Kontributor **FishCast**. Seluruh hak cipta dilindungi undang-undang.
