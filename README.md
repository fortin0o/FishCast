# FishCast — Marine Weather and Smart Angling Companion

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0+-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?style=flat-square&logo=android&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Clean Architecture](https://img.shields.io/badge/Architecture-Clean_%2B_MVVM-009688?style=flat-square)](https://developer.android.com/topic/architecture)
[![API](https://img.shields.io/badge/API-Open--Meteo-FF6F00?style=flat-square)](https://open-meteo.com/)
[![Target SDK](https://img.shields.io/badge/Target_SDK-36-green?style=flat-square)](https://developer.android.com)
[![Offline Ready](https://img.shields.io/badge/Assets-100%25_Offline_Ready-blueviolet?style=flat-square)](#ensiklopedia-ikan-dan-panduan-tackle)

FishCast adalah aplikasi Android berbasis Jetpack Compose yang dirancang untuk komunitas pemancing laut dan nelayan di Indonesia. Aplikasi ini menggabungkan data telemetri cuaca dan oseanografi laut real-time dengan algoritma penghitungan indeks memancing (Fishing Score), panduan peranti pancing (tackle guide), serta ensiklopedia ikan laut nusantara dengan foto asli autentik yang dapat diakses secara luring (offline).

---

## Daftar Isi
1. [Fitur Utama](#fitur-utama)
2. [Arsitektur Sistem](#arsitektur-sistem)
3. [Teknologi dan Dependensi](#teknologi-dan-dependensi)
4. [Struktur Direktori](#struktur-direktori)
5. [Sumber Data dan Integrasi API](#sumber-data-dan-integrasi-api)
6. [Algoritma Fishing Score Index](#algoritma-fishing-score-index)
7. [Daftar Spesies Ikan](#daftar-spesies-ikan)
8. [Panduan Instalasi dan Build](#panduan-instalasi-dan-build)
9. [Standar Desain UI dan UX](#standar-desain-ui-dan-ux)
10. [Lisensi](#lisensi)

---

## Fitur Utama

### 1. Prakiraan Cuaca dan Oseanografi Laut Real-Time
* **Kondisi Cuaca Maritim**: Menampilkan suhu udara, kelembapan, kondisi cuaca berbasis kode WMO, arah angin, serta kecepatan angin dalam satuan km/jam dan knot.
* **Telemetri Gelombang dan Arus**: Tinggi gelombang signifikan (wave height), periode gelombang (wave period), arah gelombang, dan kecepatan arus laut (ocean currents).
* **Prakiraan Per Jam (Hourly Forecast)**: Visualisasi horizontal prakiraan cuaca, suhu, angin, dan ombak per jam untuk perencanaan waktu melaut.

### 2. Indeks Peluang Memancing Cerdas (Fishing Score)
* Evaluasi berbasis use case domain yang mengkalkulasi parameter kecepatan angin, tinggi ombak, stabilitas suhu perairan, dan kode cuaca.
* Menghasilkan skor 0 hingga 100 dengan klasifikasi status:
  * **EXCELLENT (Sangat Bagus)**: Kondisi laut optimal dan aktivitas makan ikan tinggi.
  * **GOOD (Bagus)**: Kondisi kondusif dengan persiapan alat yang sesuai.
  * **POOR (Kurang / Waspada)**: Kondisi perairan berisiko atau ombak tinggi.
* Rincian faktor penilaian (Factor Breakdown) untuk transparansi analisis bagi pemancing.

### 3. 38 Spot Mancing Strategis di Indonesia
* Tersebar di 8 wilayah maritim Indonesia:
  * **Jawa**: Kepulauan Seribu, Selat Sunda dan Krakatau, Ujung Kulon dan Binuangeun, Pelabuhan Ratu, Karimunjawa, Pacitan, Banyuwangi dan Selat Bali.
  * **Sumatera**: Pulau Weh (Sabang), Mentawai, Kepulauan Riau dan Natuna, Belitung, Krui dan Pesisir Barat.
  * **Bali dan Nusa Tenggara**: Nusa Penida dan Ceningan, Labuan Bajo dan Komodo, Pulau Alor, Sumba, Rote Ndao.
  * **Kalimantan**: Kepulauan Derawan dan Maratua, Balikpapan Selat Makassar, Muara Badak.
  * **Sulawesi**: Teluk Manado dan Bunaken, Wakatobi, Kepulauan Togean, Takabonerate dan Selayar, Spermonde Makassar.
  * **Maluku**: Banda Neira, Teluk Ambon, Morotai (Halmahera Utara), Kepulauan Kei.
  * **Papua**: Raja Ampat (Misool dan Dampier), Teluk Cenderawasih (Nabire), Biak Numfor, Fakfak dan Kaimana.
* Dilengkapi koordinat geografis presisi, tipe kontur dasar laut (tubiran karang, palung laut, muara), serta target ikan lokal.

### 4. Ensiklopedia Ikan dan Panduan Tackle
* **Foto Asli Autentik Luring**: 23 spesies ikan menggunakan dokumentasi fotografi asli yang disimpan di aset lokal aplikasi (`file:///android_asset/fish_images/`), memuat instan tanpa kuota internet.
* **Informasi Biologi dan Habitat**: Nama ilmiah, kedalaman perairan, waktu makan aktif, serta umpan alami dan buatan yang direkomendasikan.
* **Panduan Sportfishing**:
  * Tingkat kekuatan tarikan (Fight Power skala 1 hingga 5).
  * Tingkat agresivitas dan kesulitan penanganan.
  * Rekomendasi peranti (kelas PE joran, ukuran reel, drag rating, kekuatan leader).
  * Teknik mancing utama (Popping, Jigging, Trolling, Bottom Fishing).
  * Tips taktis dari kapten kapal dan praktisi pemancing.
  * Musim puncak dan nilai kuliner.

### 5. Desain UI Modern dan Responsif
* **Prinsip Rule of Eights**: Seluruh margin, padding, radius sudut, dan ukuran komponen mengikuti kelipatan 8dp/pt secara konsisten.
* **Sistem Tema Adaptif**: Sinkronisasi warna otomatis antara Dark Mode dan Light Mode menggunakan `LocalIsDarkTheme`.
* **Dock Bottom Navigation**: Navbar mengambang dengan adaptasi insets sistem (`navigationBarsPadding`) untuk menghindari overlap dengan gesture navigasi sistem Android.
* **Integrasi Splash Screen**: Terhubung dengan AndroidX Core SplashScreen API pada Android 12+, disinkronkan dengan pemuatan awal ViewModel.
* **Dukungan Multi-Bahasa**: Pilihan Bahasa Indonesia dan Bahasa Inggris yang dapat diubah melalui menu pengaturan.

---

## Arsitektur Sistem

Proyek ini menerapkan Clean Architecture yang dipadukan dengan pola MVVM (Model-View-ViewModel) dan Unidirectional Data Flow (UDF):

```mermaid
flowchart TD
    subgraph UI_Layer ["UI Layer (Presentation)"]
        Activity["MainActivity"]
        NavHost["FishCastNavHost"]
        Screens["Screens (Home, Weather, Guide, Detail, Settings)"]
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

    subgraph External ["External Services"]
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

### Pembagian Layer:
* **data**: Implementasi komunikasi jaringan Retrofit 2, pembacaan berkas JSON lokal, manajemen aset gambar, dan penyimpanan preferensi pengguna.
* **domain**: Model data murni Kotlin, aturan logika bisnis, kalkulasi skor memancing, dan interface repositori.
* **ui**: Komponen deklaratif Jetpack Compose Material 3, ViewModel pengelola UI state, navigasi layar, dan konfigurasi tema.
* **utils**: Pemetaan kode cuaca WMO, helper pergantian bahasa, dan pembungkus status data (`Resource<T>`).

---

## Teknologi dan Dependensi

| Kategori | Pustaka / Komponen | Deskripsi |
|:---|:---|:---|
| Bahasa | Kotlin 2.0+ | Bahasa pemrograman utama |
| UI Framework | Jetpack Compose (BOM) | Toolkit antarmuka deklaratif |
| Desain | Material Design 3 | Komponen UI dan sistem pewarnaan |
| Navigasi | Navigation Compose | Manajemen alur navigasi antar-layar |
| Networking | Retrofit 2, OkHttp 3, Gson | Klien HTTP, interceptor logging, dan serialisasi JSON |
| Image Loading | Coil Compose | Pemuat gambar asinkron dengan dukungan skema aset lokal |
| Splash Screen | AndroidX Core SplashScreen | Dukungan splash screen kompatibel lintas versi Android |
| SDK Target | minSdk 24, compileSdk / targetSdk 36 | Kompatibel mulai Android 7.0 hingga Android 15+ |

---

## Struktur Direktori

```
FishCast/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── assets/
│   │   │   │   ├── fish_data.json           # Basis data 23 spesies ikan
│   │   │   │   └── fish_images/             # Berkas gambar ikan autentik (.jpg)
│   │   │   ├── java/com/donald/fishcast/
│   │   │   │   ├── data/
│   │   │   │   │   ├── api/                 # Endpoint Retrofit dan ApiClient
│   │   │   │   │   │   └── model/           # DTO respons API
│   │   │   │   │   ├── local/               # Asset DataSource dan Preferences
│   │   │   │   │   └── repository/          # Implementasi repositori
│   │   │   │   ├── domain/
│   │   │   │   │   ├── model/               # Model entitas dan FishGuideHelper
│   │   │   │   │   ├── repository/          # Kontrak interface repositori
│   │   │   │   │   └── usecase/             # CalculateFishingScoreUseCase
│   │   │   │   ├── ui/
│   │   │   │   │   ├── components/          # Komponen UI modular
│   │   │   │   │   ├── navigation/          # Navigasi Compose
│   │   │   │   │   ├── screens/             # Layar aplikasi
│   │   │   │   │   └── theme/               # Palet tema, warna, dan tipografi
│   │   │   │   ├── utils/                   # WeatherCodeMapper dan LocaleHelper
│   │   │   │   └── MainActivity.kt          # Single Activity
│   │   │   └── res/                         # Sumber daya grafis dan teks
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

Aplikasi menggunakan Open-Meteo API yang bersifat terbuka, tidak memerlukan kunci API berbayar, dan memiliki latensi rendah:

1. **Weather Forecast API** (`https://api.open-meteo.com/v1/forecast`)
   * Mengambil data cuaca darat dan pantai: suhu udara, kelembapan relatif, kecepatan dan arah angin pada ketinggian 10 meter, serta kode cuaca WMO.
2. **Marine Forecast API** (`https://marine-api.open-meteo.com/v1/marine`)
   * Mengambil data oseanografi spesifik: tinggi gelombang laut signifikan, arah gelombang, periode gelombang, dan kecepatan arus laut.
3. **Penyimpanan Aset Lokal** (`file:///android_asset/`)
   * Metadata lengkap ikan tersimpan di `app/src/main/assets/fish_data.json`.
   * Foto autentik masing-masing spesies tersimpan di `app/src/main/assets/fish_images/`.

---

## Algoritma Fishing Score Index

Formula evaluasi skor diimplementasikan pada `CalculateFishingScoreUseCase`:

| Parameter | Kondisi Optimal (Skor Maksimal) | Kondisi Sedang | Kondisi Buruk (Skor Minimal) |
|:---|:---:|:---:|:---:|
| Kecepatan Angin | < 15 km/jam (30 Poin) | 15 - 25 km/jam (15 Poin) | > 25 km/jam (5 Poin) |
| Tinggi Gelombang | < 1.0 m (30 Poin) | 1.0 - 1.8 m (15 Poin) | > 1.8 m (5 Poin) |
| Kondisi Cuaca (WMO) | Cerah atau Berawan Parsial (20 Poin) | - | Hujan Lebat atau Badai (10 Poin) |
| Suhu Air dan Udara | 25.0°C - 30.0°C (20 Poin) | - | < 25°C atau > 30°C (10 Poin) |

* **Total Skor Maksimal**: 100 Poin
* **Status**:
  * Skor >= 90: EXCELLENT
  * Skor 70 - 89: GOOD
  * Skor < 70: POOR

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

## Panduan Instalasi dan Build

### Prasyarat:
* Android Studio Ladybug atau Meerkat (2024.2+)
* JDK 11 atau JDK 17
* Android SDK Platform 36 (Build-Tools 36.x)
* Perangkat fisik atau emulator dengan Android 7.0 (API level 24) atau lebih tinggi

### Perintah Build:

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

## Standar Desain UI dan UX

* **Konsistensi Spasial**: Menggunakan kelipatan 8 (Rule of Eights) pada padding, margin, dan elevasi (8dp, 16dp, 24dp, 32dp).
* **Palet Warna**:
  * Dark Theme: Obsidian Navy (`#0A1118`) dengan aksen Cyan (`#00E5FF`).
  * Light Theme: Executive Pure Cloud (`#F6F8FB`) dengan kartu putih berelevasi halus.
* **Manajemen Inset Jendela**: Menghormati safe drawing area dan navigation bar melalui modifier `navigationBarsPadding` dan `statusBarsPadding`.

---

## Lisensi

Proyek ini dikembangkan untuk kebutuhan pemantauan cuaca laut dan panduan memancing cerdas di wilayah perairan Indonesia. Hak cipta dilindungi undang-undang.
