package com.app.flohealthy.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Sanitizer
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Wash
import androidx.compose.material.icons.filled.Woman
import com.app.flohealthy.R
import com.app.flohealthy.model.ContentSection
import com.app.flohealthy.model.ContentType
import com.app.flohealthy.model.CourseContent

val CourseMentruasi = CourseContent(
    id = 1,
    title = "Menstruasi",
    description = "Mengenal lebih lanjut tentang menstruasi",
    imageIcon = Icons.Default.School,
    difficulty = "Pemula",
    duration = "30 Menit",
    category = "Mengenal Menstruasi",
    content = listOf(
        ContentSection(
            type = ContentType.HEADER,
            title = "Pengenalan Tentang Menstruasi",
            text = "Menstruasi adalah proses meluruhnya lapisan dinding rahim (Endometrium) yang menyebabkan keluarnya darah melalui vagina, hal ini dikarenakan sel telur yang sudah matang, tidak ada proses pembuahan.",
            imageIcon = Icons.Default.Woman
        ),
        ContentSection(
            type = ContentType.PARAGRAPH,
            title = "Kapan Terjadinya Menstruasi?",
            text = "Menstruasi terjadi setiap satu bulan sekali."
        ),
        ContentSection(
            type = ContentType.IMAGE,
            title = "Menstruasi",
            imageResId = R.drawable.header_what_is_period
        ),
//            ContentSection(
////                type = ContentType.BULLET_POINTS,
////                title = "Keunggulan Compose:",
////                points = listOf(
////                    "Declarative UI - Deskripsikan UI berdasarkan state",
////                    "Less Code - Tulis lebih sedikit kode dibanding View system",
////                    "Intuitive - API yang mudah dipahami dan dipelajari",
////                    "Accelerated Development - Kompatibel dengan semua kode existing"
////                )
////            ),
        ContentSection(
            type = ContentType.QUOTE,
            text = "Kebersihan Miss V adalah kunci utama menstruasi yang aman dan sehat.",
            title = "Bu Dian"
        ),
        ContentSection(
            type = ContentType.TIP,
            text = "Jagalah kebersihan Miss V, jika kamu malas mengganti pembalut dan membersihkan Miss V, siap-siap merasakan rasa gatal dan ketidaknyamanan lainnya."
        )
    )
)

val CourseDampakMens = CourseContent(
    id = 2,
    title = "Dampak Negatif Tidak Menjaga Kebersihan",
    description = "Mengetahui Dampak Negatif Tidak Menjaga Kebersihan Saat Menstruasi",
    imageIcon = Icons.Default.School,
    difficulty = "Pemula",
    duration = "30 Menit",
    category = "Dampak Negatif",
    content = listOf(
        ContentSection(
            type = ContentType.HEADER,
            title = "Dampak Negatif",
            text = "Kurangnya menjaga kebersihan saat menstruasi dapat menimbulkan berbagai dampak negatif, tidak hanya pada kesehatan tubuh seperti infeksi dan iritasi, tetapi juga pada kehidupan sosial, pendidikan, dan lingkungan sekitar.",
            imageIcon = Icons.Default.Woman
        ),
        ContentSection(
            type = ContentType.BULLET_POINTS,
            title = "4 dampak bila kita tidak menjaga kebersihan saat menstruasi",
            points = listOf(
                "Berdampak pada kesehatan, timbulnya keluhan seperti keputihan, infeksi saluran kemih, iritasi kulit, dan gangguan organ reproduksi, bahkan bisa terjadi kemandulan",
                "Berdampak pada pendidikan. Bila merasakan keluhan, pasti malas pergi ke sekolah, sehingga tertinggal pelajaran",
                "Berdampak pada partisipasi social. Bila timbul keluhan, pasti kalian akan mengurangi kegiatan, sehingga membatasi pergaulan kalian",
                "Dampak terhadap lingkungan. Pembalut sekali pakai yang tidak dibuang ke tempat sampah, akan mencemari lingkungan"
            )
        ),
    )
)

val CourseSarana = CourseContent(
    id = 3,
    title = "Sarana Menjaga Kebersihan Saat Menstruasi",
    description = "Mengetahui sarana yang diperlukan untuk menjaga kebersihan saat menstruasi",
    imageIcon = Icons.Default.Sanitizer,
    difficulty = "Pemula",
    duration = "30 Menit",
    category = "Dampak Negatif",
    content = listOf(
        ContentSection(
            type = ContentType.HEADER,
            title = "Sarana Penting Menjaga Kebersihan",
            text = "Menjaga kebersihan saat menstruasi membutuhkan sarana yang memadai agar proses pergantian pembalut, membersihkan diri, serta membuang limbah dapat dilakukan dengan aman dan nyaman.",
            imageIcon = Icons.Default.Wash
        ),
        ContentSection(
            type = ContentType.BULLET_POINTS,
            title = "Beberapa sarana penting yang perlu tersedia:",
            points = listOf(
                "Air bersih",
                "Sabun",
                "Tisu toilet",
                "Plastik atau kresek untuk membungkus pembalut sebelum dibuang",
                "Tempat sampah khusus pembuangan pembalut",
                "Toilet yang bersih, luas, dan memiliki pencahayaan yang baik",
                "Kamar mandi dan kloset berada dalam satu ruangan",
                "Kloset bersih dan mudah disiram",
                "Adanya saluran dan tempat penampungan air limbah"
            )
        ),
        ContentSection(
            type = ContentType.TIP,
            text = "Pastikan semua sarana tersedia, terutama di sekolah atau tempat umum, agar remaja putri dapat menjaga kebersihan diri dengan nyaman selama menstruasi."
        )
    )
)

