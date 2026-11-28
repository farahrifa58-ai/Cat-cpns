package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.CategoryResult
import com.example.model.ExamResultSummary
import com.example.model.QuestionCategory
import com.example.ui.components.NeumorphicCard
import com.example.ui.components.NeumorphicInsetBox
import com.example.ui.components.NeumorphicSurfaceButton
import com.example.ui.components.formatDurationIndonesian
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.LocalNeuColors

@Composable
fun ResultScreen(
    result: ExamResultSummary?,
    autoSubmittedNotice: Boolean,
    onDismissAutoNotice: () -> Unit,
    onOpenReview: (String) -> Unit,
    onBackToDashboard: () -> Unit
) {
    val neu = LocalNeuColors.current

    LaunchedEffect(autoSubmittedNotice) {
        if (autoSubmittedNotice) {
            // Notice is shown inline in the banner
        }
    }

    Scaffold(
        containerColor = neu.background,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                NeumorphicSurfaceButton(
                    onClick = {
                        onDismissAutoNotice()
                        onBackToDashboard()
                    },
                    modifier = Modifier.size(48.dp),
                    cornerRadius = 14.dp,
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Kembali ke beranda"
                    )
                }
                Text(
                    text = "Hasil Simulasi SKD",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    ) { innerPadding ->
        if (result == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Memuat hasil penilaian...")
            }
            return@Scaffold
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (autoSubmittedNotice) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = neu.doubtfulSoft
                    ) {
                        Text(
                            text = "Waktu ujian 100:00 telah habis. Jawaban Anda otomatis dikumpulkan dan dinilai.",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = neu.doubtful,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }

                // Overall Verdict Card
                NeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 24.dp,
                    contentPadding = PaddingValues(20.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (result.isPassed) neu.successSoft else neu.dangerSoft
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = if (result.isPassed) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                                    contentDescription = null,
                                    tint = if (result.isPassed) neu.success else neu.danger,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = if (result.isPassed) "LULUS PASSING GRADE" else "BELUM MEMENUHI PASSING GRADE",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = if (result.isPassed) neu.success else neu.danger
                                )
                            }
                        }

                        Text(
                            text = "${result.totalScore}",
                            style = MaterialTheme.typography.displaySmall.copy(
                                fontFamily = JetBrainsMono,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (result.practiceCategory != null) {
                                "Skor Latihan ${result.practiceCategory.code} (Maksimal ${result.maxTotalScore})"
                            } else {
                                "Total Skor SKD (Maksimal 500)"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Durasi pengerjaan: ${formatDurationIndonesian(result.durationUsedSeconds)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Per-category breakdown
                Text(
                    text = "Rincian Nilai per Kategori",
                    style = MaterialTheme.typography.titleMedium
                )

                result.categoryResults.forEach { catResult ->
                    CategoryResultCard(catResult = catResult)
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Review Button
                Button(
                    onClick = {
                        onDismissAutoNotice()
                        onOpenReview(result.id)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("open_review_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Review & Pembahasan (${result.reviewItems.size} Soal)", fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = {
                        onDismissAutoNotice()
                        onBackToDashboard()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("back_home_button"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Home,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Kembali ke Beranda")
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun CategoryResultCard(catResult: CategoryResult) {
    val neu = LocalNeuColors.current
    val cat = catResult.category
    val accent = when (cat) {
        QuestionCategory.TWK -> neu.twkAccent
        QuestionCategory.TIU -> neu.tiuAccent
        QuestionCategory.TKP -> neu.tkpAccent
    }
    val delta = catResult.score - cat.passingGrade
    val deltaLabel = if (delta >= 0) "+$delta dari PG" else "$delta dari PG"
    val progress = (catResult.score.toFloat() / cat.maxScore.toFloat()).coerceIn(0f, 1f)

    NeumorphicCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 18.dp,
        contentPadding = PaddingValues(16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${cat.code} — ${cat.fullName}",
                        style = MaterialTheme.typography.titleSmall,
                        color = accent
                    )
                    Text(
                        text = "Dijawab ${catResult.answeredCount}/${catResult.totalCount} • Skor Maks/Poin 5: ${catResult.correctCount} soal",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (catResult.passed) neu.successSoft else neu.dangerSoft
                ) {
                    Text(
                        text = if (catResult.passed) "LULUS" else "TIDAK LULUS",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (catResult.passed) neu.success else neu.danger,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = "${catResult.score} / ${cat.maxScore}",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = JetBrainsMono,
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Ambang Batas: ${cat.passingGrade} ($deltaLabel)",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (catResult.passed) neu.success else neu.danger
                )
            }

            NeumorphicInsetBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(14.dp),
                cornerRadius = 7.dp,
                contentPadding = PaddingValues(2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress.coerceAtLeast(if (catResult.score > 0) 0.02f else 0f))
                        .height(10.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(if (catResult.passed) neu.success else neu.danger)
                )
            }
        }
    }
}
