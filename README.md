# FishCast — Marine Weather and Smart Angling Companion

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?style=flat-square&logo=android&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Clean Architecture](https://img.shields.io/badge/Architecture-Clean_%2B_MVVM-009688?style=flat-square)](https://developer.android.com/topic/architecture)
[![API](https://img.shields.io/badge/API-Open--Meteo-FF6F00?style=flat-square)](https://open-meteo.com/)
[![Target SDK](https://img.shields.io/badge/Target_SDK-36-green?style=flat-square)](https://developer.android.com)
[![Multi Language](https://img.shields.io/badge/Language-ID_%2F_EN-blue?style=flat-square)](#3-dukungan-multi-bahasa)

FishCast adalah aplikasi Android berbasis Jetpack Compose (Material Design 3) yang dirancang sebagai pendamping pemancing laut dan nelayan di Indonesia. Aplikasi ini menggabungkan data telemetri cuaca dan oseanografi laut real-time dari Open-Meteo API dengan algoritma penghitungan indeks memancing (*Fishing Score*), panduan peranti pancing (*tackle guide*), serta ensiklopedia 23 spesies ikan laut nusantara yang dilengkapi foto asli autentik.

---

## Daftar Isi
1. [Informasi Project dan Ketentuan Tugas](#informasi-project-dan-ketentuan-tugas)
2. [Kesesuaian Ketentuan dan Rubrik Penilaian](#kesesuaian-ketentuan-dan-rubrik-penilaian)
3. [Fitur Utama](#fitur-utama)
4. [Arsitektur Sistem](#arsitektur-sistem)
5. [Teknologi dan Library Eksternal](#teknologi-dan-library-eksternal)
6. [Struktur Direktori](#struktur-direktori)
7. [Sumber Data dan Integrasi API](#sumber-data-dan-integrasi-api)
8. [Basis Data dan Penyimpanan Lokal](#basis-data-dan-penyimpanan-lokal)
9. [Algoritma Fishing Score Index](#algoritma-fishing-score-index)
10. [Daftar Spesies Ikan](#daftar-spesies-ikan)
11. [Standar Desain UI/UX, Tema, Multi Bahasa, dan Rotasi Layar](#standar-desain-uiux-tema-multi-bahasa-dan-rotasi-layar)
12. [Panduan Instalasi dan Build](#panduan-instalasi-dan-build)
13. [Lisensi](#lisensi)

---

## Informasi Project dan Ketentuan Tugas

| Keterangan | Detail |
|:---|:---|
| Nama Project | Membuat Aplikasi Android Yang Menerapkan Jetpack Compose dan API |
| Nama Aplikasi | FishCast (Marine Weather and Smart Angling Companion) |
| Waktu Pelaksanaan | November - Desember 2026 |
| Jenis Pengerjaan | Individu |
| Toolkit UI | Jetpack Compose (Material 3) |

### Tujuan Pembelajaran
1. Menerapkan pembuatan aplikasi Android yang menggunakan Toolkit UI Jetpack Compose.
2. Menerapkan integrasi API sesuai kebutuhan aplikasi secara real-time.
3. Menerapkan perancangan UI dan UX aplikasi Android yang modern, mendukung mode Not Night/Night, multi bahasa, dan responsif terhadap rotasi layar.

---

## Kesesuaian Ketentuan dan Rubrik Penilaian

| Aspek Ketentuan / Rubrik | Bobot | Implementasi di FishCast |
|:---|:---:|:---|
| **Desain Dashboard / Halaman Utama** | 30% | `HomeScreen.kt` menampilkan Hero Header dinamis, pemilih 38 lokasi pemancingan (`LocationHeader`), kartu indeks memancing (`FishingScoreCard`), daftar ikan populer di spot terpilih, ringkasan meteorologi (`WeatherCard`), serta data gelombang laut (`MarineCard`). |
| **Desain Card dan List/Grid (Padanan RecyclerView)** | 25% | Seluruh informasi dibungkus dalam card modular (`GlassCard`, `FishCard`, `FishingScoreCard`, `WeatherCard`, `MarineCard`) di dalam `LazyColumn`, `LazyRow`, dan `LazyVerticalGrid` yang mendaur ulang tampilan item secara efisien layaknya RecyclerView di Jetpack Compose. |
| **Integrasi Data dari API** | - | Mengambil prakiraan cuaca (`v1/forecast`) dan oseanografi laut (`v1/marine`) secara real-time dari Open-Meteo API menggunakan Retrofit 2, OkHttp 3, Gson, dan Kotlin Coroutines. |
| **Multi Bahasa** | 15% | Mendukung **Bahasa Indonesia** (`values-id/strings.xml`) dan **Bahasa Inggris** (`values-en/strings.xml`), dilengkapi pergantian bahasa langsung melalui menu Pengaturan (`LocaleHelper` dan `UserPreferencesManager`) beserta konten dinamis dwibahasa pada data ikan, lokasi, dan panduan. |
| **Mode Not Night dan Night** | - | Mendukung mode **Not Night (Light Mode)**, **Night (Dark Mode)**, serta **Ikuti Sistem** (`AppThemeMode`) melalui `FishCastTheme` dan `LocalIsDarkTheme`. |
| **Responsivitas Rotasi Layar (Portrait & Landscape)** | - | Saat layar dirotasi ke landscape, desain tetap rapi, konsisten, dan dapat di-scroll. Navigasi otomatis berubah dari `FishCastBottomNavigationBar` menjadi `FishCastNavigationRail` di sisi kiri, disertai tata letak adaptif 2 kolom dan *split-screen*. |
| **Presentasi** | 30% | Dokumentasi arsitektur, alur data API, algoritma skor, fitur UI/UX, serta kesiapan demo pada perangkat portrait maupun landscape. |

---

## Fitur Utama

### 1. Dashboard Utama dan Pemantauan Cuaca Maritim Real-Time
* **Indeks Peluang Memancing Cerdas (Fishing Score)**: Evaluasi otomatis berbasis use case domain yang mengkalkulasi kecepatan angin, tinggi ombak, kondisi cuaca WMO, dan suhu perairan menjadi skor 0 sampai 100 dengan status `EXCELLENT`, `GOOD`, atau `POOR` beserta rincian faktor penilainya.
* **Kondisi Cuaca Maritim**: Menampilkan suhu udara, kelembapan relatif, deskripsi cuaca berbasis kode WMO, arah angin, serta kecepatan angin dalam km/jam dan knot.
* **Telemetri Gelombang dan Oseanografi**: Tinggi gelombang signifikan (*wave height*), periode gelombang (*wave period*), arah gelombang, suhu permukaan laut, dan kecepatan arus laut.
* **38 Spot Mancing Strategis di Indonesia**: Tersebar di Jawa, Sumatera, Bali dan Nusa Tenggara, Kalimantan, Sulawesi, Maluku, dan Papua, lengkap dengan koordinat geografis dan spesies target lokal.

### 2. Katalog dan Ensiklopedia Ikan Nusantara
* **23 Spesies Ikan dengan Foto Asli**: Menggunakan dokumentasi fotografi asli masing-masing spesies yang disimpan di aset lokal (`file:///android_asset/fish_images/`), didukung *memory cache* (25% heap) dan *disk cache* (50 MB) melalui `FishCastApplication` (`ImageLoaderFactory` Coil).
* **Pencarian dan Filter Kategori**: Pencarian real-time berdasarkan nama Indonesia, nama Inggris, atau nama ilmiah, serta filter berdasarkan habitat (Karang & Tubiran, Pelagis Samudra, Muara & Bakau, Pesisir Dangkal).
* **Layar Detail dan Panduan Sportfishing**: Menampilkan tingkat kekuatan tarikan (*Fight Power* 1-5), tingkat kesulitan, rekomendasi peranti pancing (kelas PE, ukuran reel, leader), teknik mancing utama, umpan, deskripsi ekologi, serta sebaran lokasi.

### 3. Pengaturan Bahasa dan Tema
* **Dukungan Multi Bahasa**: Pengguna dapat memilih Bahasa Indonesia atau English melalui `SettingsScreen`, yang langsung memperbarui seluruh antarmuka maupun konten katalog.
* **Pengaturan Tema Not Night / Night**: Pilihan tema Terang (*Not Night*), Gelap (*Night*), atau Ikuti Sistem yang tersimpan secara persisten di `SharedPreferences`.

---

## Arsitektur Sistem

Proyek ini menerapkan **Clean Architecture** yang dipadukan dengan pola **MVVM (Model-View-ViewModel)** dan **Unidirectional Data Flow (UDF)**:

```mermaid
flowchart TD
    subgraph UI_Layer ["UI Layer (Presentation)"]
        Activity["MainActivity"]
        NavHost["FishCastNavHost"]
        Screens["Screens (Home, Weather, Encyclopedia, Detail, Settings)"]
        ViewModels["ViewModels (StateFlow & UI State)"]
    end

    subgraph Domain_Layer ["Domain Layer (Business Logic)"]
        UseCases["CalculateFishingScoreUseCase"]
        DomainModels["Domain Models (Weather, Marine, Fish, Location)"]
        RepositoryInterfaces["Repository Interfaces"]
    end

    subgraph Data_Layer ["Data Layer (Data Source & Infrastructure)"]
        RepoImpl["Repository Implementations"]
        ApiService["Remote API Service (Retrofit)"]
        AssetSource["Local Asset Data Source (JSON & Images)"]
        UserPrefs["UserPreferencesManager"]
    end

    subgraph External ["External Services & Local Assets"]
        OpenMeteo["Open-Meteo Weather & Marine API"]
        LocalAssets["assets/fish_data.json & assets/fish_images/"]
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

### Pembagian Layer
* **data**: Implementasi komunikasi jaringan Retrofit 2 (`ApiClient`, `OpenMeteoApiService`), pembacaan JSON lokal (`FishJsonAssetDataSource`), dan penyimpanan preferensi (`UserPreferencesManager`).
* **domain**: Model data murni Kotlin (`Fish`, `LocationInfo`, `WeatherInfo`, `MarineInfo`, `FishingScore`), logika bisnis (`CalculateFishingScoreUseCase`, `FishGuideHelper`), dan kontrak interface repositori.
* **ui**: Komponen deklaratif Jetpack Compose Material 3, ViewModel pengelola `StateFlow`, navigasi responsif portrait/landscape (`FishCastNavHost`), dan sistem tema (`Color`, `Theme`, `Type`).
* **utils**: Pemetaan kode cuaca WMO (`WeatherCodeMapper`), pengelola lokalisasi (`LocaleHelper`), dan pembungkus status data (`Resource<T>`).

---

## Teknologi dan Library Eksternal

| Kategori | Pustaka / Komponen | Versi | Deskripsi |
|:---|:---|:---|:---|
| Bahasa | Kotlin | 2.2.10 | Bahasa pemrograman utama |
| UI Framework | Jetpack Compose (BOM) | 2026.02.01 | Toolkit antarmuka deklaratif Android |
| Desain | Material Design 3 & Icons Extended | BOM | Komponen UI, sistem warna, dan ikon vektor |
| Navigasi | Navigation Compose | 2.8.8 | Manajemen alur navigasi antar-layar |
| Lifecycle & State | Lifecycle Runtime & ViewModel Compose | 2.8.7 | Pengelolaan state reaktif berbasis `StateFlow` |
| Networking | Retrofit 2 & OkHttp 3 Logging | 2.11.0 / 4.12.0 | Klien HTTP REST API dan interceptor logging |
| Serialisasi | Gson & Converter Gson | 2.11.0 | Parsing respons JSON API dan data aset ikan |
| Image Loading | Coil Compose | 2.6.0 | Pemuatan gambar asinkron dengan memory & disk caching |
| Splash Screen | AndroidX Core SplashScreen | 1.0.1 | Dukungan splash screen native Android 12+ |
| SDK Target | minSdk 24 / compileSdk & targetSdk 36 | - | Kompatibel mulai Android 7.0 hingga Android 16 |

---

## Struktur Direktori

```
FishCast/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── assets/
│   │   │   │   ├── fish_data.json           # Basis data 23 spesies ikan (dwibahasa)
│   │   │   │   └── fish_images/             # Berkas foto autentik spesies ikan (.jpg)
│   │   │   ├── java/com/donald/fishcast/
│   │   │   │   ├── data/
│   │   │   │   │   ├── api/                 # OpenMeteoApiService dan ApiClient
│   │   │   │   │   │   └── model/           # WeatherDto respons API
│   │   │   │   │   ├── local/               # FishJsonAssetDataSource & UserPreferencesManager
│   │   │   │   │   └── repository/          # FishRepositoryImpl & WeatherRepositoryImpl
│   │   │   │   ├── domain/
│   │   │   │   │   ├── model/               # Fish, LocationInfo, WeatherInfo, MarineInfo, FishingScore
│   │   │   │   │   ├── repository/          # FishRepository & WeatherRepository
│   │   │   │   │   └── usecase/             # CalculateFishingScoreUseCase
│   │   │   │   ├── ui/
│   │   │   │   │   ├── components/          # BottomNavigationBar (+ NavigationRail), FishCard, GlassCard, dll.
│   │   │   │   │   ├── navigation/          # FishCastNavHost (adaptif portrait & landscape)
│   │   │   │   │   ├── screens/             # Home, WeatherDetail, FishEncyclopedia, FishDetail, Settings, Splash
│   │   │   │   │   └── theme/               # Color, Theme (Not Night & Night), Type
│   │   │   │   ├── utils/                   # WeatherCodeMapper, LocaleHelper, Resource
│   │   │   │   ├── FishCastApplication.kt   # Konfigurasi Coil ImageLoader (Memory & Disk Cache)
│   │   │   │   └── MainActivity.kt          # Entry point Single Activity & Locale context
│   │   │   └── res/
│   │   │       ├── values/                  # Default strings, colors, themes
│   │   │       ├── values-en/               # Resource teks Bahasa Inggris
│   │   │       └── values-id/               # Resource teks Bahasa Indonesia
│   │   └── build.gradle.kts
│   └── proguard-rules.pro
├── gradle/
│   └── libs.versions.toml                   # Version catalog dependensi
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## Sumber Data dan Integrasi API

Aplikasi terhubung ke **Open-Meteo API** yang bersifat terbuka tanpa memerlukan kunci API berbayar:

1. **Weather Forecast API** (`https://api.open-meteo.com/v1/forecast`)
   * Parameter `current`: `temperature_2m`, `relative_humidity_2m`, `weather_code`, `wind_speed_10m`, `wind_direction_10m`.
   * Parameter `hourly`: `temperature_2m`, `weather_code`, `wind_speed_10m`.
2. **Marine Forecast API** (`https://marine-api.open-meteo.com/v1/marine`)
   * Parameter `current`: `wave_height`, `wave_direction`, `wave_period`, `ocean_current_velocity`.
   * Parameter `hourly`: `wave_height`.
3. **Aset Luring Terintegrasi** (`file:///android_asset/`)
   * Metadata 23 spesies ikan tersimpan di `app/src/main/assets/fish_data.json`.
   * Foto spesies tersimpan di `app/src/main/assets/fish_images/`.

---

## Basis Data dan Penyimpanan Lokal

Aplikasi FishCast menggunakan pendekatan **Embedded Offline Database** berbasis JSON lokal, **Key-Value Persistence**, serta **Image Disk/Memory Caching** tanpa memerlukan server basis data eksternal maupun konfigurasi SQLite/Room terpisah:

### 1. Basis Data Spesies Ikan Luring (`fish_data.json`)
* Dikelola oleh `FishJsonAssetDataSource` dan `FishRepositoryImpl` dengan serialisasi **Gson** ke model domain `Fish`.
* Menyimpan 23 entitas spesies ikan laut dwibahasa (Indonesia dan Inggris) dengan skema atribut berikut:

| Atribut | Tipe Data | Keterangan |
|:---|:---|:---|
| `id` | `String` | Primary key unik spesies (contoh: `red_snapper`, `giant_trevally`) |
| `nameEn` / `nameId` | `String` | Nama umum ikan dalam Bahasa Inggris dan Bahasa Indonesia |
| `scientificName` | `String` | Nama ilmiah / taksonomi spesies |
| `habitatEn` / `habitatId` | `String` | Deskripsi habitat perairan (karang, pelagis, muara, pesisir) |
| `depth` | `String` | Rentang kedalaman hidup ikan (meter) |
| `bestTimeEn` / `bestTimeId` | `String` | Waktu makan aktif terbaik |
| `recommendedBaitEn` / `recommendedBaitId` | `String` | Rekomendasi umpan alami dan buatan |
| `descriptionEn` / `descriptionId` | `String` | Penjelasan ekologi dan karakteristik tarikan |
| `imageUrl` | `String` | Path aset foto lokal (`file:///android_asset/fish_images/...`) |
| `minTemp` / `maxTemp` | `Double` | Rentang suhu perairan ideal (Celsius) untuk pencocokan cuaca |
| `maxWaveHeight` | `Double` | Batas toleransi tinggi gelombang (meter) untuk rekomendasi harian |
| `commonLocationsEn` / `commonLocationsId` | `List<String>` | Daftar lokasi sebaran umum |

### 2. Data Referensi Spot dan Panduan (`LocationInfo` dan `FishGuideHelper`)
* **38 Spot Pemancingan (`LocationInfo.DEFAULT_LOCATIONS`)**: Menyimpan koordinat `latitude` dan `longitude` yang dikirim sebagai parameter query ke Open-Meteo API, wilayah maritim, tipe kontur spot, serta relasi `targetFishIds` yang terhubung ke `id` pada `fish_data.json`.
* **Panduan Sportfishing (`FishGuideHelper`)**: Menyimpan data teknis memancing untuk tiap `fishId` (skala *Fight Power* 1-5, kelas PE joran, ukuran reel, kekuatan leader, teknik utama, tips taktis, dan nilai kuliner).

### 3. Persistensi Preferensi Pengguna (`SharedPreferences`)
* Dikelola melalui `UserPreferencesManager` dengan nama berkas `fishcast_prefs` (`Context.MODE_PRIVATE`) dan diekspos secara reaktif menggunakan `StateFlow`:
  * `key_language`: Menyimpan kode bahasa aktif (`"id"` atau `"en"`, default `"id"`).
  * `key_theme`: Menyimpan preferensi mode tema (`SYSTEM`, `LIGHT`, atau `DARK`, default `SYSTEM`).

### 4. Cache Gambar Lokal (`Coil ImageLoader`)
* Dikonfigurasi pada `FishCastApplication` (`ImageLoaderFactory`):
  * **Memory Cache**: Mengalokasikan maksimal 25% dari memori heap aplikasi.
  * **Disk Cache**: Menyimpan cache gambar hingga 50 MB di direktori `cacheDir/image_cache`.

---

## Algoritma Fishing Score Index

Formula evaluasi skor diimplementasikan pada `CalculateFishingScoreUseCase`:

| Parameter | Kondisi Optimal (Skor Maksimal) | Kondisi Sedang | Kondisi Buruk (Skor Minimal) |
|:---|:---:|:---:|:---:|
| Kecepatan Angin | < 15 km/jam (30 Poin) | 15 - 24.9 km/jam (15 Poin) | >= 25 km/jam (5 Poin) |
| Tinggi Gelombang | < 1.0 m (30 Poin) | 1.0 - 1.79 m (15 Poin) | >= 1.8 m (5 Poin) |
| Kondisi Cuaca (WMO) | Cerah / Berawan Kondusif (20 Poin) | - | Hujan Lebat / Badai (10 Poin) |
| Suhu Udara / Air | 25.0°C - 30.0°C (20 Poin) | - | < 25°C atau > 30°C (10 Poin) |

* **Total Skor Maksimal**: 100 Poin
* **Klasifikasi Status**:
  * Skor >= 90: `EXCELLENT` (Sangat Bagus)
  * Skor 70 - 89: `GOOD` (Kondusif)
  * Skor < 70: `POOR` (Waspada)

---

## Daftar Spesies Ikan

| No | Nama Indonesia | Nama Inggris | Nama Ilmiah | Fight Power (1-5) |
|:---:|:---|:---|:---|:---:|
| 1 | Kuwe Gerong (GT Monster) | Giant Trevally (GT) | *Caranx ignobilis* | 5 / 5 |
| 2 | Tuna Sirip Kuning | Yellowfin Tuna | *Thunnus albacares* | 5 / 5 |
| 3 | Marlin Hitam | Black Marlin | *Istiompax indica* | 5 / 5 |
| 4 | Ikan Layaran | Sailfish | *Istiophorus platypterus* | 5 / 5 |
| 5 | Tuna Gigi Anjing | Dogtooth Tuna | *Gymnosarda unicolor* | 5 / 5 |
| 6 | Kerapu Kertang | Giant Grouper | *Epinephelus lanceolatus* | 5 / 5 |
| 7 | Ikan Barakuda | Great Barracuda | *Sphyraena barracuda* | 4 / 5 |
| 8 | Ikan Tenggiri | Spanish Mackerel | *Scomberomorus commerson* | 4 / 5 |
| 9 | Lemadang (Dorado) | Mahi-Mahi | *Coryphaena hippurus* | 4 / 5 |
| 10 | Kakap Putih (Barramundi) | Barramundi | *Lates calcarifer* | 4 / 5 |
| 11 | Ikan Wahoo | Wahoo | *Acanthocybium solandri* | 4 / 5 |
| 12 | Kuwe Bluefin | Bluefin Trevally | *Caranx melampygus* | 4 / 5 |
| 13 | Kakap Bakau | Mangrove Jack | *Lutjanus argentimaculatus* | 4 / 5 |
| 14 | Ikan Cakalang | Skipjack Tuna | *Katsuwonus pelamis* | 4 / 5 |
| 15 | Ikan Talang-talang | Queenfish | *Scomberoides commersonnianus* | 4 / 5 |
| 16 | Kakap Merah | Red Snapper | *Lutjanus campechanus* | 3 / 5 |
| 17 | Kerapu Lumpur / Karang | Grouper | *Epinephelus coioides* | 3 / 5 |
| 18 | Kerapu Sunu | Leopard Coral Trout | *Plectropomus leopardus* | 3 / 5 |
| 19 | Ikan Tongkol Komo | Kawakawa | *Euthynnus affinis* | 3 / 5 |
| 20 | Bawal Hitam | Black Pomfret | *Parastromateus niger* | 3 / 5 |
| 21 | Bawal Putih | Silver Pomfret | *Pampus argenteus* | 3 / 5 |
| 22 | Ikan Ekor Kuning | Yellowtail Fusilier | *Caesio cuning* | 2 / 5 |
| 23 | Ikan Baronang Lingkis | White-spotted Rabbitfish | *Siganus canaliculatus* | 2 / 5 |

---

## Standar Desain UI/UX, Tema, Multi Bahasa, dan Rotasi Layar

### 1. Desain Card dan Komponen Scrollable
* Menggunakan prinsip **Rule of Eights** (kelipatan 8dp untuk margin, padding, jarak antar-elemen, dan radius sudut).
* Kartu menggunakan komponen `GlassCard`, `FishCard`, `FishingScoreCard`, `WeatherCard`, dan `MarineCard` dengan pembungkus `LazyColumn`, `LazyRow`, dan `LazyVerticalGrid` agar scrolling tetap ringan.

### 2. Mode Not Night (Light) dan Night (Dark)
* **Not Night (Light Theme)**: Latar belakang abu-abu kebiruan bersih (`#F3F6FA`), kartu putih solid (`#FFFFFF`) dengan border halus (`#E2E8F0`), serta header gradasi navy (`#002952` hingga `#005BA6`) dengan aksen utama `BankNavyPrimary` (`#003B73`).
* **Night (Dark Theme)**: Latar belakang slate charcoal ergonomis (`#0F1318`), permukaan kartu `#171C24`, elemen sekunder `#1F2633`, border netral `#293142`, serta aksen maritim `OceanicBlueDark` (`#4C8DF5`) dan `MarineTealDark` (`#38BDF8`) yang nyaman di mata.

### 3. Dukungan Multi Bahasa
* Menyediakan resource string lengkap untuk **Bahasa Indonesia** (`res/values-id/strings.xml`) dan **Bahasa Inggris** (`res/values-en/strings.xml`).
* Pengubahan bahasa langsung diterapkan secara dinamis melalui `CompositionLocalProvider(LocalContext provides localizedContext)` di `MainActivity` tanpa perlu menutup paksa aplikasi.

### 4. Adaptasi Orientasi Layar (Portrait dan Landscape)
* **Portrait**: Navigasi menggunakan `FishCastBottomNavigationBar` di bagian bawah lengkap dengan gradasi transparan lembut dan padding `navigationBarsPadding`.
* **Landscape**:
  * Navigasi beralih otomatis ke `FishCastNavigationRail` di sisi kiri layar agar area vertikal tetap luas.
  * `HomeScreen`, `WeatherDetailScreen`, dan `SettingsScreen` tersusun dalam **dashboard 2 kolom** yang tetap dapat di-scroll dengan lancar.
  * `FishEncyclopediaScreen` menggunakan `LazyVerticalGrid` 2 kolom.
  * `FishDetailScreen` menggunakan **split-screen 2 kolom** (foto & ringkasan spesies di kiri 42%, panduan & spesifikasi detail di kanan 58%) dengan scroll independen.

---

## Panduan Instalasi dan Build

### Prasyarat
* Android Studio Ladybug / Meerkat atau versi lebih baru
* JDK 11 atau JDK 17
* Android SDK Platform 36
* Perangkat fisik atau emulator Android 7.0 (API level 24) atau lebih tinggi

### Perintah Build

1. **Kompilasi APK Debug**:
   * Windows:
     ```powershell
     .\gradlew.bat assembleDebug
     ```
   * Linux / macOS:
     ```bash
     ./gradlew assembleDebug
     ```

2. **Pasang Langsung ke Perangkat**:
   ```powershell
   .\gradlew.bat installDebug
   ```

---

## Lisensi

Proyek ini dikembangkan sebagai proyek aplikasi Android berbasis Jetpack Compose dan API untuk pemantauan cuaca laut serta panduan memancing di perairan Indonesia.