val CourseKebersihanSaatMenstruasi = CourseContent(
    id = 4,
    title = "Cara Menjaga Kebersihan Saat Menstruasi",
    description = "Panduan lengkap menjaga kebersihan selama menstruasi untuk mencegah infeksi dan tetap nyaman beraktivitas.",
    imageIcon = Icons.Default.Favorite,
    difficulty = "Pemula",
    duration = "30 Menit",
    category = "Kebersihan Menstruasi",
    content = listOf(
        ContentSection(
            type = ContentType.HEADER,
            title = "Pentingnya Menjaga Kebersihan Saat Menstruasi",
            text = "Menstruasi adalah hal alami, namun menjaga kebersihan selama masa ini sangat penting agar terhindar dari infeksi, iritasi, serta tetap merasa nyaman dan percaya diri dalam beraktivitas.",
            imageIcon = Icons.Default.FavoriteBorder
        ),
        ContentSection(
            type = ContentType.PARAGRAPH,
            title = "Penggunaan Pembalut yang Aman",
            text = "Hal utama dalam menjaga kebersihan saat menstruasi adalah menggunakan pembalut yang bersih, kering, dan higienis. Pilih pembalut sekali pakai yang lembut, tidak mengandung gel berbahaya, memiliki daya serap yang baik, dan tidak menyebabkan iritasi."
        ),
        ContentSection(
            type = ContentType.BULLET_POINTS,
            title = "Ciri-ciri pembalut yang aman digunakan:",
            points = listOf(
                "Bersih, kering, dan higienis",
                "Lembut dan tidak mengandung gel",
                "Memiliki daya serap tinggi",
                "Tidak menyebabkan iritasi dan menempel baik pada celana dalam"
            )
        ),
        ContentSection(
            type = ContentType.PARAGRAPH,
            title = "Kapan Harus Mengganti Pembalut?",
            text = "Pembalut harus diganti minimal setiap 4–5 jam sekali atau lebih sering jika aliran darah deras. Hal ini penting untuk menjaga kebersihan area kewanitaan, menghindari kelembapan berlebih, dan mencegah infeksi."
        ),
        ContentSection(
            type = ContentType.BULLET_POINTS,
            title = "Tips mengganti pembalut:",
            points = listOf(
                "Ganti pembalut setiap 4–5 jam atau setiap terasa penuh",
                "Jika darah deras, ganti setiap 2 jam",
                "Selalu cuci tangan sebelum dan sesudah mengganti pembalut"
            )
        ),
        ContentSection(
            type = ContentType.PARAGRAPH,
            title = "Cara Membersihkan Alat Kelamin",
            text = "Membersihkan area kewanitaan dengan benar sangat penting untuk mencegah infeksi. Gunakan air bersih mengalir dan hindari penggunaan sabun khusus kewanitaan yang mengandung bahan kimia."
        ),
        ContentSection(
            type = ContentType.BULLET_POINTS,
            title = "Langkah membersihkan alat kelamin:",
            points = listOf(
                "Cuci tangan sebelum dan sesudah membersihkan",
                "Bersihkan dengan air bersih yang mengalir",
                "Basuh dari arah depan (vagina) ke belakang (anus)",
                "Jangan gunakan sabun pembersih kewanitaan",
                "Keringkan dengan handuk bersih atau tisu kering"
            )
        ),
        ContentSection(
            type = ContentType.PARAGRAPH,
            title = "Cara Membuang Pembalut yang Benar",
            text = "Membuang pembalut dengan benar adalah bagian dari menjaga kebersihan diri dan lingkungan. Hindari membuang pembalut ke dalam kloset, sungai, atau menguburnya di tanah."
        ),
        ContentSection(
            type = ContentType.BULLET_POINTS,
            title = "Langkah membuang pembalut:",
            points = listOf(
                "Cuci pembalut dengan air dan sabun terlebih dahulu",
                "Bungkus dengan kantong plastik",
                "Buang ke tempat sampah yang sesuai",
                "Jangan buang ke kloset atau sungai"
            )
        ),
        ContentSection(
            type = ContentType.PARAGRAPH,
            title = "Menjaga Kebersihan Tubuh Saat Menstruasi",
            text = "Meskipun sedang menstruasi, tubuh tetap harus dirawat agar tetap segar dan sehat. Mandi, keramas, dan mengganti pakaian secara rutin tetap perlu dilakukan."
        ),
        ContentSection(
            type = ContentType.BULLET_POINTS,
            title = "Tips menjaga kebersihan tubuh:",
            points = listOf(
                "Mandi minimal 2 kali sehari",
                "Keramas secara berkala",
                "Ganti pakaian dan celana dalam minimal 2 kali sehari",
                "Gunakan celana dalam berbahan katun yang menyerap keringat"
            )
        ),
        ContentSection(
            type = ContentType.TIP,
            text = "Jaga kebersihan tubuh dan area kewanitaan dengan rutin agar kamu tetap sehat, nyaman, dan percaya diri saat menstruasi."
        )
    )
)
