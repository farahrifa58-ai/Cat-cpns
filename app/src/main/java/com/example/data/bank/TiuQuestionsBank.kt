package com.example.data.bank

import com.example.model.QuestionCategory
import com.example.model.QuestionItem
import com.example.model.QuestionOption

/**
 * Bank Soal TIU (Tes Intelegensia Umum).
 * Berisi 175 soal unik berkualitas tinggi (Verbal, Numerik, Penalaran Analitis, & Figural).
 */
object TiuQuestionsBank {

    private fun tiu(
        id: String,
        subTopic: String,
        prompt: String,
        correctText: String,
        distractors: List<String>,
        explanation: String,
        figuralKey: String? = null
    ): QuestionItem {
        require(distractors.size == 4) { "TIU $id harus memiliki tepat 4 pengecoh" }
        val options = buildList {
            add(QuestionOption(id = "o1", text = correctText, isCorrect = true, score = 5))
            distractors.forEachIndexed { idx, text ->
                add(QuestionOption(id = "o${idx + 2}", text = text, isCorrect = false, score = 0))
            }
        }
        return QuestionItem(
            id = id,
            category = QuestionCategory.TIU,
            subTopic = subTopic,
            prompt = prompt,
            options = options,
            explanation = explanation,
            figuralKey = figuralKey
        )
    }

