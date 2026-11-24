package com.donald.fishcast.domain.model

data class FishGuideInfo(
    val fightPower: Int, // 1 to 5
    val aggressivenessEn: String,
    val aggressivenessId: String,
    val difficultyEn: String,
    val difficultyId: String,
    val techniquesEn: List<String>,
    val techniquesId: List<String>,
    val recommendedTackleEn: String,
    val recommendedTackleId: String,
    val seasonEn: String,
    val seasonId: String,
    val culinaryRatingEn: String,
    val culinaryRatingId: String,
    val proTipsEn: List<String>,
    val proTipsId: List<String>
) {
    fun getAggressiveness(isIndonesian: Boolean = true): String = if (isIndonesian) aggressivenessId else aggressivenessEn
    fun getDifficulty(isIndonesian: Boolean = true): String = if (isIndonesian) difficultyId else difficultyEn
    fun getTechniques(isIndonesian: Boolean = true): List<String> = if (isIndonesian) techniquesId else techniquesEn
    fun getRecommendedTackle(isIndonesian: Boolean = true): String = if (isIndonesian) recommendedTackleId else recommendedTackleEn
    fun getSeason(isIndonesian: Boolean = true): String = if (isIndonesian) seasonId else seasonEn
    fun getCulinaryRating(isIndonesian: Boolean = true): String = if (isIndonesian) culinaryRatingId else culinaryRatingEn
    fun getProTips(isIndonesian: Boolean = true): List<String> = if (isIndonesian) proTipsId else proTipsEn
}

