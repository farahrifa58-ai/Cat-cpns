package com.example.ui.screens

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.TrialLockReason
import com.example.domain.TrialPolicy
import com.example.model.QuestionCategory
import com.example.ui.components.AdminLicenseGeneratorDialog
import com.example.ui.components.AdminPinDialog
import com.example.ui.components.NeumorphicCard
import com.example.ui.components.NeumorphicInsetBox
import com.example.ui.components.NeumorphicSurfaceButton
import com.example.ui.components.formatCountdownSeconds
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.LocalNeuColors
import com.example.viewmodel.AppUiState

@Composable
fun DashboardScreen(
    uiState: AppUiState,
    onToggleTheme: () -> Unit,
    onStartNewExam: () -> Unit,
    onStartCategoryPractice: (QuestionCategory) -> Unit,
    onResumeExam: () -> Unit,
    onDiscardActiveExam: () -> Unit,
    onResetSeenCycle: () -> Unit,
    onOpenLatestHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val neu = LocalNeuColors.current
    val context = LocalContext.current
    var showReplaceDialog by remember { mutableStateOf(false) }
    var pendingCategoryPractice by remember { mutableStateOf<QuestionCategory?>(null) }
    var showResetCycleDialog by remember { mutableStateOf(false) }
    var showTrialUpgradeDialog by remember { mutableStateOf(false) }
    var showAdminPinDialog by remember { mutableStateOf(false) }
    var showAdminGeneratorDialog by remember { mutableStateOf(false) }
    var titleTapCount by remember { mutableStateOf(0) }
    var lastTitleTapMillis by remember { mutableStateOf(0L) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(neu.background),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header: Title + Offline Pill + Top-Right Light/Dark Theme Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Simulasi CAT CPNS",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                val now = System.currentTimeMillis()
                                val nextCount = if (now - lastTitleTapMillis <= 2000L) {
                                    titleTapCount + 1
                                } else {
                                    1
                                }
                                lastTitleTapMillis = now
                                if (nextCount >= 7) {
                                    titleTapCount = 0
                                    showAdminPinDialog = true
                                } else {
                                    titleTapCount = nextCount
                                }
                            }
                            .testTag("dashboard_title_secret_trigger")
                    )
                    Text(
                        text = "Seleksi Kompetensi Dasar (SKD)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = neu.successSoft
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.OfflinePin,
                                contentDescription = "Mode Offline Aktif",
                                tint = neu.success,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "Offline",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = neu.success
                            )
                        }
                    }

                    NeumorphicSurfaceButton(
                        onClick = onToggleTheme,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("theme_toggle_button"),
                        cornerRadius = 14.dp,
                        containerColor = neu.surface,
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Icon(
                            imageVector = if (uiState.isDarkMode) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = if (uiState.isDarkMode) {
                                "Ganti ke Mode Terang"
                            } else {
                                "Ganti ke Mode Gelap"
                            },
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            // Trial Status / Lock Card (Only rendered in TRIAL variant)
            if (uiState.isTrialVersion) {
                TrialBannerCard(
                    uiState = uiState,
                    onUpgradeClick = { openUpgradeEmail(context) }
                )
            }

            // Soft Neumorphic Hero Illustration Card
            NeumorphicCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
                contentPadding = PaddingValues(14.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_skd),
                        contentDescription = "Ilustrasi Simulasi CAT CPNS SKD",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(144.dp)
                            .clip(RoundedCornerShape(14.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Mesin Acak 2 Lapis Anti-Soal Berulang",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "100 soal teracak (Fisher-Yates) + acak posisi opsi A–E tersimpan lokal.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        NeumorphicInsetBox(
                            cornerRadius = 12.dp,
                            contentPadding = PaddingValues(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Shuffle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // Resume Active Exam Banner (if interrupted mid-test)
            uiState.activeExam?.let { active ->
                val resumeBlockedByTime = uiState.isTrialVersion &&
                    uiState.trialLockReason == TrialLockReason.TIME_EXPIRED

                NeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 20.dp,
                    surfaceColor = neu.elevated,
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .clip(CircleShape)
                                        .background(if (resumeBlockedByTime) neu.danger else neu.doubtful)
                                )
                                Text(
                                    text = "Ujian Aktif Tersimpan",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            NeumorphicInsetBox(
                                cornerRadius = 10.dp,
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Timer,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = formatCountdownSeconds(active.remainingSeconds),
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontFamily = JetBrainsMono
                                        ),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }

                        Text(
                            text = "Terjawab ${active.answeredCount} / ${active.questions.size} soal • Ragu-ragu ${active.doubtfulCount} soal • Nomor #${active.currentIndex + 1}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = {
                                    if (resumeBlockedByTime) {
                                        showTrialUpgradeDialog = true
                                    } else {
                                        onResumeExam()
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("resume_exam_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (resumeBlockedByTime) neu.danger else neu.success
                                )
                            ) {
                                Icon(
                                    imageVector = if (resumeBlockedByTime) Icons.Rounded.Lock else Icons.Rounded.PlayArrow,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (resumeBlockedByTime) "Terkunci (Trial)" else "Lanjutkan Ujian",
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            OutlinedButton(
                                onClick = onDiscardActiveExam,
                                modifier = Modifier.height(48.dp),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Hapus Sesi")
                            }
                        }
                    }
                }
            }

            // Primary Start Exam CTA
            val isLockedNewSession = uiState.isTrialLocked
            NeumorphicSurfaceButton(
                onClick = {
                    when {
                        isLockedNewSession -> showTrialUpgradeDialog = true
                        uiState.activeExam != null -> {
                            pendingCategoryPractice = null
                            showReplaceDialog = true
                        }
                        else -> onStartNewExam()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("start_exam_button"),
                cornerRadius = 18.dp,
                containerColor = if (isLockedNewSession) neu.surface else MaterialTheme.colorScheme.primary,
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isLockedNewSession) neu.dangerSoft
                                    else MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.16f)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isLockedNewSession) Icons.Rounded.Lock else Icons.Rounded.Bolt,
                                contentDescription = null,
                                tint = if (isLockedNewSession) neu.danger else MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Column {
                            Text(
                                text = if (isLockedNewSession) "Mulai Ujian Terkunci (Trial)" else "Mulai Ujian CAT Baru",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isLockedNewSession) MaterialTheme.colorScheme.onSurface
                                else MaterialTheme.colorScheme.onPrimary
                            )
                            Text(
                                text = if (isLockedNewSession) {
                                    "Upgrade ke Full Version untuk membuka akses penuh tanpa batas"
                                } else {
                                    "100 Soal • Durasi 100:00 Menit"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isLockedNewSession) MaterialTheme.colorScheme.onSurfaceVariant
                                else MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                            )
                        }
                    }
                    Icon(
                        imageVector = if (isLockedNewSession) Icons.Rounded.WorkspacePremium else Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = if (isLockedNewSession) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onPrimary
                    )
                }
            }

            // Progress Bank Soal Card (Dynamic: X / totalAvailable Soal Terpakai)
            NeumorphicCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
                contentPadding = PaddingValues(18.dp)
            ) {
                val safeTotal = uiState.loadedBankCount.coerceAtLeast(1)
                val progressFraction = (uiState.seenCount.toFloat() / safeTotal.toFloat())
                    .coerceIn(0f, 1f)

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Layers,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Progres Rotasi Bank Soal",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (uiState.seenCount > 0) MaterialTheme.colorScheme.primaryContainer
                            else neu.background,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .then(
                                    if (uiState.seenCount > 0) {
                                        Modifier.testTag("reset_cycle_button")
                                    } else Modifier
                                )
                        ) {
                            TextButton(
                                onClick = { showResetCycleDialog = true },
                                enabled = uiState.seenCount > 0,
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Refresh,
                                    contentDescription = "Reset Siklus Soal",
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Reset Siklus", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "${uiState.seenCount} Soal Terpakai",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontFamily = JetBrainsMono,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Neumorphic Inset Progress Track
                    NeumorphicInsetBox(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(16.dp),
                        cornerRadius = 8.dp,
                        contentPadding = PaddingValues(2.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressFraction.coerceAtLeast(if (uiState.seenCount > 0) 0.03f else 0f))
                                .height(12.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(MaterialTheme.colorScheme.primary)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        BankMiniPill(
                            label = "TWK",
                            accent = neu.twkAccent,
                            modifier = Modifier.weight(1f)
                        )
                        BankMiniPill(
                            label = "TIU",
                            accent = neu.tiuAccent,
                            modifier = Modifier.weight(1f)
                        )
                        BankMiniPill(
                            label = "TKP",
                            accent = neu.tkpAccent,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Clickable Category Quick-Practice Cards
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "Latihan Cepat per Kategori",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Ketuk kartu TWK, TIU, atau TKP untuk latihan fokus dengan timer proporsional.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuestionCategory.entries.forEach { cat ->
                    val accent = when (cat) {
                        QuestionCategory.TWK -> neu.twkAccent
                        QuestionCategory.TIU -> neu.tiuAccent
                        QuestionCategory.TKP -> neu.tkpAccent
                    }
                    NeumorphicSurfaceButton(
                        onClick = {
                            when {
                                isLockedNewSession -> showTrialUpgradeDialog = true
                                uiState.activeExam != null -> {
                                    pendingCategoryPractice = cat
                                    showReplaceDialog = true
                                }
                                else -> onStartCategoryPractice(cat)
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .alpha(if (isLockedNewSession) 0.72f else 1f)
                            .testTag("quick_practice_${cat.code}"),
                        cornerRadius = 18.dp,
                        containerColor = neu.surface,
                        contentPadding = PaddingValues(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            horizontalAlignment = Alignment.Start
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = cat.code,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = accent
                                )
                                Icon(
                                    imageVector = if (isLockedNewSession) Icons.Rounded.Lock else Icons.Rounded.PlayArrow,
                                    contentDescription = if (isLockedNewSession) {
                                        "Latihan ${cat.code} terkunci"
                                    } else {
                                        "Mulai latihan ${cat.code}"
                                    },
                                    tint = if (isLockedNewSession) neu.danger else accent,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            Text(
                                text = "PG ${cat.passingGrade}",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = JetBrainsMono,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${cat.targetPerExam} soal\n${cat.targetPerExam} menit",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Quick Latest Attempt Summary if available
            uiState.examHistory.firstOrNull()?.let { latest ->
                NeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 20.dp,
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = if (latest.isPassed) neu.success else neu.danger
                            )
                            Column {
                                val modeTag = latest.practiceCategory?.let { "Latihan ${it.code}" } ?: "Skor Terakhir"
                                Text(
                                    text = "$modeTag: ${latest.totalScore} / ${latest.maxTotalScore}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                val detailText = latest.practiceCategory?.let {
                                    "Ambang Batas ${it.code}: ${it.passingGrade}"
                                } ?: "TWK ${latest.twkScore} • TIU ${latest.tiuScore} • TKP ${latest.tkpScore}"
                                Text(
                                    text = detailText,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        TextButton(onClick = onOpenLatestHistory) {
                            Text("Riwayat")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }

    if (showReplaceDialog) {
        val targetCat = pendingCategoryPractice
        AlertDialog(
            onDismissRequest = {
                showReplaceDialog = false
                pendingCategoryPractice = null
            },
            title = {
                Text(if (targetCat != null) "Mulai Latihan ${targetCat.code}?" else "Mulai Ujian Baru?")
            },
            text = {
                Text(
                    if (targetCat != null) {
                        "Anda masih memiliki sesi ujian aktif yang belum selesai. Memulai Latihan Cepat ${targetCat.code} akan mengganti sesi tersebut."
                    } else {
                        "Anda masih memiliki sesi ujian aktif yang belum selesai. Memulai ujian baru akan mengganti sesi tersebut dengan 100 soal acak baru."
                    }
                )
            },
            confirmButton = {
                Button(onClick = {
                    val chosen = pendingCategoryPractice
                    showReplaceDialog = false
                    pendingCategoryPractice = null
                    if (chosen != null) onStartCategoryPractice(chosen) else onStartNewExam()
                }) {
                    Text("Mulai Baru")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showReplaceDialog = false
                    pendingCategoryPractice = null
                }) {
                    Text("Batal")
                }
            }
        )
    }

    if (showResetCycleDialog) {
        AlertDialog(
            onDismissRequest = { showResetCycleDialog = false },
            title = { Text("Reset Siklus Soal?") },
            text = {
                Text("Catatan soal yang sudah terpakai akan direset ke 0 sehingga seluruh bank soal dapat dipilih ulang dari awal.")
            },
            confirmButton = {
                Button(onClick = {
                    showResetCycleDialog = false
                    onResetSeenCycle()
                }) {
                    Text("Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetCycleDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }

    if (showTrialUpgradeDialog) {
        val reasonMessage = when (uiState.trialLockReason) {
            TrialLockReason.TIME_EXPIRED ->
                "Batas waktu penggunaan Trial 2 jam telah habis."
            TrialLockReason.SESSION_LIMIT_REACHED ->
                "Kuota Trial (1 kali sesi ujian/latihan) telah selesai digunakan."
            TrialLockReason.NONE ->
                "Masa Trial telah berakhir."
        }
        AlertDialog(
            onDismissRequest = { showTrialUpgradeDialog = false },
            icon = {
                Icon(
                    imageVector = Icons.Rounded.Lock,
                    contentDescription = null,
                    tint = neu.danger
                )
            },
            title = { Text("Masa Trial Berakhir") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(reasonMessage)
                    Text(
                        text = "Upgrade ke Full Version untuk membuka akses tak terbatas seluruh soal SKD dan seluruh mode Latihan Cepat.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Kontak pemesanan: ${TrialPolicy.UPGRADE_EMAIL}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showTrialUpgradeDialog = false
                        openUpgradeEmail(context)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Email,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Upgrade ke Full Version")
                }
            },
            dismissButton = {
                TextButton(onClick = { showTrialUpgradeDialog = false }) {
                    Text("Tutup")
                }
            }
        )
    }

    if (showAdminPinDialog) {
        AdminPinDialog(
            onDismiss = { showAdminPinDialog = false },
            onPinVerified = {
                showAdminPinDialog = false
                showAdminGeneratorDialog = true
            }
        )
    }

    if (showAdminGeneratorDialog) {
        AdminLicenseGeneratorDialog(
            onDismiss = { showAdminGeneratorDialog = false }
        )
    }
}

@Composable
private fun TrialBannerCard(
    uiState: AppUiState,
    onUpgradeClick: () -> Unit
) {
    val neu = LocalNeuColors.current
    val isLocked = uiState.isTrialLocked
    val accentColor = if (isLocked) neu.danger else MaterialTheme.colorScheme.secondary
    val badgeBg = if (isLocked) neu.dangerSoft else MaterialTheme.colorScheme.secondaryContainer

    NeumorphicCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("trial_status_card"),
        cornerRadius = 20.dp,
        surfaceColor = neu.elevated,
        contentPadding = PaddingValues(16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = badgeBg
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (isLocked) Icons.Rounded.Lock else Icons.Rounded.Timer,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = if (isLocked) "Masa Trial Berakhir" else "Versi Trial Aktif",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = accentColor
                        )
                    }
                }

                Text(
                    text = "Sesi ${uiState.trialSessionsUsed}/${uiState.trialMaxSessions}",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontFamily = JetBrainsMono,
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isLocked) {
                        when (uiState.trialLockReason) {
                            TrialLockReason.TIME_EXPIRED -> "Waktu trial 2 jam telah habis."
                            TrialLockReason.SESSION_LIMIT_REACHED -> "Batas 1× ujian/latihan telah tercapai."
                            TrialLockReason.NONE -> "Akses Trial terkunci."
                        }
                    } else {
                        "Sisa Waktu Trial"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = TrialPolicy.formatTrialCountdown(uiState.trialRemainingSeconds),
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = JetBrainsMono,
                        fontWeight = FontWeight.Bold
                    ),
                    color = accentColor
                )
            }

            Button(
                onClick = onUpgradeClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("upgrade_full_version_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary
                ),
                contentPadding = PaddingValues(horizontal = 14.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.WorkspacePremium,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Upgrade ke Full Version",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

private fun openUpgradeEmail(context: Context) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse(TrialPolicy.buildUpgradeMailtoUri())
        putExtra(Intent.EXTRA_SUBJECT, TrialPolicy.UPGRADE_SUBJECT)
    }
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(
            context,
            "Tidak ada aplikasi email. Hubungi: ${TrialPolicy.UPGRADE_EMAIL}",
            Toast.LENGTH_LONG
        ).show()
    }
}

@Composable
private fun BankMiniPill(
    label: String,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    NeumorphicInsetBox(
        modifier = modifier,
        cornerRadius = 12.dp,
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = accent
            )
        }
    }
}