    val questions: List<QuestionItem> = listOf(
        tiu(
            id = "TIU_001",
            subTopic = "Verbal • Analogi",
            prompt = "ARSITEK : BANGUNAN = KOREOGRAFER : ...",
            correctText = "Tarian",
            distractors = listOf("Panggung", "Kostum", "Musik", "Sutradara"),
            explanation = "Hubungan kata: Arsitek adalah orang yang merancang bangunan, sebagaimana Koreografer adalah orang yang merancang gerakan tarian."
        ),
        tiu(
            id = "TIU_002",
            subTopic = "Verbal • Analogi",
            prompt = "INSOMNIA : TIDUR = ANOREKSIA : ...",
            correctText = "Makan",
            distractors = listOf("Minum", "Lari", "Istirahat", "Bernapas"),
            explanation = "Insomnia adalah gangguan kesulitan untuk tidur, sedangkan Anoreksia adalah gangguan kehilangan nafsu/kesulitan untuk makan."
        ),
        tiu(
            id = "TIU_003",
            subTopic = "Verbal • Analogi",
            prompt = "Kertas : Pohon = Kain : ...",
            correctText = "Kapas",
            distractors = listOf("Benang", "Jarum", "Baju", "Tenun"),
            explanation = "Bahan baku alami pembuat kertas adalah pohon (kayu), sedangkan bahan baku alami pembuat kain (katun) adalah kapas."
        ),
        tiu(
            id = "TIU_004",
            subTopic = "Verbal • Silogisme",
            prompt = "Semua peserta ujian CAT CPNS yang lolos ambang batas berhak mengikuti SKB. Sebagian peserta yang lolos ambang batas berasal dari formasi umum. Kesimpulan yang PALING TEPAT adalah...",
            correctText = "Sebagian peserta dari formasi umum berhak mengikuti SKB.",
            distractors = listOf(
                "Semua peserta formasi umum pasti mengikuti SKB.",
                "Peserta yang tidak mengikuti SKB pasti bukan dari formasi umum.",
                "Semua peserta yang berhak mengikuti SKB berasal dari formasi umum.",
                "Tidak ada peserta formasi umum yang gagal ambang batas."
            ),
            explanation = "Premis 1: Semua A (lolos ambang batas) → B (berhak SKB). Premis 2: Sebagian A adalah C (formasi umum). Dengan silogisme kuantor partikular, sebagian C adalah A, sehingga sebagian C pasti B (berhak mengikuti SKB)."
        ),
        tiu(
            id = "TIU_005",
            subTopic = "Verbal • Silogisme",
            prompt = "Jika layanan digital terintegrasi diterapkan, maka waktu tunggu warga berkurang. Hari ini waktu tunggu warga tidak berkurang. Kesimpulan yang sah adalah...",
            correctText = "Layanan digital terintegrasi tidak diterapkan.",
            distractors = listOf(
                "Layanan digital terintegrasi diterapkan sebagian.",
                "Warga tidak datang ke kantor pelayanan hari ini.",
                "Jika layanan digital diterapkan, warga tetap antre.",
                "Waktu tunggu warga berkurang jika petugas ditambah."
            ),
            explanation = "Menggunakan aturan Modus Tollens: Premis 1: P → Q. Premis 2: ~Q. Maka kesimpulan logis yang sah adalah ~P (Layanan digital terintegrasi tidak diterapkan)."
        ),
        tiu(
            id = "TIU_006",
            subTopic = "Verbal • Silogisme",
            prompt = "Tidak ada pegawai yang terlambat diperbolehkan mengikuti apel pagi. Semua staf bidang keuangan mengikuti apel pagi. Kesimpulan yang tepat adalah...",
            correctText = "Tidak ada staf bidang keuangan yang terlambat.",
            distractors = listOf(
                "Sebagian staf bidang keuangan datang terlambat.",
                "Semua pegawai yang tidak terlambat adalah staf bidang keuangan.",
                "Hanya staf bidang keuangan yang mengikuti apel pagi.",
                "Sebagian peserta apel pagi adalah pegawai yang terlambat."
            ),
            explanation = "Apel pagi hanya diikuti oleh pegawai yang tidak terlambat. Karena seluruh staf bidang keuangan mengikuti apel pagi, maka dipastikan tidak ada staf bidang keuangan yang terlambat."
        ),
        tiu(
            id = "TIU_007",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Lima peserta wawancara (Adi, Bima, Citra, Dewi, Eko) duduk berjajar pada kursi 1 hingga 5 dari kiri ke kanan. Diketahui: (1) Dewi duduk di kursi nomor 5; (2) Adi duduk tepat di sebelah kiri Citra; (3) Eko duduk tepat di antara Adi dan Bima; (4) Bima duduk di kursi nomor 1. Siapakah yang duduk di kursi nomor 3?",
            correctText = "Adi",
            distractors = listOf("Bima", "Eko", "Citra", "Dewi"),
            explanation = "Dari (4) Bima = 1 dan (1) Dewi = 5. Dari (3) Eko tepat di antara Bima (1) dan Adi, sehingga Eko = 2 dan Adi = 3. Dari (2) Adi tepat di kiri Citra, maka Citra = 4. Urutan lengkap (1–5): Bima, Eko, Adi, Citra, Dewi. Jadi kursi nomor 3 ditempati Adi."
        ),
        tiu(
            id = "TIU_008",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Dalam lomba lari ASN, Rian finis lebih cepat daripada Sinta. Tono finis tepat di belakang Rian. Udin finis lebih lambat daripada Sinta, namun lebih cepat daripada Vino. Siapakah yang berada di posisi kedua?",
            correctText = "Tono",
            distractors = listOf("Rian", "Sinta", "Udin", "Vino"),
            explanation = "Urutan dari tercepat (1) ke terlambat (5): Tono tepat di belakang Rian, dan Rian lebih cepat dari Sinta → Rian (1), Tono (2), Sinta (3), Udin (4), Vino (5). Maka posisi kedua adalah Tono."
        ),
        tiu(
            id = "TIU_009",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya dari deret berikut: 3, 7, 15, 31, 63, ...",
            correctText = "127",
            distractors = listOf("95", "115", "125", "131"),
            explanation = "Pola deret adalah ×2 + 1 (atau selisih bertingkat +4, +8, +16, +32, +64). Maka 63 × 2 + 1 = 127 (atau 63 + 64 = 127)."
        ),
        tiu(
            id = "TIU_010",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan dua angka berikutnya: 4, 9, 8, 13, 12, 17, 16, ..., ...",
            correctText = "21, 20",
            distractors = listOf("20, 21", "21, 22", "19, 20", "22, 20"),
            explanation = "Deret larik dua (selang-seling): Larik ganjil: 4, 8, 12, 16, (+4) → 20. Larik genap: 9, 13, 17, (+4) → 21. Maka dua angka berikutnya berurutan adalah 21, 20."
        ),
        tiu(
            id = "TIU_011",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka yang tepat untuk mengisi titik-titik: 2, 3, 5, 8, 13, 21, ..., 55",
            correctText = "34",
            distractors = listOf("29", "32", "35", "38"),
            explanation = "Ini adalah deret Fibonacci di mana setiap suku adalah jumlah dua suku sebelumnya: 13 + 21 = 34 (cek: 21 + 34 = 55)."
        ),
        tiu(
            id = "TIU_012",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan suku selanjutnya dari barisan: 120, 118, 114, 108, 100, ...",
            correctText = "90",
            distractors = listOf("88", "92", "94", "86"),
            explanation = "Pola selisih berkurang secara genap berurutan: -2, -4, -6, -8, maka langkah berikutnya -10 → 100 - 10 = 90."
        ),
        tiu(
            id = "TIU_013",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya: 1, 4, 9, 16, 25, 36, ...",
            correctText = "49",
            distractors = listOf("42", "45", "48", "64"),
            explanation = "Merupakan barisan bilangan kuadrat berurutan: 1², 2², 3², 4², 5², 6², dan selanjutnya 7² = 49."
        ),
        tiu(
            id = "TIU_014",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Nilai dari (37,5% × 480) + (0,25 × 240) adalah...",
            correctText = "240",
            distractors = listOf("210", "220", "250", "260"),
            explanation = "37,5% = 3/8, maka 3/8 × 480 = 180. Sedangkan 0,25 = 1/4, maka 1/4 × 240 = 60. Total = 180 + 60 = 240."
        ),
        tiu(
            id = "TIU_015",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Hasil dari 125² - 115² adalah...",
            correctText = "2.400",
            distractors = listOf("1.200", "2.200", "2.450", "2.500"),
            explanation = "Gunakan identitas aljabar a² - b² = (a + b)(a - b) = (125 + 115)(125 - 115) = 240 × 10 = 2.400."
        ),
        tiu(
            id = "TIU_016",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Jika 3/4 dari suatu bilangan adalah 108, maka 5/6 dari bilangan tersebut adalah...",
            correctText = "120",
            distractors = listOf("100", "112", "135", "144"),
            explanation = "Misal bilangan = N. (3/4)N = 108 → N = 108 × 4 / 3 = 144. Maka (5/6) × 144 = 5 × 24 = 120."
        ),
        tiu(
            id = "TIU_017",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Nilai dari √(2,25) + (1,5)² - 1/4 adalah...",
            correctText = "3,50",
            distractors = listOf("3,25", "3,75", "4,00", "2,75"),
            explanation = "√(2,25) = 1,5. (1,5)² = 2,25. 1/4 = 0,25. Jadi 1,5 + 2,25 - 0,25 = 3,50."
        ),
        tiu(
            id = "TIU_018",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Diketahui P = 45% dari 200 dan Q = 3/5 dari 150. Manakah pernyataan yang benar tentang hubungan P dan Q?",
            correctText = "P = Q",
            distractors = listOf(
                "P > Q",
                "P < Q",
                "P = 2Q",
                "Hubungan P dan Q tidak dapat ditentukan"
            ),
            explanation = "P = 45/100 × 200 = 90. Q = 3/5 × 150 = 90. Jadi P = Q."
        ),
        tiu(
            id = "TIU_019",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Jika x² = 64 dan y = -8, manakah hubungan yang tepat antara x dan y?",
            correctText = "Hubungan x dan y tidak dapat ditentukan",
            distractors = listOf("x > y", "x < y", "x = y", "x + y = 0"),
            explanation = "Persamaan x² = 64 memiliki dua akar real, yaitu x = 8 atau x = -8. Jika x = 8 maka x > y, sedangkan jika x = -8 maka x = y. Karena ada dua kemungkinan hubungan, hubungan x dan y tidak dapat ditentukan secara tunggal."
        ),
        tiu(
            id = "TIU_020",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Sebuah pekerjaan pengarsipan dapat diselesaikan oleh 12 pegawai dalam waktu 15 hari. Jika pekerjaan tersebut harus selesai dalam waktu 10 hari, berapa tambahan pegawai yang diperlukan?",
            correctText = "6 pegawai",
            distractors = listOf("4 pegawai", "5 pegawai", "8 pegawai", "18 pegawai"),
            explanation = "Perbandingan berbalik nilai: P₁ × H₁ = P₂ × H₂ → 12 × 15 = P₂ × 10 → P₂ = 180 / 10 = 18 pegawai. Yang ditanyakan adalah TAMBAHAN pegawai = 18 - 12 = 6 pegawai."
        ),
        tiu(
            id = "TIU_021",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Rata-rata nilai SKD dari 15 peserta di sesi 1 adalah 380. Ketika nilai 5 peserta susulan digabungkan, rata-rata keseluruhan menjadi 385. Berapakah rata-rata nilai dari 5 peserta susulan tersebut?",
            correctText = "400",
            distractors = listOf("390", "395", "405", "410"),
            explanation = "Total nilai awal = 15 × 380 = 5.700. Total nilai setelah 20 peserta = 20 × 385 = 7.700. Selisih nilai 5 peserta susulan = 7.700 - 5.700 = 2.000. Rata-rata 5 peserta = 2.000 / 5 = 400."
        ),
        tiu(
            id = "TIU_022",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Sebuah kendaraan dinas berangkat dari Kota A pukul 07.15 WIB menuju Kota B yang berjarak 210 km dengan kecepatan rata-rata 60 km/jam. Jika di tengah jalan berhenti istirahat selama 15 menit, pada pukul berapakah kendaraan tersebut tiba di Kota B?",
            correctText = "11.00 WIB",
            distractors = listOf("10.30 WIB", "10.45 WIB", "11.15 WIB", "11.30 WIB"),
            explanation = "Waktu tempuh = Jarak / Kecepatan = 210 / 60 = 3,5 jam = 3 jam 30 menit. Ditambah istirahat 15 menit = 3 jam 45 menit. Waktu tiba = 07.15 + 03.45 = 11.00 WIB."
        ),
        tiu(
            id = "TIU_023",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Harga sebuah printer kantor setelah mendapat diskon ganda 20% + 10% adalah Rp1.800.000. Berapakah harga awal printer tersebut sebelum diskon?",
            correctText = "Rp2.500.000",
            distractors = listOf("Rp2.340.000", "Rp2.400.000", "Rp2.571.000", "Rp2.600.000"),
            explanation = "Diskon ganda 20% + 10% berarti harga bayar = 0,8 × 0,9 × Harga Awal = 0,72 × Harga Awal. Maka Harga Awal = 1.800.000 / 0,72 = Rp2.500.000."
        ),
        tiu(
            id = "TIU_024",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Perbandingan usia Kakak dan Adik saat ini adalah 5 : 3. Empat tahun yang lalu, jumlah usia keduanya adalah 32 tahun. Berapakah usia Kakak saat ini?",
            correctText = "25 tahun",
            distractors = listOf("15 tahun", "20 tahun", "24 tahun", "30 tahun"),
            explanation = "Jika 4 tahun lalu jumlah usia mereka 32 tahun, maka saat ini jumlah usia mereka = 32 + 4 + 4 = 40 tahun. Usia Kakak = 5 / (5 + 3) × 40 = 5/8 × 40 = 25 tahun."
        ),
        tiu(
            id = "TIU_025",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Keran A dapat mengisi penuh sebuah tangki air dalam 6 jam, sedangkan Keran B dapat mengisi penuh tangki yang sama dalam 3 jam. Jika kedua keran dibuka bersamaan, berapa waktu yang dibutuhkan untuk mengisi tangki hingga penuh?",
            correctText = "2 jam",
            distractors = listOf("1,5 jam", "2,5 jam", "4 jam", "4,5 jam"),
            explanation = "Laju gabungan per jam = 1/6 + 1/3 = 1/6 + 2/6 = 3/6 = 1/2 tangki per jam. Waktu penuh = 1 / (1/2) = 2 jam."
        ),
        tiu(
            id = "TIU_026",
            subTopic = "Verbal • Silogisme",
            prompt = "Semua pegawai yang mengikuti diklat kepemimpinan wajib membuat makalah inovasi atau proyek perubahan. Pak Budi mengikuti diklat kepemimpinan, tetapi tidak membuat proyek perubahan. Kesimpulan yang sah adalah...",
            correctText = "Pak Budi membuat makalah inovasi.",
            distractors = listOf(
                "Pak Budi tidak lulus diklat kepemimpinan.",
                "Pak Budi membuat makalah inovasi dan proyek perubahan.",
                "Pak Budi tidak wajib membuat makalah inovasi.",
                "Sebagian peserta diklat tidak membuat apa pun."
            ),
            explanation = "Disjungsi inklusif (A atau B). Karena Pak Budi memenuhi premis utama namun tidak mengambil B (~B), maka secara logika Pak Budi pasti mengambil A (membuat makalah inovasi)."
        ),
        tiu(
            id = "TIU_027",
            subTopic = "Verbal • Analogi",
            prompt = "HAKIM : PALU = DOKTER : ...",
            correctText = "Stetoskop",
            distractors = listOf("Rumah sakit", "Resep", "Pasien", "Perawat"),
            explanation = "Palu adalah perlengkapan ikonik profesi Hakim saat menjalankan tugas, sebagaimana Stetoskop adalah perlengkapan ikonik profesi Dokter."
        ),
        tiu(
            id = "TIU_028",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Enam ruangan rapat (P, Q, R, S, T, U) dijadwalkan untuk presentasi berurutan. R harus tampil sebelum S. T harus tampil tepat setelah Q. P tampil paling pertama. Jika U tampil di urutan keempat, di urutan keberapakah S pasti TIDAK mungkin tampil?",
            correctText = "Urutan pertama atau kedua",
            distractors = listOf(
                "Urutan ketiga",
                "Urutan kelima",
                "Urutan keenam",
                "Urutan ketiga dan kelima"
            ),
            explanation = "P = 1. Karena R harus tampil sebelum S, maka R minimal berada di urutan ke-2, sehingga S minimal berada di urutan ke-3. Dengan demikian S tidak mungkin tampil pada urutan ke-1 maupun ke-2."
        ),
        tiu(
            id = "TIU_029",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Dalam sebuah kelas terdapat 40% peserta laki-laki. Jika jumlah peserta perempuan sebanyak 24 orang, berapakah selisih jumlah peserta perempuan dan laki-laki?",
            correctText = "8 orang",
            distractors = listOf("4 orang", "6 orang", "10 orang", "16 orang"),
            explanation = "Persentase perempuan = 100% - 40% = 60%. Total peserta = 24 / 0,6 = 40 orang. Peserta laki-laki = 40 - 24 = 16 orang. Selisih = 24 - 16 = 8 orang."
        ),
        tiu(
            id = "TIU_030",
            subTopic = "Numerik • Deret Huruf",
            prompt = "Tentukan huruf berikutnya pada pola deret: A, C, F, J, O, ...",
            correctText = "U",
            distractors = listOf("S", "T", "V", "W"),
            explanation = "Konversi urutan alfabet: A(1), C(3), F(6), J(10), O(15). Selisih bertingkat: +2, +3, +4, +5, berikutnya +6 → 15 + 6 = 21. Huruf ke-21 adalah U."
        ),
        tiu(
            id = "TIU_031",
            subTopic = "Figural • Rotasi & Arah",
            prompt = "Perhatikan pola rotasi panah pada diagram figural di atas (Langkah 1 → Langkah 2 → Langkah 3 → ?). Setiap langkah, panah berputar sebesar 90° searah jarum jam dan warna titik pusatnya bergantian penuh-kosong. Di manakah arah ujung panah dan jenis titik pada Langkah 4?",
            correctText = "Mengarah ke Kiri dengan titik pusat kosong (putih)",
            distractors = listOf(
                "Mengarah ke Atas dengan titik pusat penuh (hitam)",
                "Mengarah ke Kanan dengan titik pusat kosong (putih)",
                "Mengarah ke Bawah dengan titik pusat penuh (hitam)",
                "Mengarah ke Kiri dengan titik pusat penuh (hitam)"
            ),
            explanation = "Langkah 1: Atas (titik penuh). Langkah 2 (+90°): Kanan (titik kosong). Langkah 3 (+90°): Bawah (titik penuh). Maka Langkah 4 (+90°): Mengarah ke Kiri dengan titik pusat kosong.",
            figuralKey = "FIG_ROTATE_1"
        ),
        tiu(
            id = "TIU_032",
            subTopic = "Figural • Deret Titik Matriks",
            prompt = "Amati deret kotak bertitik pada diagram di atas (Kotak 1 → Kotak 2 → Kotak 3 → ?). Berapakah jumlah titik pada Kotak ke-4 sesuai pola penambahan dan pengurangan antar posisi?",
            correctText = "7 titik dengan pola simetris silang",
            distractors = listOf(
                "5 titik sejajar horizontal",
                "6 titik membentuk dua baris",
                "8 titik mengelilingi tepi",
                "9 titik penuh 3×3"
            ),
            explanation = "Jumlah titik bertambah +2 pada setiap langkah: Kotak 1 memiliki 1 titik, Kotak 2 memiliki 3 titik, Kotak 3 memiliki 5 titik. Maka Kotak 4 memiliki 7 titik.",
            figuralKey = "FIG_DOT_MATRIX_2"
        ),
        tiu(
            id = "TIU_033",
            subTopic = "Figural • Pencerminan Vertikal",
            prompt = "Bentuk pada panel kiri dicerminkan terhadap sumbu vertikal (garis putus-putus tengah). Manakah deskripsi bayangan yang tepat pada panel kanan?",
            correctText = "Segitiga siku-siku menghadap ke kiri dengan lingkaran kecil di sudut kanan atas",
            distractors = listOf(
                "Segitiga siku-siku menghadap ke kanan dengan lingkaran kecil di sudut kiri atas",
                "Segitiga siku-siku menghadap ke kiri dengan lingkaran kecil di sudut kiri bawah",
                "Segitiga sama kaki terbalik dengan lingkaran di bagian bawah",
                "Segitiga siku-siku menghadap ke atas dengan lingkaran di tengah"
            ),
            explanation = "Pencerminan vertikal membalik posisi kiri dan kanan tanpa mengubah posisi atas dan bawah. Pada gambar asli sisi tegak di kiri dan lingkaran kecil di sudut kiri atas, sehingga hasil cerminannya memiliki sisi tegak di kanan (lancip menghadap ke kiri) dan lingkaran kecil di sudut kanan atas.",
            figuralKey = "FIG_MIRROR_3"
        ),
        tiu(
            id = "TIU_034",
            subTopic = "Figural • Analogi Bentuk",
            prompt = "Perhatikan hubungan dua pasangan gambar di atas: Segitiga (3 sisi) berubah menjadi Segiempat (4 sisi) dengan garis di dalamnya bertambah satu. Jika gambar ketiga adalah Segilima (5 sisi) dengan 2 garis diagonal, apakah pasangan keempatnya?",
            correctText = "Segienam (6 sisi) dengan 3 garis di dalamnya",
            distractors = listOf(
                "Segiempat (4 sisi) dengan 3 garis di dalamnya",
                "Segienam (6 sisi) dengan 1 garis di dalamnya",
                "Lingkaran dengan 3 garis di dalamnya",
                "Segitujuh (7 sisi) dengan 2 garis di dalamnya"
            ),
            explanation = "Aturan transformasi: jumlah sisi bangun luar bertambah +1 (3→4, maka 5→6) dan jumlah garis di dalam juga bertambah +1 (1→2, maka 2→3).",
            figuralKey = "FIG_ANALOGY_4"
        ),
        tiu(
            id = "TIU_035",
            subTopic = "Figural • Ketidaksamaan (Odd One Out)",
            prompt = "Perhatikan kelima bangun berlabel (1) hingga (5) pada diagram di atas. Empat di antaranya mengikuti aturan jumlah sisi poligon yang sama persis dengan jumlah titik di dalamnya, sedangkan SATU bangun melanggar aturan tersebut. Bangun nomor berapakah yang berbeda?",
            correctText = "Bangun (4) — Segilima dengan 3 titik",
            distractors = listOf(
                "Bangun (1) — Segitiga dengan 3 titik",
                "Bangun (2) — Persegi dengan 4 titik",
                "Bangun (3) — Segienam dengan 6 titik",
                "Bangun (5) — Belah ketupat dengan 4 titik"
            ),
            explanation = "Bangun (1) 3 sisi = 3 titik; (2) 4 sisi = 4 titik; (3) 6 sisi = 6 titik; (5) 4 sisi = 4 titik. Hanya Bangun (4) Segilima (5 sisi) yang berisi 3 titik, sehingga tidak konsisten.",
            figuralKey = "FIG_ODD_ONE_5"
        ),
        tiu(
            id = "TIU_036",
            subTopic = "Verbal • Analogi",
            prompt = "KARDIOLOGI : JANTUNG = NEUROLOGI : ...",
            correctText = "Saraf",
            distractors = listOf("Paru-paru", "Ginjal", "Tulang", "Kulit"),
            explanation = "Kardiologi adalah cabang ilmu kedokteran yang mempelajari jantung, sedangkan Neurologi mempelajari sistem saraf."
        ),
        tiu(
            id = "TIU_037",
            subTopic = "Verbal • Analogi",
            prompt = "KOMPAS : ARAH = TERMOMETER : ...",
            correctText = "Suhu",
            distractors = listOf("Tekanan", "Kelembapan", "Ketinggian", "Waktu"),
            explanation = "Kompas adalah alat ukur/penunjuk arah, sebagaimana Termometer adalah alat ukur suhu."
        ),
        tiu(
            id = "TIU_038",
            subTopic = "Verbal • Analogi",
            prompt = "PROLOG : NOVEL = PEMBUKAAN : ...",
            correctText = "Undang-Undang Dasar",
            distractors = listOf("Penutup", "Daftar isi", "Lampiran", "Catatan kaki"),
            explanation = "Prolog adalah bagian pengantar di awal sebuah novel, sebagaimana Pembukaan (Preambule) adalah bagian pengantar di awal Undang-Undang Dasar."
        ),
        tiu(
            id = "TIU_039",
            subTopic = "Verbal • Silogisme",
            prompt = "Semua pegawai di Biro Hukum menguasai peraturan perundang-undangan. Sebagian pegawai yang menguasai peraturan perundang-undangan ditugaskan menyusun naskah akademik. Kesimpulan yang PALING TEPAT adalah...",
            correctText = "Pegawai yang tidak menguasai peraturan perundang-undangan bukan pegawai Biro Hukum.",
            distractors = listOf(
                "Semua pegawai Biro Hukum pasti menyusun naskah akademik.",
                "Semua penyusun naskah akademik berasal dari Biro Hukum.",
                "Tidak ada pegawai Biro Hukum yang menyusun naskah akademik.",
                "Sebagian pegawai Biro Hukum tidak menguasai peraturan perundang-undangan."
            ),
            explanation = "Dari premis pertama: Semua A (Biro Hukum) → B (menguasai peraturan). Kontraposisi yang pasti bernilai benar adalah ~B → ~A: siapa pun yang tidak menguasai peraturan perundang-undangan pasti bukan pegawai Biro Hukum."
        ),
        tiu(
            id = "TIU_040",
            subTopic = "Verbal • Silogisme",
            prompt = "Jika anggaran pelatihan disetujui, maka seluruh staf TI mengikuti sertifikasi keamanan siber. Ternyata ada staf TI yang tidak mengikuti sertifikasi keamanan siber. Kesimpulan yang sah adalah...",
            correctText = "Anggaran pelatihan tidak disetujui.",
            distractors = listOf(
                "Anggaran pelatihan disetujui sebagian.",
                "Staf TI menolak mengikuti sertifikasi.",
                "Semua staf non-TI mengikuti sertifikasi.",
                "Sertifikasi keamanan siber ditunda ke bulan depan."
            ),
            explanation = "Premis 1: P → Q (seluruh staf TI ikut). Fakta: terdapat staf TI tidak ikut (~Q). Dengan Modus Tollens, kesimpulan yang sah adalah ~P (Anggaran pelatihan tidak disetujui)."
        ),
        tiu(
            id = "TIU_041",
            subTopic = "Verbal • Silogisme",
            prompt = "Semua arsip penting disimpan di ruang arsip lantai 2. Beberapa dokumen akreditasi adalah arsip penting. Kesimpulan yang tepat adalah...",
            correctText = "Beberapa dokumen akreditasi disimpan di ruang arsip lantai 2.",
            distractors = listOf(
                "Semua dokumen di ruang arsip lantai 2 adalah dokumen akreditasi.",
                "Semua dokumen akreditasi disimpan di ruang arsip lantai 2.",
                "Tidak ada dokumen akreditasi yang disimpan di lantai 2.",
                "Semua arsip penting adalah dokumen akreditasi."
            ),
            explanation = "Premis 1: Semua A → B. Premis 2: Sebagian C adalah A. Maka kesimpulan sahnya adalah sebagian C → B (beberapa dokumen akreditasi disimpan di ruang arsip lantai 2)."
        ),
        tiu(
            id = "TIU_042",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Empat pegawai (Fajar, Gita, Hadi, Indah) dijadwalkan presentasi satu per satu pada hari Senin sampai Kamis. Diketahui: (1) Hadi tidak tampil pada hari Senin maupun Kamis; (2) Fajar tampil tepat sehari sebelum Gita; (3) Indah tampil pada hari Kamis. Pada hari apakah Fajar tampil?",
            correctText = "Senin",
            distractors = listOf("Selasa", "Rabu", "Kamis", "Senin atau Selasa"),
            explanation = "Indah = Kamis. Hadi bukan Senin dan bukan Kamis, jadi Hadi ∈ {Selasa, Rabu}. Karena Fajar tepat sehari sebelum Gita, pasangan (Fajar, Gita) harus berurutan pada dua hari tersisa! Satu-satunya dua hari berurutan yang tidak terpotong adalah Senin–Selasa (jika Hadi = Rabu), sehingga Fajar = Senin, Gita = Selasa, Hadi = Rabu, Indah = Kamis. (Jika Hadi = Selasa, tersisa Senin & Rabu yang tidak berurutan)."
        ),
        tiu(
            id = "TIU_043",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Dalam seleksi nilai lima peserta (K, L, M, N, O): Nilai K lebih tinggi daripada L, tetapi lebih rendah daripada M. Nilai N lebih tinggi daripada M. Nilai O lebih rendah daripada L. Siapakah yang memperoleh nilai tertinggi kedua?",
            correctText = "M",
            distractors = listOf("N", "K", "L", "O"),
            explanation = "Urutan dari tertinggi ke terendah: N > M > K > L > O. Nilai tertinggi pertama adalah N, dan tertinggi kedua adalah M."
        ),
        tiu(
            id = "TIU_044",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Sebuah tim beranggotakan tepat 3 orang dipilih dari 5 kandidat (P, Q, R, S, T) dengan syarat: (1) Jika P dipilih, maka Q wajib dipilih; (2) R dan S tidak boleh dipilih bersamaan; (3) Jika T dipilih, maka S juga wajib dipilih. Apabila P dan R terpilih ke dalam tim tersebut, siapakah anggota ketiga yang pasti terpilih?",
            correctText = "Q",
            distractors = listOf("S", "T", "S atau T", "Tidak dapat ditentukan"),
            explanation = "Karena P terpilih, syarat (1) mewajibkan Q ikut terpilih. Sudah ada P, R, dan Q (3 orang). S tidak boleh ikut karena R sudah dipilih, dan T tidak bisa ikut karena T mewajibkan S. Jadi anggota ketiga pasti Q."
        ),
        tiu(
            id = "TIU_045",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya dari deret: 5, 11, 23, 47, 95, ...",
            correctText = "191",
            distractors = listOf("143", "189", "190", "195"),
            explanation = "Setiap suku dikali 2 lalu ditambah 1 (atau selisih +6, +12, +24, +48, +96). Jadi 95 × 2 + 1 = 191."
        ),
        tiu(
            id = "TIU_046",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya pada deret: 135, 45, 54, 18, 27, 9, 18, ...",
            correctText = "6",
            distractors = listOf("3", "9", "12", "27"),
            explanation = "Pola operasi bergantian ÷3 lalu +9: 135 ÷ 3 = 45; 45 + 9 = 54; 54 ÷ 3 = 18; 18 + 9 = 27; 27 ÷ 3 = 9; 9 + 9 = 18; berikutnya 18 ÷ 3 = 6."
        ),
        tiu(
            id = "TIU_047",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka yang hilang: 7, 10, 16, 25, 37, ..., 70",
            correctText = "52",
            distractors = listOf("48", "50", "51", "54"),
            explanation = "Pola selisih kelipatan 3: +3, +6, +9, +12, +15, +18. Maka 37 + 15 = 52 (cek: 52 + 18 = 70)."
        ),
        tiu(
            id = "TIU_048",
            subTopic = "Numerik • Deret Huruf",
            prompt = "Tentukan dua huruf berikutnya dari barisan: B, D, G, K, P, ...",
            correctText = "V",
            distractors = listOf("T", "U", "W", "X"),
            explanation = "Konversi urutan alfabet: B(2), D(4), G(7), K(11), P(16). Selisih bertingkat: +2, +3, +4, +5, berikutnya +6 → 16 + 6 = 22. Huruf ke-22 adalah V."
        ),
        tiu(
            id = "TIU_049",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Nilai dari (0,625 × 64) + (2/5 × 125) adalah...",
            correctText = "90",
            distractors = listOf("80", "85", "95", "100"),
            explanation = "0,625 = 5/8, maka 5/8 × 64 = 40. Sedangkan 2/5 × 125 = 50. Jumlah = 40 + 50 = 90."
        ),
        tiu(
            id = "TIU_050",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Hasil dari (48 × 55) + (48 × 45) - 800 adalah...",
            correctText = "4.000",
            distractors = listOf("3.800", "4.200", "4.800", "5.600"),
            explanation = "Gunakan sifat distributif: 48 × (55 + 45) - 800 = (48 × 100) - 800 = 4.800 - 800 = 4.000."
        ),
        tiu(
            id = "TIU_051",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Jika a = 3 dan b = -2, berapakah nilai dari (a² - b²)²?",
            correctText = "25",
            distractors = listOf("5", "13", "49", "169"),
            explanation = "a² = 9 dan b² = (-2)² = 4. Maka (a² - b²)² = (9 - 4)² = 5² = 25."
        ),
        tiu(
            id = "TIU_052",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Sebanyak 18% dari X adalah 54. Berapakah nilai dari 25% dari X?",
            correctText = "75",
            distractors = listOf("60", "68", "72", "80"),
            explanation = "18% × X = 54 → X = 54 × 100 / 18 = 300. Maka 25% × 300 = 75."
        ),
        tiu(
            id = "TIU_053",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Diketahui X = 2/3 + 3/4 dan Y = 17/12. Bagaimana hubungan antara X dan Y?",
            correctText = "X = Y",
            distractors = listOf(
                "X > Y",
                "X < Y",
                "X = 2Y",
                "Hubungan X dan Y tidak dapat ditentukan"
            ),
            explanation = "X = 2/3 + 3/4 = 8/12 + 9/12 = 17/12. Karena Y = 17/12, maka X = Y."
        ),
        tiu(
            id = "TIU_054",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Jika p > 3 dan q < -2, manakah pernyataan yang PASTI benar untuk nilai (p - q)?",
            correctText = "p - q > 5",
            distractors = listOf(
                "p - q < 5",
                "p - q = 5",
                "p - q < 1",
                "p - q bernilai negatif"
            ),
            explanation = "Karena q < -2, maka -q > 2. Jumlahkan dengan p > 3 sehingga p + (-q) > 3 + 2, yaitu p - q > 5."
        ),
        tiu(
            id = "TIU_055",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Sebuah proyek renovasi ruang layanan membutuhkan 8 pekerja untuk selesai dalam 18 hari. Setelah bekerja selama 6 hari, pekerjaan dihentikan selama 4 hari karena pengiriman material terlambat. Berapa tambahan pekerja yang dibutuhkan agar proyek tetap selesai tepat waktu?",
            correctText = "4 pekerja",
            distractors = listOf("2 pekerja", "3 pekerja", "6 pekerja", "12 pekerja"),
            explanation = "Sisa beban kerja setelah 6 hari = 8 × (18 - 6) = 8 × 12 = 96 hari-orang. Sisa waktu tersedia = 18 - 6 - 4 = 8 hari. Total pekerja dibutuhkan = 96 / 8 = 12 pekerja. Tambahan = 12 - 8 = 4 pekerja."
        ),
        tiu(
            id = "TIU_056",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Ibu Dita menabung di bank sebesar Rp4.000.000 dengan bunga tunggal 6% per tahun. Berapakah total tabungan Ibu Dita setelah 10 bulan?",
            correctText = "Rp4.200.000",
            distractors = listOf("Rp4.160.000", "Rp4.240.000", "Rp4.300.000", "Rp4.400.000"),
            explanation = "Bunga 10 bulan = (10/12) × 6% × 4.000.000 = 5% × 4.000.000 = Rp200.000. Total tabungan = Rp4.000.000 + Rp200.000 = Rp4.200.000."
        ),
        tiu(
            id = "TIU_057",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Sebuah koperasi menjual 1 lusin buku catatan seharga Rp162.000 dan memperoleh keuntungan 20%. Berapakah harga beli satuan (per buku) dari koperasi tersebut?",
            correctText = "Rp11.250",
            distractors = listOf("Rp10.800", "Rp11.000", "Rp12.000", "Rp13.500"),
            explanation = "Harga jual per buku = 162.000 / 12 = Rp13.500. Karena untung 20%, harga jual = 120% × Harga Beli. Maka Harga Beli = 13.500 / 1,2 = Rp11.250."
        ),
        tiu(
            id = "TIU_058",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Jarak dua kota pada peta dengan skala 1 : 450.000 adalah 8 cm. Berapakah jarak sebenarnya kedua kota tersebut?",
            correctText = "36 km",
            distractors = listOf("3,6 km", "4,5 km", "360 km", "45 km"),
            explanation = "Jarak sebenarnya = 8 × 450.000 cm = 3.600.000 cm = 36.000 m = 36 km."
        ),
        tiu(
            id = "TIU_059",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Perbandingan uang A dan B adalah 3 : 4, sedangkan perbandingan uang B dan C adalah 2 : 5. Jika jumlah uang A, B, dan C adalah Rp340.000, berapakah besar uang C?",
            correctText = "Rp200.000",
            distractors = listOf("Rp60.000", "Rp80.000", "Rp120.000", "Rp160.000"),
            explanation = "Samakan rasio B: A : B = 3 : 4 dan B : C = 2 : 5 = 4 : 10, sehingga A : B : C = 3 : 4 : 10. Total bagian = 3 + 4 + 10 = 17. Uang C = (10 / 17) × 340.000 = Rp200.000."
        ),
        tiu(
            id = "TIU_060",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Sebuah bak penampungan bervolume 1.800 liter diisi menggunakan selang berdebit 15 liter/menit. Berapa jam waktu yang dibutuhkan hingga bak terisi penuh?",
            correctText = "2 jam",
            distractors = listOf("1,5 jam", "2,5 jam", "3 jam", "120 jam"),
            explanation = "Waktu = Volume / Debit = 1.800 / 15 = 120 menit = 2 jam."
        ),
        tiu(
            id = "TIU_061",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Dari 6 staf yang memenuhi syarat, akan dipilih 2 orang secara acak untuk mewakili unit kerja dalam lokakarya nasional (tanpa memperhatikan urutan jabatan). Banyaknya cara pemilihan yang mungkin adalah...",
            correctText = "15 cara",
            distractors = listOf("12 cara", "20 cara", "30 cara", "36 cara"),
            explanation = "Menggunakan kombinasi C(6, 2) = (6 × 5) / (2 × 1) = 30 / 2 = 15 cara."
        ),
        tiu(
            id = "TIU_062",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Keliling sebuah taman berbentuk persegi panjang adalah 84 meter. Jika panjang taman tersebut 6 meter lebih panjang daripada lebarnya, berapakah luas taman tersebut?",
            correctText = "432 m²",
            distractors = listOf("384 m²", "416 m²", "441 m²", "468 m²"),
            explanation = "p + l = 84 / 2 = 42. Karena p = l + 6, maka (l + 6) + l = 42 → 2l = 36 → l = 18 m dan p = 24 m. Luas = p × l = 24 × 18 = 432 m²."
        ),
        tiu(
            id = "TIU_063",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Mobil A melaju dari Kota X ke Kota Y dengan kecepatan 50 km/jam pukul 08.00. Satu jam kemudian, Mobil B menyusul dari Kota X pada jalur yang sama dengan kecepatan 75 km/jam. Pada pukul berapakah Mobil B menyusul Mobil A?",
            correctText = "11.00",
            distractors = listOf("10.00", "10.30", "11.30", "12.00"),
            explanation = "Selisih jarak awal saat Mobil B berangkat (pukul 09.00) = 50 km/jam × 1 jam = 50 km. Waktu menyusul = Selisih Jarak / Selisih Kecepatan = 50 / (75 - 50) = 50 / 25 = 2 jam. Jadi pukul 09.00 + 2 jam = 11.00."
        ),
        tiu(
            id = "TIU_064",
            subTopic = "Verbal • Analogi",
            prompt = "EVAPORASI : UAP = KONDENSASI : ...",
            correctText = "Embun (Cairan)",
            distractors = listOf("Es", "Gas", "Api", "Awan"),
            explanation = "Evaporasi adalah proses perubahan wujud menjadi uap, sedangkan Kondensasi (pengembunan) adalah proses perubahan uap/gas menjadi titik air/embun."
        ),
        tiu(
            id = "TIU_065",
            subTopic = "Verbal • Silogisme",
            prompt = "Tidak ada berkas yang belum diverifikasi dapat dicetak nomor registrasinya. Berkas milik Pak Andi sudah dicetak nomor registrasinya. Kesimpulan yang sah adalah...",
            correctText = "Berkas milik Pak Andi sudah diverifikasi.",
            distractors = listOf(
                "Berkas milik Pak Andi masih dalam antrean verifikasi.",
                "Semua berkas yang sudah diverifikasi milik Pak Andi.",
                "Hanya berkas Pak Andi yang dicetak nomor registrasinya.",
                "Sebagian berkas belum diverifikasi tetapi tetap dicetak."
            ),
            explanation = "Hanya berkas yang sudah diverifikasi yang bisa dicetak nomor registrasinya. Karena berkas Pak Andi sudah dicetak, maka berkas tersebut dipastikan sudah diverifikasi."
        ),
        tiu(
            id = "TIU_066",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Lima berkas (V, W, X, Y, Z) disusun dalam satu tumpukan dari paling bawah (1) ke paling atas (5). Diketahui: (1) W tepat di atas V; (2) Z berada di posisi paling atas; (3) X tidak bersebelahan dengan Z; (4) Y berada di atas W. Berkas manakah yang berada di posisi paling bawah (posisi 1)?",
            correctText = "X",
            distractors = listOf("V", "W", "Y", "Z"),
            explanation = "Z = 5. Karena X tidak bersebelahan dengan Z, X ≠ 4. Urutan (V, W) harus bersebelahan dengan W di atas V, dan Y di atas W (di bawah Z=5). Jika Y = 4, maka V & W berada di {2, 3} → V=2, W=3, Y=4, Z=5, sehingga posisi 1 wajib diisi X! (Cek jika V=1, W=2, Y=3 → maka X=4 yang bersebelahan Z=5, melanggar syarat 3). Jadi paling bawah adalah X."
        ),
        tiu(
            id = "TIU_067",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya dari barisan: 1, 2, 6, 24, 120, ...",
            correctText = "720",
            distractors = listOf("240", "480", "600", "840"),
            explanation = "Ini adalah barisan faktorial (n!): 1! = 1, 2! = 2, 3! = 6, 4! = 24, 5! = 120, berikutnya 6! = 120 × 6 = 720."
        ),
        tiu(
            id = "TIU_068",
            subTopic = "Figural • Deret Pergeseran",
            prompt = "Perhatikan pergeseran lingkaran hitam kecil di sepanjang sudut persegi pada diagram di atas (Kotak 1 → Kotak 2 → Kotak 3 → ?). Lingkaran hitam berpindah satu sudut searah jarum jam pada setiap langkah, sedangkan garis diagonalnya berputar 90°. Di sudut manakah lingkaran hitam dan bagaimana arah diagonal pada Kotak 4?",
            correctText = "Sudut Kiri Bawah dengan diagonal miring ke kanan bawah (↘)",
            distractors = listOf(
                "Sudut Kiri Atas dengan diagonal miring ke kanan atas (↗)",
                "Sudut Kanan Bawah dengan diagonal miring ke kanan atas (↗)",
                "Sudut Kanan Atas dengan diagonal miring ke kanan bawah (↘)",
                "Sudut Kiri Bawah dengan diagonal miring ke kanan atas (↗)"
            ),
            explanation = "Posisi lingkaran hitam bergerak searah jarum jam: Kiri Atas (1) → Kanan Atas (2) → Kanan Bawah (3) → Kiri Bawah (4). Sementara garis diagonal bergantian antara kiri-bawah ke kanan-atas (1, 3) dan kiri-atas ke kanan-bawah (2, 4). Jadi Kotak 4 memiliki lingkaran di Kiri Bawah dengan diagonal miring ke kanan bawah (↘).",
            figuralKey = "FIG_SERIES_6"
        ),
        tiu(
            id = "TIU_069",
            subTopic = "Figural • Rotasi Berlawanan Jarum Jam",
            prompt = "Perhatikan diagram rotasi bentuk siku pada gambar di atas (Langkah 1 → Langkah 2 → Langkah 3 → ?). Setiap langkah, bentuk siku berputar 90° berlawanan arah jarum jam. Orientasi manakah yang muncul pada Langkah 4?",
            correctText = "Sudut siku di Kiri Atas (┌)",
            distractors = listOf(
                "Sudut siku di Kiri Bawah (└)",
                "Sudut siku di Kanan Bawah (┘)",
                "Sudut siku di Kanan Atas (┐)",
                "Bentuk garis lurus horizontal"
            ),
            explanation = "Sudut siku berpindah berlawanan arah jarum jam: Kiri Bawah (└) → Kanan Bawah (┘) → Kanan Atas (┐) → Kiri Atas (┌). Jadi pada Langkah 4 sudut siku berada di Kiri Atas (┌).",
            figuralKey = "FIG_ROTATE_7"
        ),
        tiu(
            id = "TIU_070",
            subTopic = "Figural • Matriks Pola 3×3",
            prompt = "Amati matriks bentuk 3×3 pada diagram di atas. Setiap baris memuat tepat satu Lingkaran, satu Segitiga, dan satu Persegi, dengan warna isian bergantian (Penuh, Garis Tepi, Abu-abu Muda). Bentuk dan isian apakah yang tepat mengisi sel kanan bawah (?)?",
            correctText = "Lingkaran dengan garis tepi saja (kosong)",
            distractors = listOf(
                "Segitiga dengan warna penuh (solid)",
                "Persegi dengan garis tepi saja (kosong)",
                "Lingkaran dengan warna penuh (solid)",
                "Segitiga dengan warna abu-abu muda"
            ),
            explanation = "Baris 3 sudah memiliki Persegi (warna penuh) dan Segitiga (abu-abu muda). Bentuk yang belum ada di baris 3 adalah Lingkaran, dan jenis isian yang belum ada di baris 3 adalah garis tepi saja (kosong).",
            figuralKey = "FIG_MATRIX_8"
        ),
        tiu(
            id = "TIU_071",
            subTopic = "Verbal • Analogi",
            prompt = "AUDITOR : LAPORAN KEUANGAN = KURATOR : ...",
            correctText = "Karya Seni Museum",
            distractors = listOf("Sidang Pengadilan", "Resep Obat", "Berita Harian", "Peta Geologi"),
            explanation = "Auditor bertugas memeriksa, mengkurasi kelayakan, dan menilai laporan keuangan; Kurator bertugas menyeleksi, merawat, dan menata koleksi karya seni di museum."
        ),
        tiu(
            id = "TIU_072",
            subTopic = "Verbal • Analogi",
            prompt = "DENDAM : AMPUN = CURIGA : ...",
            correctText = "Percaya",
            distractors = listOf("Takut", "Waspada", "Marah", "Bimbang"),
            explanation = "Hubungan antonim sikap batin: lawan/penawar dari dendam adalah ampun, sebagaimana lawan/penawar dari curiga adalah percaya."
        ),
        tiu(
            id = "TIU_073",
            subTopic = "Verbal • Analogi",
            prompt = "BATERAI : DAYA = TANGKI : ...",
            correctText = "Bahan Bakar",
            distractors = listOf("Mesin", "Roda", "Kecepatan", "Knalpot"),
            explanation = "Baterai merupakan wadah penyimpanan daya listrik, sebagaimana Tangki merupakan wadah penyimpanan bahan bakar."
        ),
        tiu(
            id = "TIU_074",
            subTopic = "Verbal • Silogisme",
            prompt = "Semua pegawai yang mengikuti diklat fungsional mendapatkan sertifikat kompetensi. Sebagian peserta diklat fungsional berasal dari pemerintah daerah. Kesimpulan yang PASTI BENAR adalah...",
            correctText = "Sebagian peserta yang berasal dari pemerintah daerah mendapatkan sertifikat kompetensi.",
            distractors = listOf(
                "Semua pegawai pemerintah daerah mendapatkan sertifikat kompetensi.",
                "Peserta yang bukan dari pemerintah daerah tidak mendapatkan sertifikat.",
                "Semua pemilik sertifikat kompetensi berasal dari pemerintah daerah.",
                "Sebagian peserta diklat fungsional tidak mendapatkan sertifikat."
            ),
            explanation = "Premis 1: Semua peserta diklat → dapat sertifikat. Premis 2: Sebagian peserta diklat adalah pegawai pemda. Dengan demikian, sebagian pegawai pemda (yang ikut diklat) pasti mendapat sertifikat kompetensi."
        ),
        tiu(
            id = "TIU_075",
            subTopic = "Verbal • Silogisme",
            prompt = "Jika server cadangan aktif, maka layanan pengaduan tetap dapat diakses saat pemeliharaan. Jika layanan pengaduan tetap dapat diakses, maka warga dapat melapor kapan saja. Kesimpulan yang sah adalah...",
            correctText = "Jika warga tidak dapat melapor kapan saja, maka server cadangan tidak aktif.",
            distractors = listOf(
                "Jika server cadangan tidak aktif, maka warga tetap dapat melapor.",
                "Jika warga dapat melapor kapan saja, maka server cadangan pasti aktif.",
                "Layanan pengaduan hanya aktif saat pemeliharaan berlangsung.",
                "Server cadangan tidak perlu diaktifkan selama pemeliharaan."
            ),
            explanation = "Dengan silogisme hipotetik: P → Q dan Q → R menghasilkan P → R. Kontraposisi yang ekuivalen dengan P → R adalah ~R → ~P (Jika warga tidak dapat melapor kapan saja, maka server cadangan tidak aktif)."
        ),
        tiu(
            id = "TIU_076",
            subTopic = "Verbal • Silogisme",
            prompt = "Setiap inovasi layanan wajib diuji coba atau melalui kajian risiko terlebih dahulu. Inovasi Sistem Antrean Cepat tidak melalui kajian risiko. Kesimpulan yang tepat adalah...",
            correctText = "Inovasi Sistem Antrean Cepat wajib diuji coba terlebih dahulu.",
            distractors = listOf(
                "Inovasi Sistem Antrean Cepat langsung diluncurkan tanpa uji coba.",
                "Inovasi Sistem Antrean Cepat ditolak karena tidak ada kajian risiko.",
                "Semua inovasi layanan melewati uji coba dan kajian risiko sekaligus.",
                "Kajian risiko hanya berlaku untuk inovasi berbasis perangkat keras."
            ),
            explanation = "Disjungsi inklusif (A atau B). Karena syarat B (~B: kajian risiko) tidak terpenuhi, maka syarat A (wajib diuji coba) harus terpenuhi."
        ),
        tiu(
            id = "TIU_077",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Enam loket layanan (A, B, C, D, E, F) berjajar bernomor 1 hingga 6 dari kiri ke kanan. Diketahui: (1) Loket C berada di nomor 6; (2) Loket A tepat di sebelah kiri Loket D; (3) Loket D berada di nomor 3; (4) Loket B berada di sebelah kiri Loket E dan keduanya tidak di nomor 1. Loket manakah yang berada di nomor 1?",
            correctText = "F",
            distractors = listOf("A", "B", "D", "E"),
            explanation = "C = 6, D = 3. Karena A tepat di kiri D, maka A = 2. Tersisa nomor {1, 4, 5} untuk {B, E, F}. Syarat (4) menyatakan B dan E tidak berada di nomor 1, sehingga nomor 1 pasti ditempati oleh F (dan B = 4, E = 5)."
        ),
        tiu(
            id = "TIU_078",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Empat pegawai (Dina, Edo, Fani, Gani) masing-masing memilih satu jadwal piket berbeda secara berurutan: Pagi (1), Siang (2), Sore (3), atau Malam (4). Diketahui: (1) Fani bertugas pada jadwal Pagi; (2) Dina tidak bertugas pada jadwal Pagi maupun Malam; (3) Edo bertugas tepat satu urutan setelah Dina dan tidak bertugas Malam. Jadwal apakah yang ditempati Gani?",
            correctText = "Malam",
            distractors = listOf("Pagi", "Siang", "Sore", "Siang atau Sore"),
            explanation = "Fani = Pagi (1). Dina ∈ {Siang (2), Sore (3)}. Karena Edo tepat setelah Dina dan bukan Malam (4), maka Dina wajib = Siang (2) dan Edo = Sore (3). Satu-satunya jadwal tersisa adalah Malam (4) untuk Gani."
        ),
        tiu(
            id = "TIU_079",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Sebuah tim audit berisi 4 orang akan dibentuk dari 3 akuntan (A1, A2, A3) dan 3 analis hukum (H1, H2, H3). Syarat: (1) Tim harus berisi tepat 2 akuntan dan 2 analis hukum; (2) A1 tidak mau satu tim dengan H2; (3) Jika H1 dipilih, maka A3 wajib ikut. Jika H1 dan H2 keduanya terpilih sebagai analis hukum dalam tim, siapakah dua akuntan yang terpilih?",
            correctText = "A2 dan A3",
            distractors = listOf("A1 dan A2", "A1 dan A3", "Hanya A3", "Tidak ada susunan yang memenuhi"),
            explanation = "Karena H2 dipilih, syarat (2) melarang A1 ikut. Jadi dari 3 akuntan {A1, A2, A3}, dua akuntan yang tersisa dan memenuhi syarat (3) adalah A2 dan A3."
        ),
        tiu(
            id = "TIU_080",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya pada deret: 11, 14, 20, 29, 41, 56, ...",
            correctText = "74",
            distractors = listOf("68", "71", "72", "77"),
            explanation = "Selisih antar suku membentuk barisan aritmetika kelipatan 3: +3, +6, +9, +12, +15, berikutnya +18. Jadi 56 + 18 = 74."
        ),
        tiu(
            id = "TIU_081",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan dua angka berikutnya: 2, 6, 12, 20, 30, 42, ..., ...",
            correctText = "56, 72",
            distractors = listOf("54, 68", "56, 70", "58, 74", "52, 66"),
            explanation = "Selisih bertambah genap berurutan: +4, +6, +8, +10, +12, berikutnya +14 (42 + 14 = 56) dan +16 (56 + 16 = 72)."
        ),
        tiu(
            id = "TIU_082",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka yang tepat untuk mengisi bagian kosong: 96, 48, 52, 26, 30, 15, 19, ...",
            correctText = "9,5",
            distractors = listOf("9", "10", "11,5", "15"),
            explanation = "Pola bergantian ÷2 lalu +4: 96 ÷ 2 = 48; 48 + 4 = 52; 52 ÷ 2 = 26; 26 + 4 = 30; 30 ÷ 2 = 15; 15 + 4 = 19; berikutnya 19 ÷ 2 = 9,5."
        ),
        tiu(
            id = "TIU_083",
            subTopic = "Numerik • Deret Huruf",
            prompt = "Tentukan huruf berikutnya dari pola: Z, X, U, Q, L, ...",
            correctText = "F",
            distractors = listOf("E", "G", "H", "I"),
            explanation = "Konversi indeks alfabet: Z(26), X(24), U(21), Q(17), L(12). Selisih mundur: -2, -3, -4, -5, berikutnya -6 → 12 - 6 = 6. Huruf ke-6 adalah F."
        ),
        tiu(
            id = "TIU_084",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya: 3, 4, 7, 11, 18, 29, 47, ...",
            correctText = "76",
            distractors = listOf("65", "72", "74", "81"),
            explanation = "Pola deret Lucas (setiap suku adalah jumlah dua suku sebelumnya): 29 + 47 = 76."
        ),
        tiu(
            id = "TIU_085",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Hasil dari (0,875 × 320) - (15% × 400) adalah...",
            correctText = "220",
            distractors = listOf("180", "200", "240", "260"),
            explanation = "0,875 = 7/8, sehingga 7/8 × 320 = 280. Sedangkan 15% × 400 = 60. Maka 280 - 60 = 220."
        ),
        tiu(
            id = "TIU_086",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Nilai dari (35² - 25²) / 12 adalah...",
            correctText = "50",
            distractors = listOf("25", "40", "60", "100"),
            explanation = "35² - 25² = (35 + 25)(35 - 25) = 60 × 10 = 600. Lalu 600 / 12 = 50."
        ),
        tiu(
            id = "TIU_087",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Jika 2x + 3y = 24 dan x - y = 2, berapakah nilai dari x + y?",
            correctText = "10",
            distractors = listOf("6", "8", "12", "14"),
            explanation = "Dari x - y = 2 diperoleh x = y + 2. Substitusi ke 2(y + 2) + 3y = 24 → 5y + 4 = 24 → 5y = 20 → y = 4, sehingga x = 6. Maka x + y = 6 + 4 = 10."
        ),
        tiu(
            id = "TIU_088",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Hasil dari 1/2 + 1/3 + 1/6 + 2/5 adalah...",
            correctText = "1,4",
            distractors = listOf("1,2", "1,3", "1,5", "1,6"),
            explanation = "1/2 + 1/3 + 1/6 = 3/6 + 2/6 + 1/6 = 6/6 = 1. Ditambah 2/5 = 0,4 sehingga total = 1 + 0,4 = 1,4."
        ),
        tiu(
            id = "TIU_089",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Diketahui A = 33,33% dari 90 (atau 1/3 × 90) dan B = √(900). Manakah hubungan yang benar antara A dan B?",
            correctText = "A = B",
            distractors = listOf(
                "A > B",
                "A < B",
                "A = 2B",
                "Hubungan A dan B tidak dapat ditentukan"
            ),
            explanation = "A = 1/3 × 90 = 30. B = √900 = 30. Maka A = B."
        ),
        tiu(
            id = "TIU_090",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Sebuah mobil memerlukan 12 liter BBM untuk menempuh jarak 150 km. Jika mobil tersebut harus menempuh jarak 225 km dengan kecepatan yang sama, berapa liter BBM yang dibutuhkan?",
            correctText = "18 liter",
            distractors = listOf("15 liter", "16 liter", "20 liter", "24 liter"),
            explanation = "Perbandingan senilai: 12 / 150 = x / 225 → x = 12 × (225 / 150) = 12 × 1,5 = 18 liter."
        ),
        tiu(
            id = "TIU_091",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Diketahui -4 < x < 2 dan 1 < y < 5. Manakah nilai batas yang tepat untuk (x + y)?",
            correctText = "-3 < x + y < 7",
            distractors = listOf(
                "-5 < x + y < 6",
                "-3 < x + y < 6",
                "-4 < x + y < 7",
                "1 < x + y < 7"
            ),
            explanation = "Penjumlahan dua pertidaksamaan searah: batas bawah (-4 + 1 = -3) dan batas atas (2 + 5 = 7), sehingga -3 < x + y < 7."
        ),
        tiu(
            id = "TIU_092",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Dalam sebuah pelatihan, perbandingan jumlah peserta laki-laki dan perempuan adalah 4 : 5. Jika 6 peserta perempuan berhalangan hadir sehingga perbandingannya menjadi 4 : 4 (1 : 1), berapakah jumlah peserta laki-laki?",
            correctText = "24 orang",
            distractors = listOf("18 orang", "20 orang", "28 orang", "30 orang"),
            explanation = "Misal L = 4k dan P = 5k. Setelah 6 perempuan tidak hadir, 4k = 5k - 6 → k = 6. Maka jumlah peserta laki-laki = 4 × 6 = 24 orang."
        ),
        tiu(
            id = "TIU_093",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Sebuah kantor membeli 4 unit laptop dengan harga total setelah PPN 10% sebesar Rp35.200.000. Berapakah harga 1 unit laptop sebelum dikenakan PPN?",
            correctText = "Rp8.000.000",
            distractors = listOf("Rp7.500.000", "Rp7.920.000", "Rp8.200.000", "Rp8.800.000"),
            explanation = "Harga 1 laptop termasuk PPN = 35.200.000 / 4 = Rp8.800.000. Karena 110% × Harga Awal = 8.800.000, maka Harga Awal = 8.800.000 / 1,1 = Rp8.000.000."
        ),
        tiu(
            id = "TIU_094",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Pak Hadi bersepeda dari rumah ke kantor dengan kecepatan 15 km/jam dan kembali pulang melalui rute yang sama dengan kecepatan 10 km/jam. Berapakah kecepatan rata-rata Pak Hadi untuk perjalanan pergi-pulang tersebut?",
            correctText = "12 km/jam",
            distractors = listOf("11,5 km/jam", "12,5 km/jam", "13 km/jam", "14 km/jam"),
            explanation = "Untuk jarak pergi dan pulang yang sama, kecepatan rata-rata harmonik = (2 × v₁ × v₂) / (v₁ + v₂) = (2 × 15 × 10) / (15 + 10) = 300 / 25 = 12 km/jam."
        ),
        tiu(
            id = "TIU_095",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Dari 40 pegawai di sebuah unit kerja, 25 orang mengikuti kelas analisis data, 20 orang mengikuti kelas bahasa Inggris, dan 5 orang tidak mengikuti keduanya. Berapakah banyak pegawai yang mengikuti KEDUA kelas tersebut?",
            correctText = "10 orang",
            distractors = listOf("5 orang", "8 orang", "12 orang", "15 orang"),
            explanation = "Gunakan rumus himpunan: Total = A + B - (A ∩ B) + Luar → 40 = 25 + 20 - x + 5 → 40 = 50 - x → x = 10 orang."
        ),
        tiu(
            id = "TIU_096",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Dua buah lampu lalu lintas menyala bergantian: Lampu A berkedip setiap 18 detik dan Lampu B berkedip setiap 24 detik. Jika keduanya berkedip bersamaan pada pukul 09.00.00, pada pukul berapakah keduanya akan berkedip bersamaan lagi untuk kedua kalinya setelah pukul 09.00.00?",
            correctText = "09.02.24",
            distractors = listOf("09.01.12", "09.01.48", "09.02.00", "09.02.48"),
            explanation = "KPK dari 18 dan 24 adalah 72 detik (1 menit 12 detik). Pertemuan ke-1 setelah 09.00.00 = 09.01.12. Pertemuan ke-2 = 72 × 2 = 144 detik = 2 menit 24 detik → pukul 09.02.24."
        ),
        tiu(
            id = "TIU_097",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Dalam sebuah kotak terdapat 4 bola merah, 5 bola biru, dan 3 bola hijau. Jika diambil 1 bola secara acak, berapakah peluang terambilnya bola BUKAN merah?",
            correctText = "2/3",
            distractors = listOf("1/3", "1/4", "5/12", "3/4"),
            explanation = "Total bola = 4 + 5 + 3 = 12. Jumlah bola bukan merah = 5 + 3 = 8. Peluang = 8 / 12 = 2/3."
        ),
        tiu(
            id = "TIU_098",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Sebuah drum berbentuk tabung memiliki jari-jari alas 7 cm dan tinggi 20 cm (π = 22/7). Berapakah volume air maksimal yang dapat ditampung drum tersebut?",
            correctText = "3.080 cm³",
            distractors = listOf("1.540 cm³", "2.200 cm³", "3.140 cm³", "4.400 cm³"),
            explanation = "Volume tabung = π × r² × t = (22/7) × 7 × 7 × 20 = 22 × 7 × 20 = 154 × 20 = 3.080 cm³."
        ),
        tiu(
            id = "TIU_099",
            subTopic = "Verbal • Analogi",
            prompt = "BENIH : PANEN = LATIHAN : ...",
            correctText = "Prestasi",
            distractors = listOf("Keringat", "Stadion", "Pelatih", "Sepatu"),
            explanation = "Benih yang ditanam dan dirawat akan menghasilkan panen, sebagaimana latihan yang dijalani tekun akan menghasilkan prestasi."
        ),
        tiu(
            id = "TIU_100",
            subTopic = "Verbal • Silogisme",
            prompt = "Semua pelamar yang lolos verifikasi berkas berhak mencetak kartu ujian. Sebagian pemilik kartu ujian memilih lokasi tes di luar kota. Kesimpulan yang PASTI SALAH adalah...",
            correctText = "Tidak ada pemilik kartu ujian yang memilih lokasi tes di luar kota.",
            distractors = listOf(
                "Pelamar yang tidak berhak mencetak kartu ujian tidak lolos verifikasi berkas.",
                "Sebagian pemilik kartu ujian memilih lokasi tes di luar kota.",
                "Semua pelamar yang lolos verifikasi berkas dapat mencetak kartu ujian.",
                "Ada pemilik kartu ujian yang tidak memilih lokasi tes di luar kota."
            ),
            explanation = "Premis kedua menegaskan bahwa SEBAGIAN pemilik kartu ujian memilih lokasi di luar kota, sehingga pernyataan 'Tidak ada pemilik kartu ujian yang memilih lokasi tes di luar kota' bertentangan langsung dengan premis dan pasti salah."
        ),
        tiu(
            id = "TIU_101",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Jika 15% dari P sama dengan 25% dari Q (dengan P, Q > 0), maka perbandingan P : Q adalah...",
            correctText = "5 : 3",
            distractors = listOf("3 : 5", "1 : 2", "4 : 3", "3 : 4"),
            explanation = "0,15 P = 0,25 Q → P / Q = 0,25 / 0,15 = 25 / 15 = 5 / 3. Jadi P : Q = 5 : 3."
        ),
        tiu(
            id = "TIU_102",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Lima mahasiswa magang (P, Q, R, S, T) ditempatkan di lima meja berurutan dari kiri ke kanan (1–5). Meja R berada tepat di tengah (3). Meja P berada di antara meja Q dan R. Meja T berada di paling kanan (5). Di meja nomor berapakah S berada?",
            correctText = "Nomor 4",
            distractors = listOf("Nomor 1", "Nomor 2", "Nomor 3", "Nomor 5"),
            explanation = "R = 3 dan T = 5. Karena P berada di antara Q dan R(3), maka Q dan P harus menempati posisi 1 dan 2 (Q=1, P=2 atau P=2, Q=1). Satu-satunya kursi tersisa adalah nomor 4 yang wajib ditempati oleh S."
        ),
        tiu(
            id = "TIU_103",
            subTopic = "Figural • Analogi Transformasi",
            prompt = "Perhatikan pasangan figural di atas: Persegi besar berisi lingkaran kecil kosong berubah menjadi Lingkaran besar berisi persegi kecil penuh. Jika bangun ketiga adalah Segitiga besar berisi belah ketupat kecil kosong, apakah pasangannya?",
            correctText = "Belah ketupat besar berisi segitiga kecil penuh",
            distractors = listOf(
                "Segitiga besar berisi belah ketupat kecil penuh",
                "Belah ketupat besar berisi segitiga kecil kosong",
                "Persegi besar berisi segitiga kecil penuh",
                "Lingkaran besar berisi belah ketupat kecil penuh"
            ),
            explanation = "Aturan transformasi: (1) Bangun luar dan bangun dalam bertukar ukuran dan posisi (dalam menjadi luar besar, luar menjadi dalam kecil); (2) Bangun dalam yang semula kosong berubah menjadi terisi penuh.",
            figuralKey = "FIG_ANALOGY_9"
        ),
        tiu(
            id = "TIU_104",
            subTopic = "Figural • Ketidaksamaan Garis",
            prompt = "Amati kelima bangun berlabel (1) sampai (5) pada diagram di atas. Empat bangun terbagi oleh garis simetri menjadi dua bagian sama luas, sedangkan SATU bangun dibagi secara tidak simetris (tidak sama luas). Bangun nomor berapakah yang berbeda?",
            correctText = "Bangun (3)",
            distractors = listOf("Bangun (1)", "Bangun (2)", "Bangun (4)", "Bangun (5)"),
            explanation = "Bangun (1), (2), (4), dan (5) dibelah oleh garis tepat melalui titik pusat simetri sehingga terbagi menjadi dua bagian sama besar. Hanya Bangun (3) yang garis pembelanya bergeser menjauh dari pusat sehingga kedua bagian tidak sama luas.",
            figuralKey = "FIG_ODD_10"
        ),
        tiu(
            id = "TIU_105",
            subTopic = "Figural • Pencerminan Horizontal",
            prompt = "Bangun pada kotak atas dicerminkan terhadap sumbu cermin horizontal (garis mendatar putus-putus) ke kotak bawah. Manakah posisi anak panah dan lingkaran kecil pada hasil pencerminannya?",
            correctText = "Anak panah mengarah ke kanan bawah dengan lingkaran kecil di sisi kiri bawah",
            distractors = listOf(
                "Anak panah mengarah ke kanan atas dengan lingkaran kecil di sisi kiri atas",
                "Anak panah mengarah ke kiri bawah dengan lingkaran kecil di sisi kanan bawah",
                "Anak panah mengarah ke kiri atas dengan lingkaran kecil di sisi kanan atas",
                "Anak panah tegak lurus ke bawah dengan lingkaran di tengah"
            ),
            explanation = "Pencerminan terhadap sumbu horizontal membalik arah atas ↔ bawah namun mempertahankan posisi kiri ↔ kanan. Panah yang semula mengarah ke kanan atas berubah ke kanan bawah, dan lingkaran kecil yang semula di kiri atas berpindah ke kiri bawah.",
            figuralKey = "FIG_MIRROR_11"
        ),
        tiu(
            id = "TIU_106",
            subTopic = "Verbal • Analogi",
            prompt = "BAROMETER : TEKANAN UDARA = ANEMOMETER : ...",
            correctText = "Kecepatan angin",
            distractors = listOf("Curah hujan", "Kelembapan udara", "Suhu permukaan", "Intensitas cahaya"),
            explanation = "Barometer adalah alat ukur tekanan udara, sebagaimana anemometer adalah alat ukur kecepatan angin."
        ),
        tiu(
            id = "TIU_107",
            subTopic = "Verbal • Analogi",
            prompt = "HAKIM : PALU = DOKTER BEDAH : ...",
            correctText = "Skalpel",
            distractors = listOf("Apotek", "Resep", "Ambulans", "Pasien"),
            explanation = "Palu adalah instrumen khas yang digunakan hakim dalam persidangan, sebagaimana skalpel (pisau bedah) adalah instrumen khas dokter bedah saat operasi."
        ),
        tiu(
            id = "TIU_108",
            subTopic = "Verbal • Analogi",
            prompt = "SENAPAN : PELURU = BUSUR : ...",
            correctText = "Anak panah",
            distractors = listOf("Tali", "Sasaran", "Perisai", "Busa"),
            explanation = "Senapan melontarkan peluru ke sasaran, sebagaimana busur melontarkan anak panah."
        ),
        tiu(
            id = "TIU_109",
            subTopic = "Verbal • Analogi",
            prompt = "GUNDUL : RAMBUT = BUGIL : ...",
            correctText = "Pakaian",
            distractors = listOf("Kulit", "Topi", "Sepatu", "Cermin"),
            explanation = "Hubungan ketiadaan: gundul berarti tidak memiliki rambut, sebagaimana bugil berarti tidak mengenakan pakaian."
        ),
        tiu(
            id = "TIU_110",
            subTopic = "Verbal • Silogisme",
            prompt = "Semua peserta seleksi yang hadir terlambat tidak diizinkan masuk ruang ujian. Riko adalah peserta seleksi yang diizinkan masuk ruang ujian. Kesimpulan yang paling tepat adalah...",
            correctText = "Riko tidak hadir terlambat.",
            distractors = listOf(
                "Riko datang paling awal di antara seluruh peserta.",
                "Semua peserta selain Riko hadir terlambat.",
                "Riko bukan peserta seleksi yang terdaftar.",
                "Sebagian peserta yang tidak terlambat ditolak masuk."
            ),
            explanation = "Modus tollens: Jika Terlambat (P) → Tidak diizinkan masuk (Q). Fakta: Riko diizinkan masuk (¬Q). Maka kesimpulan sah: Riko tidak terlambat (¬P)."
        ),
        tiu(
            id = "TIU_111",
            subTopic = "Verbal • Silogisme",
            prompt = "Jika hujan turun deras sepanjang pagi, maka acara upacara bendera dipindahkan ke aula gedung. Hari ini acara upacara bendera dilaksanakan di lapangan terbuka (tidak dipindahkan ke aula). Kesimpulan yang sah adalah...",
            correctText = "Hujan tidak turun deras sepanjang pagi.",
            distractors = listOf(
                "Hujan turun deras sepanjang pagi tetapi peserta memakai jas hujan.",
                "Aula gedung sedang mengalami perbaikan mendadak.",
                "Hari ini bukan jadwal pelaksanaan upacara bendera.",
                "Besok hujan pasti akan turun deras sepanjang pagi."
            ),
            explanation = "Kontraposisi dari (P → Q) adalah (¬Q → ¬P). Karena acara tidak dipindahkan ke aula (¬Q), maka hujan tidak turun deras sepanjang pagi (¬P)."
        ),
        tiu(
            id = "TIU_112",
            subTopic = "Verbal • Silogisme",
            prompt = "Semua arsip digital instansi harus diberi cadangan (backup) mingguan. Beberapa dokumen kontrak kerja sama merupakan arsip digital instansi. Kesimpulan yang tepat adalah...",
            correctText = "Beberapa dokumen kontrak kerja sama harus diberi cadangan (backup) mingguan.",
            distractors = listOf(
                "Semua dokumen kontrak kerja sama adalah arsip digital instansi.",
                "Tidak ada dokumen kontrak kerja sama yang perlu dicadangkan.",
                "Hanya dokumen kontrak kerja sama yang menjadi arsip digital.",
                "Semua yang diberi cadangan mingguan adalah dokumen kontrak."
            ),
            explanation = "Dari 'Semua A adalah B' dan 'Beberapa C adalah A', kesimpulan silogisme kategoris yang sah adalah 'Beberapa C adalah B' (Beberapa dokumen kontrak kerja sama harus diberi cadangan mingguan)."
        ),
        tiu(
            id = "TIU_113",
            subTopic = "Verbal • Silogisme",
            prompt = "Setiap pegawai yang mengikuti pelatihan analisis data mendapatkan sertifikat kompetensi atau tunjangan buku. Ardi mengikuti pelatihan analisis data, namun ia tidak mendapatkan tunjangan buku. Kesimpulan yang sah adalah...",
            correctText = "Ardi mendapatkan sertifikat kompetensi.",
            distractors = listOf(
                "Ardi mengundurkan diri sebelum pelatihan selesai.",
                "Ardi tidak mendapatkan sertifikat kompetensi maupun tunjangan buku.",
                "Semua peserta pelatihan tidak mendapatkan tunjangan buku.",
                "Ardi harus mengulang pelatihan pada periode berikutnya."
            ),
            explanation = "Silogisme disjungtif: P → (Q ∨ R). Karena P terjadi (Ardi ikut pelatihan) maka (Q ∨ R) benar. Karena ¬R (tidak dapat tunjangan buku), maka Q wajib benar (Ardi mendapatkan sertifikat kompetensi)."
        ),
        tiu(
            id = "TIU_114",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Lima gedung perkantoran (A, B, C, D, E) berdiri berjajar dari barat (nomor 1) ke timur (nomor 5). Diketahui: (1) Gedung C terletak di ujung paling timur (5); (2) Gedung A tepat di sebelah barat gedung B; (3) Gedung D tidak berada di nomor 1 dan tidak bersebelahan dengan C; (4) Gedung E terletak tepat di antara D dan C. Gedung apakah yang menempati nomor 2?",
            correctText = "Gedung B",
            distractors = listOf("Gedung A", "Gedung D", "Gedung E", "Gedung C"),
            explanation = "C = 5. Karena E tepat di antara D dan C(5), maka D = 3 dan E = 4 (memenuhi syarat D ≠ 1 dan D tidak bersebelahan dengan C). Sisa posisi 1 dan 2 ditempati oleh A dan B dengan A tepat di barat B → A = 1, B = 2. Jadi nomor 2 adalah Gedung B."
        ),
        tiu(
            id = "TIU_115",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Empat narasumber seminar (K, L, M, N) berasal dari empat kota berbeda (Bandung, Medan, Surabaya, Makassar) dan membawakan empat topik berbeda (Hukum, Ekonomi, Pendidikan, Kesehatan). Diketahui: (1) Narasumber dari Medan membawakan topik Kesehatan; (2) K berasal dari Surabaya dan tidak membawakan topik Ekonomi; (3) L membawakan topik Pendidikan dan tidak berasal dari Makassar; (4) N bukan berasal dari Medan. Dari kota manakah dan topik apakah yang dibawakan oleh N?",
            correctText = "Makassar dan Ekonomi",
            distractors = listOf(
                "Bandung dan Pendidikan",
                "Surabaya dan Hukum",
                "Makassar dan Hukum",
                "Bandung dan Ekonomi"
            ),
            explanation = "K = Surabaya, N ≠ Medan, dan L membawakan Pendidikan (sehingga L ≠ Medan). Maka M wajib berasal dari Medan dan membawakan Kesehatan. Karena L ≠ Makassar dan kota tersisa {Bandung, Makassar}, maka L = Bandung (Pendidikan) dan N = Makassar. Sisa topik {Hukum, Ekonomi}: K tidak membawakan Ekonomi sehingga K = Hukum dan N = Ekonomi."
        ),
        tiu(
            id = "TIU_116",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Lima divisi (Keuangan, SDM, Hukum, TI, Humas) mendapat jadwal rapat evaluasi masing-masing satu hari dari Senin hingga Jumat. Diketahui: (1) Divisi TI rapat tepat dua hari setelah Divisi Keuangan; (2) Divisi Humas rapat tepat satu hari sebelum Divisi SDM; (3) Divisi Hukum mendapat jadwal hari Selasa. Divisi apakah yang dijadwalkan rapat pada hari Kamis?",
            correctText = "Divisi Humas",
            distractors = listOf("Divisi Keuangan", "Divisi SDM", "Divisi TI", "Divisi Hukum"),
            explanation = "Hukum = Selasa (hari 2). Pasangan (Keuangan, TI) berselisih +2 hari dari sisa {1, 3, 4, 5} adalah (1, 3) atau (3, 5). Jika (3, 5), sisa hari {1, 4} tidak berurutan untuk (Humas, SDM). Maka wajib Keuangan = Senin (1) dan TI = Rabu (3), menyisakan Kamis (4) dan Jumat (5) untuk Humas (Kamis) dan SDM (Jumat)."
        ),
        tiu(
            id = "TIU_117",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Lima pelamar (Raka, Sinta, Tono, Udin, Vina) diukur tinggi badannya tanpa ada yang sama tinggi. Diketahui: (1) Raka lebih tinggi daripada Tono, tetapi lebih pendek daripada Vina; (2) Udin lebih tinggi daripada Vina; (3) Sinta lebih pendek daripada Tono. Siapakah pelamar dengan tinggi badan tepat di urutan ketiga (paling tengah)?",
            correctText = "Raka",
            distractors = listOf("Sinta", "Tono", "Udin", "Vina"),
            explanation = "Urutan dari tertinggi ke terpendek: Udin > Vina > Raka > Tono > Sinta. Posisi tepat di tengah (urutan ke-3) adalah Raka."
        ),
        tiu(
            id = "TIU_118",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya pada deret: 5, 7, 11, 19, 35, 67, ...",
            correctText = "131",
            distractors = listOf("99", "115", "129", "134"),
            explanation = "Selisih tiap suku berlipat dua: +2, +4, +8, +16, +32, berikutnya +64. Maka 67 + 64 = 131."
        ),
        tiu(
            id = "TIU_119",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya pada pola: 144, 121, 100, 81, 64, ...",
            correctText = "49",
            distractors = listOf("36", "48", "50", "52"),
            explanation = "Barisan bilangan kuadrat menurun: 12², 11², 10², 9², 8², berikutnya 7² = 49."
        ),
        tiu(
            id = "TIU_120",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka yang tepat untuk melanjutkan deret dua larik: 3, 10, 6, 15, 12, 20, 24, ...",
            correctText = "25",
            distractors = listOf("28", "30", "36", "48"),
            explanation = "Larik ganjil: 3, 6, 12, 24 (dikali 2). Larik genap: 10, 15, 20, berikutnya +5 → 20 + 5 = 25."
        ),
        tiu(
            id = "TIU_121",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan suku selanjutnya: 4, 5, 9, 14, 23, 37, ...",
            correctText = "60",
            distractors = listOf("51", "56", "59", "64"),
            explanation = "Pola penjumlahan dua suku sebelumnya (Fibonacci): 4 + 5 = 9; 5 + 9 = 14; 9 + 14 = 23; 14 + 23 = 37; berikutnya 23 + 37 = 60."
        ),
        tiu(
            id = "TIU_122",
            subTopic = "Numerik • Deret Huruf",
            prompt = "Tentukan huruf berikutnya pada pola: A, D, H, M, S, ...",
            correctText = "Z",
            distractors = listOf("W", "X", "Y", "V"),
            explanation = "Konversi urutan alfabet: A(1), D(4), H(8), M(13), S(19). Selisih bertambah +3, +4, +5, +6, berikutnya +7 → 19 + 7 = 26. Huruf ke-26 adalah Z."
        ),
        tiu(
            id = "TIU_123",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya: 1, 4, 3, 12, 11, 44, 43, ...",
            correctText = "172",
            distractors = listOf("86", "129", "168", "176"),
            explanation = "Pola bergantian ×4 lalu -1: 1×4=4, 4-1=3, 3×4=12, 12-1=11, 11×4=44, 44-1=43, berikutnya 43 × 4 = 172."
        ),
        tiu(
            id = "TIU_124",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Hasil dari (2,25 × 80) + (3/4 × 120) adalah...",
            correctText = "270",
            distractors = listOf("240", "250", "260", "280"),
            explanation = "2,25 = 9/4, maka 9/4 × 80 = 180. Sedangkan 3/4 × 120 = 90. Total = 180 + 90 = 270."
        ),
        tiu(
            id = "TIU_125",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Nilai dari √(16² + 12²) + (25% × 80) adalah...",
            correctText = "40",
            distractors = listOf("32", "36", "44", "48"),
            explanation = "Triple Pythagoras 12-16-20: √(256 + 144) = √400 = 20. Ditambah 25% × 80 = 20, sehingga 20 + 20 = 40."
        ),
        tiu(
            id = "TIU_126",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Nilai dari (48² - 32²) / (48 + 32) adalah...",
            correctText = "16",
            distractors = listOf("8", "12", "20", "24"),
            explanation = "Gunakan identitas selisih kuadrat a² - b² = (a + b)(a - b). Maka (48 + 32)(48 - 32) / (48 + 32) = 48 - 32 = 16."
        ),
        tiu(
            id = "TIU_127",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Jika 3a - 2b = 14 dan a + b = 8, berapakah nilai dari a × b?",
            correctText = "12",
            distractors = listOf("8", "10", "15", "16"),
            explanation = "Dari a + b = 8 diperoleh b = 8 - a. Substitusi ke 3a - 2(8 - a) = 14 → 5a - 16 = 14 → 5a = 30 → a = 6, sehingga b = 2. Maka a × b = 6 × 2 = 12."
        ),
        tiu(
            id = "TIU_128",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Diketahui X = 40% dari 125 dan Y = 5/8 dari 88. Hubungan yang benar antara X dan Y adalah...",
            correctText = "X < Y",
            distractors = listOf(
                "X > Y",
                "X = Y",
                "X = 2Y",
                "Hubungan X dan Y tidak dapat ditentukan"
            ),
            explanation = "X = 0,4 × 125 = 50. Y = 5/8 × 88 = 5 × 11 = 55. Karena 50 < 55, maka X < Y."
        ),
        tiu(
            id = "TIU_129",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Jika P = 2⁵ + 3³ dan Q = 4³ - 5, manakah pernyataan yang benar?",
            correctText = "P = Q",
            distractors = listOf(
                "P > Q",
                "P < Q",
                "P = Q + 2",
                "Hubungan P dan Q tidak dapat ditentukan"
            ),
            explanation = "P = 32 + 27 = 59. Q = 64 - 5 = 59. Maka P = Q."
        ),
        tiu(
            id = "TIU_130",
            subTopic = "Numerik • Perbandingan Berbalik Nilai",
            prompt = "Suatu proyek renovasi kantor ditargetkan selesai dalam 24 hari oleh 15 pekerja. Setelah dikerjakan selama 8 hari, proyek terpaksa dihentikan selama 4 hari karena cuaca ekstrem. Agar proyek tetap selesai tepat waktu, berapa orang pekerja tambahan yang diperlukan?",
            correctText = "5 orang",
            distractors = listOf("3 orang", "4 orang", "6 orang", "8 orang"),
            explanation = "Sisa waktu normal = 24 - 8 = 16 hari (beban kerja sisa = 15 × 16 = 240 orang-hari). Setelah libur 4 hari, sisa waktu tinggal 16 - 4 = 12 hari. Total pekerja dibutuhkan = 240 / 12 = 20 orang. Tambahan pekerja = 20 - 15 = 5 orang."
        ),
        tiu(
            id = "TIU_131",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Harga sepasang sepatu olahraga setelah mendapatkan diskon sebesar 20% adalah Rp240.000. Berapakah harga awal sepatu tersebut sebelum diskon?",
            correctText = "Rp300.000",
            distractors = listOf("Rp280.000", "Rp288.000", "Rp310.000", "Rp320.000"),
            explanation = "Setelah diskon 20%, harga bayar = 80% dari harga awal. Maka Harga Awal = 240.000 / 0,80 = Rp300.000."
        ),
        tiu(
            id = "TIU_132",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Saat ini umur seorang ayah adalah 3 kali umur anaknya. Empat tahun yang lalu, jumlah umur keduanya adalah 40 tahun. Berapakah umur anak 5 tahun yang akan datang?",
            correctText = "17 tahun",
            distractors = listOf("12 tahun", "15 tahun", "19 tahun", "21 tahun"),
            explanation = "Misal A = 3K. Empat tahun lalu: (A - 4) + (K - 4) = 40 → A + K = 48 → 3K + K = 48 → 4K = 48 → K = 12 tahun. Jadi umur anak 5 tahun lagi = 12 + 5 = 17 tahun."
        ),
        tiu(
            id = "TIU_133",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Nilai rata-rata ujian 8 peserta pelatihan adalah 75. Setelah nilai 2 peserta susulan digabungkan, nilai rata-ratanya meningkat menjadi 78. Berapakah rata-rata nilai dari 2 peserta susulan tersebut?",
            correctText = "90",
            distractors = listOf("84", "86", "88", "92"),
            explanation = "Total nilai 8 orang = 8 × 75 = 600. Total nilai 10 orang = 10 × 78 = 780. Jumlah nilai 2 peserta susulan = 780 - 600 = 180, sehingga rata-ratanya = 180 / 2 = 90."
        ),
        tiu(
            id = "TIU_134",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Mobil dinas A berangkat dari kota P ke kota Q pukul 08.00 dengan kecepatan rata-rata 60 km/jam. Pukul 08.30, mobil dinas B menyusul dari kota P melalui rute yang sama dengan kecepatan 80 km/jam. Pada pukul berapakah mobil B menyusul mobil A?",
            correctText = "10.00",
            distractors = listOf("09.30", "09.45", "10.15", "10.30"),
            explanation = "Dalam 0,5 jam (08.00–08.30), mobil A sudah menempuh jarak 60 × 0,5 = 30 km. Selisih kecepatan = 80 - 60 = 20 km/jam. Waktu menyusul = 30 / 20 = 1,5 jam setelah pukul 08.30, yaitu pukul 10.00."
        ),
        tiu(
            id = "TIU_135",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Dari 6 kandidat pegawai teladan, akan dipilih 2 orang secara khusus untuk menjabat sebagai Ketua Tim dan Sekretaris Tim. Ada berapa banyak susunan pasangan Ketua dan Sekretaris yang mungkin terbentuk?",
            correctText = "30 susunan",
            distractors = listOf("12 susunan", "15 susunan", "24 susunan", "36 susunan"),
            explanation = "Karena jabatan Ketua dan Sekretaris berbeda (urutan diperhatikan), gunakan permutasi P(6, 2) = 6 × 5 = 30 susunan."
        ),
        tiu(
            id = "TIU_136",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Sebuah taman kantor berbentuk persegi panjang memiliki luas 120 m² dengan perbandingan panjang dan lebar adalah 6 : 5. Berapakah keliling taman tersebut?",
            correctText = "44 meter",
            distractors = listOf("38 meter", "40 meter", "48 meter", "52 meter"),
            explanation = "Misalkan p = 6k dan l = 5k. Luas = 6k × 5k = 30k² = 120 → k² = 4 → k = 2. Maka p = 12 m dan l = 10 m. Keliling = 2 × (12 + 10) = 44 meter."
        ),
        tiu(
            id = "TIU_137",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Pompa A dapat mengisi penuh bak penampung air dalam waktu 4 jam, sedangkan Pompa B dapat mengisi penuh bak yang sama dalam waktu 12 jam. Jika kedua pompa dinyalakan bersamaan, berapa lama waktu yang dibutuhkan hingga bak terisi penuh?",
            correctText = "3 jam",
            distractors = listOf("2 jam", "2,5 jam", "4 jam", "8 jam"),
            explanation = "Laju gabungan = 1/4 + 1/12 = 3/12 + 1/12 = 4/12 = 1/3 bak per jam. Waktu pengisian penuh = 1 / (1/3) = 3 jam."
        ),
        tiu(
            id = "TIU_138",
            subTopic = "Figural • Deret Poligon & Titik",
            prompt = "Perhatikan deret gambar di atas: Kotak 1 berisi segitiga (3 sisi) dengan 1 titik; Kotak 2 berisi segiempat (4 sisi) dengan 2 titik; Kotak 3 berisi segilima (5 sisi) dengan 3 titik. Gambar apakah yang tepat mengisi kotak tanda tanya (?)?",
            correctText = "Segienam beraturan (6 sisi) dengan 4 titik di dalamnya",
            distractors = listOf(
                "Segilima beraturan (5 sisi) dengan 4 titik di dalamnya",
                "Segienam beraturan (6 sisi) dengan 6 titik di dalamnya",
                "Segitujuh beraturan (7 sisi) dengan 5 titik di dalamnya",
                "Lingkaran penuh dengan 4 titik di dalamnya"
            ),
            explanation = "Setiap langkah ke kanan, jumlah sisi poligon bertambah 1 (3 → 4 → 5 → 6 sisi) dan jumlah titik di dalamnya juga bertambah 1 (1 → 2 → 3 → 4 titik).",
            figuralKey = "FIG_SERIES_12"
        ),
        tiu(
            id = "TIU_139",
            subTopic = "Figural • Analogi Rotasi & Isi",
            prompt = "Amati pasangan figural di atas: Panah penuh menghadap ke atas dengan bintang kecil di kiri berubah menjadi Panah outline (kosong) berputar 90° searah jarum jam (ke kanan) dengan bintang kecil di atas. Jika bentuk ketiga adalah Huruf L penuh menghadap kanan-bawah dengan lingkaran kecil di sisi atas, manakah pasangannya?",
            correctText = "Huruf L outline (kosong) berputar 90° searah jarum jam menghadap kiri-bawah dengan lingkaran kecil di sisi kanan",
            distractors = listOf(
                "Huruf L penuh berputar 90° berlawanan arah jarum jam dengan lingkaran kecil di kiri",
                "Huruf L outline menghadap kanan-atas dengan lingkaran kecil di sisi bawah",
                "Huruf L penuh tetap menghadap kanan-bawah dengan lingkaran kecil di kanan",
                "Huruf L outline berputar 180° menghadap kiri-atas dengan lingkaran kecil di atas"
            ),
            explanation = "Aturan transformasi: (1) Seluruh elemen berotasi 90° searah jarum jam (atas → kanan, kanan-bawah → kiri-bawah); (2) Bangun utama berubah dari terisi penuh menjadi outline kosong.",
            figuralKey = "FIG_ANALOGY_13"
        ),
        tiu(
            id = "TIU_140",
            subTopic = "Figural • Ketidaksamaan Elemen Luar",
            prompt = "Perhatikan kelima gambar bernomor (1) sampai (5) di atas. Empat gambar memiliki kesamaan hubungan antara jumlah sisi bangun di tengah dan jumlah titik di luar bangun, sedangkan SATU gambar tidak memenuhi pola tersebut. Gambar nomor berapakah yang berbeda?",
            correctText = "Gambar (4)",
            distractors = listOf("Gambar (1)", "Gambar (2)", "Gambar (3)", "Gambar (5)"),
            explanation = "Pada Gambar (1) segitiga + 3 titik, (2) persegi + 4 titik, (3) segilima + 5 titik, dan (5) segienam + 6 titik (jumlah sisi = jumlah titik). Hanya Gambar (4) yang berisi segitiga (3 sisi) namun dikelilingi 4 titik.",
            figuralKey = "FIG_ODD_14"
        ),
        tiu(
            id = "TIU_141",
            subTopic = "Verbal • Analogi",
            prompt = "DERMATOLOGI : KULIT = OFTALMOLOGI : ...",
            correctText = "Mata",
            distractors = listOf("Telinga", "Ginjal", "Lambung", "Tulang"),
            explanation = "Dermatologi adalah cabang ilmu kedokteran yang mempelajari kesehatan dan penyakit kulit, sebagaimana oftalmologi mempelajari organ mata."
        ),
        tiu(
            id = "TIU_142",
            subTopic = "Verbal • Analogi",
            prompt = "DAUN : KLOROFIL = DARAH : ...",
            correctText = "Hemoglobin",
            distractors = listOf("Oksigen", "Pembuluh", "Tulang", "Kulit"),
            explanation = "Klorofil merupakan pigmen zat warna hijau khas pada daun, sebagaimana hemoglobin merupakan pigmen protein pengikat oksigen pemberi warna merah pada darah."
        ),
        tiu(
            id = "TIU_143",
            subTopic = "Verbal • Analogi",
            prompt = "SURAM : CERIA = KIKIR : ...",
            correctText = "Dermawan",
            distractors = listOf("Hemat", "Tamak", "Miskin", "Tenang"),
            explanation = "Hubungan antonim (lawan kata): suram berlawanan dengan ceria, sebagaimana kikir (pelit) berlawanan dengan dermawan."
        ),
        tiu(
            id = "TIU_144",
            subTopic = "Verbal • Analogi",
            prompt = "OBAT : APOTEKER = BUKU : ...",
            correctText = "Pustakawan",
            distractors = listOf("Penulis", "Percetakan", "Pembaca", "Penerbit"),
            explanation = "Apoteker adalah profesi yang mengelola dan melayani penyimpanan/penyerahan obat, sebagaimana pustakawan mengelola dan melayani peminjaman buku di perpustakaan."
        ),
        tiu(
            id = "TIU_145",
            subTopic = "Verbal • Silogisme",
            prompt = "Semua peserta diklat kepemimpinan wajib menyerahkan laporan proyek perubahan. Sebagian pegawai negeri golongan III merupakan peserta diklat kepemimpinan. Kesimpulan yang paling tepat adalah...",
            correctText = "Sebagian pegawai negeri golongan III wajib menyerahkan laporan proyek perubahan.",
            distractors = listOf(
                "Semua pegawai negeri golongan III wajib menyerahkan laporan proyek perubahan.",
                "Tidak ada pegawai negeri golongan III yang menjadi peserta diklat.",
                "Semua yang menyerahkan laporan proyek perubahan adalah pegawai negeri golongan III.",
                "Pegawai negeri selain golongan III tidak boleh mengikuti diklat kepemimpinan."
            ),
            explanation = "Silogisme kategoris: 'Semua A adalah B' dan 'Sebagian C adalah A' menghasilkan kesimpulan sah 'Sebagian C adalah B'."
        ),
        tiu(
            id = "TIU_146",
            subTopic = "Verbal • Silogisme",
            prompt = "Jika server pusat mengalami gangguan koneksi, maka seluruh loket pelayanan beralih ke pencatatan manual. Hari ini seluruh loket pelayanan beroperasi secara otomatis tanpa pencatatan manual. Kesimpulan yang sah adalah...",
            correctText = "Server pusat tidak mengalami gangguan koneksi.",
            distractors = listOf(
                "Server pusat mengalami gangguan koneksi namun teknisi memperbaikinya nanti malam.",
                "Sebagian loket pelayanan tetap mencatat secara manual.",
                "Seluruh loket pelayanan ditutup sementara hari ini.",
                "Koneksi internet kantor hanya berfungsi di ruang pimpinan."
            ),
            explanation = "Modus tollens: (P → Q) dengan fakta (¬Q) menghasilkan kesimpulan pasti (¬P): server pusat tidak mengalami gangguan koneksi."
        ),
        tiu(
            id = "TIU_147",
            subTopic = "Verbal • Silogisme",
            prompt = "Semua dokumen rahasia negara disimpan di dalam lemari besi terkunci. Tidak satu pun brosur layanan publik disimpan di dalam lemari besi terkunci. Kesimpulan yang tepat adalah...",
            correctText = "Tidak satu pun brosur layanan publik yang merupakan dokumen rahasia negara.",
            distractors = listOf(
                "Semua yang disimpan di dalam lemari besi adalah brosur layanan publik.",
                "Sebagian brosur layanan publik adalah dokumen rahasia negara.",
                "Semua dokumen rahasia negara boleh diletakkan di meja lobi.",
                "Sebagian dokumen non-rahasia wajib disimpan di lemari besi."
            ),
            explanation = "Karena himpunan dokumen rahasia seluruhnya berada di dalam lemari besi, sedangkan brosur layanan publik seluruhnya di luar lemari besi, maka kedua himpunan tersebut saling lepas (tidak beririsan)."
        ),
        tiu(
            id = "TIU_148",
            subTopic = "Verbal • Silogisme",
            prompt = "Jika proposal proyek lolos uji kelayakan teknis, maka anggaran tahap pertama dicairkan. Jika anggaran tahap pertama dicairkan, maka pembangunan jembatan desa dimulai. Pada kenyataannya, hingga bulan ini pembangunan jembatan desa belum dimulai. Kesimpulan yang sah adalah...",
            correctText = "Proposal proyek tidak lolos uji kelayakan teknis.",
            distractors = listOf(
                "Anggaran tahap pertama sudah dicairkan namun proyek ditunda.",
                "Proposal proyek lolos uji kelayakan teknis tanpa pencairan anggaran.",
                "Pembangunan jembatan desa akan dimulai bulan depan.",
                "Sebagian proyek jembatan desa dikerjakan tanpa uji kelayakan."
            ),
            explanation = "Silogisme hipotetis berantai: P → Q dan Q → R menghasilkan P → R. Dengan fakta ¬R (pembangunan belum dimulai), melalui modus tollens diperoleh ¬P (proposal proyek tidak lolos uji kelayakan teknis)."
        ),
        tiu(
            id = "TIU_149",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Enam kepala bidang (A, B, C, D, E, F) duduk mengelilingi sebuah meja rapat bundar berkapasitas enam kursi yang berjarak sama. Diketahui: (1) A duduk berhadapan langsung dengan D; (2) B duduk tepat di sebelah A; (3) C duduk berhadapan langsung dengan B; (4) E tidak duduk bersebelahan dengan A. Siapakah yang duduk berhadapan langsung dengan E?",
            correctText = "F",
            distractors = listOf("A", "B", "C", "D"),
            explanation = "Tempatkan posisi kursi melingkar 1 sampai 6: misal A = 1, sehingga D = 4 (berhadapan). Karena B di sebelah A dan C berhadapan dengan B, maka pasangan (B, C) menempati (2, 5) atau (6, 3). Pada kedua konfigurasi tersebut, satu dari dua kursi yang bersebelahan dengan A(1) diisi oleh B, dan satu kursi lainnya di sebelah A diisi oleh kandidat yang tersisa selain E (karena E tidak boleh bersebelahan dengan A), sehingga kursi sebelah A yang bukan B ditempati F, dan kursi yang berhadapan dengannya ditempati E. Jadi E pasti berhadapan langsung dengan F."
        ),
        tiu(
            id = "TIU_150",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Empat perawat (Lia, Mia, Nia, Ria) mendapat jadwal piket jaga masing-masing satu hari dari Senin hingga Kamis. Diketahui: (1) Ria bertugas pada hari Kamis; (2) Lia tidak bertugas pada hari Senin maupun Kamis; (3) Nia bertugas tepat satu hari sebelum Mia. Siapakah yang bertugas pada hari Senin?",
            correctText = "Nia",
            distractors = listOf("Lia", "Mia", "Ria", "Nia atau Lia"),
            explanation = "Ria = Kamis (hari 4). Hari tersisa adalah Senin (1), Selasa (2), dan Rabu (3). Pasangan berurutan (Nia, Mia) hanya mungkin menempati (Senin, Selasa) atau (Selasa, Rabu). Jika Nia=Selasa dan Mia=Rabu, maka Lia harus menempati Senin — melanggar syarat (2). Maka wajib Nia = Senin, Mia = Selasa, dan Lia = Rabu."
        ),
        tiu(
            id = "TIU_151",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Lima peserta seleksi (Aldi, Bimo, Cici, Dewi, Eka) meraih nilai ujian yang semuanya berbeda. Diketahui: (1) Nilai Cici lebih tinggi daripada Aldi, namun lebih rendah daripada Dewi; (2) Nilai Bimo lebih tinggi daripada Eka; (3) Nilai Eka lebih tinggi daripada Dewi. Siapakah peraih nilai tertinggi kedua?",
            correctText = "Eka",
            distractors = listOf("Aldi", "Bimo", "Cici", "Dewi"),
            explanation = "Dari (1): Dewi > Cici > Aldi. Dari (2) dan (3): Bimo > Eka > Dewi. Gabungan urutan dari tertinggi ke terendah adalah: Bimo > Eka > Dewi > Cici > Aldi. Jadi nilai tertinggi kedua diraih oleh Eka."
        ),
        tiu(
            id = "TIU_152",
            subTopic = "Verbal • Penalaran Analitis",
            prompt = "Dari lima kota wisata (P, Q, R, S, T), sebuah tim survei pariwisata akan memilih tepat 3 kota untuk dikunjungi dengan ketentuan: (1) Jika kota P dikunjungi, maka kota Q wajib dikunjungi; (2) Kota Q dan kota R tidak dapat dikunjungi dalam perjalanan yang sama; (3) Jika kota S dikunjungi, maka kota T wajib dikunjungi. Jika kota P pasti masuk daftar kunjungan, dua kota lainnya yang PASTI terpilih agar tepat 3 kota adalah...",
            correctText = "Kota Q dan Kota T",
            distractors = listOf(
                "Kota Q dan Kota R",
                "Kota Q dan Kota S",
                "Kota R dan Kota T",
                "Kota S dan Kota T"
            ),
            explanation = "Karena P dikunjungi, syarat (1) mewajibkan Q ikut dikunjungi (sudah 2 kota: P dan Q). Karena Q dikunjungi, syarat (2) melarang R ikut. Tersisa kandidat {S, T} untuk 1 tempat terakhir. Jika S dipilih, syarat (3) memaksa T ikut terpilih (menjadi 4 kota, tidak boleh). Oleh karena itu S tidak dipilih, dan 1 tempat terakhir wajib diisi oleh T. Jadi tiga kota tersebut pasti {P, Q, T}."
        ),
        tiu(
            id = "TIU_153",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya pada pola deret: 2, 5, 11, 23, 47, ...",
            correctText = "95",
            distractors = listOf("71", "83", "94", "96"),
            explanation = "Pola (×2 + 1) atau selisih berlipat dua (+3, +6, +12, +24, berikutnya +48): 47 × 2 + 1 = 95."
        ),
        tiu(
            id = "TIU_154",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka selanjutnya pada deret: 1, 8, 27, 64, 125, ...",
            correctText = "216",
            distractors = listOf("169", "196", "225", "256"),
            explanation = "Deret bilangan pangkat tiga (kubik): 1³, 2³, 3³, 4³, 5³, berikutnya 6³ = 216."
        ),
        tiu(
            id = "TIU_155",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka berikutnya: 100, 95, 85, 70, 50, ...",
            correctText = "25",
            distractors = listOf("20", "30", "35", "40"),
            explanation = "Pola pengurangan kelipatan 5: -5, -10, -15, -20, berikutnya -25. Maka 50 - 25 = 25."
        ),
        tiu(
            id = "TIU_156",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan suku berikutnya pada deret perkalian: 2, 3, 6, 18, 108, ...",
            correctText = "1.944",
            distractors = listOf("648", "1.296", "1.836", "2.160"),
            explanation = "Setiap suku mulai suku ketiga adalah hasil kali dua suku sebelumnya: 2 × 3 = 6; 3 × 6 = 18; 6 × 18 = 108; berikutnya 18 × 108 = 1.944."
        ),
        tiu(
            id = "TIU_157",
            subTopic = "Numerik • Deret Huruf",
            prompt = "Tentukan huruf berikutnya pada pola: C, E, H, L, Q, ...",
            correctText = "W",
            distractors = listOf("U", "V", "X", "Y"),
            explanation = "Konversi ke indeks alfabet: C(3), E(5), H(8), L(12), Q(17). Selisih bertambah +2, +3, +4, +5, berikutnya +6 → 17 + 6 = 23. Huruf ke-23 adalah W."
        ),
        tiu(
            id = "TIU_158",
            subTopic = "Numerik • Deret Angka",
            prompt = "Tentukan angka yang tepat mengisi deret dua larik: 80, 12, 72, 24, 64, 36, 56, ...",
            correctText = "48",
            distractors = listOf("44", "46", "50", "52"),
            explanation = "Larik ganjil berkurang 8: 80, 72, 64, 56. Larik genap bertambah 12: 12, 24, 36, berikutnya 36 + 12 = 48."
        ),
        tiu(
            id = "TIU_159",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Hasil dari (62,5% × 160) - (0,4 × 75) adalah...",
            correctText = "70",
            distractors = listOf("50", "60", "80", "90"),
            explanation = "62,5% = 5/8, maka 5/8 × 160 = 100. Sedangkan 0,4 × 75 = 30. Jadi 100 - 30 = 70."
        ),
        tiu(
            id = "TIU_160",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Nilai dari (3³ × 2⁴) / 6² adalah...",
            correctText = "12",
            distractors = listOf("6", "8", "16", "18"),
            explanation = "(27 × 16) / 36 = (3 × 9 × 4 × 4) / (9 × 4) = 3 × 4 = 12."
        ),
        tiu(
            id = "TIU_161",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Hasil dari (125² - 75²) / 200 adalah...",
            correctText = "50",
            distractors = listOf("25", "40", "75", "100"),
            explanation = "125² - 75² = (125 + 75)(125 - 75) = 200 × 50. Dibagi 200 menghasilkan 50."
        ),
        tiu(
            id = "TIU_162",
            subTopic = "Numerik • Berhitung Cepat",
            prompt = "Jika x : y = 3 : 4 dan x + y = 56, berapakah nilai dari 2y - x?",
            correctText = "40",
            distractors = listOf("24", "32", "48", "56"),
            explanation = "Misalkan x = 3k dan y = 4k. Maka 3k + 4k = 56 → 7k = 56 → k = 8. Diperoleh x = 24 dan y = 32, sehingga 2y - x = 64 - 24 = 40."
        ),
        tiu(
            id = "TIU_163",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Diketahui A = 20% dari 350 dan B = 7/9 dari 81. Manakah hubungan yang tepat antara A dan B?",
            correctText = "A > B",
            distractors = listOf(
                "A < B",
                "A = B",
                "A = 2B",
                "Hubungan A dan B tidak dapat ditentukan"
            ),
            explanation = "A = 0,2 × 350 = 70. B = (7/9) × 81 = 7 × 9 = 63. Karena 70 > 63, maka A > B."
        ),
        tiu(
            id = "TIU_164",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Diketahui p adalah bilangan bulat genap yang memenuhi pertidaksamaan 3 < p < 7, dan q = 5. Hubungan yang tepat antara p dan q adalah...",
            correctText = "Hubungan p dan q tidak dapat ditentukan",
            distractors = listOf(
                "p > q",
                "p < q",
                "p = q",
                "p + q = 10"
            ),
            explanation = "Bilangan bulat genap antara 3 dan 7 adalah p = 4 atau p = 6. Jika p = 4 maka p < q (4 < 5), tetapi jika p = 6 maka p > q (6 > 5). Karena menghasilkan dua kemungkinan berbeda, hubungan p dan q tidak dapat ditentukan."
        ),
        tiu(
            id = "TIU_165",
            subTopic = "Numerik • Perbandingan Kuantitatif",
            prompt = "Diketahui X adalah jarak tempuh mobil selama 2,5 jam dengan kecepatan 64 km/jam, sedangkan Y adalah jarak sebenarnya (dalam km) untuk jarak pada peta 8 cm dengan skala 1 : 2.000.000. Hubungan yang benar antara X dan Y adalah...",
            correctText = "X = Y",
            distractors = listOf(
                "X > Y",
                "X < Y",
                "X = 2Y",
                "Hubungan X dan Y tidak dapat ditentukan"
            ),
            explanation = "X = 2,5 × 64 = 160 km. Y = 8 × 2.000.000 cm = 16.000.000 cm = 160 km. Jadi X = Y."
        ),
        tiu(
            id = "TIU_166",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Pak Budi menabung uang sebesar Rp6.000.000 di bank dengan suku bunga tunggal 8% per tahun. Berapakah jumlah seluruh tabungan Pak Budi setelah 9 bulan?",
            correctText = "Rp6.360.000",
            distractors = listOf("Rp6.240.000", "Rp6.320.000", "Rp6.400.000", "Rp6.480.000"),
            explanation = "Bunga 9 bulan = 6.000.000 × (8/100) × (9/12) = 6.000.000 × 0,06 = Rp360.000. Total tabungan = 6.000.000 + 360.000 = Rp6.360.000."
        ),
        tiu(
            id = "TIU_167",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Seorang pedagang alat tulis membeli 2 lusin buku tulis dengan harga total Rp180.000, lalu menjualnya kembali secara eceran seharga Rp9.000 per buku. Berapa persen keuntungan yang diperoleh pedagang tersebut?",
            correctText = "20%",
            distractors = listOf("15%", "16,7%", "25%", "30%"),
            explanation = "2 lusin = 24 buku. Harga beli per buku = 180.000 / 24 = Rp7.500. Untung per buku = 9.000 - 7.500 = Rp1.500. Persentase keuntungan = (1.500 / 7.500) × 100% = 20%."
        ),
        tiu(
            id = "TIU_168",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Perbandingan uang saku Adi, Beni, dan Candra adalah 2 : 3 : 5. Jika selisih uang Candra dan Adi adalah Rp90.000, berapakah jumlah uang mereka bertiga?",
            correctText = "Rp300.000",
            distractors = listOf("Rp180.000", "Rp240.000", "Rp270.000", "Rp360.000"),
            explanation = "Selisih rasio Candra dan Adi = 5 - 2 = 3 bagian = Rp90.000, sehingga 1 bagian = Rp30.000. Total rasio = 2 + 3 + 5 = 10 bagian → 10 × Rp30.000 = Rp300.000."
        ),
        tiu(
            id = "TIU_169",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Kota M dan Kota N terpisah jarak 210 km. Bus P berangkat dari Kota M menuju Kota N pukul 07.00 dengan kecepatan 60 km/jam. Pada waktu yang sama, Bus Q berangkat dari Kota N menuju Kota M melewati jalur yang sama dengan kecepatan 80 km/jam. Pada pukul berapakah kedua bus tersebut berpapasan?",
            correctText = "08.30",
            distractors = listOf("08.15", "08.45", "09.00", "09.30"),
            explanation = "Waktu berpapasan (berangkat bersamaan) = Jarak / (v₁ + v₂) = 210 / (60 + 80) = 210 / 140 = 1,5 jam (1 jam 30 menit). Pukul 07.00 + 1 jam 30 menit = pukul 08.30."
        ),
        tiu(
            id = "TIU_170",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Seorang penjahit dapat menyelesaikan 18 kemeja seragam dalam waktu 3 hari. Jika terdapat 4 penjahit dengan kecepatan kerja yang sama, berapa banyak kemeja yang dapat diselesaikan dalam waktu 5 hari?",
            correctText = "120 kemeja",
            distractors = listOf("90 kemeja", "100 kemeja", "108 kemeja", "144 kemeja"),
            explanation = "Kecepatan 1 penjahit = 18 / 3 = 6 kemeja per hari. Dengan 4 penjahit selama 5 hari: 4 × 6 × 5 = 120 kemeja."
        ),
        tiu(
            id = "TIU_171",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Dua buah dadu bermata enam yang setimbang dilemparkan bersamaan satu kali. Berapakah peluang munculnya kedua mata dadu berjumlah 9?",
            correctText = "1/9",
            distractors = listOf("1/6", "1/12", "5/36", "1/18"),
            explanation = "Ruang sampel dua dadu = 6 × 6 = 36. Pasangan mata dadu berjumlah 9 ada 4 kejadian: (3,6), (4,5), (5,4), dan (6,3). Peluang = 4 / 36 = 1/9."
        ),
        tiu(
            id = "TIU_172",
            subTopic = "Numerik • Soal Cerita",
            prompt = "Lantai sebuah ruang rapat berukuran 8 m × 6 m akan dipasangi ubin keramik persegi berukuran 40 cm × 40 cm. Berapakah jumlah ubin minimal yang diperlukan untuk menutupi seluruh lantai ruangan tersebut?",
            correctText = "300 buah",
            distractors = listOf("240 buah", "280 buah", "320 buah", "400 buah"),
            explanation = "Konversi ke cm: 8 m = 800 cm dan 6 m = 600 cm. Luas lantai = 800 × 600 = 480.000 cm². Luas satu ubin = 40 × 40 = 1.600 cm². Jumlah ubin = 480.000 / 1.600 = 300 buah."
        ),
        tiu(
            id = "TIU_173",
            subTopic = "Figural • Deret Rotasi Ganda",
            prompt = "Amati deret kotak di atas: Garis jarum berputar 90° searah jarum jam setiap langkah (atas → kanan → bawah), sedangkan kotak kecil bergerak berlawanan arah jarum jam antar-sudut (kanan atas → kiri atas → kiri bawah). Bagaimana posisi kedua elemen pada kotak tanda tanya (?)?",
            correctText = "Jarum mengarah ke kiri dengan kotak kecil di sudut kanan bawah",
            distractors = listOf(
                "Jarum mengarah ke atas dengan kotak kecil di sudut kanan bawah",
                "Jarum mengarah ke kiri dengan kotak kecil di sudut kanan atas",
                "Jarum mengarah ke kanan dengan kotak kecil di sudut kiri bawah",
                "Jarum mengarah ke bawah dengan kotak kecil di sudut kiri atas"
            ),
            explanation = "Jarum berputar +90° searah jarum jam: atas → kanan → bawah → kiri. Sementara kotak kecil bergeser berlawanan arah jarum jam: kanan atas → kiri atas → kiri bawah → kanan bawah.",
            figuralKey = "FIG_SERIES_15"
        ),
        tiu(
            id = "TIU_174",
            subTopic = "Figural • Matriks Penggabungan 3×3",
            prompt = "Perhatikan pola matriks 3×3 di atas: Pada setiap baris, gambar di kolom ke-3 merupakan gabungan (superposisi) dari elemen kolom ke-1 dan kolom ke-2. Gambar manakah yang tepat mengisi sel pojok kanan bawah (?)?",
            correctText = "Persegi dengan tanda silang diagonal (×) di dalamnya",
            distractors = listOf(
                "Persegi dengan tanda tambah (+) di dalamnya",
                "Lingkaran dengan tanda silang diagonal (×) di dalamnya",
                "Tanda silang diagonal (×) tanpa bingkai persegi",
                "Persegi kosong tanpa garis di dalamnya"
            ),
            explanation = "Baris 1: garis mendatar + garis tegak = tanda (+). Baris 2: lingkaran + garis miring = lingkaran bergaris miring. Baris 3: persegi (kolom 1) + tanda silang × (kolom 2) = persegi berisi tanda silang (×).",
            figuralKey = "FIG_MATRIX_16"
        ),
        tiu(
            id = "TIU_175",
            subTopic = "Figural • Pencerminan Vertikal",
            prompt = "Bangun trapesium siku-siku dengan lingkaran kecil di sisi atas-kanan pada kotak kiri dicerminkan terhadap sumbu cermin vertikal (garis tegak putus-putus) ke kotak kanan. Bagaimanakah bentuk hasil pencerminannya?",
            correctText = "Sisi tegak lurus berada di sisi kanan dan sisi miring beserta lingkaran kecil berada di sisi kiri atas",
            distractors = listOf(
                "Sisi tegak lurus berada di sisi kiri dan sisi miring beserta lingkaran kecil di kanan atas",
                "Sisi tegak lurus berada di sisi kanan dan lingkaran kecil berpindah ke sisi kiri bawah",
                "Bangun terbalik dari atas ke bawah dengan sisi miring tetap di kanan",
                "Lingkaran kecil tetap berada di sisi kanan atas meski trapesium berbalik"
            ),
            explanation = "Pencerminan terhadap cermin vertikal membalik posisi kiri ↔ kanan sambil mempertahankan posisi atas ↔ bawah. Sisi tegak yang semula di kiri pindah ke kanan, dan sisi miring beserta lingkaran kecil yang semula di kanan atas berpindah ke kiri atas.",
            figuralKey = "FIG_MIRROR_17"
        )
    )
}