object FishGuideHelper {
    fun getGuideInfo(fishId: String): FishGuideInfo {
        return when (fishId) {
            "giant_trevally" -> FishGuideInfo(
                fightPower = 5,
                aggressivenessEn = "Extremely Explosive Apex Predator",
                aggressivenessId = "Sangat Agresif & Meledak-ledak (Raja Karang)",
                difficultyEn = "Advanced / Master",
                difficultyId = "Tingkat Lanjut / Master",
                techniquesEn = listOf("Topwater Popping", "Heavy Jigging", "Stickbait"),
                techniquesId = listOf("Popping Permukaan", "Heavy Jigging", "Stickbait"),
                recommendedTackleEn = "Rod PE 6-10, Reel 8000-14000, Leader 100-150 lbs, Drag 15kg+",
                recommendedTackleId = "Joran PE 6-10, Reel Ukuran 8000-14000, Leader Monofilament 100-150 lbs, Drag 15kg+",
                seasonEn = "Peak: May to October (East Monsoon)",
                seasonId = "Puncak: Mei - Oktober (Musim Timur)",
                culinaryRatingEn = "Good / High Sport Value",
                culinaryRatingId = "Ikan Sport Trophy Utama & Daging Tebal Gurih",
                proTipsEn = listOf(
                    "Pop with loud water chugs along reef edge drop-offs during high tide.",
                    "Set drag firmly—GT will immediately charge into sharp coral bommies.",
                    "Use heavy single barbless hooks for safer release and better holding power."
                ),
                proTipsId = listOf(
                    "Tarik popper dengan letupan air berdentum keras di bibir tubiran karang saat air pasang besar.",
                    "Kunci drag dengan kuat sejak awal—GT langsung berusaha menukik ke celah karang tajam begitu terkait.",
                    "Gunakan single hook tebal berkekuatan tinggi agar tidak mudah bengkok oleh tenaga rahangnya."
                )
            )
            "yellowfin_tuna" -> FishGuideInfo(
                fightPower = 5,
                aggressivenessEn = "High-Speed Ocean Torpedo",
                aggressivenessId = "Ekstrem Cepat (Perenang Torpedo Samudra)",
                difficultyEn = "Advanced",
                difficultyId = "Tingkat Lanjut",
                techniquesEn = listOf("Offshore Trolling", "Vertical Speed Jigging", "Tuna Popping"),
                techniquesId = listOf("Trolling Lepas Pantai", "Speed Jigging Vertikal", "Tuna Popping"),
                recommendedTackleEn = "Rod PE 4-8, Reel 8000-14000, Leader 80-120 lbs, High-Speed Gear",
                recommendedTackleId = "Joran PE 4-8, Reel 8000-14000, Leader Fluorocarbon 80-120 lbs",
                seasonEn = "Year-Round (Best: March - November)",
                seasonId = "Sepanjang Tahun (Optimal: Maret - November)",
                culinaryRatingEn = "World-Class Sashimi Grade (Grade A)",
                culinaryRatingId = "Kualitas Sashimi Mewah Dunia (Sangat Lezat & Bergizi)",
                proTipsEn = listOf(
                    "Look for diving seabirds and boiling bait balls on the horizon.",
                    "During the death spiral under the boat, maintain steady smooth rod pumps.",
                    "Use invisible fluorocarbon leader to outsmart their sharp eyesight in clear water."
                ),
                proTipsId = listOf(
                    "Perhatikan kawanan burung laut yang menukik menyambar mangsa di horizon.",
                    "Saat Tuna mulai berputar melingkar di bawah perahu, jaga ritme pompa joran tetap stabil.",
                    "Gunakan shock leader fluorocarbon bening karena Tuna memiliki penglihatan yang sangat awas."
                )
            )
            "black_marlin" -> FishGuideInfo(
                fightPower = 5,
                aggressivenessEn = "Supreme Ocean Gladiator",
                aggressivenessId = "Gladiator Samudra Tertinggi (Monster Gamefish)",
                difficultyEn = "Master / Professional",
                difficultyId = "Master / Profesional",
                techniquesEn = listOf("Heavy Trolling", "Live Bonito Bridling", "Konahead Trolling"),
                techniquesId = listOf("Heavy Trolling", "Umpan Hidup Bonito/Cakalang", "Trolling Konahead"),
                recommendedTackleEn = "Stand-up / Chair Rod 50-80 lbs, Trolling Reel 30W-50W, Leader 200-300 lbs",
                recommendedTackleId = "Joran Stand-up/Kursi 50-80 lbs, Reel Trolling 30W-50W, Leader 200-300 lbs",
                seasonEn = "August to December (Deep Ocean Runs)",
                seasonId = "Agustus - Desember (Patahan Palung Samudra)",
                culinaryRatingEn = "Iconic Catch & Release Gamefish",
                culinaryRatingId = "Trophy Bergengsi Sportfishing (Sangat Dianjurkan Catch & Release)",
                proTipsEn = listOf(
                    "Keep the boat moving forward to maintain line tension during spectacular tail-walks.",
                    "Wear a proper fighting harness to distribute immense spinal pressure.",
                    "Never wrap the leader around your hand at the boat side."
                ),
                proTipsId = listOf(
                    "Tetap lajukan kapal maju perlahan untuk menjaga senar kencang saat Marlin melompat di atas air.",
                    "Gunakan fighting harness tempur lengkap untuk mendistribusikan beban ke pinggul.",
                    "Jangan pernah melilitkan leader kawat di tangan saat ikan mendekati sisi lambung perahu."
                )
            )
            "sailfish" -> FishGuideInfo(
                fightPower = 5,
                aggressivenessEn = "Fastest Ocean Acrobat (110 km/h)",
                aggressivenessId = "Akrobat Tercepat di Dunia (Hingga 110 km/jam)",
                difficultyEn = "Advanced",
                difficultyId = "Tingkat Lanjut",
                techniquesEn = listOf("Surface Trolling", "Live Needlefish Bridling", "Sight Casting"),
                techniquesId = listOf("Trolling Permukaan", "Ngoncer Julung-julung Hidup", "Sight Casting"),
                recommendedTackleEn = "Rod PE 3-6, Reel 5000-8000, Monofilament Leader 60-80 lbs",
                recommendedTackleId = "Joran PE 3-6, Reel Ukuran 5000-8000, Leader Monofilament 60-80 lbs",
                seasonEn = "June to November (Calm Ocean Swells)",
                seasonId = "Juni - November (Kondisi Laut Tenang)",
                culinaryRatingEn = "Prized Sportfish (Catch & Release Priority)",
                culinaryRatingId = "Mahkota Sportfishing (Prioritas Catch & Release)",
                proTipsEn = listOf(
                    "Drop the bait back into free spool for 3-5 seconds after the first bill strike.",
                    "Use circle hooks to hook in the corner of the mouth for a clean unhook.",
                    "Revive the fish alongside the boat before releasing it into deep water."
                ),
                proTipsId = listOf(
                    "Buka spool joran 3-5 detik saat umpan disambar moncongnya agar tertelan pas di sudut mulut.",
                    "Gunakan circle hook agar kail menancap rapi di bibir dan memudahkan pelepasan kembali.",
                    "Revitalisasi ikan di samping lambung kapal dengan mengalirkan air ke insang sebelum dilepas."
                )
            )
            "dogtooth_tuna" -> FishGuideInfo(
                fightPower = 5,
                aggressivenessEn = "Brutal Reef Brawler",
                aggressivenessId = "Musuh Paling Brutal & Beringas di Karang Dalam",
                difficultyEn = "Master",
                difficultyId = "Tingkat Mahir / Master",
                techniquesEn = listOf("Heavy Speed Jigging", "Night Bottom Jigs (200-400g)"),
                techniquesId = listOf("Speed Jigging Kelas Berat", "Vertical Jigging Malam Hari (200-400 gr)"),
                recommendedTackleEn = "Rod Heavy Pitch PE 6-10, Reel High Speed 8000-14000, Leader 120-170 lbs",
                recommendedTackleId = "Joran Heavy Pitch PE 6-10, Reel High Speed 8000-14000, Leader 120-170 lbs",
                seasonEn = "Year-Round in Deep Trenches (Best: Full Moon & New Moon)",
                seasonId = "Sepanjang Tahun di Palung Laut (Puncak: Purnama & Tilem)",
                culinaryRatingEn = "Delicious White Meat & Powerful Fighting Pride",
                culinaryRatingId = "Daging Putih Lembut & Kebanggaan Tertinggi Pemancing Jigging",
                proTipsEn = listOf(
                    "Lock your drag to the absolute limit in the first 10 seconds or lose your jig.",
                    "Jig near vertical underwater pinnacles and deep current drop-offs.",
                    "Use heavy solid rings and extra strong Kevlar assist cords."
                ),
                proTipsId = listOf(
                    "Kunci drag maksimal dalam 10 detik pertama atau jig Anda akan dipotong karang tajam.",
                    "Jigging tepat di atas dinding gunung bawah laut dan tubiran berarus deras.",
                    "Gunakan solid ring tempa dan tali assist Kevlar tebal tahan gesekan."
                )
            )
            "red_snapper" -> FishGuideInfo(
                fightPower = 4,
                aggressivenessEn = "Strong Steady Bottom Fighter",
                aggressivenessId = "Petarung Kuat & Bertenaga Konstan",
                difficultyEn = "Beginner to Intermediate",
                difficultyId = "Pemula Hingga Menengah",
                techniquesEn = listOf("Bottom Fishing (Dasaran)", "Slow Pitch Jigging", "Tenya / Madai"),
                techniquesId = listOf("Mancing Dasaran (Gantung)", "Slow Pitch Jigging", "Teknik Tenya / Madai"),
                recommendedTackleEn = "Rod PE 2-4, Reel 4000-5000, Sinker 100-300g, Leader 40-60 lbs",
                recommendedTackleId = "Joran PE 2-4, Reel 4000-5000, Timah Pemberat 100-300 gr, Leader 40-60 lbs",
                seasonEn = "Year-Round (Best: Slack Tide & Early Morning)",
                seasonId = "Sepanjang Tahun (Optimal: Saat Air Tenang & Subuh)",
                culinaryRatingEn = "Top Commercial & Restaurant Favorite (Sweet Tender Flesh)",
                culinaryRatingId = "Primadona Restoran Seafood (Daging Manis Gurih Lembut)",
                proTipsEn = listOf(
                    "Use fresh whole squid or live mantis shrimp right off the bottom structure.",
                    "Ensure your sinker is heavy enough to hold bottom in strong undercurrents.",
                    "Wait for a solid downward bend before striking firmly."
                ),
                proTipsId = listOf(
                    "Gunakan umpan cumi utuh segar atau udang hidup tepat 1-2 meter di atas dasar karang.",
                    "Pastikan timah pemberat cukup stabil menahan arus dasar laut.",
                    "Tunggu joran melengkung mantap sebelum menggentak kail dengan tegas."
                )
            )
            "grouper" -> FishGuideInfo(
                fightPower = 4,
                aggressivenessEn = "Heavy Ambush Rock Cave Striker",
                aggressivenessId = "Predator Pengintai Celah Karang Bertenaga Badak",
                difficultyEn = "Intermediate",
                difficultyId = "Menengah",
                techniquesEn = listOf("Heavy Bottom Rig", "Live Crab / Fish", "Inchiku Lure"),
                techniquesId = listOf("Dasaran Rangkaian Tanduk", "Umpan Hidup Kepiting/Ikan", "Inchiku Lure"),
                recommendedTackleEn = "Rod PE 3-6, Reel 5000-6000, Heavy Sinker, Leader 50-80 lbs",
                recommendedTackleId = "Joran PE 3-6, Reel 5000-6000, Timah Berat, Leader 50-80 lbs",
                seasonEn = "All Year Round (Best: Morning & Night)",
                seasonId = "Sepanjang Tahun (Optimal: Pagi Hari & Malam)",
                culinaryRatingEn = "Supreme Delicacy (Steamed Fish King)",
                culinaryRatingId = "Kuliner Mewah Nomor Satu (Sangat Istimewa untuk Tim & Sup)",
                proTipsEn = listOf(
                    "Pump the rod immediately upon strike—do not give a single meter of line.",
                    "Fish right around deep reef cavities, wrecks, and drop-off crevices.",
                    "Live swimming crab or live small fish works best for trophy size."
                ),
                proTipsId = listOf(
                    "Langsung pompa joran seketika saat disambar—jangan beri kendor walau satu meter pun.",
                    "Pancing tepat di sekitar celah batu karang besar dan bangkai kapal karam.",
                    "Gunakan kepiting bakau hidup atau ikan kembung hidup untuk memancing babon."
                )
            )
            "barramundi" -> FishGuideInfo(
                fightPower = 4,
                aggressivenessEn = "Fierce Estuary Acrobat",
                aggressivenessId = "Akrobat Muara Lincah & Mengibaskan Insang",
                difficultyEn = "Intermediate to Advanced",
                difficultyId = "Menengah Hingga Lanjut",
                techniquesEn = listOf("Casting Floating Minnows", "Soft Plastic Shrimps", "Live Prawns"),
                techniquesId = listOf("Casting Minnow Terapung", "Soft Plastic Udang", "Udang Hidup Gantung"),
                recommendedTackleEn = "Rod Medium-Heavy 8-20 lbs, Reel 2500-3000, Leader 30-50 lbs",
                recommendedTackleId = "Joran Medium-Heavy 8-20 lbs, Reel 2500-3000, Leader Fluorocarbon 30-50 lbs",
                seasonEn = "September to March (Rainy Inflows & Changing Tides)",
                seasonId = "September - Maret (Pergantian Air Pasang-Surut)",
                culinaryRatingEn = "Five-Star Flavor (Mild Sweet White Flakes)",
                culinaryRatingId = "Kualitas Bintang Lima (Daging Putih Lembut Kaya Gurih)",
                proTipsEn = listOf(
                    "Lower your rod tip toward the water when Barramundi leaps into the air.",
                    "Cast close to mangrove snags, jetty pilings, and tidal creek mouths.",
                    "Retrieve lures with intermittent pauses—bites often come on the pause."
                ),
                proTipsId = listOf(
                    "Turunkan ujung joran ke arah air saat Kakap Putih melompat ke udara agar tidak lepas.",
                    "Arahkan lemparan lure sedekat mungkin ke tunggak kayu mangrove dan tiang dermaga.",
                    "Mainkan umpan dengan jeda (pause) sejenak—sambaran sering terjadi saat umpan diam berhenti."
                )
            )
            "spanish_mackerel" -> FishGuideInfo(
                fightPower = 4,
                aggressivenessEn = "Razor-Toothed High Speed Slasher",
                aggressivenessId = "Penyambar Secepat Kilat Bergigi Silet Tajam",
                difficultyEn = "Intermediate",
                difficultyId = "Menengah",
                techniquesEn = listOf("Fast Retrieve Metal Spoon", "Light Trolling", "Ngoncer Live Selar"),
                techniquesId = listOf("Casting Sendok Logam Cepat", "Trolling Ringan", "Ngoncer Ikan Selar Hidup"),
                recommendedTackleEn = "Rod PE 2-4, Reel 4000-5000 High Gear, Short Wire Trace 20-30 lbs",
                recommendedTackleId = "Joran PE 2-4, Reel High-Gear 4000-5000, Kawat Baja (Wire Leader) 20-30 lbs",
                seasonEn = "April to October (Clear Warm Waters)",
                seasonId = "April - Oktober (Kondisi Air Jernih Bersih)",
                culinaryRatingEn = "Legendary Indonesian Favorite (Pempek & Grilled King)",
                culinaryRatingId = "Primadona Kuliner Nusantara (Bahan Baku Utama Pempek, Otak-otak & Bakar)",
                proTipsEn = listOf(
                    "Always use a short 15-20 cm wire leader or lose your favorite lure instantly.",
                    "Retrieve metallic casting jigs as fast as you can crank the reel.",
                    "Target clean water temperature lines and current eddies near islands."
                ),
                proTipsId = listOf(
                    "Wajib gunakan kawat neklin/wire leader pendek 15-20 cm agar tidak putus tergunting giginya.",
                    "Putar gulungan reel secepat mungkin saat memainkan casting jig atau spoon berkilau.",
                    "Incar area pertemuan air jernih dan pusaran arus tenang di sekitar tanjung pulau."
                )
            )
            "mahi_mahi" -> FishGuideInfo(
                fightPower = 4,
                aggressivenessEn = "Dazzling Surface Leaper",
                aggressivenessId = "Akrobatik Berwarna Emas yang Melompat Indah",
                difficultyEn = "Intermediate",
                difficultyId = "Menengah",
                techniquesEn = listOf("FAD (Rumpon) Casting", "Surface Skittering Lures", "Live Baiting"),
                techniquesId = listOf("Casting Sekitar Rumpon", "Trolling Lure Permukaan", "Umpan Cumi Hidup"),
                recommendedTackleEn = "Rod PE 2-4, Reel 4000-5000, Monofilament Leader 40-60 lbs",
                recommendedTackleId = "Joran PE 2-4, Reel Ukuran 4000-5000, Leader 40-60 lbs",
                seasonEn = "May to November (Sunny Calm Seas)",
                seasonId = "Mei - November (Cuaca Terang & Laut Tenang)",
                culinaryRatingEn = "Delicious Lean White Meat (Grill & Steak)",
                culinaryRatingId = "Daging Padat Bernilai Tinggi (Sangat Cocok untuk Steak & Bakar)",
                proTipsEn = listOf(
                    "Approach ocean buoys and floating logs quietly without revving the engine.",
                    "If you hook one, leave it in the water near the boat to keep the school interested.",
                    "Bright yellow, green, and pink surface lures trigger immediate frenzy."
                ),
                proTipsId = listOf(
                    "Dekati rumpon atau kayu terapung dengan mesin pelan tanpa suara hentakan.",
                    "Jika seekor Mahi Mahi terkait kail, biarkan sebentar di air agar kawanannya tetap berkumpul.",
                    "Umpan warna cerah (kuning, hijau fluo, pink) paling cepat memicu nafsu makannya."
                )
            )
            "leopard_coral_trout" -> FishGuideInfo(
                fightPower = 4,
                aggressivenessEn = "Prestige Coral Bommie Ambushed",
                aggressivenessId = "Predator Terumbu Karang Mewah Berkualitas Tinggi",
                difficultyEn = "Intermediate",
                difficultyId = "Menengah",
                techniquesEn = listOf("Slow Pitch Jigging", "Micro Jigging", "Inchiku"),
                techniquesId = listOf("Slow Pitch Jigging", "Micro Jigging", "Inchiku Lure"),
                recommendedTackleEn = "Rod Slow Pitch PE 1.5-3, Reel Slow Jigging, Leader 30-50 lbs",
                recommendedTackleId = "Joran Slow Pitch PE 1.5-3, Reel Slow Jigging, Leader 30-50 lbs",
                seasonEn = "Year-Round (Best on Clear Sunny Water)",
                seasonId = "Sepanjang Tahun (Optimal Saat Air Jernih & Pasang)",
                culinaryRatingEn = "The Emperor of Steamed Fish (Most Expensive Coral Reef Fish)",
                culinaryRatingId = "Raja Masakan Ikan Tim Karang (Paling Mahal & Bernilai Tinggi)",
                proTipsEn = listOf(
                    "Impart flutter pauses to your slow jig 3-8 meters above the reef bottom.",
                    "Fish clean offshore marine parks with lively live coral cover.",
                    "Use glowing pink or red zebra jigs in deep sunlight-deprived waters."
                ),
                proTipsId = listOf(
                    "Beri jeda melayang (flutter pause) pada slow jig Anda 3-8 meter di atas dasar karang.",
                    "Pancing di terumbu karang hidup yang jernih dan bebas lumpur.",
                    "Gunakan motif warna merah atau pink bergaris glow (zebra) di kedalaman karang."
                )
            )
            "rabbitfish" -> FishGuideInfo(
                fightPower = 3,
                aggressivenessEn = "Delicate Herbivore Nibbler",
                aggressivenessId = "Pemakan Halus Bertarung Kuat Melawan Arus",
                difficultyEn = "Specialized Technique",
                difficultyId = "Teknik Khusus (Negeg)",
                techniquesEn = listOf("Negeg / Garong Hook", "Float Fishing", "Carbon Pole (Tegek)"),
                techniquesId = listOf("Seni Mancing Negeg", "Kail Garong", "Joran Tegek Karbon"),
                recommendedTackleEn = "Pole Rod 4.5-6.3m, Monofilament 0.18-0.25mm, Garong Hook #5-7",
                recommendedTackleId = "Joran Tegek 4.5-6.3m Lentur, Senar 0.18-0.25mm, Kail Garong No. 5-7",
                seasonEn = "Year-Round (Best: High Tide in Morning)",
                seasonId = "Sepanjang Tahun (Optimal: Pasang Pagi Hari)",
                culinaryRatingEn = "Sweet Savory Island Favorite (Beware of venomous spines)",
                culinaryRatingId = "Sangat Gurih Manis Dibakar (Hati-hati duri sirip beracun)",
                proTipsEn = listOf(
                    "Use fresh marine green moss or flour paste mixed with garlic.",
                    "Watch the subtle float twitches and strike with lightning-fast wrist snaps.",
                    "Use a towel or pliers to unhook to avoid agonizing dorsal spine stings."
                ),
                proTipsId = listOf(
                    "Gunakan umpan lumut laut hijau alami atau adonan terigu racik beraroma lembut.",
                    "Perhatikan getaran halus pelampung dan gentak dengan sentakan pergelangan tangan cepat.",
                    "Gunakan kain lap atau tang saat melepas kail agar terhindar dari tusukan duri sirip beracun."
                )
            )
            else -> FishGuideInfo(
                fightPower = 4,
                aggressivenessEn = "Active Saltwater Feeder",
                aggressivenessId = "Predator Aktif Laut Nusantara",
                difficultyEn = "Intermediate",
                difficultyId = "Menengah",
                techniquesEn = listOf("Bottom Fishing", "Casting", "Jigging"),
                techniquesId = listOf("Mancing Dasaran", "Casting Lure", "Jigging"),
                recommendedTackleEn = "Rod PE 2-4, Reel 3000-5000, Fluorocarbon Leader 30-50 lbs",
                recommendedTackleId = "Joran PE 2-4, Reel Ukuran 3000-5000, Leader Fluorocarbon 30-50 lbs",
                seasonEn = "April to November (Optimal Sea Conditions)",
                seasonId = "April - November (Kondisi Laut Tenang & Optimal)",
                culinaryRatingEn = "Prized Seafood Flavor",
                culinaryRatingId = "Ikan Konsumsi Bernilai Tinggi & Gurih Alami",
                proTipsEn = listOf(
                    "Match your bait size to the prevailing forage fish in the area.",
                    "Fish current transition zones around reef drops or channel mouths.",
                    "Keep hooks needle-sharp for instant penetration."
                ),
                proTipsId = listOf(
                    "Sesuaikan ukuran umpan dengan ukuran ikan mangsa alami di lokasi tersebut.",
                    "Pancing di zona peralihan arus dekat tubiran karang atau mulut selat pulau.",
                    "Pastikan mata kail selalu tajam agar langsung menancap sempurna saat disambar."
                )
            )
        }
    }
}
