package com.example.data.bank

import com.example.model.QuestionCategory
import com.example.model.QuestionItem
import com.example.model.QuestionOption

/**
 * Bank Soal TWK (Tes Wawasan Kebangsaan).
 * Berisi 150 soal unik berkualitas tinggi (Pancasila, UUD 1945, NKRI, Bhinneka Tunggal Ika,
 * Nasionalisme, Integritas, Bela Negara, dan Bahasa Indonesia EYD V).
 */
object TwkQuestionsBank {

    private fun twk(
        id: String,
        subTopic: String,
        prompt: String,
        correctText: String,
        distractors: List<String>,
        explanation: String
    ): QuestionItem {
        require(distractors.size == 4) { "TWK $id harus memiliki tepat 4 pengecoh" }
        val options = buildList {
            add(QuestionOption(id = "o1", text = correctText, isCorrect = true, score = 5))
            distractors.forEachIndexed { idx, text ->
                add(QuestionOption(id = "o${idx + 2}", text = text, isCorrect = false, score = 0))
            }
        }
        return QuestionItem(
            id = id,
            category = QuestionCategory.TWK,
            subTopic = subTopic,
            prompt = prompt,
            options = options,
            explanation = explanation
        )
    }

    val questions: List<QuestionItem> = listOf(
        twk(
            id = "TWK_001",
            subTopic = "Pilar Negara • Pancasila",
            prompt = "Pancasila sebagai ideologi terbuka memiliki tiga dimensi utama agar mampu beradaptasi dengan perkembangan zaman tanpa kehilangan jati dirinya. Dimensi yang mencerminkan kemampuan Pancasila dalam memengaruhi sekaligus menyesuaikan diri dengan perkembangan masyarakat serta ilmu pengetahuan disebut dimensi...",
            correctText = "Fleksibilitas",
            distractors = listOf("Idealisme", "Normatif", "Realitas", "Pragmatisme"),
            explanation = "Menurut Alfian, Pancasila sebagai ideologi terbuka memiliki 3 dimensi: (1) Dimensi Realitas (nilai bersumber dari realitas budaya bangsa), (2) Dimensi Idealisme (mengandung cita-cita luhur), dan (3) Dimensi Fleksibilitas/Pengembangan (kemampuan menyesuaikan diri dengan dinamika zaman tanpa mengubah nilai dasar)."
        ),
        twk(
            id = "TWK_002",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Dalam sistem ketatanegaraan Indonesia pasca-amandemen UUD NRI Tahun 1945, lembaga negara yang berwenang memutus sengketa kewenangan lembaga negara yang kewenangannya diberikan oleh Undang-Undang Dasar serta memutus pembubaran partai politik adalah...",
            correctText = "Mahkamah Konstitusi",
            distractors = listOf(
                "Mahkamah Agung",
                "Majelis Permusyawaratan Rakyat",
                "Komisi Yudisial",
                "Dewan Perwakilan Daerah"
            ),
            explanation = "Berdasarkan Pasal 24C ayat (1) UUD NRI 1945, Mahkamah Konstitusi berwenang mengadili pada tingkat pertama dan terakhir yang putusannya bersifat final untuk: menguji UU terhadap UUD, memutus sengketa kewenangan lembaga negara yang kewenangannya diberikan oleh UUD, memutus pembubaran partai politik, dan memutus perselisihan hasil pemilu."
        ),
        twk(
            id = "TWK_003",
            subTopic = "Nasionalisme • Sejarah Pergerakan",
            prompt = "Organisasi pergerakan nasional pertama di Indonesia yang menandai kebangkitan kesadaran berbangsa secara modern pada 20 Mei 1908 dan diprakarsai oleh dr. Wahidin Sudirohusodo bersama mahasiswa STOVIA adalah...",
            correctText = "Budi Utomo",
            distractors = listOf(
                "Sarekat Dagang Islam",
                "Indische Partij",
                "Perhimpunan Indonesia",
                "Taman Siswa"
            ),
            explanation = "Budi Utomo didirikan pada 20 Mei 1908 oleh dr. Sutomo dan para mahasiswa STOVIA atas gagasan dr. Wahidin Sudirohusodo. Tanggal berdirinya diperingati setiap tahun sebagai Hari Kebangkitan Nasional."
        ),
        twk(
            id = "TWK_004",
            subTopic = "Integritas • Anti-Korupsi",
            prompt = "Seorang pejabat pengadaan barang menerima parsel lebaran bernilai Rp3.500.000 dari rekanan yang sedang mengikuti tender proyek di instansinya. Sesuai UU No. 20 Tahun 2001 tentang Pemberantasan Tindak Pidana Korupsi, tindakan paling tepat yang wajib dilakukan ASN tersebut adalah...",
            correctText = "Melaporkan penerimaan gratifikasi tersebut kepada KPK paling lambat 30 hari kerja sejak diterima",
            distractors = listOf(
                "Membagikan isi parsel kepada seluruh staf kantor agar tidak dinikmati pribadi",
                "Menyimpannya di gudang kantor sebagai barang inventaris instansi",
                "Mengembalikan secara diam-diam tanpa membuat berita acara pelaporan",
                "Menerimanya karena dianggap sebagai tradisi sosial hari raya yang wajar"
            ),
            explanation = "Pasal 12B dan 12C UU No. 20 Tahun 2001 menyatakan bahwa setiap gratifikasi kepada pegawai negeri/penyelenggara negara dianggap suap apabila berhubungan dengan jabatan, kecuali penerima melaporkannya kepada KPK paling lambat 30 hari kerja terhitung sejak tanggal gratifikasi diterima."
        ),
        twk(
            id = "TWK_005",
            subTopic = "Bela Negara • UU No. 23 Tahun 2019",
            prompt = "Sesuai Undang-Undang Nomor 23 Tahun 2019 tentang Pengelolaan Sumber Daya Nasional untuk Pertahanan Negara, salah satu nilai dasar bela negara yang diwujudkan melalui kesiapan mental, fisik, serta penguasaan IPTEK untuk menghadapi ancaman non-militer seperti serangan siber adalah...",
            correctText = "Kemampuan awal bela negara",
            distractors = listOf(
                "Rela berkorban untuk bangsa dan negara",
                "Sadar berbangsa dan bernegara",
                "Setia pada Pancasila sebagai ideologi negara",
                "Cinta tanah air"
            ),
            explanation = "Lima nilai dasar bela negara meliputi: (1) Cinta tanah air, (2) Sadar berbangsa dan bernegara, (3) Setia pada Pancasila, (4) Rela berkorban untuk bangsa dan negara, dan (5) Kemampuan awal bela negara (baik fisik maupun non-fisik termasuk kecakapan digital/kesiapsiagaan)."
        ),
        twk(
            id = "TWK_006",
            subTopic = "Pilar Negara • Bhinneka Tunggal Ika",
            prompt = "Semboyan 'Bhinneka Tunggal Ika' yang tertulis pada pita cengkraman Garuda Pancasila berasal dari kitab Sutasoma karya Mpu Tantular pada masa Kerajaan Majapahit. Makna filosofis frasa 'Tan Hana Dharma Mangrwa' yang melengkapinya adalah...",
            correctText = "Tidak ada kebenaran yang mendua meskipun wujud pengamalannya beragam",
            distractors = listOf(
                "Semua suku bangsa harus melebur menjadi satu adat tunggal",
                "Kekuasaan raja tidak boleh dibagi kepada pemimpin daerah",
                "Perbedaan bahasa daerah harus dihapus demi persatuan nasional",
                "Setiap warga negara bebas memilih hukum adatnya masing-masing di atas hukum nasional"
            ),
            explanation = "Dalam Kakawin Sutasoma pupuh 139 bait 5, 'Bhinneka tunggal ika tan hana dharma mangrwa' berarti 'Berbeda-beda tetapi tetap satu jua, tidak ada pengabdian/kebenaran yang mendua'. Ini menegaskan bahwa keragaman agama dan budaya di Nusantara tetap bermuara pada nilai kebenaran dan persatuan yang satu."
        ),
        twk(
            id = "TWK_007",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Pasal 31 ayat (4) UUD NRI Tahun 1945 mengamanatkan bahwa negara memprioritaskan anggaran pendidikan sekurang-kurangnya sebesar...",
            correctText = "20% dari APBN serta dari APBD",
            distractors = listOf(
                "15% dari APBN dan 10% dari APBD",
                "25% dari total belanja pegawai pusat",
                "10% dari pendapatan pajak nasional",
                "30% dari dana alokasi umum daerah"
            ),
            explanation = "Pasal 31 ayat (4) UUD NRI 1945 secara tegas berbunyi: 'Negara memprioritaskan anggaran pendidikan sekurang-kurangnya dua puluh persen dari anggaran pendapatan dan belanja negara serta dari anggaran pendapatan dan belanja daerah untuk memenuhi kebutuhan penyelenggaraan pendidikan nasional.'"
        ),
        twk(
            id = "TWK_008",
            subTopic = "Bahasa Indonesia • EYD V",
            prompt = "Penulisan huruf kapital dan tanda baca sesuai kaidah Ejaan Bahasa Indonesia yang Disempurnakan (EYD) Edisi V berikut ini yang PALING TEPAT adalah...",
            correctText = "Gubernur Jawa Barat menghadiri peresmian Waduk Jatiluhur pada hari Selasa.",
            distractors = listOf(
                "gubernur Jawa Barat menghadiri peresmian waduk Jatiluhur pada Hari Selasa.",
                "Gubernur jawa barat menghadiri peresmian Waduk Jatiluhur pada hari selasa.",
                "Gubernur Jawa Barat menghadiri peresmian waduk Jatiluhur pada Hari Selasa.",
                "Gubernur Jawa barat menghadiri peresmian Waduk jatiluhur pada hari Selasa."
            ),
            explanation = "Menurut EYD V: (1) Jabatan yang diikuti nama wilayah ditulis kapital ('Gubernur Jawa Barat'), (2) Nama geografi yang diikuti nama diri ditulis kapital ('Waduk Jatiluhur'), (3) Kata 'hari' ditulis huruf kecil sedangkan nama hari ditulis kapital ('hari Selasa')."
        ),
        twk(
            id = "TWK_009",
            subTopic = "Nasionalisme • Sejarah Kemerdekaan",
            prompt = "Peristiwa Rengasdengklok pada 16 Agustus 1945 dilatarbelakangi oleh perbedaan pendapat antara golongan muda dan golongan tua mengenai...",
            correctText = "Waktu dan cara pelaksanaan proklamasi kemerdekaan Indonesia agar lepas dari pengaruh Jepang",
            distractors = listOf(
                "Penentuan bentuk negara kesatuan atau serikat setelah Jepang menyerah",
                "Pemilihan presiden dan wakil presiden pertama Republik Indonesia",
                "Penyusunan batang tubuh UUD 1945 oleh Panitia Sembilan",
                "Pembentukan Tentara Keamanan Rakyat di seluruh wilayah Jawa dan Sumatra"
            ),
            explanation = "Golongan muda (Sukarni, Wikana, Chaerul Saleh, dkk.) mendesak Soekarno-Hatta segera memproklamasikan kemerdekaan tanpa campur tangan PPKI bentukan Jepang, sedangkan golongan tua ingin membicarakannya dalam sidang PPKI agar terhindar dari pertumpahan darah."
        ),
        twk(
            id = "TWK_010",
            subTopic = "Pilar Negara • Pancasila",
            prompt = "Pengamalan nilai Pancasila yang berbunyi 'Mengembangkan sikap adil terhadap sesama, menjaga keseimbangan antara hak dan kewajiban, serta suka memberi pertolongan kepada orang lain agar dapat berdiri sendiri' merupakan butir pengamalan sila ke...",
            correctText = "Lima (Keadilan Sosial bagi Seluruh Rakyat Indonesia)",
            distractors = listOf(
                "Dua (Kemanusiaan yang Adil dan Beradab)",
                "Tiga (Persatuan Indonesia)",
                "Empat (Kerakyatan yang Dipimpin oleh Hikmat Kebijaksanaan)",
                "Satu (Ketuhanan Yang Maha Esa)"
            ),
            explanation = "Menjaga keseimbangan hak dan kewajiban, bersikap adil terhadap sesama, serta menolong orang lain agar mandiri (pemberdayaan) merupakan butir resmi pengamalan Sila ke-5 Pancasila (TAP MPR No. I/MPR/2003)."
        ),
        twk(
            id = "TWK_011",
            subTopic = "Pilar Negara • NKRI & Otonomi Daerah",
            prompt = "Dalam kerangka Negara Kesatuan Republik Indonesia yang menganut asas desentralisasi, terdapat urusan pemerintahan absolut yang sepenuhnya menjadi kewenangan Pemerintah Pusat dan tidak diserahkan kepada daerah. Berikut ini yang BUKAN termasuk urusan pemerintahan absolut adalah...",
            correctText = "Pendidikan dan kebudayaan daerah",
            distractors = listOf(
                "Politik luar negeri",
                "Pertahanan dan keamanan",
                "Yustisi (peradilan)",
                "Moneter dan fiskal nasional"
            ),
            explanation = "Berdasarkan Pasal 10 UU No. 23 Tahun 2014 tentang Pemerintahan Daerah, 6 urusan pemerintahan absolut meliputi: (1) Politik luar negeri, (2) Pertahanan, (3) Keamanan, (4) Yustisi, (5) Moneter dan fiskal nasional, dan (6) Agama. Pendidikan dan kebudayaan merupakan urusan pemerintahan konkuren wajib pelayanan dasar."
        ),
        twk(
            id = "TWK_012",
            subTopic = "Bahasa Indonesia • Kalimat Efektif",
            prompt = "Manakah di antara kalimat berikut yang merupakan kalimat efektif sesuai kaidah tata bahasa baku?",
            correctText = "Para peserta seleksi CPNS wajib hadir tiga puluh menit sebelum ujian dimulai.",
            distractors = listOf(
                "Para hadirin sekalian dimohon untuk segera berdiri sejenak.",
                "Meskipun hujan deras, namun para peserta tetap datang tepat waktu.",
                "Bagi peserta yang tidak membawa kartu ujian dilarang keras masuk ruangan.",
                "Rapat evaluasi kinerja tersebut membahas tentang peningkatan layanan publik."
            ),
            explanation = "Kalimat (B) pleonasme ('para hadirin sekalian'), (C) konjungsi ganda ('meskipun... namun'), (D) tidak bersubjek karena kata depan 'bagi' di awal subjek, (E) kata kerja transitif 'membahas' tidak memerlukan preposisi 'tentang'. Kalimat yang efektif dan baku adalah pilihan benar."
        ),
        twk(
            id = "TWK_013",
            subTopic = "Integritas • Nilai ASN BerAKHLAK",
            prompt = "Sebagai seorang ASN yang menjunjung tinggi integritas dalam Core Values BerAKHLAK, nilai 'Akuntabel' menuntut pegawai untuk melaksanakan tugas dengan...",
            correctText = "Jujur, bertanggung jawab, cermat, disiplin, dan berintegritas tinggi tanpa menyalahgunakan kewenangan jabatan",
            distractors = listOf(
                "Mengutamakan loyalitas pribadi kepada atasan meskipun melanggar prosedur",
                "Menyelesaikan pekerjaan secepat mungkin tanpa memperhatikan kualitas dokumen",
                "Menolak segala bentuk inovasi digital karena berisiko menimbulkan kesalahan baru",
                "Memberikan prioritas pelayanan kepada kerabat yang dikenal dekat"
            ),
            explanation = "Panduan perilaku nilai Akuntabel dalam ASN BerAKHLAK meliputi: (1) Melaksanakan tugas dengan jujur, bertanggung jawab, cermat, disiplin, dan berintegritas tinggi; (2) Menggunakan kekayaan dan barang milik negara secara bertanggung jawab, efektif, dan efisien; serta (3) Tidak menyalahgunakan kewenangan jabatan."
        ),
        twk(
            id = "TWK_014",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Dalam sejarah ketatanegaraan Indonesia, Dekrit Presiden 5 Juli 1959 dikeluarkan oleh Presiden Soekarno salah satunya untuk menanggapi kegagalan Konstituante dalam membentuk UUD baru. Salah satu isi pokok Dekrit Presiden 5 Juli 1959 adalah...",
            correctText = "Menetapkan berlakunya kembali UUD 1945 dan tidak berlakunya lagi UUDS 1950",
            distractors = listOf(
                "Membubarkan Kabinet Djuanda dan membentuk DPR Gotong Royong",
                "Menetapkan Pancasila sebagai asas tunggal seluruh organisasi massa",
                "Mengubah sistem pemerintahan dari presidensial menjadi parlementer",
                "Membentuk Dewan Perwakilan Daerah sebagai kamar kedua parlemen"
            ),
            explanation = "Tiga diktum pokok Dekrit Presiden 5 Juli 1959 adalah: (1) Pembubaran Konstituante, (2) Berlakunya kembali UUD 1945 dan tidak berlakunya lagi UUDS 1950, serta (3) Pembentukan MPRS dan DPAS dalam waktu sesingkat-singkatnya."
        ),
        twk(
            id = "TWK_015",
            subTopic = "Nasionalisme • Wawasan Nusantara",
            prompt = "Konsep geopolitik Indonesia yang memandang wilayah darat, laut, dan udara Nusantara beserta segenap isinya sebagai satu kesatuan politik, ekonomi, sosial budaya, dan pertahanan keamanan dikenal sebagai...",
            correctText = "Wawasan Nusantara",
            distractors = listOf(
                "Ketahanan Nasional",
                "Deklarasi Djuanda",
                "Politik Etis",
                "Trilogi Pembangunan"
            ),
            explanation = "Wawasan Nusantara adalah cara pandang dan sikap bangsa Indonesia mengenai diri dan lingkungannya yang serba beragam dan bernilai strategis dengan mengutamakan persatuan dan kesatuan bangsa serta kesatuan wilayah (Astagrata: Trigatra & Pancagatra)."
        ),
        twk(
            id = "TWK_016",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Jika Rancangan Undang-Undang (RUU) yang telah disetujui bersama oleh DPR dan Presiden tidak disahkan oleh Presiden dalam waktu 30 hari semenjak RUU tersebut disetujui, maka berdasarkan Pasal 20 ayat (5) UUD NRI 1945...",
            correctText = "RUU tersebut sah menjadi Undang-Undang dan wajib diundangkan",
            distractors = listOf(
                "RUU tersebut batal demi hukum dan harus diajukan ulang pada masa sidang berikutnya",
                "RUU tersebut dikembalikan ke DPR untuk dilakukan voting ulang oleh seluruh fraksi",
                "Mahkamah Konstitusi mengambil alih kewenangan pengesahan RUU tersebut",
                "Presiden berhak mengeluarkan Peraturan Pemerintah Pengganti Undang-Undang"
            ),
            explanation = "Pasal 20 ayat (5) UUD NRI 1945 menyatakan bahwa dalam hal RUU yang telah disetujui bersama tidak disahkan oleh Presiden dalam waktu 30 hari semenjak RUU tersebut disetujui, RUU tersebut sah menjadi UU dan wajib diundangkan."
        ),
        twk(
            id = "TWK_017",
            subTopic = "Bahasa Indonesia • EYD V",
            prompt = "Penggunaan kata baku yang tepat untuk melengkapi kalimat 'Pemerintah terus melakukan ____ pelayanan publik melalui ____ sistem perizinan terpadu secara daring' adalah...",
            correctText = "modernisasi; standardisasi",
            distractors = listOf(
                "moderenisasi; standarisasi",
                "modernisasi; standarisasi",
                "moderenisasi; standardisasi",
                "modernisir; standardisir"
            ),
            explanation = "Menurut KBBI VI & EYD V: bentuk baku dari 'modern' adalah 'modernisasi' (bukan moderenisasi/modernisir), sedangkan bentuk baku dari kata serapan 'standard' + '-isasi' adalah 'standardisasi' (huruf 'd' dipertahankan karena berasal dari kata dasar 'standard' dalam bahasa sumber, meskipun dalam KBBI kata benda dasarnya ditulis 'standar')."
        ),
        twk(
            id = "TWK_018",
            subTopic = "Nasionalisme • Sumpah Pemuda",
            prompt = "Kongres Pemuda II tanggal 27–28 Oktober 1928 menghasilkan ikrar Sumpah Pemuda yang dirumuskan oleh Mohammad Yamin. Pada kongres tersebut, lagu kebangsaan 'Indonesia Raya' pertama kali diperdengarkan dengan iringan biola oleh penciptanya, yaitu...",
            correctText = "Wage Rudolf Supratman",
            distractors = listOf(
                "Ismail Marzuki",
                "Cornel Simanjuntak",
                "Kusbini",
                "Ibu Sud"
            ),
            explanation = "Wage Rudolf Supratman memperdengarkan lagu 'Indonesia Raya' secara instrumental dengan biolanya pada penutupan Kongres Pemuda II tanggal 28 Oktober 1928 di Gedung Oost-Java Bioscoop / Indonesische Clubgebouw (Jl. Kramat Raya 106)."
        ),
        twk(
            id = "TWK_019",
            subTopic = "Bela Negara • Ancaman Non-Militer",
            prompt = "Penyebaran berita bohong (hoaks), ujaran kebencian berbasis SARA, serta polarisasi informasi di media sosial yang berpotensi memecah belah persatuan bangsa merupakan bentuk ancaman non-militer di bidang...",
            correctText = "Sosial budaya dan ideologi",
            distractors = listOf(
                "Pertahanan maritim teritorial",
                "Moneter dan nilai tukar",
                "Kedaulatan ruang udara",
                "Agresi militer konvensional"
            ),
            explanation = "Hoaks bermuatan SARA dan radikalisme digital menggerus kohesi sosial dan nilai-nilai Pancasila, sehingga dikategorikan sebagai ancaman non-militer berdimensi sosial budaya dan ideologi."
        ),
        twk(
            id = "TWK_020",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Lembaga negara yang dibentuk berdasarkan Pasal 24B UUD NRI Tahun 1945 yang bersifat mandiri dan berwenang mengusulkan pengangkatan hakim agung serta menjaga kehormatan, keluhuran martabat, dan perilaku hakim adalah...",
            correctText = "Komisi Yudisial",
            distractors = listOf(
                "Mahkamah Agung",
                "Badan Pemeriksa Keuangan",
                "Dewan Kehormatan Penyelenggara Pemilu",
                "Ombudsman Republik Indonesia"
            ),
            explanation = "Pasal 24B ayat (1) UUD NRI 1945 menegaskan bahwa Komisi Yudisial bersifat mandiri yang berwenang mengusulkan pengangkatan hakim agung dan mempunyai wewenang lain dalam rangka menjaga dan menegakkan kehormatan, keluhuran martabat, serta perilaku hakim."
        ),
        twk(
            id = "TWK_021",
            subTopic = "Integritas • Budaya Anti-Korupsi",
            prompt = "Dalam pendidikan antikorupsi KPK, dikenal 9 nilai integritas yang terbagi menjadi nilai inti, nilai etos kerja, dan nilai sikap. Berikut ini yang termasuk dalam tiga nilai inti integritas adalah...",
            correctText = "Jujur, disiplin, dan tanggung jawab",
            distractors = listOf(
                "Sederhana, berani, dan peduli",
                "Mandiri, kerja keras, dan adil",
                "Cepat, ramah, dan kompetitif",
                "Loyal, patuh, dan tertutup"
            ),
            explanation = "Sembilan nilai antikorupsi KPK (Jumat Bersepeda KK): (1) Nilai Inti: Jujur, Disiplin, Tanggung Jawab; (2) Nilai Etos Kerja: Kerja Keras, Sederhana, Mandiri; (3) Nilai Sikap: Adil, Berani, Peduli."
        ),
        twk(
            id = "TWK_022",
            subTopic = "Bahasa Indonesia • Imbuhan & Preposisi",
            prompt = "Pemakaian preposisi 'di' dan awalan 'di-' yang SELURUHNYA BENAR terdapat pada kalimat...",
            correctText = "Arsip penting itu disimpan di dalam lemari besi agar tidak terbawa keluar ruangan.",
            distractors = listOf(
                "Arsip penting itu di simpan didalam lemari besi agar tidak terbawa ke luar ruangan.",
                "Dokumen pengadaan telah di tanda tangani oleh pejabat berwenang di kantor pusat.",
                "Pelamar diminta duduk di depan meja registrasi sebelum dipanggil kedalam ruang wawancara.",
                "Buku pedoman tersebut di cetak dipercetakan resmi milik negara."
            ),
            explanation = "Awalan 'di-' sebagai pembentuk verba pasif ditulis serangkai dengan kata dasarnya ('disimpan', 'ditandatangani', 'dicetak'), sedangkan kata depan 'di' dan 'ke' yang menunjukkan tempat/arah ditulis terpisah ('di dalam', 'di kantor', 'ke dalam')."
        ),
        twk(
            id = "TWK_023",
            subTopic = "Pilar Negara • Sejarah Perumusan Pancasila",
            prompt = "Tokoh yang menyampaikan lima gagasan dasar negara secara berurutan pada sidang BPUPKI tanggal 1 Juni 1945 sekaligus memperkenalkan istilah 'Pancasila' untuk pertama kalinya adalah...",
            correctText = "Ir. Soekarno",
            distractors = listOf(
                "Prof. Dr. Mr. Soepomo",
                "Mr. Mohammad Yamin",
                "Drs. Mohammad Hatta",
                "K.H. Wachid Hasyim"
            ),
            explanation = "Pada sidang BPUPKI tanggal 1 Juni 1945, Ir. Soekarno berpidato mengemukakan lima dasar negara (Kebangsaan Indonesia, Internasionalisme/Perikemanusiaan, Mufakat/Demokrasi, Kesejahteraan Sosial, dan Ketuhanan yang berkebudayaan) dan menamainya 'Pancasila'."
        ),
        twk(
            id = "TWK_024",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Hak asasi manusia untuk tidak dituntut atas dasar hukum yang berlaku surut (asas non-retroaktif) merupakan salah satu hak yang tidak dapat dikurangi dalam keadaan apa pun (non-derogable rights) yang tercantum dalam UUD NRI 1945 Pasal...",
            correctText = "28I ayat (1)",
            distractors = listOf(
                "28A",
                "28D ayat (1)",
                "28G ayat (2)",
                "28J ayat (2)"
            ),
            explanation = "Pasal 28I ayat (1) UUD NRI 1945 mencantumkan 7 hak asasi yang tidak dapat dikurangi dalam keadaan apa pun (non-derogable rights): hak untuk hidup, hak tidak disiksa, hak kemerdekaan pikiran dan hati nurani, hak beragama, hak tidak diperbudak, hak diakui sebagai pribadi di hadapan hukum, dan hak tidak dituntut atas dasar hukum yang berlaku surut."
        ),
        twk(
            id = "TWK_025",
            subTopic = "Nasionalisme • Deklarasi Djuanda",
            prompt = "Deklarasi Djuanda tanggal 13 Desember 1957 merupakan tonggak penting kedaulatan maritim Indonesia yang diakui dalam UNCLOS 1982. Inti utama dari Deklarasi Djuanda adalah...",
            correctText = "Laut di antara pulau-pulau Indonesia merupakan bagian integral yang menghubungkan wilayah daratan, bukan pemisah",
            distractors = listOf(
                "Indonesia menutup seluruh selat internasional bagi kapal niaga asing",
                "Batas laut teritorial Indonesia ditetapkan sejauh 3 mil dari garis pantai surut",
                "Seluruh sumber daya minyak lepas pantai dikelola eksklusif oleh pemerintah provinsi",
                "Zona Ekonomi Eksklusif Indonesia membentang sejauh 350 mil laut dari daratan utama"
            ),
            explanation = "Deklarasi Djuanda menyatakan bahwa Indonesia menganut prinsip negara kepulauan (archipelagic state): segala perairan di sekitar, di antara, dan yang menghubungkan pulau-pulau yang termasuk daratan RI merupakan bagian tak terpisahkan dari kedaulatan NKRI."
        ),
        twk(
            id = "TWK_026",
            subTopic = "Bahasa Indonesia • Gagasan Utama",
            prompt = "Bacalah paragraf berikut: 'Digitalisasi arsip kepegawaian tidak sekadar memindahkan berkas kertas ke format elektronik. Lebih dari itu, tata kelola arsip digital mempercepat verifikasi data kenaikan pangkat, menekan penggunaan kertas secara signifikan, serta meminimalkan risiko kehilangan dokumen akibat bencana.' Gagasan utama paragraf tersebut adalah...",
            correctText = "Manfaat strategis digitalisasi arsip kepegawaian",
            distractors = listOf(
                "Cara memindai berkas kertas menjadi format elektronik",
                "Kendala penyimpanan berkas kertas di instansi pemerintah",
                "Prosedur pengajuan kenaikan pangkat ASN secara luring",
                "Dampak bencana alam terhadap gedung arsip nasional"
            ),
            explanation = "Kalimat pertama membuka topik tentang hakikat digitalisasi arsip kepegawaian, dan kalimat kedua merinci manfaat strategisnya (mempercepat verifikasi, hemat kertas, mitigasi risiko kehilangan). Jadi gagasan utamanya adalah manfaat strategis digitalisasi arsip kepegawaian."
        ),
        twk(
            id = "TWK_027",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Perekonomian disusun sebagai usaha bersama berdasar atas asas kekeluargaan, sedangkan cabang-cabang produksi yang penting bagi negara dan menguasai hajat hidup orang banyak dikuasai oleh negara. Ketentuan tersebut merupakan bunyi dari UUD NRI 1945 Pasal...",
            correctText = "33 ayat (1) dan ayat (2)",
            distractors = listOf(
                "32 ayat (1) dan ayat (2)",
                "34 ayat (1) dan ayat (2)",
                "27 ayat (2) dan ayat (3)",
                "23 ayat (1) dan ayat (2)"
            ),
            explanation = "Pasal 33 UUD NRI 1945 mengatur sistem perekonomian nasional: ayat (1) usaha bersama berdasar asas kekeluargaan; ayat (2) cabang produksi penting dikuasai negara; ayat (3) bumi, air, dan kekayaan alam dikuasai negara untuk sebesar-besar kemakmuran rakyat."
        ),
        twk(
            id = "TWK_028",
            subTopic = "Integritas • Etika Pelayanan Publik",
            prompt = "Seorang petugas loket pelayanan kependudukan menolak uang terima kasih dari warga yang merasa terbantu karena dokumennya selesai tepat waktu tanpa biaya. Sikap petugas tersebut mencerminkan penerapan...",
            correctText = "Integritas profesional dan kepatuhan terhadap larangan pungutan liar",
            distractors = listOf(
                "Sikap kurang menghargai budaya keramahan masyarakat setempat",
                "Ketakutan berlebihan terhadap pengawasan media sosial",
                "Penolakan terhadap asas gotong royong dalam masyarakat",
                "Sikap birokratis kaku yang menyulitkan warga"
            ),
            explanation = "Pelayanan publik yang bersih mewajibkan ASN bekerja profesional sesuai tarif resmi (Rp0 bila gratis) dan menolak segala bentuk imbalan di luar ketentuan agar tercipta tata kelola pemerintahan yang bersih (clean governance)."
        ),
        twk(
            id = "TWK_029",
            subTopic = "Bela Negara • Ketahanan Pangan & Ekonomi",
            prompt = "Sebagai wujud cinta tanah air dan penguatan ketahanan ekonomi nasional di era perdagangan global, tindakan sederhana namun berdampak nyata yang dapat dilakukan oleh setiap warga negara adalah...",
            correctText = "Memprioritaskan pembelian dan penggunaan produk UMKM lokal berkualitas dalam negeri",
            distractors = listOf(
                "Menolak seluruh produk teknologi impor meski belum diproduksi di dalam negeri",
                "Menyimpan seluruh dana tabungan dalam bentuk mata uang asing",
                "Mengisolasi kegiatan ekonomi daerah dari investasi lintas provinsi",
                "Membeli produk luar negeri yang bermerek demi gengsi sosial"
            ),
            explanation = "Bangga dan menggunakan produk buatan dalam negeri (Gerakan Nasional Bangga Buatan Indonesia) memperkuat UMKM lokal, menjaga perputaran ekonomi domestik, dan menjadi kontribusi nyata bela negara di sektor ekonomi."
        ),
        twk(
            id = "TWK_030",
            subTopic = "Pilar Negara • Amandemen UUD 1945",
            prompt = "Pemilihan Presiden dan Wakil Presiden secara langsung oleh rakyat dalam satu pasangan calon pertama kali diatur melalui perubahan (amandemen) UUD NRI 1945 tahap ke...",
            correctText = "Tiga (tahun 2001)",
            distractors = listOf(
                "Satu (tahun 1999)",
                "Dua (tahun 2000)",
                "Empat (tahun 2002)",
                "Lima (tahun 2004)"
            ),
            explanation = "Perubahan Ketiga UUD 1945 (9 November 2001) mereformasi Pasal 6A ayat (1) sehingga Presiden dan Wakil Presiden dipilih dalam satu pasangan secara langsung oleh rakyat, serta membentuk DPD dan MK."
        ),
        twk(
            id = "TWK_031",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Berdasarkan Pasal 22 ayat (2) UUD NRI Tahun 1945, Peraturan Pemerintah Pengganti Undang-Undang (Perppu) yang ditetapkan oleh Presiden dalam hal ihwal kegentingan yang memaksa harus mendapat persetujuan Dewan Perwakilan Rakyat dalam...",
            correctText = "Persidangan yang berikut",
            distractors = listOf(
                "Waktu selambat-lambatnya satu tahun anggaran",
                "Rapat paripurna MPR bersama DPD",
                "Sidang uji materi di Mahkamah Konstitusi",
                "Masa sidang dua tahun setelah pengundangan"
            ),
            explanation = "Pasal 22 ayat (2) UUD NRI 1945 menyatakan bahwa Peraturan Pemerintah itu harus mendapat persetujuan Dewan Perwakilan Rakyat dalam persidangan yang berikut; jika tidak mendapat persetujuan, maka peraturan pemerintah itu harus dicabut."
        ),
        twk(
            id = "TWK_032",
            subTopic = "Nasionalisme • Pergerakan Nasional",
            prompt = "Organisasi politik pertama di Hindia Belanda yang secara terang-terangan menuntut kemerdekaan Indonesia dan didirikan oleh Tiga Serangkai (Douwes Dekker, Tjipto Mangoenkoesoemo, dan Suwardi Suryaningrat) pada tahun 1912 adalah...",
            correctText = "Indische Partij",
            distractors = listOf(
                "Partai Nasional Indonesia",
                "Perhimpunan Indonesia",
                "Sarekat Islam",
                "Partindo"
            ),
            explanation = "Indische Partij berdiri di Bandung pada 25 Desember 1912 oleh Tiga Serangkai dan dikenal sebagai partai politik pertama yang secara eksplisit mengusung cita-cita kemerdekaan nasional (Hindia untuk orang Hindia)."
        ),
        twk(
            id = "TWK_033",
            subTopic = "Integritas • Disiplin PNS",
            prompt = "Sesuai Peraturan Pemerintah Nomor 94 Tahun 2021 tentang Disiplin Pegawai Negeri Sipil, tingkat hukuman disiplin yang terdiri atas penurunan jabatan setingkat lebih rendah selama 12 bulan, pembebasan dari jabatannya menjadi jabatan pelaksana selama 12 bulan, dan pemberhentian dengan hormat tidak atas permintaan sendiri termasuk kategori hukuman disiplin...",
            correctText = "Berat",
            distractors = listOf("Ringan", "Sedang", "Administratif", "Khusus"),
            explanation = "Pasal 8 PP No. 94 Tahun 2021 mengelompokkan hukuman disiplin PNS menjadi Ringan (teguran lisan/tertulis/pernyataan tidak puas), Sedang (pemotongan tukin 25% selama 6, 9, atau 12 bulan), dan Berat (penurunan jabatan 12 bulan, pembebasan jabatan 12 bulan, atau pemberhentian)."
        ),
        twk(
            id = "TWK_034",
            subTopic = "Pilar Negara • Pancasila",
            prompt = "Nilai Pancasila yang dijabarkan lebih lanjut dalam bentuk pasal-pasal UUD NRI 1945, undang-undang, dan peraturan perundang-undangan yang bersifat dinamis mengikuti kebutuhan zaman disebut nilai...",
            correctText = "Instrumental",
            distractors = listOf("Dasar", "Praksis", "Ideal", "Intrinsik"),
            explanation = "Pancasila mengandung 3 tingkatan nilai: Nilai Dasar (lima sila yang tetap/absolut), Nilai Instrumental (penjabaran dalam konstitusi/UU/peraturan yang dapat disesuaikan), dan Nilai Praksis (pengamalan nyata dalam kehidupan sehari-hari)."
        ),
        twk(
            id = "TWK_035",
            subTopic = "Bahasa Indonesia • Tanda Baca EYD V",
            prompt = "Penggunaan tanda koma (,) yang TIDAK TEPAT menurut kaidah EYD V terdapat pada kalimat...",
            correctText = "Kepala biro kepegawaian menyatakan, bahwa seluruh peserta wajib membawa KTP asli.",
            distractors = listOf(
                "Oleh karena itu, seluruh pegawai harus meningkatkan kedisiplinan kerja.",
                "Peserta membawa pensil, kartu ujian, dan tanda pengenal resmi.",
                "Jika cuaca mendukung, upacara peringatan akan dilaksanakan di lapangan utama.",
                "Dr. Hendra, M.Si., ditunjuk sebagai ketua tim penilai kinerja."
            ),
            explanation = "Menurut EYD V, tanda koma TIDAK dipakai sebelum kata hubung 'bahwa', 'karena', atau 'sehingga' dalam kalimat majemuk bertingkat apabila induk kalimat mendahului anak kalimat."
        ),
        twk(
            id = "TWK_036",
            subTopic = "Pilar Negara • Lembaga Negara",
            prompt = "Berdasarkan Pasal 23E ayat (1) UUD NRI Tahun 1945, lembaga negara yang bebas dan mandiri untuk memeriksa pengelolaan dan tanggung jawab tentang keuangan negara serta menyerahkan hasil pemeriksaannya kepada DPR, DPD, dan DPRD adalah...",
            correctText = "Badan Pemeriksa Keuangan (BPK)",
            distractors = listOf(
                "Badan Pengawasan Keuangan dan Pembangunan (BPKP)",
                "Komisi Pemberantasan Korupsi (KPK)",
                "Kementerian Keuangan",
                "Inspektorat Jenderal"
            ),
            explanation = "Pasal 23E UUD NRI 1945 menetapkan BPK sebagai satu-satunya lembaga tinggi negara pemeriksa keuangan eksternal yang bebas dan mandiri, dengan hasil pemeriksaan diserahkan kepada DPR, DPD, dan DPRD sesuai kewenangannya."
        ),
        twk(
            id = "TWK_037",
            subTopic = "Nasionalisme • Mempertahankan Kemerdekaan",
            prompt = "Peristiwa pengosongan dan pembumihangusan Kota Bandung pada 23–24 Maret 1946 agar infrastruktur kota tidak dimanfaatkan sebagai markas strategis oleh tentara Sekutu dan NICA dikenal sebagai...",
            correctText = "Bandung Lautan Api",
            distractors = listOf(
                "Palagan Ambarawa",
                "Puputan Margarana",
                "Pertempuran Medan Area",
                "Serangan Umum 1 Maret"
            ),
            explanation = "Bandung Lautan Api dipimpin oleh Kolonel A.H. Nasution bersama para pejuang (termasuk Mohammad Toha) sebagai strategi bumi hangus agar tentara Sekutu tidak dapat memanfaatkan fasilitas vital kota Bandung."
        ),
        twk(
            id = "TWK_038",
            subTopic = "Bela Negara • Pasal 27 & 30 UUD 1945",
            prompt = "Sistem pertahanan dan keamanan negara Indonesia yang menempatkan TNI dan Polri sebagai kekuatan utama serta rakyat sebagai kekuatan pendukung tercantum dalam Pasal 30 ayat (2) UUD NRI 1945, yang disebut sistem...",
            correctText = "Pertahanan dan keamanan rakyat semesta (Sishankamrata)",
            distractors = listOf(
                "Pertahanan teritorial berbasis aliansi regional",
                "Keamanan kolektif militer profesional",
                "Wajib militer nasional permanen",
                "Pertahanan maritim kepulauan tertutup"
            ),
            explanation = "Pasal 30 ayat (2) UUD NRI 1945 menegaskan usaha pertahanan dan keamanan negara dilaksanakan melalui sistem pertahanan dan keamanan rakyat semesta oleh TNI dan Polri sebagai kekuatan utama, dan rakyat sebagai kekuatan pendukung."
        ),
        twk(
            id = "TWK_039",
            subTopic = "Integritas • Konflik Kepentingan",
            prompt = "Seorang pejabat penilai kinerja berada dalam satu tim evaluasi dengan adik kandungnya yang menjadi salah satu kandidat penerima promosi jabatan. Untuk menjaga integritas dan menghindari konflik kepentingan, langkah yang wajib dilakukan adalah...",
            correctText = "Menyatakan adanya hubungan keluarga secara tertulis dan mengundurkan diri dari tim penilai untuk kandidat tersebut",
            distractors = listOf(
                "Tetap menilai secara objektif tanpa perlu memberi tahu anggota tim penilai lainnya",
                "Memberikan nilai rata-rata standar agar tidak terlihat memihak keluarga",
                "Meminta adik kandungnya mengundurkan diri dari proses promosi jabatan",
                "Memindahkan penilaian hanya pada aspek administratif tanpa wawancara"
            ),
            explanation = "Prinsip manajemen konflik kepentingan dalam tata kelola ASN mewajibkan pejabat mengungkapkan potensi benturan kepentingan (disclosure) dan menarik diri dari proses pengambilan keputusan (recusal) agar objektivitas tetap terjaga."
        ),
        twk(
            id = "TWK_040",
            subTopic = "Bahasa Indonesia • Kata Serapan",
            prompt = "Penulisan seluruh kata serapan baku sesuai KBBI dan EYD V berikut ini yang PALING TEPAT adalah...",
            correctText = "analisis, apotek, sistem, jadwal",
            distractors = listOf(
                "analisa, apotik, sistim, jadual",
                "analisis, apotik, sistem, jadwal",
                "analisa, apotek, sistem, jadual",
                "analisis, apotek, sistim, jadwal"
            ),
            explanation = "Bentuk baku menurut KBBI: 'analisis' (bukan analisa), 'apotek' (bukan apotik), 'sistem' (bukan sistim), dan 'jadwal' (bukan jadual)."
        ),
        twk(
            id = "TWK_041",
            subTopic = "Pilar Negara • Piagam Jakarta",
            prompt = "Pada sidang PPKI tanggal 18 Agustus 1945, Drs. Mohammad Hatta mengusulkan perubahan rumusan sila pertama Piagam Jakarta menjadi 'Ketuhanan Yang Maha Esa'. Alasan utama perubahan tersebut adalah...",
            correctText = "Menjaga persatuan dan kesatuan bangsa Indonesia yang majemuk agar seluruh wilayah Nusantara tetap bersatu dalam NKRI",
            distractors = listOf(
                "Menyesuaikan naskah dengan tekanan pemerintahan pendudukan Jepang",
                "Mempersingkat naskah pembukaan agar mudah dihafalkan pelajar",
                "Mengikuti usulan delegasi negara tetangga di Asia Tenggara",
                "Menghapus seluruh unsur nilai keagamaan dari dasar negara"
            ),
            explanation = "Perubahan tujuh kata pada sila pertama Piagam Jakarta menjadi 'Ketuhanan Yang Maha Esa' disepakati demi merangkul keberagaman masyarakat Indonesia bagian timur dan menjaga keutuhan persatuan nasional."
        ),
        twk(
            id = "TWK_042",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Berdasarkan Pasal 7 UUD NRI Tahun 1945 hasil amandemen pertama, masa jabatan Presiden dan Wakil Presiden adalah lima tahun, dan sesudahnya dapat dipilih kembali dalam jabatan yang sama hanya untuk...",
            correctText = "Satu kali masa jabatan",
            distractors = listOf(
                "Dua kali masa jabatan berturut-turut",
                "Tidak terbatas sepanjang dipilih rakyat",
                "Satu kali lagi jika disetujui MPR",
                "Tiga periode maksimal"
            ),
            explanation = "Pasal 7 UUD NRI 1945 (Amandemen I tahun 1999) membatasi masa jabatan Presiden dan Wakil Presiden selama lima tahun dan dapat dipilih kembali dalam jabatan yang sama hanya untuk satu kali masa jabatan (maksimal 2 periode)."
        ),
        twk(
            id = "TWK_043",
            subTopic = "Nasionalisme • Kongres Perempuan",
            prompt = "Tonggak bersatunya organisasi pergerakan perempuan Indonesia melalui Kongres Perempuan Indonesia I diselenggarakan pada tanggal 22 Desember 1928 di Yogyakarta, yang kemudian diperingati setiap tahun sebagai...",
            correctText = "Hari Ibu",
            distractors = listOf(
                "Hari Kartini",
                "Hari Kebangkitan Perempuan",
                "Hari Keluarga Nasional",
                "Hari Kesaktian Pancasila"
            ),
            explanation = "Kongres Perempuan Indonesia I (22–25 Desember 1928 di Yogyakarta) mempersatukan organisasi perempuan Nusantara untuk memperjuangkan pendidikan dan hak perempuan. Tanggal 22 Desember ditetapkan sebagai Hari Ibu melalui Dekrit Presiden No. 316 Tahun 1959."
        ),
        twk(
            id = "TWK_044",
            subTopic = "Pilar Negara • NKRI & Otonomi Daerah",
            prompt = "Dalam penyelenggaraan pemerintahan daerah menurut Pasal 18 ayat (5) UUD NRI 1945, pemerintah daerah menjalankan otonomi seluas-luasnya, kecuali urusan pemerintahan yang oleh undang-undang ditentukan sebagai urusan...",
            correctText = "Pemerintah Pusat",
            distractors = listOf(
                "Dewan Perwakilan Daerah",
                "Pemerintah Provinsi perbatasan",
                "Mahkamah Agung",
                "Majelis Permusyawaratan Rakyat"
            ),
            explanation = "Pasal 18 ayat (5) UUD NRI 1945 berbunyi: 'Pemerintah daerah menjalankan otonomi seluas-luasnya, kecuali urusan pemerintahan yang oleh undang-undang ditentukan sebagai urusan Pemerintah Pusat.'"
        ),
        twk(
            id = "TWK_045",
            subTopic = "Integritas • Zona Integritas",
            prompt = "Predikat unit kerja instansi pemerintah yang telah memenuhi sebagian besar manajemen perubahan, penataan tatalaksana, sistem SDM, akuntabilitas, pengawasan, serta peningkatan kualitas pelayanan publik bebas korupsi disebut...",
            correctText = "Wilayah Bebas dari Korupsi (WBK)",
            distractors = listOf(
                "Wilayah Administrasi Tertutup",
                "Satuan Kerja Mandiri Khusus",
                "Zona Netralitas Birokrasi",
                "Kantor Layanan Konvensional"
            ),
            explanation = "Dalam PermenPAN-RB tentang Pembangunan Zona Integritas, unit kerja yang berhasil mencegah KKN dan meningkatkan kualitas layanan publik memperoleh predikat WBK (Wilayah Bebas dari Korupsi) sebelum meningkat ke WBBM (Wilayah Birokrasi Bersih dan Melayani)."
        ),
        twk(
            id = "TWK_046",
            subTopic = "Bahasa Indonesia • Huruf Miring EYD V",
            prompt = "Penggunaan huruf miring berikut ini yang SESUAI dengan pedoman EYD V adalah...",
            correctText = "Nama ilmiah padi yang dibudidayakan di lahan tersebut adalah *Oryza sativa*.",
            distractors = listOf(
                "Judul buku *Pedoman Umum Ejaan* tidak boleh dicetak miring dalam kalimat.",
                "Kata serapan yang sudah baku seperti *sistem* dan *risiko* wajib dimiringkan.",
                "Nama instansi pemerintah seperti *Badan Kepegawaian Negara* ditulis miring.",
                "Singkatan gelar akademik seperti *S.Kom.* harus ditulis dengan huruf miring."
            ),
            explanation = "Menurut EYD V, huruf miring dipakai untuk: (1) menuliskan judul buku/surat kabar/majalah dalam kalimat, (2) menegaskan huruf/kata, dan (3) menuliskan kata atau ungkapan bahasa daerah/bahasa asing termasuk nama ilmiah (*Oryza sativa*)."
        ),
        twk(
            id = "TWK_047",
            subTopic = "Pilar Negara • Bhinneka Tunggal Ika",
            prompt = "Sikap memaksakan budaya daerah sendiri sebagai yang paling unggul serta meremehkan kebudayaan suku lain di Indonesia bertentangan dengan semangat Bhinneka Tunggal Ika. Sikap semacam ini dikenal sebagai...",
            correctText = "Etnosentrisme",
            distractors = listOf(
                "Nasionalisme",
                "Patriotisme",
                "Multikulturalisme",
                "Pluralisme"
            ),
            explanation = "Etnosentrisme adalah kecenderungan menilai budaya lain berdasarkan standar budayanya sendiri dan menganggap budayanya paling superior, yang berpotensi mengancam persatuan bangsa majemuk."
        ),
        twk(
            id = "TWK_048",
            subTopic = "Bela Negara • Ketahanan Nasional",
            prompt = "Dalam konsepsi Ketahanan Nasional Indonesia (Astagrata), tiga aspek alamiah yang bersifat statis dan meliputi letak geografi, keadaan kekayaan alam, serta keadaan dan kemampuan penduduk disebut...",
            correctText = "Trigatra",
            distractors = listOf("Pancagatra", "Wawasan Nusantara", "Saptamarga", "Dwikora"),
            explanation = "Astagrata terdiri atas Trigatra (aspek alamiah: geografi, sumber kekayaan alam, demografi) dan Pancagatra (aspek sosial: ideologi, politik, ekonomi, sosial budaya, pertahanan keamanan)."
        ),
        twk(
            id = "TWK_049",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Pasal 28D ayat (3) UUD NRI Tahun 1945 menjamin hak konstitusional warga negara yang sangat relevan dengan seleksi CPNS terbuka dan transparan, yaitu hak untuk...",
            correctText = "Memperoleh kesempatan yang sama dalam pemerintahan",
            distractors = listOf(
                "Mendapatkan subsidi perumahan negara secara cuma-cuma",
                "Menolak kewajiban membayar pajak penghasilan",
                "Membentuk pengadilan adat terpisah dari peradilan negara",
                "Memilih kewarganegaraan ganda secara bersamaan"
            ),
            explanation = "Pasal 28D ayat (3) UUD NRI 1945 berbunyi: 'Setiap warga negara berhak memperoleh kesempatan yang sama dalam pemerintahan,' yang menjadi landasan sistem merit dan kesetaraan akses seleksi ASN."
        ),
        twk(
            id = "TWK_050",
            subTopic = "Nasionalisme • Serangan Umum 1 Maret 1949",
            prompt = "Salah satu dampak diplomatik utama dari Serangan Umum 1 Maret 1949 di Yogyakarta terhadap perjuangan pengakuan kedaulatan RI di tingkat internasional adalah...",
            correctText = "Membuktikan kepada dunia internasional dan PBB bahwa TNI serta Pemerintah RI masih ada dan memiliki kekuatan",
            distractors = listOf(
                "Mengakhiri seluruh perjanjian Linggarjati dan Renville secara sepihak",
                "Memaksa Sekutu menyerahkan wilayah Papua Barat pada hari yang sama",
                "Membubarkan Kabinet Hatta dan membentuk negara serikat",
                "Memindahkan ibu kota negara secara permanen ke Bukittinggi"
            ),
            explanation = "Serangan Umum 1 Maret 1949 mematahkan propaganda Belanda di PBB yang mengklaim RI sudah hancur setelah Agresi Militer II, sehingga membuka jalan menuju Perjanjian Roem-Royen dan KMB."
        ),
        twk(
            id = "TWK_051",
            subTopic = "Integritas • Netralitas ASN",
            prompt = "Berdasarkan UU No. 20 Tahun 2023 tentang Aparatur Sipil Negara, asas netralitas mewajibkan setiap pegawai ASN untuk...",
            correctText = "Tidak berpihak dari segala bentuk pengaruh manapun dan tidak memihak kepada kepentingan siapa pun dalam kontestasi politik praktis",
            distractors = listOf(
                "Tidak menggunakan hak pilihnya pada bilik suara saat pemilu berlangsung",
                "Wajib menjadi juru kampanye program kerja kepala daerah petahana",
                "Mengikuti arahan partai politik pemenang pemilu di wilayah kerjanya",
                "Memberikan fasilitas kendaraan dinas untuk kegiatan sosial partai politik"
            ),
            explanation = "ASN tetap memiliki hak pilih secara rahasia di TPS, tetapi wajib menjaga netralitas dengan tidak terlibat kampanye, tidak memakai atribut partai, dan tidak menyalahgunakan fasilitas/jabatan negara untuk kepentingan politik."
        ),
        twk(
            id = "TWK_052",
            subTopic = "Bahasa Indonesia • Simpulan Paragraf",
            prompt = "Bacalah teks berikut: 'Pelayanan publik berbasis elektronik memangkas waktu antrean tatap muka hingga 60 persen. Selain itu, pelacakan status berkas secara real-time menutup celah praktik percaloan karena pemohon dapat memantau proses langsung dari ponsel.' Simpulan paling tepat dari paragraf tersebut adalah...",
            correctText = "Digitalisasi layanan publik meningkatkan efisiensi waktu sekaligus memperkuat transparansi pencegahan pungli.",
            distractors = listOf(
                "Seluruh kantor pelayanan fisik harus segera ditutup permanen.",
                "Pemohon wajib membeli ponsel terbaru agar dapat mengurus dokumen.",
                "Praktik percaloan hanya terjadi pada antrean tatap muka di pagi hari.",
                "Waktu antrean tatap muka tidak berpengaruh terhadap kepuasan masyarakat."
            ),
            explanation = "Simpulan merangkum dua premis utama paragraf: efisiensi pemangkasan waktu antrean (60%) dan transparansi pelacakan berkas yang menutup celah percaloan."
        ),
        twk(
            id = "TWK_053",
            subTopic = "Pilar Negara • Pancasila Sila 4",
            prompt = "Dalam pengambilan keputusan rapat instansi melalui musyawarah untuk mufakat, apabila terdapat perbedaan pendapat yang tajam namun akhirnya diputuskan secara bersama, sikap yang sesuai dengan Sila ke-4 Pancasila adalah...",
            correctText = "Menerima dan melaksanakan hasil keputusan musyawarah dengan iktikad baik dan rasa tanggung jawab",
            distractors = listOf(
                "Melaksanakan keputusan hanya jika usulan pribadi yang disetujui mayoritas",
                "Menolak menandatangani daftar hadir rapat sebagai bentuk protes permanen",
                "Menunda pelaksanaan tugas sampai diadakan voting ulang pekan depan",
                "Membentuk kelompok kerja tandingan di luar keputusan rapat resmi"
            ),
            explanation = "Butir pengamalan Sila ke-4 Pancasila menegaskan bahwa keputusan yang diambil melalui musyawarah harus dipertanggungjawabkan secara moral serta diterima dan dilaksanakan dengan iktikad baik oleh seluruh peserta."
        ),
        twk(
            id = "TWK_054",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Menurut Pasal 24A ayat (1) UUD NRI Tahun 1945, Mahkamah Agung berwenang mengadili pada tingkat kasasi serta menguji peraturan perundang-undangan...",
            correctText = "Di bawah undang-undang terhadap undang-undang",
            distractors = listOf(
                "Undang-undang terhadap Undang-Undang Dasar",
                "Ketetapan MPR terhadap konvensi internasional",
                "Putusan Mahkamah Konstitusi terhadap peraturan pemerintah",
                "Anggaran Pendapatan dan Belanja Negara terhadap peraturan menteri"
            ),
            explanation = "Pembagian kewenangan uji materiil di Indonesia: Mahkamah Konstitusi menguji UU terhadap UUD (Pasal 24C), sedangkan Mahkamah Agung menguji peraturan perundang-undangan di bawah UU (seperti PP, Perpres, Perda) terhadap UU (Pasal 24A)."
        ),
        twk(
            id = "TWK_055",
            subTopic = "Nasionalisme • Perhimpunan Indonesia",
            prompt = "Organisasi mahasiswa Indonesia di Belanda yang pada tahun 1925 mengeluarkan Manifesto Politik berisi prinsip kesatuan nasional, solidaritas, non-kooperasi, dan swadaya adalah...",
            correctText = "Perhimpunan Indonesia",
            distractors = listOf(
                "Jong Java",
                "Tri Koro Dharmo",
                "Taman Siswa",
                "Gerindo"
            ),
            explanation = "Perhimpunan Indonesia (dipimpin Mohammad Hatta, Ali Sastroamidjojo, dkk.) menegaskan istilah 'Indonesia' secara politik dan merumuskan 4 pokok perjuangan dalam Manifesto 1925: kesatuan nasional, solidaritas, non-kooperasi, dan swadaya."
        ),
        twk(
            id = "TWK_056",
            subTopic = "Bela Negara • Nilai Dasar",
            prompt = "Seorang analis data instansi pemerintah secara sukarela meluangkan waktu akhir pekan untuk mengajar literasi digital dan pencegahan hoaks bagi warga di kampungnya. Perilaku tersebut mencerminkan nilai bela negara...",
            correctText = "Sadar berbangsa dan bernegara serta cinta tanah air melalui kontribusi keahlian bagi masyarakat",
            distractors = listOf(
                "Kepentingan pribadi untuk mencari popularitas di media sosial",
                "Pelanggaran jam kerja pegawai negeri di luar kantor",
                "Kewajiban militer wajib bagi seluruh aparatur sipil",
                "Upaya komersialisasi pengetahuan teknologi informasi"
            ),
            explanation = "Bela negara tidak selalu bersifat fisik/militer; mengamalkan keahlian profesional untuk mencerdaskan masyarakat dan menangkal disinformasi merupakan implementasi nyata kesadaran berbangsa dan cinta tanah air."
        ),
        twk(
            id = "TWK_057",
            subTopic = "Bahasa Indonesia • Konjungsi Antarkalimat",
            prompt = "Penggunaan konjungsi antarkalimat yang tepat pada awal kalimat kedua adalah: 'Tim verifikasi telah memeriksa seluruh berkas pelamar tahap pertama. ____, masih terdapat beberapa dokumen yang memerlukan klarifikasi lanjutan.'",
            correctText = "Namun",
            distractors = listOf("Tetapi", "Sedangkan", "Melainkan", "Sehingga"),
            explanation = "Dalam kaidah EYD V, 'Namun,' merupakan konjungsi antarkalimat yang tepat di awal kalimat (diikuti koma) untuk menyatakan pertentangan, sedangkan 'tetapi', 'sedangkan', dan 'melainkan' adalah konjungsi intrakalimat."
        ),
        twk(
            id = "TWK_058",
            subTopic = "Pilar Negara • UUD 1945 Kesejahteraan Sosial",
            prompt = "Ketentuan konstitusional bahwa 'Fakir miskin dan anak-anak yang terlantar dipelihara oleh negara' serta kewajiban negara mengembangkan sistem jaminan sosial bagi seluruh rakyat terdapat pada UUD NRI 1945 Pasal...",
            correctText = "34 ayat (1) dan ayat (2)",
            distractors = listOf(
                "31 ayat (1) dan ayat (2)",
                "32 ayat (1) dan ayat (2)",
                "29 ayat (1) dan ayat (2)",
                "28H ayat (3) dan ayat (4)"
            ),
            explanation = "Pasal 34 UUD NRI 1945 mengatur jaminan kesejahteraan sosial: ayat (1) fakir miskin dan anak terlantar dipelihara negara; ayat (2) pengembangan sistem jaminan sosial; ayat (3) penyediaan fasilitas pelayanan kesehatan dan pelayanan umum yang layak."
        ),
        twk(
            id = "TWK_059",
            subTopic = "Integritas • Kode Etik ASN",
            prompt = "Seorang staf IT di dinas kependudukan diminta oleh kenalannya untuk memberikan data nomor induk kependudukan dan alamat warga tertentu di luar prosedur resmi. Sikap berintegritas yang wajib diambil adalah...",
            correctText = "Menolak permintaan tersebut tegas karena data pribadi warga dilindungi kerahasiaannya oleh undang-undang dan kode etik ASN",
            distractors = listOf(
                "Memberikan sebagian data saja tanpa nomor telepon agar tidak dianggap membocorkan penuh",
                "Meminta kenalan tersebut mengganti biaya operasional jika ingin melihat layar komputer",
                "Mengirimkan data melalui pesan pribadi dengan syarat segera dihapus setelah dibaca",
                "Menyerahkan data asalkan digunakan untuk keperluan survei pemasaran"
            ),
            explanation = "ASN wajib menjaga kerahasiaan data pribadi dan informasi negara (UU Perlindungan Data Pribadi & Kode Etik ASN) serta menolak segala akses informasi di luar kewenangan dan prosedur hukum."
        ),
        twk(
            id = "TWK_060",
            subTopic = "Nasionalisme • KMB 1949",
            prompt = "Konferensi Meja Bundar (KMB) di Den Haag pada tahun 1949 menghasilkan pengakuan kedaulatan Indonesia oleh Kerajaan Belanda, namun menyisakan satu persoalan wilayah yang baru diselesaikan pada tahun 1962–1969, yaitu masalah...",
            correctText = "Irian Barat (Papua)",
            distractors = listOf(
                "Kepulauan Natuna",
                "Sabang dan Merauke",
                "Kepulauan Maluku",
                "Pulau Miangas"
            ),
            explanation = "Dalam hasil KMB 1949, penyerahan kedaulatan atas Irian Barat ditunda selama satu tahun dan berlarut hingga memicu operasi Trikora, Perjanjian New York 1962, serta Pepera 1969 yang mengukuhkan Irian Barat sebagai bagian sah NKRI."
        ),
        twk(
            id = "TWK_061",
            subTopic = "Pilar Negara • Pancasila",
            prompt = "Kedudukan Pancasila sebagai sumber dari segala sumber hukum negara di Indonesia ditegaskan secara eksplisit dalam...",
            correctText = "Pasal 2 Undang-Undang Nomor 12 Tahun 2011 tentang Pembentukan Peraturan Perundang-undangan",
            distractors = listOf(
                "Pasal 1 ayat (1) Undang-Undang Dasar NRI Tahun 1945",
                "Ketetapan MPR Nomor XVII/MPR/1998",
                "Undang-Undang Nomor 39 Tahun 1999 tentang Hak Asasi Manusia",
                "Dekrit Presiden Tanggal 5 Juli 1959"
            ),
            explanation = "Pasal 2 UU No. 12 Tahun 2011 (yang diperbarui dengan UU No. 13 Tahun 2022) menyatakan secara tegas: 'Pancasila merupakan sumber segala sumber hukum negara', sedangkan UUD NRI 1945 adalah hukum dasar dalam peraturan perundang-undangan."
        ),
        twk(
            id = "TWK_062",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Berdasarkan Pasal 14 ayat (1) dan ayat (2) UUD NRI Tahun 1945 hasil amandemen, Presiden memberi grasi dan rehabilitasi dengan memperhatikan pertimbangan ____, sedangkan memberi amnesti dan abolisi dengan memperhatikan pertimbangan ____.",
            correctText = "Mahkamah Agung; Dewan Perwakilan Rakyat",
            distractors = listOf(
                "Dewan Perwakilan Rakyat; Mahkamah Agung",
                "Mahkamah Konstitusi; Komisi Yudisial",
                "Majelis Permusyawaratan Rakyat; Mahkamah Agung",
                "Komisi Yudisial; Dewan Perwakilan Daerah"
            ),
            explanation = "Pasal 14 UUD NRI 1945 membedakan pertimbangan hak prerogatif Presiden: ayat (1) grasi & rehabilitasi memperhatikan pertimbangan Mahkamah Agung (ranah yudikatif); ayat (2) amnesti & abolisi memperhatikan pertimbangan DPR (ranah politis)."
        ),
        twk(
            id = "TWK_063",
            subTopic = "Pilar Negara • NKRI & Geopolitik",
            prompt = "Batas wilayah laut Indonesia tempat negara pantai memiliki hak berdaulat untuk mengeksplorasi dan mengeksploitasi sumber daya alam hayati maupun non-hayati sejauh maksimal 200 mil laut dari garis pangkal disebut...",
            correctText = "Zona Ekonomi Eksklusif (ZEE)",
            distractors = listOf(
                "Laut Teritorial",
                "Zona Tambahan",
                "Perairan Pedalaman",
                "Landas Benua Bebas"
            ),
            explanation = "Menurut UNCLOS 1982 dan UU No. 5 Tahun 1983, Laut Teritorial berjarak 12 mil laut (kedaulatan penuh), Zona Tambahan 24 mil laut, dan ZEE hingga 200 mil laut diukur dari garis pangkal kepulauan (hak berdaulat sumber daya)."
        ),
        twk(
            id = "TWK_064",
            subTopic = "Pilar Negara • Bhinneka Tunggal Ika",
            prompt = "Salah satu prinsip utama dalam implementasi Bhinneka Tunggal Ika yang berarti semboyan ini tidak mendorong pengelompokan eksklusif maupun penghilangan identitas budaya daerah, melainkan merajut keberagaman menjadi kekuatan bersama disebut prinsip...",
            correctText = "Inklusif dan konvergen (non-sektarian)",
            distractors = listOf(
                "Asimilasi paksa tunggal",
                "Segregasi teritorial budaya",
                "Eksklusivisme etnis dominan",
                "Sentralisasi budaya seragam"
            ),
            explanation = "Bhinneka Tunggal Ika bersifat inklusif (tidak memandang golongan sendiri paling benar), konvergen (perbedaan tidak untuk dipertentangkan melainkan dipertemukan), dan non-sektarian."
        ),
        twk(
            id = "TWK_065",
            subTopic = "Nasionalisme • Sejarah Proklamasi",
            prompt = "Naskah teks Proklamasi Kemerdekaan Indonesia yang autentik dan ditandatangani oleh Soekarno-Hatta atas nama bangsa Indonesia diketik oleh...",
            correctText = "Sayuti Melik",
            distractors = listOf(
                "B.M. Diah",
                "Achmad Soebardjo",
                "Sukarni",
                "Latief Hendraningrat"
            ),
            explanation = "Setelah naskah konsep proklamasi ditulis tangan oleh Soekarno bersama Hatta dan Achmad Soebardjo di rumah Laksamana Maeda, Sayuti Melik mengetik naskah autentik tersebut dengan beberapa perubahan redaksional ('tempoh' → 'tempo', 'wakil-wakil bangsa Indonesia' → 'atas nama bangsa Indonesia')."
        ),
        twk(
            id = "TWK_066",
            subTopic = "Integritas • Anti-Korupsi",
            prompt = "Dalam Undang-Undang Nomor 31 Tahun 1999 jo. UU Nomor 20 Tahun 2001, terdapat 30 jenis tindak pidana korupsi yang dikelompokkan menjadi 7 kelompok besar. Berikut ini yang BUKAN termasuk 7 kelompok tindak pidana korupsi tersebut adalah...",
            correctText = "Pelanggaran ketertiban lalu lintas jalan raya",
            distractors = listOf(
                "Kerugian keuangan negara",
                "Suap-menyuap",
                "Penggelapan dalam jabatan",
                "Pemerasan dan perbuatan curang"
            ),
            explanation = "Tujuh kelompok besar tipikor menurut UU Tipikor meliputi: (1) Kerugian keuangan negara, (2) Suap-menyuap, (3) Penggelapan dalam jabatan, (4) Pemerasan, (5) Perbuatan curang, (6) Benturan kepentingan dalam pengadaan, dan (7) Gratifikasi."
        ),
        twk(
            id = "TWK_067",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Apabila DPR tidak menyetujui Rancangan Anggaran Pendapatan dan Belanja Negara (RAPBN) yang diusulkan oleh Presiden, maka sesuai Pasal 23 ayat (3) UUD NRI Tahun 1945 pemerintah menjalankan...",
            correctText = "Anggaran Pendapatan dan Belanja Negara tahun yang lalu",
            distractors = listOf(
                "Peraturan Pemerintah Pengganti Undang-Undang tentang APBN baru",
                "Anggaran darurat yang ditetapkan sepihak oleh Menteri Keuangan",
                "Pemungutan pajak tambahan tanpa persetujuan parlemen",
                "Pembubaran Dewan Perwakilan Rakyat oleh Presiden"
            ),
            explanation = "Pasal 23 ayat (3) UUD NRI 1945 menjamin keberlangsungan roda pemerintahan dengan menyatakan: 'Apabila Dewan Perwakilan Rakyat tidak menyetujui rancangan anggaran pendapatan dan belanja negara yang diusulkan oleh Presiden, Pemerintah menjalankan Anggaran Pendapatan dan Belanja Negara tahun yang lalu.'"
        ),
        twk(
            id = "TWK_068",
            subTopic = "Pilar Negara • Pancasila Sila 2",
            prompt = "Pengiriman tim medis kemanusiaan Indonesia untuk membantu korban gempa bumi di negara sahabat tanpa membeda-bedakan ras maupun agama merupakan pengamalan nilai Pancasila khususnya sila...",
            correctText = "Kemanusiaan yang Adil dan Beradab",
            distractors = listOf(
                "Ketuhanan Yang Maha Esa",
                "Persatuan Indonesia",
                "Kerakyatan yang Dipimpin oleh Hikmat Kebijaksanaan",
                "Keadilan Sosial bagi Seluruh Rakyat Indonesia"
            ),
            explanation = "Butir pengamalan Sila ke-2 Pancasila mencakup mengakui persamaan derajat, mengembangkan sikap saling mencintai sesama manusia, dan menjunjung tinggi nilai-nilai kemanusiaan termasuk solidaritas internasional."
        ),
        twk(
            id = "TWK_069",
            subTopic = "Nasionalisme • Politik Luar Negeri",
            prompt = "Indonesia menyelenggarakan Konferensi Asia-Afrika (KAA) tahun 1955 di Bandung yang melahirkan Dasasila Bandung. Prinsip politik luar negeri Indonesia yang tercermin dalam peran tersebut adalah...",
            correctText = "Bebas dan aktif",
            distractors = listOf(
                "Isolasionisme regional",
                "Aliansi militer blok barat",
                "Netralitas pasif tertutup",
                "Ekspansionisme maritim"
            ),
            explanation = "Politik luar negeri Indonesia bersifat 'bebas' (tidak memihak blok kekuatan militer mana pun) dan 'aktif' (turut serta aktif menciptakan perdamaian dunia dan menghapus penjajahan), sebagaimana diamanatkan Pembukaan UUD 1945 alinea ke-4."
        ),
        twk(
            id = "TWK_070",
            subTopic = "Bahasa Indonesia • EYD V",
            prompt = "Penulisan gabungan kata dan kata depan yang SELURUHNYA BENAR sesuai EYD V terdapat pada pilihan...",
            correctText = "tanggung jawab, kerja sama, pascasarjana, antarkota",
            distractors = listOf(
                "tanggungjawab, kerjasama, pasca sarjana, antar kota",
                "tanggung jawab, kerjasama, pascasarjana, antar kota",
                "tanggungjawab, kerja sama, pascasarjana, antarkota",
                "tanggung jawab, kerja sama, pasca sarjana, antarkota"
            ),
            explanation = "Menurut EYD V: gabungan kata tanpa imbuhan ditulis terpisah ('tanggung jawab', 'kerja sama'), sedangkan bentuk terikat seperti 'pasca-' dan 'antar-' ditulis serangkai dengan kata berikutnya ('pascasarjana', 'antarkota')."
        ),
        twk(
            id = "TWK_071",
            subTopic = "Pilar Negara • MPR & UUD 1945",
            prompt = "Sesuai Pasal 37 UUD NRI Tahun 1945, usul perubahan pasal-pasal Undang-Undang Dasar dapat diagendakan dalam sidang Majelis Permusyawaratan Rakyat apabila diajukan oleh sekurang-kurangnya...",
            correctText = "1/3 dari jumlah anggota MPR",
            distractors = listOf(
                "1/2 ditambah satu dari jumlah anggota MPR",
                "2/3 dari jumlah anggota MPR",
                "1/4 dari jumlah anggota DPR",
                "3/4 dari jumlah anggota DPD"
            ),
            explanation = "Pasal 37 UUD NRI 1945 menetapkan: usul perubahan diajukan oleh minimal 1/3 jumlah anggota MPR; sidang dihadiri minimal 2/3 anggota MPR; dan putusan disetujui minimal 50% + 1 dari seluruh anggota MPR. Khusus bentuk NKRI tidak dapat dilakukan perubahan."
        ),
        twk(
            id = "TWK_072",
            subTopic = "Integritas • Sistem Pengendalian Intern",
            prompt = "Salah satu instrumen pencegahan korupsi dan pelanggaran kode etik di instansi pemerintah yang menyediakan saluran aman serta perlindungan identitas bagi pelapor dugaan pelanggaran disebut...",
            correctText = "Whistleblowing System (WBS)",
            distractors = listOf(
                "Electronic Performance Assessment",
                "Single Sign-On Portal",
                "Balanced Scorecard Matrix",
                "Crowdsourcing Procurement"
            ),
            explanation = "Whistleblowing System (WBS) adalah mekanisme penyampaian pengaduan dugaan tindak pidana atau pelanggaran kode etik oleh internal/eksternal organisasi dengan jaminan kerahasiaan dan perlindungan bagi pelapor."
        ),
        twk(
            id = "TWK_073",
            subTopic = "Bela Negara • Ancaman Siber & Ideologi",
            prompt = "Undang-Undang Nomor 23 Tahun 2019 mengelompokkan ancaman terhadap kedaulatan negara menjadi ancaman militer, ancaman non-militer, dan ancaman hibrida. Contoh ancaman hibrida adalah...",
            correctText = "Kombinasi serangan siber terhadap infrastruktur vital yang disertai operasi disinformasi dan sabotase bersenjata",
            distractors = listOf(
                "Bencana alam gempa bumi tektonik di wilayah pesisir",
                "Fluktuasi harga komoditas pangan musiman di pasar tradisional",
                "Latihan gabungan patroli keamanan laut antarnegara sahabat",
                "Migrasi penduduk antarkota akibat pertumbuhan industri"
            ),
            explanation = "Ancaman hibrida merupakan ancaman terpadu yang menggabungkan instrumen militer/konvensional dan non-militer (serangan siber, perang informasi, tekanan ekonomi, dan sabotase) secara bersamaan untuk melemahkan negara."
        ),
        twk(
            id = "TWK_074",
            subTopic = "Nasionalisme • Tokoh Kebangkitan",
            prompt = "Semboyan pendidikan nasional 'Ing Ngarsa Sung Tuladha, Ing Madya Mangun Karsa, Tut Wuri Handayani' dicetuskan oleh tokoh pergerakan dan pendiri Perguruan Taman Siswa pada tahun 1922, yaitu...",
            correctText = "Ki Hadjar Dewantara",
            distractors = listOf(
                "K.H. Ahmad Dahlan",
                "Dr. Cipto Mangoenkoesoemo",
                "Mohammad Sjafei",
                "Dewi Sartika"
            ),
            explanation = "Ki Hadjar Dewantara (R.M. Suwardi Suryaningrat) mendirikan Taman Siswa pada 3 Juli 1922 di Yogyakarta dan merumuskan trilogi kepemimpinan pendidikan tersebut; hari lahirnya 2 Mei diperingati sebagai Hari Pendidikan Nasional."
        ),
        twk(
            id = "TWK_075",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Pasal 22D ayat (1) dan ayat (2) UUD NRI Tahun 1945 mengatur bahwa Dewan Perwakilan Daerah (DPD) dapat mengajukan kepada DPR dan ikut membahas rancangan undang-undang yang berkaitan dengan...",
            correctText = "Otonomi daerah, hubungan pusat dan daerah, pembentukan dan pemekaran daerah, serta pengelolaan sumber daya alam",
            distractors = listOf(
                "Pengangkatan duta besar dan konsul di negara sahabat",
                "Penetapan status keadaan bahaya dan deklarasi perang",
                "Uji materi peraturan daerah terhadap UUD NRI 1945",
                "Pemilihan hakim agung dan hakim konstitusi secara langsung"
            ),
            explanation = "Pasal 22D UUD NRI 1945 memberi DPD kewenangan legislasi dan pengawasan terbatas pada isu kedaerahan: otonomi daerah, hubungan pusat-daerah, pemekaran/penggabungan daerah, pengelolaan SDA/ekonomi, serta perimbangan keuangan pusat-daerah."
        ),
        twk(
            id = "TWK_076",
            subTopic = "Pilar Negara • Pancasila sebagai Paradigma",
            prompt = "Menempatkan Pancasila sebagai paradigma pembangunan nasional berarti bahwa setiap kebijakan pembangunan ekonomi, teknologi, dan hukum di Indonesia harus...",
            correctText = "Berorientasi pada penghormatan martabat manusia, keadilan sosial, serta persatuan bangsa, bukan semata-mata pertumbuhan angka ekonomi",
            distractors = listOf(
                "Menghentikan pemanfaatan teknologi asing demi menjaga tradisi agraris",
                "Menyerahkan seluruh sektor layanan dasar kepada mekanisme pasar bebas murni",
                "Mengutamakan pembangunan di ibu kota sebelum menyentuh wilayah perbatasan",
                "Menghapus peraturan daerah agar seluruh provinsi seragam secara administratif"
            ),
            explanation = "Pancasila sebagai paradigma pembangunan menuntut pembangunan berkelanjutan yang berkeadilan sosial, menjunjung nilai kemanusiaan, religiusitas, demokrasi, dan pemerataan di seluruh Nusantara."
        ),
        twk(
            id = "TWK_077",
            subTopic = "Bahasa Indonesia • EYD V Angka & Bilangan",
            prompt = "Penulisan angka dan bilangan yang TEPAT dalam teks resmi menurut kaidah EYD V adalah...",
            correctText = "Sebanyak 15 peserta dari tiga kabupaten mengikuti pelatihan selama dua hari.",
            distractors = listOf(
                "Sebanyak lima belas peserta dari 3 kabupaten mengikuti pelatihan selama 2 hari.",
                "15 peserta dari tiga kabupaten mengikuti pelatihan selama dua hari.",
                "Sebanyak 15 peserta dari 3 kabupaten mengikuti pelatihan selama dua hari.",
                "Sebanyak lima belas peserta dari tiga kabupaten mengikuti pelatihan selama 2 hari."
            ),
            explanation = "Menurut EYD V: bilangan yang dapat dinyatakan dengan satu kata ditulis dengan huruf ('tiga', 'dua'), sedangkan bilangan lebih dari satu kata ('15') ditulis dengan angka. Selain itu, angka tidak boleh diletakkan di awal kalimat."
        ),
        twk(
            id = "TWK_078",
            subTopic = "Pilar Negara • Lambang Negara",
            prompt = "Jumlah helai bulu pada burung Garuda Pancasila melambangkan tanggal Proklamasi Kemerdekaan Indonesia 17 Agustus 1945. Bagian yang berjumlah 19 helai terletak pada...",
            correctText = "Pangkal ekor (di bawah perisai)",
            distractors = listOf(
                "Masing-masing sayap",
                "Leher Garuda",
                "Ujung ekor",
                "Perisai tengah"
            ),
            explanation = "Makna jumlah bulu Garuda Pancasila: 17 helai pada masing-masing sayap (tanggal 17), 8 helai pada ekor (bulan Agustus), 19 helai di bawah perisai/pangkal ekor dan 45 helai di leher (tahun 1945)."
        ),
        twk(
            id = "TWK_079",
            subTopic = "Integritas • Budaya Kejujuran ASN",
            prompt = "Seorang pegawai mendapatkan kelebihan pembayaran uang perjalanan dinas akibat kesalahan hitung bendahara setelah kegiatan selesai. Perilaku integritas yang benar sesuai aturan perbendaharaan negara adalah...",
            correctText = "Segera melaporkan dan mengembalikan seluruh kelebihan pembayaran tersebut ke kas negara melalui bendahara pengeluaran",
            distractors = listOf(
                "Menyimpan selisih dana tersebut untuk biaya konsumsi rapat tim berikutnya",
                "Mendiamkannya karena kesalahan hitung bukan berasal dari pihak penerima",
                "Menunggu hasil pemeriksaan BPK tahun depan sebelum mengembalikan dana",
                "Membagi rata kelebihan dana kepada seluruh peserta perjalanan dinas"
            ),
            explanation = "Prinsip akuntabilitas keuangan negara (UU Perbendaharaan Negara) dan integritas ASN mewajibkan pengembalian setiap kelebihan bayar yang bukan haknya ke kas negara secara transparan."
        ),
        twk(
            id = "TWK_080",
            subTopic = "Nasionalisme • Peran Tokoh Daerah",
            prompt = "Sultan Syarif Kasim II dari Kerajaan Siak Sri Indrapura dikenal dalam sejarah nasional Indonesia karena keteladanan nasionalismenya segera setelah Proklamasi 1945, yaitu...",
            correctText = "Menyatakan dukungan penuh bergabung dengan NKRI dan menyerahkan mahkota serta harta kerajaan senilai jutaan gulden untuk perjuangan kemerdekaan",
            distractors = listOf(
                "Menuntut status negara bagian terpisah di Sumatra bagian timur",
                "Memimpin pertempuran laut di Selat Bali melawan tentara Sekutu",
                "Menulis naskah rancangan Undang-Undang Dasar Sementara 1950",
                "Membentuk bank sentral pertama di Yogyakarta pada tahun 1946"
            ),
            explanation = "Sultan Syarif Kasim II segera menyatakan Kesultanan Siak sebagai bagian dari RI dan menyumbangkan harta kekayaan kerajaannya (13 juta gulden) untuk modal perjuangan mempertahankan kemerdekaan RI."
        ),
        twk(
            id = "TWK_081",
            subTopic = "Pilar Negara • UUD 1945",
            prompt = "Bentuk negara Indonesia adalah Negara Kesatuan yang berbentuk Republik. Ketentuan mengenai bentuk Negara Kesatuan Republik Indonesia ini ditegaskan dalam Pasal 1 ayat (1) dan dikunci tidak dapat diubah oleh...",
            correctText = "Pasal 37 ayat (5) UUD NRI Tahun 1945",
            distractors = listOf(
                "Pasal 2 ayat (3) UUD NRI Tahun 1945",
                "Pasal 18B ayat (1) UUD NRI Tahun 1945",
                "Pasal 25A UUD NRI Tahun 1945",
                "Pasal 36A UUD NRI Tahun 1945"
            ),
            explanation = "Pasal 37 ayat (5) UUD NRI 1945 secara eksplisit menyatakan: 'Khusus mengenai bentuk Negara Kesatuan Republik Indonesia tidak dapat dilakukan perubahan.'"
        ),
        twk(
            id = "TWK_082",
            subTopic = "Bela Negara • Sumpah Jabatan ASN",
            prompt = "Salah satu kewajiban mendasar setiap pegawai ASN berdasarkan UU No. 20 Tahun 2023 yang mencerminkan kesetiaan ideologis dalam bela negara adalah...",
            correctText = "Setia dan taat pada Pancasila, UUD NRI Tahun 1945, Negara Kesatuan Republik Indonesia, dan pemerintahan yang sah",
            distractors = listOf(
                "Mengutamakan kepentingan golongan alumni di atas aturan instansi",
                "Menolak mutasi tugas ke wilayah tertinggal, terdepan, dan terluar (3T)",
                "Membatasi pelayanan publik hanya bagi warga ber-KTP daerah setempat",
                "Menyimpan dokumen publik yang seharusnya terbuka bagi masyarakat"
            ),
            explanation = "Pasal 24 UU No. 20 Tahun 2023 tentang ASN menetapkan kewajiban utama pegawai ASN untuk setia dan taat sepenuhnya pada Pancasila, UUD 1945, NKRI, dan pemerintah yang sah serta bersedia ditempatkan di seluruh wilayah NKRI."
        ),
        twk(
            id = "TWK_083",
            subTopic = "Bahasa Indonesia • Makna Kata & Imbuhan",
            prompt = "Imbuhan 'pe-an' yang menyatakan makna 'tempat' terdapat pada kata dalam kalimat...",
            correctText = "Pemukiman baru itu dilengkapi fasilitas air bersih dan taman bermain.",
            distractors = listOf(
                "Penilaian kinerja pegawai dilaksanakan setiap akhir semester.",
                "Pembangunan gedung arsip nasional rampung lebih cepat dari jadwal.",
                "Pengawasan internal dilakukan untuk mencegah penyalahgunaan anggaran.",
                "Pelaksanaan ujian CAT berlangsung tertib di seluruh lokasi."
            ),
            explanation = "'Pemukiman' (atau permukiman) merujuk pada kawasan/tempat bermukim, sedangkan 'penilaian', 'pembangunan', 'pengawasan', dan 'pelaksanaan' bermakna proses/hal/cara."
        ),
        twk(
            id = "TWK_084",
            subTopic = "Pilar Negara • Bhinneka Tunggal Ika",
            prompt = "Pasal 32 ayat (1) dan ayat (2) UUD NRI Tahun 1945 menjamin kebebasan masyarakat dalam memelihara dan mengembangkan nilai-nilai budayanya serta menegaskan bahwa negara menghormati dan memelihara ____ sebagai kekayaan budaya nasional.",
            correctText = "Bahasa daerah",
            distractors = listOf(
                "Hukum kolonial",
                "Mata uang lokal",
                "Paspor wilayah adat",
                "Sistem kasta sosial"
            ),
            explanation = "Pasal 32 ayat (2) UUD NRI 1945 berbunyi: 'Negara menghormati dan memelihara bahasa daerah sebagai kekayaan budaya nasional,' berdampingan dengan bahasa Indonesia sebagai bahasa negara (Pasal 36)."
        ),
        twk(
            id = "TWK_085",
            subTopic = "Nasionalisme • Peristiwa Rapat Raksasa Ikada",
            prompt = "Rapat Raksasa di Lapangan Ikada (Jakarta) pada 19 September 1945 memiliki arti penting bagi sejarah awal kemerdekaan Indonesia, yaitu...",
            correctText = "Menunjukkan dukungan rakyat secara langsung kepada pemerintah RI dan menumbuhkan kepercayaan diri rakyat menghadapi tentara asing",
            distractors = listOf(
                "Menetapkan hasil pemilihan umum pertama untuk memilih anggota Konstituante",
                "Menandatangani gencatan senjata resmi dengan Panglima Sekutu di Asia Tenggara",
                "Mengesahkan Undang-Undang Dasar 1945 oleh Panitia Persiapan Kemerdekaan",
                "Mengumumkan pemindahan ibu kota dari Jakarta ke Yogyakarta"
            ),
            explanation = "Meskipun dijaga ketat tentara Jepang bersenjata lengkap, ratusan ribu rakyat berkumpul di Lapangan Ikada mendengarkan pidato singkat Presiden Soekarno sebagai wujud tekad rakyat mempertahankan kemerdekaan RI."
        ),
        twk(
            id = "TWK_086",
            subTopic = "Integritas • Akuntabilitas Kinerja",
            prompt = "Dalam prinsip tata kelola pemerintahan yang baik (good governance), asas yang mengharuskan setiap penyelenggara negara membuka diri terhadap hak masyarakat untuk memperoleh informasi yang benar, jujur, dan tidak diskriminatif adalah asas...",
            correctText = "Keterbukaan (Transparansi)",
            distractors = listOf(
                "Kepastian hukum",
                "Proporsionalitas",
                "Kerahasiaan mutlak",
                "Sentralisasi komando"
            ),
            explanation = "Asas keterbukaan dalam UU No. 28 Tahun 1999 dan UU Keterbukaan Informasi Publik menjamin hak masyarakat mengakses informasi penyelenggaraan negara yang benar dan jujur dengan tetap memperhatikan perlindungan data pribadi dan rahasia negara."
        ),
        twk(
            id = "TWK_087",
            subTopic = "Pilar Negara • Pancasila Sila 1",
            prompt = "Kebebasan memeluk agama dan beribadah menurut agama dan kepercayaannya masing-masing dijamin oleh negara dalam UUD NRI 1945 Pasal 29 ayat (2), sekaligus mencerminkan sila pertama Pancasila yang menolak...",
            correctText = "Pemaksaan suatu agama atau kepercayaan kepada orang lain serta sikap intoleran antarumat beragama",
            distractors = listOf(
                "Kerja sama sosial antara pemeluk agama yang berbeda",
                "Pendidikan budi pekerti di sekolah negeri dan swasta",
                "Peringatan hari besar keagamaan secara damai",
                "Dialog kerukunan lintas iman di tingkat daerah"
            ),
            explanation = "Salah satu butir pengamalan Sila ke-1 Pancasila adalah 'Tidak memaksakan suatu agama dan kepercayaan terhadap Tuhan Yang Maha Esa kepada orang lain' dan membina kerukunan hidup di antara sesama umat beragama."
        ),
        twk(
            id = "TWK_088",
            subTopic = "Nasionalisme • Tritura 1966",
            prompt = "Tri Tuntutan Rakyat (Tritura) yang disuarakan oleh kesatuan aksi mahasiswa dan masyarakat pada Januari 1966 menuntut tiga hal pokok, yaitu pembubaran PKI, perombakan Kabinet Dwikora, dan...",
            correctText = "Penurunan harga barang kebutuhan pokok (perbaikan ekonomi)",
            distractors = listOf(
                "Pembubaran Dewan Perwakilan Rakyat Gotong Royong",
                "Pengembalian UUDS 1950 sebagai konstitusi sementara",
                "Pemutusan hubungan diplomatik dengan negara tetangga",
                "Penghapusan sistem otonomi daerah tingkat provinsi"
            ),
            explanation = "Isi lengkap Tritura (12 Januari 1966): (1) Bubarkan PKI beserta ormas-ormasnya, (2) Bersihkan/rombak Kabinet Dwikora dari unsur-unsur G30S, dan (3) Turunkan harga (perbaiki keadaan ekonomi rakyat yang saat itu mengalami hiperinflasi)."
        ),
        twk(
            id = "TWK_089",
            subTopic = "Bahasa Indonesia • Kesalahan Ejaan",
            prompt = "Manakah di antara kalimat berikut yang PENULISANNYA BAKU dan bebas dari kesalahan ejaan?",
            correctText = "Pengubahan jadwal ujian diumumkan secara resmi melalui portal instansi.",
            distractors = listOf(
                "Perubahan jadual ujian di umumkan secara resmi melalui portal instansi.",
                "Pengubahan jadwal ujian diumumkan secara resmi lewat sistim portal.",
                "Merubah jadwal ujian harus mendapat ijin tertulis dari panitia pusat.",
                "Di himbau seluruh peserta mencetak kartu ujian sebelum hari pelaksanaan."
            ),
            explanation = "Kata dasar 'ubah' + awalan 'meng-/peng-' yang tepat adalah 'mengubah/pengubahan' (bukan merubah), kata baku adalah 'jadwal' (bukan jadual), 'izin' (bukan ijin), 'sistem' (bukan sistim), dan verba pasif 'diimbau/diumumkan' ditulis serangkai."
        ),
        twk(
            id = "TWK_090",
            subTopic = "Pilar Negara • NKRI & Perbatasan",
            prompt = "Berdasarkan Pasal 25A UUD NRI Tahun 1945, Negara Kesatuan Republik Indonesia adalah sebuah negara kepulauan yang berciri Nusantara dengan wilayah yang batas-batas dan hak-haknya ditetapkan dengan...",
            correctText = "Undang-undang",
            distractors = listOf(
                "Peraturan Presiden",
                "Keputusan Menteri Dalam Negeri",
                "Peraturan Daerah Provinsi",
                "Nota Kesepahaman Kepala Daerah"
            ),
            explanation = "Pasal 25A UUD NRI 1945 berbunyi: 'Negara Kesatuan Republik Indonesia adalah sebuah negara kepulauan yang berciri Nusantara dengan wilayah yang batas-batas dan hak-haknya ditetapkan dengan undang-undang.'"
        ),
        twk(
            id = "TWK_091",
            subTopic = "Pilar Negara • Pancasila sebagai Ideologi Terbuka",
            prompt = "Pancasila sebagai ideologi terbuka mengandung tiga dimensi utama, yakni dimensi idealitas, dimensi normatif, dan dimensi realitas. Yang dimaksud dengan dimensi normatif adalah...",
            correctText = "Nilai-nilai Pancasila dijabarkan dalam suatu sistem norma konstitusi dan peraturan perundang-undangan agar operasional dalam kehidupan bernegara",
            distractors = listOf(
                "Nilai-nilai Pancasila hanya bersifat cita-cita utopis tanpa perlu diatur dalam hukum positif",
                "Setiap pasal undang-undang dapat menggantikan kedudukan nilai dasar Pancasila",
                "Ideologi negara berubah mengikuti tren politik global setiap pergantian kabinet",
                "Nilai adat daerah dilarang diakomodasi dalam peraturan daerah"
            ),
            explanation = "Tiga dimensi ideologi terbuka (Alfian): (1) Idealitas (mampu memberi harapan dan cita-cita), (2) Normatif (dijabarkan dalam sistem norma kenegaraan/hukum), dan (3) Realitas (mencerminkan kenyataan hidup yang berkembang di masyarakat)."
        ),
        twk(
            id = "TWK_092",
            subTopic = "Pilar Negara • UUD 1945 Kekuasaan Kehakiman",
            prompt = "Berdasarkan Pasal 24 ayat (2) UUD NRI Tahun 1945, kekuasaan kehakiman dilakukan oleh sebuah Mahkamah Agung dan badan peradilan yang berada di bawahnya dalam empat lingkungan peradilan, yaitu...",
            correctText = "Peradilan umum, peradilan agama, peradilan militer, dan peradilan tata usaha negara",
            distractors = listOf(
                "Peradilan negeri, peradilan adat, peradilan konstitusi, dan peradilan niaga",
                "Peradilan pidana, peradilan perdata, peradilan administrasi negara, dan peradilan pajak",
                "Peradilan agama, peradilan syariah, peradilan ekonomi, dan peradilan hubungan industrial",
                "Peradilan tinggi, peradilan kasasi, peradilan banding, dan peradilan khusus pemilu"
            ),
            explanation = "Pasal 24 ayat (2) UUD NRI 1945 menegaskan bahwa kekuasaan kehakiman dilakukan oleh sebuah Mahkamah Agung dan badan peradilan di bawahnya dalam lingkungan peradilan umum, lingkungan peradilan agama, lingkungan peradilan militer, lingkungan peradilan tata usaha negara, serta oleh sebuah Mahkamah Konstitusi."
        ),
        twk(
            id = "TWK_093",
            subTopic = "Pilar Negara • UUD 1945 Mahkamah Konstitusi",
            prompt = "Berikut ini yang merupakan kewenangan Mahkamah Konstitusi Republik Indonesia menurut Pasal 24C ayat (1) UUD NRI Tahun 1945 adalah...",
            correctText = "Menguji undang-undang terhadap Undang-Undang Dasar dan memutus perselisihan tentang hasil pemilihan umum",
            distractors = listOf(
                "Menguji peraturan pemerintah dan peraturan daerah terhadap undang-undang",
                "Memberi pertimbangan hukum kepada Presiden dalam pemberian grasi dan rehabilitasi",
                "Memeriksa pengelolaan dan tanggung jawab keuangan negara di tingkat pusat dan daerah",
                "Mengadili perkara kasasi tindak pidana korupsi yang diajukan penuntut umum"
            ),
            explanation = "Pasal 24C ayat (1) UUD NRI 1945 memberi 4 kewenangan MK (tingkat pertama dan terakhir yang putusannya bersifat final): menguji UU terhadap UUD, memutus sengketa kewenangan lembaga negara yang kewenangannya diberikan UUD, memutus pembubaran partai politik, dan memutus perselisihan hasil pemilu."
        ),
        twk(
            id = "TWK_094",
            subTopic = "Pilar Negara • NKRI & Otonomi Daerah",
            prompt = "Dalam penyelenggaraan pemerintahan daerah di Indonesia, terdapat enam urusan pemerintahan absolut yang sepenuhnya menjadi kewenangan Pemerintah Pusat dan tidak didesentralisasikan ke daerah. Urusan yang termasuk urusan pemerintahan absolut adalah...",
            correctText = "Politik luar negeri, pertahanan, keamanan, yustisi, moneter dan fiskal nasional, serta agama",
            distractors = listOf(
                "Pendidikan menengah, kesehatan masyarakat, pekerjaan umum, dan perhubungan darat",
                "Pariwisata daerah, koperasi, usaha mikro, dan pengelolaan sampah kota",
                "Pertanian tanaman pangan, perikanan budidaya, dan ketenagakerjaan lokal",
                "Penataan ruang kabupaten, perizinan bangunan, dan perpustakaan daerah"
            ),
            explanation = "Berdasarkan Pasal 10 UU No. 23 Tahun 2014 tentang Pemerintahan Daerah, 6 urusan pemerintahan absolut yang menjadi wewenang penuh Pemerintah Pusat adalah: politik luar negeri, pertahanan, keamanan, yustisi, moneter & fiskal nasional, dan agama."
        ),
        twk(
            id = "TWK_095",
            subTopic = "Pilar Negara • Bhinneka Tunggal Ika",
            prompt = "Semboyan 'Bhinneka Tunggal Ika' diambil dari Kakawin Sutasoma karangan Mpu Tantular pada masa Kerajaan Majapahit. Pesan historis asli dalam bait kakawin tersebut berkaitan erat dengan...",
            correctText = "Toleransi dan persatuan harmonis antara umat Hindu Siwa dan umat Buddha di tengah keragaman ajaran",
            distractors = listOf(
                "Penaklukan kerajaan-kerajaan di semenanjung selatan Asia oleh armada laut",
                "Penyeragaman seluruh bahasa daerah menjadi bahasa Jawa Kuno",
                "Pemisahan wilayah administratif berdasarkan kasta sosial masyarakat",
                "Penolakan seluruh pengaruh budaya luar dalam tata upacara istana"
            ),
            explanation = "Dalam Kakawin Sutasoma pupuh 139 bait 5, frasa 'Bhinneka Tunggal Ika Tan Hana Dharma Mangrwa' menegaskan bahwa meskipun jalan/ajaran Siwa dan Buddha tampak berbeda-beda, hakikat kebenarannya tetap satu jua—menjadi dasar filosofis toleransi Nusantara."
        ),
        twk(
            id = "TWK_096",
            subTopic = "Nasionalisme • Kongres Pemuda II 1928",
            prompt = "Pada peristiwa Kongres Pemuda II tanggal 28 Oktober 1928 yang melahirkan Sumpah Pemuda, lagu kebangsaan 'Indonesia Raya' ciptaan Wage Rudolf Supratman untuk pertama kalinya diperdengarkan di depan publik menggunakan...",
            correctText = "Alunan biola tanpa syair secara instrumental",
            distractors = listOf(
                "Paduan suara penuh lengkap dengan tiga stanza liriknya",
                "Siaran langsung radio niaga Batavia ke seluruh Hindia Belanda",
                "Iringan orkes simfoni dari gedung Volksraad",
                "Piringan hitam rekaman yang dibagikan kepada peserta kongres"
            ),
            explanation = "Untuk menghindari pembubaran acara oleh polisi rahasia kolonial Belanda (PID) yang mengawasi ketat kongres, W.R. Supratman memainkan melodi lagu 'Indonesia Raya' secara instrumental dengan gesekan biola."
        ),
        twk(
            id = "TWK_097",
            subTopic = "Integritas • Pengendalian Gratifikasi",
            prompt = "Menurut Pasal 12B ayat (1) UU Nomor 20 Tahun 2001 tentang Pemberantasan Tindak Pidana Korupsi, apabila nilai gratifikasi yang diterima pegawai negeri atau penyelenggara negara berjumlah Rp10.000.000,00 atau lebih, maka pembuktian bahwa gratifikasi tersebut bukan merupakan suap dilakukan oleh...",
            correctText = "Penerima gratifikasi (asas pembuktian terbalik)",
            distractors = listOf(
                "Penuntut umum di pengadilan tindak pidana korupsi",
                "Penyidik kepolisian bersama saksi pelapor",
                "Atasan langsung di instansi asal penerima",
                "Badan Pemeriksa Keuangan saat audit tahunan"
            ),
            explanation = "Pasal 12B ayat (1) UU No. 20 Tahun 2001 menetapkan asas pembuktian terbalik terbatas: jika nilai gratifikasi Rp10.000.000 atau lebih, penerima wajib membuktikan bahwa gratifikasi bukan suap; jika nilainya kurang dari Rp10.000.000, pembuktian dilakukan oleh penuntut umum."
        ),
        twk(
            id = "TWK_098",
            subTopic = "Pilar Negara • UUD 1945 Kewarganegaraan",
            prompt = "Pasal 26 ayat (1) UUD NRI Tahun 1945 menyatakan bahwa yang menjadi warga negara Indonesia ialah orang-orang bangsa Indonesia asli dan...",
            correctText = "Orang-orang bangsa lain yang disahkan dengan undang-undang sebagai warga negara",
            distractors = listOf(
                "Setiap orang asing yang telah bekerja di Indonesia minimal dua tahun",
                "Seluruh penduduk yang memiliki izin tinggal sementara dari imigrasi",
                "Orang-orang keturunan asing yang memiliki aset properti di Indonesia",
                "Penduduk daerah perbatasan yang terdaftar dalam sensus penduduk"
            ),
            explanation = "Pasal 26 ayat (1) UUD NRI 1945 berbunyi: 'Yang menjadi warga negara ialah orang-orang bangsa Indonesia asli dan orang-orang bangsa lain yang disahkan dengan undang-undang sebagai warga negara.'"
        ),
        twk(
            id = "TWK_099",
            subTopic = "Nasionalisme • Perjanjian Roem-Royen",
            prompt = "Dampak langsung dari tercapainya Persetujuan Roem-Royen pada 7 Mei 1949 bagi kelangsungan pemerintahan Republik Indonesia adalah...",
            correctText = "Pengembalian pemerintahan Republik Indonesia ke Yogyakarta serta penghentian tembak-menembak menuju Konferensi Meja Bundar",
            distractors = listOf(
                "Pengakuan kedaulatan penuh Indonesia atas wilayah Jawa, Sumatra, dan Madura saja",
                "Pembubaran seluruh laskar rakyat dan pembentukan Negara Indonesia Serikat seketika",
                "Pemindahan ibu kota sementara Republik Indonesia dari Yogyakarta ke Bukittinggi",
                "Penyerahan wilayah Irian Barat secara langsung kepada pemerintah RI"
            ),
            explanation = "Persetujuan Roem-Royen mengakhiri kebuntuan pasca-Agresi Militer Belanda II: Belanda sepakat membebaskan pemimpin RI yang ditawan di Bangka, mengembalikan pemerintahan RI ke Yogyakarta, dan menyiapkan KMB di Den Haag."
        ),
        twk(
            id = "TWK_100",
            subTopic = "Bela Negara • Nilai Dasar Bela Negara",
            prompt = "Undang-Undang Nomor 23 Tahun 2019 merumuskan lima nilai dasar Bela Negara. Berikut ini yang BUKAN merupakan salah satu dari lima nilai dasar Bela Negara tersebut adalah...",
            correctText = "Dominasi kelompok mayoritas atas wilayah perbatasan",
            distractors = listOf(
                "Cinta tanah air",
                "Sadar berbangsa dan bernegara",
                "Setia pada Pancasila sebagai ideologi negara",
                "Rela berkorban untuk bangsa dan negara serta memiliki kemampuan awal bela negara"
            ),
            explanation = "Lima nilai dasar Bela Negara menurut Pasal 7 ayat (3) UU No. 23 Tahun 2019: (1) Cinta tanah air, (2) Sadar berbangsa dan bernegara, (3) Setia pada Pancasila sebagai ideologi negara, (4) Rela berkorban untuk bangsa dan negara, dan (5) Kemampuan awal bela negara."
        ),
        twk(
            id = "TWK_101",
            subTopic = "Integritas • Netralitas ASN",
            prompt = "Seorang ASN diminta oleh kerabatnya yang menjadi calon kepala daerah untuk membagikan pamflet kampanye di grup percakapan warga kompleks serta memakai kendaraan dinas saat menghadiri acara deklarasi. Tindakan berintegritas yang sesuai UU ASN adalah...",
            correctText = "Menolak kedua permintaan tersebut karena ASN wajib menjaga netralitas politik serta dilarang menyalahgunakan fasilitas dinas untuk kepentingan pemilu/pilkada",
            distractors = listOf(
                "Membagikan pamflet hanya pada akhir pekan di luar jam kerja tanpa kendaraan dinas",
                "Hadir di acara deklarasi dengan memakai pakaian bebas dan memarkir mobil dinas agak jauh",
                "Mengunggah foto kegiatan calon dengan keterangan netral berupa ajakan memilih yang terbaik",
                "Membantu menyusun jadwal kampanye secara diam-diam di luar catatan kepegawaian"
            ),
            explanation = "Asas netralitas ASN (UU No. 20 Tahun 2023 & PP Disiplin PNS) melarang ASN berpihak, mengkampanyekan peserta pemilu/pilkada baik langsung maupun melalui media sosial, serta melarang keras penggunaan aset/fasilitas negara untuk kepentingan politik praktis."
        ),
        twk(
            id = "TWK_102",
            subTopic = "Pilar Negara • Pancasila Sila 3",
            prompt = "Kebijakan pembangunan jalan tol trans-Nusantara, jembatan penghubung pulau, serta pemerataan harga bahan bakar minyak satu harga di wilayah terluar merupakan wujud nyata pengamalan Pancasila khususnya sila...",
            correctText = "Persatuan Indonesia dan Keadilan Sosial bagi Seluruh Rakyat Indonesia",
            distractors = listOf(
                "Ketuhanan Yang Maha Esa semata",
                "Kemanusiaan yang berorientasi pasar bebas",
                "Kerakyatan melalui pemusatan ekonomi di kota besar",
                "Sentralisasi kekuasaan eksekutif tanpa otonomi"
            ),
            explanation = "Konektivitas antarpulau mempererat keutuhan wilayah dan rasa sebangsa (Sila ke-3 Persatuan Indonesia) sekaligus menghilangkan ketimpangan akses ekonomi bagi warga daerah 3T (Sila ke-5 Keadilan Sosial)."
        ),
        twk(
            id = "TWK_103",
            subTopic = "Bahasa Indonesia • EYD V Huruf Kapital",
            prompt = "Penggunaan huruf kapital yang TEPAT seluruhnya sesuai kaidah EYD V terdapat pada kalimat...",
            correctText = "Gubernur Kalimantan Timur menghadiri upacara adat di Sungai Mahakam bersama Menteri Pariwisata.",
            distractors = listOf(
                "Gubernur kalimantan timur menghadiri upacara adat di sungai Mahakam bersama menteri Pariwisata.",
                "Gubernur Kalimantan Timur menghadiri Upacara Adat di Sungai Mahakam bersama menteri pariwisata.",
                "gubernur Kalimantan Timur menghadiri upacara adat di Sungai mahakam bersama Menteri pariwisata.",
                "Gubernur Kalimantan Timur menghadiri upacara adat di sungai Mahakam bersama Menteri Pariwisata."
            ),
            explanation = "Dalam EYD V: huruf kapital dipakai pada huruf pertama nama jabatan/pangkat yang diikuti nama wilayah/instansi ('Gubernur Kalimantan Timur', 'Menteri Pariwisata') serta unsur nama geografi yang diikuti nama diri ('Sungai Mahakam'). Kata 'upacara adat' bukan nama peristiwa resmi sehingga ditulis huruf kecil."
        ),
        twk(
            id = "TWK_104",
            subTopic = "Pilar Negara • UUD 1945 Keuangan Negara (BPK)",
            prompt = "Hasil pemeriksaan pengelolaan dan tanggung jawab keuangan negara yang dilakukan oleh Badan Pemeriksa Keuangan (BPK) diserahkan kepada...",
            correctText = "Dewan Perwakilan Rakyat, Dewan Perwakilan Daerah, dan Dewan Perwakilan Rakyat Daerah sesuai dengan kewenangannya",
            distractors = listOf(
                "Presiden dan Menteri Keuangan secara eksklusif tanpa laporan parlemen",
                "Mahkamah Agung untuk langsung dijatuhkan vonis pidana",
                "Komisi Yudisial dan Dewan Pertimbangan Agung",
                "Bank Indonesia sebagai otoritas moneter pusat"
            ),
            explanation = "Pasal 23E ayat (2) UUD NRI 1945 menetapkan bahwa hasil pemeriksaan keuangan negara oleh BPK diserahkan kepada DPR, DPD, dan DPRD sesuai dengan kewenangannya untuk ditindaklanjuti."
        ),
        twk(
            id = "TWK_105",
            subTopic = "Nasionalisme • Perubahan Piagam Jakarta 18 Agustus 1945",
            prompt = "Pada sidang PPKI tanggal 18 Agustus 1945, tokoh-tokoh nasional seperti Mohammad Hatta, Ki Bagus Hadikusumo, dan Teuku Mohammad Hasan bermufakat mengubah tujuh kata pada sila pertama rancangan Pembukaan UUD menjadi 'Ketuhanan Yang Maha Esa'. Nilai keteladanan utama dari peristiwa tersebut adalah...",
            correctText = "Mengutamakan persatuan dan keutuhan seluruh bangsa Indonesia di atas kepentingan golongan",
            distractors = listOf(
                "Memaksakan kehendak suara mayoritas melalui pemungutan suara tertutup",
                "Menunda pengesahan konstitusi hingga seluruh tentara sekutu tiba",
                "Menghapus nilai-nilai religiusitas dari kehidupan berbangsa",
                "Membentuk negara federasi otonom bagi wilayah timur Nusantara"
            ),
            explanation = "Kesediaan para tokoh pendiri bangsa bermusyawarah dengan jiwa besar demi menjaga persatuan bangsa Indonesia yang majemuk dari Sabang sampai Merauke menjadi teladan luhur nasionalisme dan toleransi konstitusional."
        ),
        twk(
            id = "TWK_106",
            subTopic = "Pilar Negara • Pancasila Sila 4",
            prompt = "Dalam pengambilan keputusan melalui musyawarah untuk mufakat sesuai nilai Sila ke-4 Pancasila, apabila musyawarah yang sungguh-sungguh tetap tidak mencapai kata sepakat, mekanisme pengambilan putusan terakhir yang sah menurut UUD NRI 1945 adalah...",
            correctText = "Putusan berdasarkan suara terbanyak (voting) yang hasilnya wajib diterima dengan iktikad baik dan tanggung jawab oleh seluruh peserta",
            distractors = listOf(
                "Pembatalan seluruh agenda rapat oleh pimpinan sidang secara sepihak",
                "Penyerahan hak veto mutlak kepada peserta yang paling senior",
                "Pemboikotan hasil rapat oleh kelompok minoritas yang kalah suara",
                "Penundaan putusan tanpa batas waktu sampai seluruh pihak setuju 100%"
            ),
            explanation = "Pasal 2 ayat (3) UUD NRI 1945 dan butir pengamalan Sila ke-4 mengakui suara terbanyak bila mufakat tidak tercapai, dengan kewajiban moral menerima serta melaksanakan hasil keputusan tersebut dengan iktikad baik dan rasa tanggung jawab."
        ),
        twk(
            id = "TWK_107",
            subTopic = "Integritas • Zona Integritas WBK/WBBM",
            prompt = "Predikat unit kerja pelayanan pemerintah yang telah berhasil melaksanakan reformasi birokrasi secara optimal dalam pencegahan korupsi sekaligus menghadirkan pelayanan publik yang prima dan bersih disebut...",
            correctText = "Wilayah Bebas dari Korupsi (WBK) dan Wilayah Birokrasi Bersih dan Melayani (WBBM)",
            distractors = listOf(
                "Zona Ekonomi Khusus dan Kawasan Berikat Negara",
                "Standar Operasional Prosedur Darurat Nasional",
                "Wilayah Otonomi Khusus Desentralisasi Fiskal",
                "Satuan Tugas Penyelenggaraan Anggaran Cepat"
            ),
            explanation = "Pembangunan Zona Integritas (PermenPANRB) menargetkan pencapaian dua predikat bertahap bagi unit kerja instansi pemerintah: WBK (bebas korupsi/pungli) dan WBBM (birokrasi bersih sekaligus unggul dalam kualitas pelayanan publik)."
        ),
        twk(
            id = "TWK_108",
            subTopic = "Nasionalisme • Tokoh Pejuang Perempuan",
            prompt = "Salah satu pahlawan nasional perempuan asal Sumatra Barat yang aktif berjuang melalui dunia jurnalistik, mendirikan sekolah perempuan Diniyyah Putri, serta gigih menentang Ordonansi Sekolah Liar dan pernikahan paksa kolonial adalah...",
            correctText = "Hajjah Rangkayo Rasuna Said",
            distractors = listOf(
                "Laksamana Malahayati",
                "Martha Christina Tiahahu",
                "Cut Nyak Meutia",
                "Nyi Ageng Serang"
            ),
            explanation = "H.R. Rasuna Said dijuluki 'Singa Betina Pergerakan' asal Maninjau, Sumatra Barat; ia berjuang lewat Persatuan Muslimin Indonesia (PERMI), media cetak, dan pendidikan politik menuntut kemerdekaan Indonesia dan kesetaraan hak perempuan."
        ),
        twk(
            id = "TWK_109",
            subTopic = "Bahasa Indonesia • Kalimat Efektif",
            prompt = "Manakah kalimat berikut yang merupakan KALIMAT EFEKTIF, tidak rancu, dan tidak pleonastis?",
            correctText = "Para peserta diimbau memasuki ruang ujian paling lambat 30 menit sebelum tes dimulai.",
            distractors = listOf(
                "Kepada seluruh para peserta-peserta diharapkan agar supaya segera masuk ke dalam ruangan ujian.",
                "Bagi peserta yang membawa tas harap diletakkan di loker yang telah disediakan panitia.",
                "Demi untuk kelancaran bersama, maka semua ponsel wajib dimatikan selama ujian berlangsung.",
                "Dalam rapat itu membahas mengenai peningkatan kualitas pelayanan publik berbasis digital."
            ),
            explanation = "Pilihan lain mengandung kesalahan keefektifan kalimat: penjamakan ganda ('para peserta-peserta'), konjungsi ganda ('agar supaya', 'demi untuk'), serta kalimat tanpa subjek karena diawali preposisi ('Bagi...', 'Dalam...')."
        ),
        twk(
            id = "TWK_110",
            subTopic = "Pilar Negara • UUD 1945 Atribut Negara",
            prompt = "Ketentuan mengenai Bendera Negara Sang Merah Putih, Bahasa Negara Bahasa Indonesia, Lambang Negara Garuda Pancasila, dan Lagu Kebangsaan Indonesia Raya diatur secara konstitusional dalam UUD NRI Tahun 1945 pada...",
            correctText = "Bab XV Pasal 35, Pasal 36, Pasal 36A, dan Pasal 36B",
            distractors = listOf(
                "Bab X Pasal 26, Pasal 27, dan Pasal 28",
                "Bab XII Pasal 30 ayat (1) sampai ayat (5)",
                "Bab XIII Pasal 31 dan Pasal 32",
                "Bab XIV Pasal 33 dan Pasal 34"
            ),
            explanation = "Bab XV UUD NRI 1945 memuat empat pasal identitas negara: Pasal 35 (Bendera Merah Putih), Pasal 36 (Bahasa Indonesia), Pasal 36A (Lambang Garuda Pancasila dengan semboyan Bhinneka Tunggal Ika), dan Pasal 36B (Lagu Kebangsaan Indonesia Raya)."
        ),
        twk(
            id = "TWK_111",
            subTopic = "Bela Negara • Pertahanan & Keamanan Rakyat Semesta",
            prompt = "Menurut Pasal 30 ayat (2) UUD NRI Tahun 1945, usaha pertahanan dan keamanan negara dilaksanakan melalui sistem pertahanan dan keamanan rakyat semesta (Sishankamrata) dengan pembagian peran berupa...",
            correctText = "TNI dan Kepolisian Negara RI sebagai kekuatan utama, dan rakyat sebagai kekuatan pendukung",
            distractors = listOf(
                "Seluruh rakyat sebagai kekuatan tempur utama dan TNI hanya sebagai cadangan",
                "Kepolisian mengurus pertahanan militer perbatasan dan TNI mengurus kamtibmas sipil",
                "Komponen cadangan swasta sebagai kekuatan utama di wilayah maritim",
                "Tentara reguler tanpa keterlibatan unsur masyarakat sipil dalam bela negara"
            ),
            explanation = "Pasal 30 ayat (2) UUD NRI 1945 menegaskan Sishankamrata menempatkan TNI (pertahanan) dan Polri (keamanan dan ketertiban) sebagai kekuatan utama, sedangkan rakyat berperan sebagai kekuatan pendukung."
        ),
        twk(
            id = "TWK_112",
            subTopic = "Pilar Negara • Bhinneka Tunggal Ika & Kearifan Lokal",
            prompt = "Tradisi 'Pela Gandong' di Maluku, 'Dalihan Na Tolu' di masyarakat Batak, dan 'Subak' di Bali menunjukkan bahwa kearifan lokal Nusantara memiliki peran strategis bagi keutuhan NKRI, yaitu sebagai...",
            correctText = "Modal sosial perekat solidaritas, musyawarah, dan harmoni antarwarga di tengah keragaman",
            distractors = listOf(
                "Alat untuk menolak kehadiran sistem hukum nasional di daerah adat",
                "Batas pemisah eksklusif antara penduduk asli dan pendatang antardaerah",
                "Pengganti mata pelajaran pendidikan kewarganegaraan di sekolah dasar",
                "Instrumen komersialisasi tertutup yang melarang pertukaran budaya"
            ),
            explanation = "Kearifan lokal Nusantara seperti Pela Gandong (persaudaraan lintas desa/iman) dan Subak (pengelolaan air berbasis keadilan komunal) selaras dengan nilai Pancasila dan memperkuat kohesi sosial bangsa."
        ),
        twk(
            id = "TWK_113",
            subTopic = "Integritas • Benturan Kepentingan (Conflict of Interest)",
            prompt = "Seorang pejabat pembuat komitmen (PPK) mengetahui bahwa salah satu perusahaan peserta tender pengadaan barang di kantornya dimiliki oleh adik kandungnya. Sikap integritas yang wajib diambil sesuai etika pengadaan dan antikorupsi adalah...",
            correctText = "Mendeklarasikan adanya benturan kepentingan secara tertulis kepada atasan/unit kepatuhan dan mengundurkan diri dari proses penilaian tender tersebut",
            distractors = listOf(
                "Tetap menilai penawaran secara diam-diam sambil berusaha bersikap adil",
                "Meminta adik kandungnya mengganti nama direktur di akta perusahaan agar tidak terdeteksi",
                "Memenangkan perusahaan adik jika harganya kebetulan paling murah kedua",
                "Membiarkan tim pokja memutus tanpa memberitahukan hubungan keluarga tersebut"
            ),
            explanation = "Deklarasi benturan kepentingan (disclosure) dan penarikan diri (recusal) dari pengambilan keputusan adalah standar wajib tata kelola pemerintahan yang bersih untuk mencegah KKN."
        ),
        twk(
            id = "TWK_114",
            subTopic = "Nasionalisme • Pertempuran Surabaya 10 November 1945",
            prompt = "Pertempuran heroik rakyat Surabaya melawan pasukan Sekutu (Inggris) pada 10 November 1945—yang diperingati sebagai Hari Pahlawan—dipicu oleh ultimatum Inggris setelah tewasnya Brigadir Jenderal Mallaby serta diperkuat oleh seruan...",
            correctText = "Resolusi Jihad K.H. Hasyim Asy'ari dan pidato pembakar semangat Bung Tomo",
            distractors = listOf(
                "Dekrit Presiden pembubaran Konstituante di Yogyakarta",
                "Konferensi Meja Bundar di Den Haag yang gagal mencapai kesepakatan",
                "Perjanjian Renville tentang penetapan garis demarkasi Van Mook",
                "Pembentukan Pemerintahan Darurat Republik Indonesia di Sumatra"
            ),
            explanation = "Pertempuran 10 November 1945 di Surabaya menjadi simbol keteguhan bangsa Indonesia mempertahankan kemerdekaan dari penjajahan kembali. Semangat arek-arek Suroboyo digelorakan oleh pidato Bung Tomo serta fatwa Resolusi Jihad (22 Oktober 1945) bahwa membela kedaulatan tanah air adalah kewajiban suci."
        ),
        twk(
            id = "TWK_115",
            subTopic = "Bahasa Indonesia • Konjungsi Korelatif",
            prompt = "Penggunaan pasangan konjungsi korelatif yang TEPAT sesuai kaidah tata bahasa baku Indonesia terdapat pada kalimat...",
            correctText = "Baik ASN maupun tenaga non-ASN wajib menjaga kerahasiaan dokumen negara.",
            distractors = listOf(
                "Baik ASN ataupun tenaga non-ASN wajib menjaga kerahasiaan dokumen negara.",
                "Bukan hanya kinerja individu saja, tetapi juga kerja sama tim dinilai oleh atasan.",
                "Tidak hanya tepat waktu, melainkan hasil pekerjaannya juga sangat teliti.",
                "Entah disetujui atau tidaknya, usulan tersebut sudah dicatat oleh panitia."
            ),
            explanation = "Pasangan konjungsi korelatif baku menurut Tata Bahasa Baku Bahasa Indonesia & EYD V: 'baik ... maupun ...', 'tidak hanya ..., tetapi juga ...', 'bukan ..., melainkan ...', dan 'antara ... dan ...'."
        ),
        twk(
            id = "TWK_116",
            subTopic = "Pilar Negara • Pancasila sebagai Dasar Negara",
            prompt = "Penerapan nilai instrumental Pancasila dalam kehidupan bernegara tampak jelas pada...",
            correctText = "Penjabaran nilai dasar Pancasila ke dalam pasal-pasal UUD NRI 1945, undang-undang, dan peraturan pelaksanaannya",
            distractors = listOf(
                "Sikap gotong royong spontan warga saat membersihkan saluran air desa",
                "Sifat universal sila ketuhanan dan kemanusiaan yang tidak tertulis",
                "Kebiasaan bertegur sapa dengan tetangga di lingkungan tempat tinggal",
                "Keyakinan pribadi individu terhadap ajaran moral leluhur"
            ),
            explanation = "Nilai Pancasila memiliki tiga tingkatan: (1) Nilai Dasar (hakikat kelima sila), (2) Nilai Instrumental (penjabaran konstitusional dalam UUD, UU, PP, dan kebijakan), serta (3) Nilai Praksis (pengamalan nyata sehari-hari)."
        ),
        twk(
            id = "TWK_117",
            subTopic = "Pilar Negara • UUD 1945 Hak Asasi Manusia",
            prompt = "Pasal 28I ayat (1) UUD NRI Tahun 1945 menyebutkan sejumlah hak asasi manusia yang tidak dapat dikurangi dalam keadaan apa pun (non-derogable rights). Berikut ini yang termasuk hak tersebut adalah...",
            correctText = "Hak untuk hidup, hak untuk tidak disiksa, hak kemerdekaan pikiran dan hati nurani, hak beragama, dan hak untuk tidak diperbudak",
            distractors = listOf(
                "Hak memperoleh surat izin mengemudi dan izin usaha perdagangan",
                "Hak mengadakan kampanye politik menggunakan fasilitas umum tanpa izin",
                "Hak menolak seluruh kewajiban membayar pajak penghasilan daerah",
                "Hak memilih tempat parkir bebas di kawasan terlarang kota"
            ),
            explanation = "Pasal 28I ayat (1) UUD NRI 1945 menjamin 7 hak non-derogable: hak hidup, hak tidak disiksa, hak kemerdekaan pikiran & hati nurani, hak beragama, hak tidak diperbudak, hak diakui sebagai pribadi di hadapan hukum, dan hak tidak dituntut atas dasar hukum yang berlaku surut."
        ),
        twk(
            id = "TWK_118",
            subTopic = "Nasionalisme • Peran Pers & Media Perjuangan",
            prompt = "Pada masa awal kemerdekaan hingga perjuangan diplomasi, Kantor Berita Antara dan surat kabar perjuangan nasional berperan besar memperkuat nasionalisme bangsa dengan cara...",
            correctText = "Menyebarluaskan berita Proklamasi ke seluruh penjuru Nusantara dan dunia serta menggalang solidaritas melawan propaganda kolonial",
            distractors = listOf(
                "Menerbitkan izin ekspor komoditas perkebunan milik perusahaan swasta asing",
                "Menetapkan jadwal sidang parlemen di ibu kota negara penjajah",
                "Membatasi penggunaan bahasa Indonesia hanya di kalangan pejabat istana",
                "Mengambil alih fungsi bank sirkulasi keuangan negara"
            ),
            explanation = "Pers perjuangan (seperti Kantor Berita Antara yang didirikan Adam Malik, Soemanang, A.M. Sipahoetar, dan Pandoe Kartawigoena) menyiarkan berita Proklamasi 17 Agustus 1945 ke dunia luar sekaligus menjaga semangat persatuan rakyat."
        ),
        twk(
            id = "TWK_119",
            subTopic = "Integritas • Nilai Dasar BerAKHLAK (Akuntabel)",
            prompt = "Dalam core values ASN BerAKHLAK, nilai 'Akuntabel' menuntut setiap aparatur negara untuk bertanggung jawab atas kepercayaan yang diberikan. Contoh perilaku konkret nilai Akuntabel adalah...",
            correctText = "Menggunakan barang milik negara seperti komputer kantor dan kendaraan dinas secara bertanggung jawab, efektif, dan efisien hanya untuk kepentingan dinas",
            distractors = listOf(
                "Meminjamkan kendaraan dinas berpelat merah kepada kerabat untuk liburan akhir pekan",
                "Menyusun laporan realisasi kegiatan fiktif agar anggaran divisi terserap penuh",
                "Membiarkan lampu dan pendingin ruang kantor menyala sepanjang malam saat libur",
                "Menunda penyerahan pertanggungjawaban biaya dinas hingga ditegur pemeriksa"
            ),
            explanation = "Panduan perilaku nilai Akuntabel dalam BerAKHLAK meliputi: melaksanakan tugas dengan jujur, bertanggung jawab, cermat, disiplin, berintegritas tinggi; menggunakan kekayaan dan BMN secara bertanggung jawab, efektif, dan efisien; serta tidak menyalahgunakan kewenangan jabatan."
        ),
        twk(
            id = "TWK_120",
            subTopic = "Bahasa Indonesia • Tanda Baca EYD V",
            prompt = "Penulisan tanda koma yang SALAH menurut kaidah EYD V terdapat pada kalimat...",
            correctText = "Saya ingin menghadiri rapat koordinasi itu, tetapi tugas lapangan belum selesai, sehingga saya menugaskan wakil.",
            distractors = listOf(
                "Oleh karena itu, setiap unit kerja wajib menyusun rencana mitigasi risiko.",
                "Dia menyelesaikan laporan tepat waktu, sedangkan rekannya masih memeriksa lampiran.",
                "Jika cuaca mendukung, kegiatan bakti sosial akan dimulai pukul 08.00 WIB.",
                "Buku pedoman itu memuat tiga bab, yakni pendahuluan, pelaksanaan, dan evaluasi."
            ),
            explanation = "Menurut EYD V, tanda koma TIDAK dipakai sebelum konjungsi intrakalimat 'sehingga' (konjungsi sebab-akibat/akibat). Tanda koma dipakai sebelum 'tetapi', 'sedangkan', 'melainkan', setelah anak kalimat yang mendahului induk kalimat, setelah penghubung antarkalimat ('Oleh karena itu,'), dan perincian."
        ),
        twk(
            id = "TWK_121",
            subTopic = "Pilar Negara • Pancasila Staatsfundamentalnorm",
            prompt = "Dalam hierarki tertib hukum Indonesia menurut teori Hans Nawiasky yang dikembangkan oleh Notonagoro, Pembukaan UUD NRI Tahun 1945 yang memuat dasar negara Pancasila berkedudukan sebagai Staatsfundamentalnorm, yang berarti...",
            correctText = "Pokok kaidah negara yang fundamental, menjadi sumber legitimasi konstitusi, dan tidak dapat diubah secara hukum oleh badan legislatif biasa",
            distractors = listOf(
                "Peraturan pelaksana teknis yang setara dengan Peraturan Pemerintah dan Peraturan Presiden",
                "Dokumen sejarah semata yang tidak memiliki daya ikat terhadap pembentukan undang-undang",
                "Ketentuan administratif yang sewaktu-waktu dapat diamandemen oleh Dewan Perwakilan Rakyat",
                "Keputusan darurat eksekutif yang hanya berlaku pada masa transisi kemerdekaan"
            ),
            explanation = "Sebagai Staatsfundamentalnorm, Pembukaan UUD 1945 beserta Pancasila di dalamnya merupakan norma tertinggi yang melahirkan batang tubuh UUD dan seluruh hukum di bawahnya, sehingga mengubah Pembukaan berarti membubarkan negara proklamasi 17 Agustus 1945."
        ),
        twk(
            id = "TWK_122",
            subTopic = "Pilar Negara • Amandemen UUD 1945",
            prompt = "Dalam melakukan empat kali perubahan (amandemen) UUD NRI Tahun 1945 pada kurun waktu 1999–2002, Majelis Permusyawaratan Rakyat berpegang pada lima kesepakatan dasar. Salah satu isi kesepakatan dasar tersebut adalah...",
            correctText = "Tidak mengubah Pembukaan UUD NRI Tahun 1945 dan tetap mempertahankan Negara Kesatuan Republik Indonesia serta mempertegas sistem pemerintahan presidensial",
            distractors = listOf(
                "Mengganti sistem pemerintahan presidensial menjadi sistem parlementer murni",
                "Membuka peluang perubahan bentuk negara kesatuan menjadi negara serikat di masa depan",
                "Menghapus seluruh ketentuan mengenai hak asasi manusia dari batang tubuh",
                "Mengembalikan kedudukan MPR sebagai lembaga tertinggi negara di atas seluruh lembaga"
            ),
            explanation = "Lima kesepakatan dasar MPR saat amandemen UUD 1945: (1) Tidak mengubah Pembukaan UUD 1945, (2) Tetap mempertahankan NKRI, (3) Mempertegas sistem pemerintahan presidensial, (4) Penjelasan UUD 1945 yang memuat hal-hal normatif dimasukkan ke pasal-pasal, dan (5) Perubahan dilakukan secara adendum."
        ),
        twk(
            id = "TWK_123",
            subTopic = "Pilar Negara • NKRI & Deklarasi Djuanda",
            prompt = "Makna strategis Deklarasi Djuanda tanggal 13 Desember 1957 bagi kedaulatan wilayah Negara Kesatuan Republik Indonesia adalah...",
            correctText = "Menyatukan laut antarpulau Indonesia sebagai satu kesatuan wilayah kedaulatan sehingga laut bukan lagi pemisah melainkan pemersatu pulau-pulau Nusantara",
            distractors = listOf(
                "Menyerahkan pengelolaan jalur selat internasional sepenuhnya kepada armada militer asing",
                "Membatasi lebar laut teritorial Indonesia hanya sejauh 3 mil laut dari garis pantai tiap pulau",
                "Memisahkan yurisdiksi perairan Indonesia bagian barat dan timur berdasarkan garis Wallace",
                "Menghapus hak lintas damai bagi seluruh kapal dagang internasional di perairan Nusantara"
            ),
            explanation = "Deklarasi Djuanda 1957 mengakhiri rezim Ordonansi Kolonial 1939 (laut 3 mil per pulau yang memisahkan Indonesia oleh laut bebas) dan menjadi cikal bakal diakuinya konsep Negara Kepulauan (Archipelagic State) dalam UNCLOS 1982."
        ),
        twk(
            id = "TWK_124",
            subTopic = "Pilar Negara • Bhinneka Tunggal Ika & Garuda Pancasila",
            prompt = "Pada bagian tengah perisai Lambang Negara Garuda Pancasila terdapat garis hitam tebal yang melintang mendatar. Makna filosofis dari garis hitam tebal tersebut adalah...",
            correctText = "Melambangkan garis khatulistiwa (ekuator) yang melintasi wilayah Negara Kesatuan Republik Indonesia",
            distractors = listOf(
                "Menunjukkan batas zona waktu antara wilayah Indonesia barat dan timur",
                "Melambangkan pemisahan kekuasaan antara lembaga eksekutif dan legislatif",
                "Menggambarkan jalur perdagangan maritim Selat Malaka pada masa lampau",
                "Menunjukkan batas wilayah daratan dan zona ekonomi eksklusif"
            ),
            explanation = "Garis hitam tebal melintang di tengah perisai Garuda Pancasila melukiskan garis khatulistiwa yang melintasi Indonesia sebagai negara tropis di persilangan benua dan samudra."
        ),
        twk(
            id = "TWK_125",
            subTopic = "Nasionalisme • Peristiwa Rengasdengklok",
            prompt = "Latar belakang utama golongan pemuda membawa Soekarno dan Mohammad Hatta ke Rengasdengklok pada 16 Agustus 1945 adalah...",
            correctText = "Menjauhkan keduanya dari pengaruh Jepang agar Proklamasi Kemerdekaan segera diumumkan atas kekuatan bangsa Indonesia sendiri tanpa menunggu persetujuan PPKI bentukan Jepang",
            distractors = listOf(
                "Menghindari serangan udara armada Sekutu yang hendak mendarat di Jakarta",
                "Mempersiapkan perundingan damai dengan perwakilan militer Belanda di Jawa Barat",
                "Mengamankan naskah Undang-Undang Dasar Sementara sebelum sidang parlemen",
                "Membentuk kabinet pemerintahan darurat karena ibu kota dipindahkan ke Karawang"
            ),
            explanation = "Setelah mendengar berita kekalahan Jepang oleh Sekutu, golongan muda (Sukarni, Wikana, Chaerul Saleh, dkk.) mendesak Proklamasi segera dikumandangkan oleh bangsa Indonesia sendiri, bukan sebagai hadiah dari PPKI/Jepang."
        ),
        twk(
            id = "TWK_126",
            subTopic = "Integritas • Transparansi Penyelenggara Negara (LHKPN)",
            prompt = "Kewajiban pelaporan Laporan Harta Kekayaan Penyelenggara Negara (LHKPN) secara berkala kepada Komisi Pemberantasan Korupsi bertujuan utama untuk...",
            correctText = "Mewujudkan transparansi serta akuntabilitas kekayaan pejabat publik sebagai instrumen pencegahan tindak pidana korupsi dan pengayaan diri tidak sah",
            distractors = listOf(
                "Menggantikan kewajiban pelaporan Surat Pemberitahuan Tahunan (SPT) pajak penghasilan pribadi",
                "Menentukan besaran tunjangan kinerja bulanan berdasarkan jumlah aset yang dimiliki pegawai",
                "Membatasi hak penyelenggara negara untuk menabung atau berinvestasi secara legal",
                "Mengumpulkan data kekayaan warga sipil untuk penarikan iuran pembangunan daerah"
            ),
            explanation = "Menurut UU No. 28 Tahun 1999 dan peraturan KPK, LHKPN adalah instrumen preventif untuk memantau kewajaran pertambahan harta penyelenggara negara sebelum, selama, dan setelah menjabat."
        ),
        twk(
            id = "TWK_127",
            subTopic = "Pilar Negara • Sistem Pemerintahan Presidensial",
            prompt = "Berdasarkan UUD NRI Tahun 1945 hasil amandemen, ciri utama sistem pemerintahan presidensial yang berlaku di Indonesia adalah...",
            correctText = "Presiden berkedudukan sebagai kepala negara sekaligus kepala pemerintahan, memiliki masa jabatan tetap, dan tidak dapat membubarkan DPR",
            distractors = listOf(
                "Presiden hanya menjadi simbol negara sedangkan pemerintahan dipimpin perdana menteri",
                "Menteri-menteri kabinet bertanggung jawab langsung kepada Dewan Perwakilan Rakyat",
                "Presiden berwenang membubarkan DPR apabila rancangan undang-undang ditolak parlemen",
                "DPR dapat menjatuhkan Presiden kapan saja melalui mosi tidak percaya kebijakan ekonomi"
            ),
            explanation = "Sistem presidensial di Indonesia (Pasal 4, 7, 7C, dan 17 UUD NRI 1945): Presiden dipilih langsung dengan masa jabatan 5 tahun, memimpin pemerintahan sekaligus kepala negara, menteri bertanggung jawab kepada Presiden, dan Pasal 7C menegaskan Presiden tidak dapat membekukan dan/atau membubarkan DPR."
        ),
        twk(
            id = "TWK_128",
            subTopic = "Bela Negara • Hak dan Kewajiban Konstitusional",
            prompt = "Pasal 27 ayat (3) UUD NRI Tahun 1945 secara tegas menyatakan bahwa setiap warga negara berhak dan wajib ikut serta dalam...",
            correctText = "Upaya pembelaan negara",
            distractors = listOf(
                "Pemilihan kepala daerah secara tertutup",
                "Pengelolaan anggaran pendapatan belanja negara",
                "Pembentukan organisasi politik lokal",
                "Pengawasan peradilan tindak pidana militer"
            ),
            explanation = "Pasal 27 ayat (3) UUD NRI 1945 berbunyi: 'Setiap warga negara berhak dan wajib ikut serta dalam upaya pembelaan negara,' sejalan dengan Pasal 30 ayat (1) mengenai hak dan kewajiban ikut serta dalam usaha pertahanan dan keamanan negara."
        ),
        twk(
            id = "TWK_129",
            subTopic = "Nasionalisme • PDRI Bukittinggi 1948",
            prompt = "Ketika Belanda melancarkan Agresi Militer II pada Desember 1948 dan menawan Presiden Soekarno serta Wakil Presiden Hatta di Yogyakarta, kesinambungan eksistensi pemerintahan Republik Indonesia tetap terjaga berkat pembentukan...",
            correctText = "Pemerintahan Darurat Republik Indonesia (PDRI) di Bukittinggi yang dipimpin oleh Sjafruddin Prawiranegara",
            distractors = listOf(
                "Republik Indonesia Serikat di Den Haag dengan perdana menteri sementara",
                "Komite Nasional Indonesia Pusat di Surabaya yang mengambil alih tugas parlemen",
                "Dewan Pertahanan Nasional di Bandung yang dipimpin oleh Panglima Sekutu",
                "Pemerintahan Federal Sementara Sumatra Timur di Kota Medan"
            ),
            explanation = "Sebelum ditawan, Presiden Soekarno dan Wapres Hatta mengirim mandat kawat kepada Menteri Kemakmuran Mr. Sjafruddin Prawiranegara untuk membentuk PDRI di Bukittinggi (19 Desember 1948 – 13 Juli 1949), membuktikan kedaulatan RI tidak pernah vakum."
        ),
        twk(
            id = "TWK_130",
            subTopic = "Bahasa Indonesia • Kata Baku Serapan",
            prompt = "Manakah kelompok kata berikut yang SELURUHNYA merupakan kata BAKU menurut Kamus Besar Bahasa Indonesia (KBBI)?",
            correctText = "apotek, hakikat, nasihat, risiko, kualitas",
            distractors = listOf(
                "apotik, hakekat, nasehat, resiko, kwalitas",
                "apotek, hakekat, nasihat, risiko, kualitas",
                "apotik, hakikat, nasehat, risiko, kualitas",
                "apotek, hakikat, nasihat, resiko, kwalitas"
            ),
            explanation = "Bentuk baku KBBI adalah apotek (bukan apotik), hakikat (bukan hakekat), nasihat (bukan nasehat), risiko (bukan resiko), dan kualitas (bukan kwalitas)."
        ),
        twk(
            id = "TWK_131",
            subTopic = "Pilar Negara • UUD 1945 Perekonomian Nasional",
            prompt = "Menurut Pasal 33 ayat (2) dan ayat (3) UUD NRI Tahun 1945, cabang-cabang produksi yang penting bagi negara dan yang menguasai hajat hidup orang banyak serta bumi, air, dan kekayaan alam yang terkandung di dalamnya...",
            correctText = "Dikuasai oleh negara dan dipergunakan untuk sebesar-besar kemakmuran rakyat",
            distractors = listOf(
                "Dimiliki penuh oleh korporasi swasta asing dengan bagi hasil sukarela",
                "Dikelola bebas berdasarkan mekanisme pasar tanpa regulasi pemerintah",
                "Diserahkan mutlak hak kepemilikannya kepada pemerintah kota secara terpisah",
                "Ditutup dari pemanfaatan ekonomi selama belum ada izin lembaga internasional"
            ),
            explanation = "Pasal 33 ayat (2) dan (3) UUD NRI 1945 mencerminkan ekonomi Pancasila (demokrasi ekonomi) di mana negara menguasai sumber daya vital demi kemakmuran seluruh rakyat Indonesia."
        ),
        twk(
            id = "TWK_132",
            subTopic = "Pilar Negara • Hierarki Peraturan Perundang-undangan",
            prompt = "Urutan jenis dan hierarki Peraturan Perundang-undangan di Indonesia yang BENAR dari tertinggi hingga terendah menurut Pasal 7 ayat (1) UU Nomor 12 Tahun 2011 adalah...",
            correctText = "UUD NRI 1945 – Ketetapan MPR – UU/Perppu – Peraturan Pemerintah – Peraturan Presiden – Perda Provinsi – Perda Kabupaten/Kota",
            distractors = listOf(
                "UUD NRI 1945 – UU/Perppu – Ketetapan MPR – Peraturan Presiden – Peraturan Pemerintah – Perda Provinsi – Perda Kabupaten/Kota",
                "Ketetapan MPR – UUD NRI 1945 – Peraturan Pemerintah – UU/Perppu – Peraturan Presiden – Perda Provinsi – Perda Kabupaten/Kota",
                "UUD NRI 1945 – Ketetapan MPR – Peraturan Pemerintah – UU/Perppu – Peraturan Menteri – Perda Provinsi – Perda Kabupaten/Kota",
                "UUD NRI 1945 – Peraturan Presiden – UU/Perppu – Ketetapan MPR – Peraturan Pemerintah – Perda Provinsi – Perda Kabupaten/Kota"
            ),
            explanation = "Pasal 7 ayat (1) UU No. 12 Tahun 2011 menetapkan hierarki: (1) UUD NRI 1945, (2) Ketetapan MPR, (3) UU/Perppu, (4) Peraturan Pemerintah, (5) Peraturan Presiden, (6) Perda Provinsi, dan (7) Perda Kabupaten/Kota."
        ),
        twk(
            id = "TWK_133",
            subTopic = "Integritas • Disiplin Pegawai Negeri Sipil",
            prompt = "Berdasarkan Peraturan Pemerintah Nomor 94 Tahun 2021 tentang Disiplin Pegawai Negeri Sipil, tujuan utama penjatuhan hukuman disiplin terhadap pelanggaran kode etik dan kewajiban ASN adalah...",
            correctText = "Menjaga tata tertib, membina dan memperbaiki perilaku pegawai yang melanggar, serta menjamin kelancaran pelaksanaan tugas kedinasan yang akuntabel",
            distractors = listOf(
                "Menambah sumber penerimaan kas daerah dari potongan gaji pegawai",
                "Mengurangi jumlah aparatur sipil negara secara massal tiap akhir tahun",
                "Memberikan wewenang mutlak kepada atasan untuk memberhentikan staf tanpa pemeriksaan",
                "Melindungi pelanggaran internal agar tidak diketahui masyarakat luas"
            ),
            explanation = "PP No. 94 Tahun 2021 menekankan pembinaan disiplin secara proporsional (tingkat ringan, sedang, dan berat) guna menjamin terpeliharanya tata tertib, integritas, dan kelancaran pelayanan publik."
        ),
        twk(
            id = "TWK_134",
            subTopic = "Nasionalisme • Bahasa Persatuan dalam Sumpah Pemuda",
            prompt = "Pemilihan Bahasa Indonesia (yang berakar dari bahasa Melayu sebagai lingua franca Nusantara) sebagai bahasa persatuan dalam Sumpah Pemuda 1928 menunjukkan kearifan nasionalisme para pemuda karena...",
            correctText = "Dipilih secara demokratis sebagai jembatan komunikasi seluruh suku bangsa tanpa mengistimewakan bahasa dari satu kelompok etnis terbesar secara sepihak",
            distractors = listOf(
                "Bahasa daerah lainnya dilarang keras digunakan dalam pergaulan masyarakat sehari-hari",
                "Pemerintah kolonial mewajibkan penggunaan bahasa Indonesia di seluruh sekolah Eropa",
                "Bahasa Melayu saat itu tidak memiliki kosakata serapan dari budaya Nusantara",
                "Seluruh wilayah Asia Tenggara saat itu bergabung dalam satu negara kesatuan"
            ),
            explanation = "Meskipun penutur bahasa Jawa merupakan mayoritas secara demografis, para tokoh muda berjiwa besar memilih bahasa Melayu yang telah menjadi bahasa pergaulan lintas pulau dan bersifat egaliter sebagai Bahasa Indonesia demi persatuan bangsa."
        ),
        twk(
            id = "TWK_135",
            subTopic = "Pilar Negara • Asas Pemerintahan Daerah",
            prompt = "Penyerahan urusan pemerintahan oleh Pemerintah Pusat kepada daerah otonom berdasarkan asas otonomi untuk mengatur dan mengurus sendiri urusan pemerintahan tersebut disebut asas...",
            correctText = "Desentralisasi",
            distractors = listOf(
                "Dekonsentrasi",
                "Tugas Pembantuan (Medebewind)",
                "Sentralisasi mutlak",
                "Oligarki administratif"
            ),
            explanation = "UU No. 23 Tahun 2014 membedakan tiga asas: (1) Desentralisasi = penyerahan urusan pemerintahan kepada daerah otonom; (2) Dekonsentrasi = pelimpahan wewenang pusat kepada gubernur sebagai wakil pemerintah pusat atau instansi vertikal; (3) Tugas Pembantuan = penugasan dari pemerintah pusat/provinsi kepada daerah untuk melaksanakan sebagian urusan pemerintahan."
        ),
        twk(
            id = "TWK_136",
            subTopic = "Pilar Negara • Pancasila sebagai Perjanjian Luhur",
            prompt = "Kedudukan Pancasila sebagai 'Perjanjian Luhur Bangsa Indonesia' mengandung pengertian historis dan moral bahwa...",
            correctText = "Pancasila merupakan kesepakatan final seluruh wakil rakyat dan golongan bangsa Indonesia melalui PPKI pada 18 Agustus 1945 yang wajib dijaga bersama sepanjang masa",
            distractors = listOf(
                "Pancasila merupakan perjanjian dagang antar-kerajaan Nusantara sebelum masa kemerdekaan",
                "Isi sila-sila Pancasila dapat diperbarui melalui referendum setiap sepuluh tahun sekali",
                "Hanya anggota lembaga legislatif pusat yang terikat menjaga nilai-nilai Pancasila",
                "Pancasila merupakan hasil kesepakatan sepihak dengan pemerintah kolonial di Den Haag"
            ),
            explanation = "Sebagai perjanjian luhur (modus vivendi) bangsa yang disepakati wakil-wakil seluruh Nusantara dalam sidang PPKI 18 Agustus 1945, Pancasila mengikat seluruh generasi bangsa Indonesia untuk mempertahankannya."
        ),
        twk(
            id = "TWK_137",
            subTopic = "Pilar Negara • Hak DPR (UUD 1945)",
            prompt = "Hak Dewan Perwakilan Rakyat untuk melakukan penyelidikan terhadap pelaksanaan suatu undang-undang dan/atau kebijakan Pemerintah yang berkaitan dengan hal penting, strategis, dan berdampak luas pada kehidupan bermasyarakat yang diduga bertentangan dengan peraturan perundang-undangan disebut...",
            correctText = "Hak Angket",
            distractors = listOf(
                "Hak Interpelasi",
                "Hak Menyatakan Pendapat",
                "Hak Imunitas",
                "Hak Inisiatif Budget"
            ),
            explanation = "Pasal 20A ayat (2) UUD NRI 1945 & UU MD3 membedakan hak pengawasan DPR: (1) Hak Interpelasi = meminta keterangan kepada Pemerintah mengenai kebijakan penting dan strategis; (2) Hak Angket = melakukan penyelidikan atas kebijakan yang diduga melanggar UU; (3) Hak Menyatakan Pendapat = menyatakan sikap atas kebijakan pemerintah atau dugaan pelanggaran presiden/wakil presiden."
        ),
        twk(
            id = "TWK_138",
            subTopic = "Pilar Negara • Bhinneka Tunggal Ika vs Primordialisme Sempit",
            prompt = "Sikap memegang teguh ikatan kesukuan, kedaerahan, atau golongan secara berlebihan hingga menutup diri dari kerja sama lintas kelompok dan mengancam integrasi nasional dalam masyarakat majemuk dikenal sebagai...",
            correctText = "Primordialisme sempit",
            distractors = listOf(
                "Multikulturalisme",
                "Akulturasi budaya",
                "Pluralisme inklusif",
                "Patriotisme konstitusional"
            ),
            explanation = "Primordialisme sempit (berlebihan pada ikatan asal-usul suku/daerah/golongan) menghambat interaksi nasional dan bertentangan dengan nilai persatuan dalam Bhinneka Tunggal Ika."
        ),
        twk(
            id = "TWK_139",
            subTopic = "Bahasa Indonesia • Penulisan Gelar Akademik (EYD V)",
            prompt = "Penulisan nama dan gelar akademik yang BENAR sesuai kaidah EYD V adalah...",
            correctText = "Dr. Ratna Sari, S.H., M.Kn.",
            distractors = listOf(
                "Dr Ratna Sari, S.H, M.Kn.",
                "Dr. Ratna Sari S.H., M.Kn",
                "DR. Ratna Sari, SH., MKn.",
                "Dr. Ratna Sari, S.H., M.Kn,"
            ),
            explanation = "Menurut EYD V: tanda koma memisahkan nama orang dengan gelar akademik di belakangnya ('Ratna Sari, S.H., M.Kn.'), setiap unsur singkatan gelar menggunakan titik dan dipisahkan koma bila lebih dari satu gelar di belakang nama, serta singkatan 'Dr.' (Doktor) diawali huruf kapital D dan r kecil diikuti titik."
        ),
        twk(
            id = "TWK_140",
            subTopic = "Integritas • Perbedaan Suap, Pemerasan, dan Gratifikasi",
            prompt = "Dalam tindak pidana korupsi, perbedaan paling mendasar antara 'suap-menyuap' dan 'pemerasan oleh pegawai negeri' terletak pada...",
            correctText = "Adanya kesepakatan transaksional kedua belah pihak (meeting of minds) pada suap, sedangkan pada pemerasan ada paksaan atau penyalahgunaan kekuasaan dari pejabat terhadap korban",
            distractors = listOf(
                "Suap hanya dilakukan di sektor swasta sedangkan pemerasan hanya di lembaga peradilan",
                "Pemerasan tidak dikenai ancaman pidana apabila nilainya di bawah sepuluh juta rupiah",
                "Suap selalu diberikan setelah proyek selesai sedangkan pemerasan hanya berupa barang",
                "Pemberi suap selalu dibebaskan dari tuntutan hukum karena dianggap korban paksaan"
            ),
            explanation = "Pada suap (Pasal 5 & 11 UU Tipikor), pemberi dan penerima aktif bersepakat melakukan transaksi terlarang sehingga keduanya dipidana. Pada pemerasan (Pasal 12 huruf e), pegawai negeri memaksa orang lain memberi sesuatu dengan menyalahgunakan kekuasaan (korban dalam posisi terpaksa). Pada gratifikasi, pemberian bersifat menanam budi tanpa kesepakatan langsung saat itu."
        ),
        twk(
            id = "TWK_141",
            subTopic = "Nasionalisme • Perjanjian New York 1962",
            prompt = "Penyelesaian sengketa Irian Barat antara Indonesia dan Belanda melalui Perjanjian New York tanggal 15 Agustus 1962 menghasilkan kesepakatan penyerahan pemerintahan sementara Irian Barat dari Belanda kepada badan PBB sebelum diserahkan ke Indonesia. Badan PBB tersebut bernama...",
            correctText = "UNTEA (United Nations Temporary Executive Authority)",
            distractors = listOf(
                "UNHCR (United Nations High Commissioner for Refugees)",
                "UNESCO (United Nations Educational, Scientific and Cultural Organization)",
                "UNCI (United Nations Commission for Indonesia)",
                "UNTAC (United Nations Transitional Authority in Cambodia)"
            ),
            explanation = "Dalam Perjanjian New York 1962, Belanda menyerahkan Irian Barat kepada UNTEA (1 Oktober 1962), lalu UNTEA menyerahkannya kepada Pemerintah Republik Indonesia pada 1 Mei 1963 dengan kewajiban melaksanakan Pepera 1969."
        ),
        twk(
            id = "TWK_142",
            subTopic = "Pilar Negara • Asas Pemilu (UUD 1945)",
            prompt = "Pasal 22E ayat (1) dan ayat (5) UUD NRI Tahun 1945 menegaskan bahwa pemilihan umum dilaksanakan secara langsung, umum, bebas, rahasia, jujur, dan adil setiap lima tahun sekali serta diselenggarakan oleh suatu komisi pemilihan umum yang bersifat...",
            correctText = "Nasional, tetap, dan mandiri",
            distractors = listOf(
                "Sementara, regional, dan berada di bawah presiden",
                "Partisan, bergilir, dan dibentuk oleh partai pemenang pemilu",
                "Ad hoc lima tahunan di bawah pengawasan kementerian dalam negeri",
                "Tertutup, federal, dan terbatas pada wilayah provinsi"
            ),
            explanation = "Pasal 22E ayat (5) UUD NRI 1945 menjamin independensi penyelenggara pemilu dengan menegaskan KPU bersifat nasional, tetap, dan mandiri."
        ),
        twk(
            id = "TWK_143",
            subTopic = "Bela Negara • Ketahanan Nasional (Astagatra)",
            prompt = "Dalam konsepsi Ketahanan Nasional Indonesia (Astagatra), aspek kehidupan nasional dibagi menjadi Trigatra (aspek alamiah) dan Pancagatra (aspek sosial). Unsur yang termasuk ke dalam Trigatra adalah...",
            correctText = "Posisi geografis negara, kekayaan sumber daya alam, serta keadaan dan kemampuan penduduk",
            distractors = listOf(
                "Ideologi Pancasila, sistem politik demokrasi, dan pertumbuhan ekonomi",
                "Sosial budaya Nusantara, pertahanan rakyat semesta, dan keamanan siber",
                "Politik luar negeri bebas aktif, ketertiban hukum, dan stabilitas moneter",
                "Pendidikan karakter, toleransi antarumat beragama, dan otonomi daerah"
            ),
            explanation = "Astagatra terdiri atas Trigatra (aspek alamiah: Geografi, Kekayaan Alam, Demografi/Kependudukan) dan Pancagatra (aspek sosial: Ideologi, Politik, Ekonomi, Sosial Budaya, dan Pertahanan Keamanan / IPOLEKSOSBUDHANKAM)."
        ),
        twk(
            id = "TWK_144",
            subTopic = "Bahasa Indonesia • Makna Lugas dan Imbuhan",
            prompt = "Kalimat yang menggunakan kata berimbuhan secara TEPAT maknanya sesuai konteks kalimat baku adalah...",
            correctText = "Pemerintah menugasi tim inspektorat memeriksa kelayakan proyek tersebut.",
            distractors = listOf(
                "Kepala dinas menugaskan tim inspektorat untuk pengawasan proyek baru itu.",
                "Panitia meminjamkan buku pedoman baru dari perpustakaan pusat.",
                "Bendahara membayarkan gaji pegawai setiap tanggal satu awal bulan.",
                "Pelatih menyewa lapangan stadion kepada pengelola selama tiga jam."
            ),
            explanation = "Verba 'menugasi' diikuti objek penerima tugas ('menugasi tim'), sedangkan 'menugaskan' diikuti objek tugas yang diberikan ('menugaskan pengawasan'). Demikian pula 'meminjam' (mengambil pinjaman) berbeda dengan 'meminjamkan' (memberi pinjaman), dan 'membayar' (objek hal yang dibayar) berbeda dengan 'membayarkan' (untuk orang lain)."
        ),
        twk(
            id = "TWK_145",
            subTopic = "Pilar Negara • Tujuan Negara (Pembukaan UUD 1945)",
            prompt = "Dalam Pembukaan UUD NRI Tahun 1945 alinea keempat, terdapat empat tujuan negara Republik Indonesia. Tujuan negara yang berkaitan langsung dengan peran Indonesia di kancah internasional adalah...",
            correctText = "Ikut melaksanakan ketertiban dunia yang berdasarkan kemerdekaan, perdamaian abadi, dan keadilan sosial",
            distractors = listOf(
                "Melindungi segenap bangsa Indonesia dan seluruh tumpah darah Indonesia",
                "Memajukan kesejahteraan umum dan pemerataan ekonomi dalam negeri",
                "Mencerdaskan kehidupan bangsa melalui wajib belajar nasional",
                "Menyelenggarakan pemerintahan daerah berdasarkan asas otonomi seluas-luasnya"
            ),
            explanation = "Empat tujuan negara dalam Pembukaan UUD 1945 alinea ke-4: (1) Melindungi segenap bangsa dan tumpah darah, (2) Memajukan kesejahteraan umum, (3) Mencerdaskan kehidupan bangsa, dan (4) Ikut melaksanakan ketertiban dunia berdasarkan kemerdekaan, perdamaian abadi, dan keadilan sosial."
        ),
        twk(
            id = "TWK_146",
            subTopic = "Integritas • Pencegahan Korupsi Pengadaan (E-Procurement)",
            prompt = "Penerapan sistem pengadaan barang dan jasa pemerintah secara elektronik (e-Procurement dan e-Catalog) merupakan langkah pencegahan korupsi struktural karena...",
            correctText = "Mengurangi interaksi tatap muka langsung yang rawan kolusi/suap, membuka akses kompetisi secara transparan, dan meninggalkan jejak audit digital yang dapat ditelusuri",
            distractors = listOf(
                "Menghapus kewajiban pemeriksaan BPK dan inspektorat terhadap seluruh proyek pemerintah",
                "Memungkinkan pejabat pengadaan memilih penyedia barang berdasarkan kedekatan pribadi secara cepat",
                "Menghilangkan seluruh persyaratan legalitas badan usaha dan spesifikasi teknis barang",
                "Membatasi peserta tender hanya untuk perusahaan yang berdomisili di ibu kota provinsi"
            ),
            explanation = "Digitalisasi pengadaan lewat SPSE/e-Catalog meminimalkan kontak langsung antara panitia dan penyedia, meningkatkan persaingan sehat, menekan pemahalan harga (mark-up), dan menyediakan rekam jejak audit yang transparan."
        ),
        twk(
            id = "TWK_147",
            subTopic = "Nasionalisme • Kebangkitan Nasional 1908",
            prompt = "Berdirinya organisasi Budi Utomo pada tanggal 20 Mei 1908 oleh para pelajar STOVIA (Sutomo, Gunawan Mangunkusumo, dkk. atas gagasan dr. Wahidin Sudirohusodo) diperingati sebagai Hari Kebangkitan Nasional karena menandai...",
            correctText = "Peralihan corak perjuangan bangsa Indonesia dari perlawanan bersenjata yang bersifat kedaerahan menuju perjuangan melalui organisasi modern yang terarah dan berskala nasional",
            distractors = listOf(
                "Pembentukan tentara keamanan rakyat pertama di Pulau Jawa",
                "Pengakuan resmi kemerdekaan Indonesia oleh Parlemen Belanda",
                "Pengesahan bahasa Indonesia sebagai satu-satunya bahasa resmi pengadilan kolonial",
                "Berakhirnya seluruh sistem tanam paksa dan kerja rodi di seluruh Nusantara"
            ),
            explanation = "Budi Utomo menjadi pelopor lahirnya organisasi pergerakan nasional modern di Indonesia yang menggunakan sarana pendidikan, persatuan, dan kesadaran kebangsaan untuk keluar dari belenggu penjajahan."
        ),
        twk(
            id = "TWK_148",
            subTopic = "Pilar Negara • Pengelolaan APBN (Pasal 23 UUD 1945)",
            prompt = "Pasal 23 ayat (1) UUD NRI Tahun 1945 mengamanatkan bahwa Anggaran Pendapatan dan Belanja Negara sebagai wujud dari pengelolaan keuangan negara ditetapkan setiap tahun dengan undang-undang dan dilaksanakan secara...",
            correctText = "Terbuka dan bertanggung jawab untuk sebesar-besarnya kemakmuran rakyat",
            distractors = listOf(
                "Tertutup dan rahasia demi menjaga stabilitas kurs valuta asing",
                "Sepihak oleh menteri keuangan tanpa pembahasan anggaran di parlemen",
                "Mengutamakan pembangunan fisik ibu kota sebelum pelayanan dasar warga",
                "Bebas dari pemeriksaan lembaga audit independen selama masa jabatan presiden"
            ),
            explanation = "Pasal 23 ayat (1) UUD NRI 1945 menegaskan prinsip dasar APBN: ditetapkan setiap tahun dengan UU (persetujuan DPR & Presiden), dilaksanakan secara terbuka (transparan), bertanggung jawab (akuntabel), dan berorientasi sebesar-besarnya kemakmuran rakyat."
        ),
        twk(
            id = "TWK_149",
            subTopic = "Pilar Negara • Penghapusan Diskriminasi Ras & Etnis",
            prompt = "Undang-Undang Nomor 40 Tahun 2008 tentang Penghapusan Diskriminasi Ras dan Etnis menegaskan komitmen negara terhadap prinsip kesetaraan warga negara di hadapan hukum. Kebijakan ini berakar langsung pada nilai Pancasila khususnya sila...",
            correctText = "Kemanusiaan yang Adil dan Beradab serta Persatuan Indonesia",
            distractors = listOf(
                "Ketuhanan dengan penekanan homogenitas budaya daerah",
                "Kerakyatan melalui pemisahan pemukiman antar-golongan etnis",
                "Keadilan yang membatasi hak politik kelompok minoritas",
                "Persatuan melalui penyeragaman adat istiadat seluruh suku"
            ),
            explanation = "Penghapusan diskriminasi ras dan etnis menjunjung tinggi harkat martabat manusia tanpa pembedaan suku/ras (Sila ke-2) dan memperkokoh keutuhan bangsa yang majemuk (Sila ke-3)."
        ),
        twk(
            id = "TWK_150",
            subTopic = "Bahasa Indonesia • Kata Depan, Awalan, dan Partikel (EYD V)",
            prompt = "Penulisan kata depan, imbuhan pasif, dan partikel yang SELURUHNYA BENAR menurut EYD V terdapat pada kalimat...",
            correctText = "Buku panduan itu diletakkan di atas meja kerja, bahkan dokumen cadangan pun dikirim ke arsip pusat.",
            distractors = listOf(
                "Buku panduan itu di letakkan diatas meja kerja, bahkan dokumen cadanganpun dikirim ke arsip pusat.",
                "Buku panduan itu diletakkan diatas meja kerja, bahkan dokumen cadangan pun di kirim kearsip pusat.",
                "Buku panduan itu diletakkan di atas meja kerja, bahkan dokumen cadanganpun dikirim ke arsip pusat.",
                "Buku panduan itu di letakkan di atas meja kerja, bahkan dokumen cadangan pun dikirim kearsip pusat."
            ),
            explanation = "Dalam EYD V: (1) Imbuhan pasif 'di-' pada kata kerja ditulis serangkai ('diletakkan', 'dikirim'); (2) Kata depan penunjuk tempat/arah 'di' dan 'ke' ditulis terpisah ('di atas', 'ke arsip'); (3) Partikel 'pun' selain pada kata penghubung baku (seperti 'walaupun', 'meskipun', 'adapun') ditulis terpisah ('dokumen cadangan pun')."
        )
    )
}




