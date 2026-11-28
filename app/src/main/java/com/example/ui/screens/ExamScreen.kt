package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.model.ActiveExamState
import com.example.model.QuestionMarkStatus
import com.example.ui.components.CategoryBadge
import com.example.ui.components.FiguralPatternCard
import com.example.ui.components.NeumorphicCard
import com.example.ui.components.NeumorphicInsetBox
import com.example.ui.components.NeumorphicSurfaceButton
import com.example.ui.components.formatCountdownSeconds
import com.example.ui.components.softNeumorphic
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.LocalNeuColors

private enum class GridFilter { ALL, UNANSWERED, DOUBTFUL }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamScreen(
    examState: ActiveExamState?,
    lastCompletedResultId: String?,
    onStartOrResumeTimer: () -> Unit,
    onPauseAndSaveTimer: () -> Unit,
    onSelectAnswer: (questionId: String, optionId: String) -> Unit,
    onToggleDoubtful: (questionId: String) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onPreviousQuestion: () -> Unit,
    onSubmitExam: () -> Unit,
    onExitToDashboard: () -> Unit,
    onNavigateToResult: (String) -> Unit
) {
    val neu = LocalNeuColors.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var showGridSheet by remember { mutableStateOf(false) }
    var showSubmitDialog by remember { mutableStateOf(false) }
    var showPauseExitDialog by remember { mutableStateOf(false) }

    // Automatically start/pause countdown timer and save state on lifecycle pause/stop
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> onStartOrResumeTimer()
                Lifecycle.Event.ON_PAUSE, Lifecycle.Event.ON_STOP -> onPauseAndSaveTimer()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onStartOrResumeTimer()
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            onPauseAndSaveTimer()
        }
    }

    // Auto-submit navigation when timer hits 00:00
    LaunchedEffect(lastCompletedResultId) {
        if (lastCompletedResultId != null && examState == null) {
            onNavigateToResult(lastCompletedResultId)
        }
    }

    BackHandler {
        showPauseExitDialog = true
    }

    if (examState == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(neu.background),
            contentAlignment = Alignment.Center
        ) {
            Text("Mempersiapkan ruang ujian CAT...", style = MaterialTheme.typography.bodyLarge)
        }
        return
    }

    val currentItem = examState.questions[examState.currentIndex]
    val question = currentItem.question
    val selectedOptionId = examState.answers[question.id]
    val isDoubtful = examState.doubtfulIds.contains(question.id)
    val isCriticalTime = examState.remainingSeconds < 300 // < 5 menit

    val pulseTransition = rememberInfiniteTransition(label = "timer_pulse")
    val criticalAlpha by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.55f,
        animationSpec = infiniteRepeatable(
            animation = tween(600),
            repeatMode = RepeatMode.Reverse
        ),
        label = "critical_alpha"
    )

    Scaffold(
        containerColor = neu.background,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(neu.background)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Pause & Exit
                    NeumorphicSurfaceButton(
                        onClick = { showPauseExitDialog = true },
                        modifier = Modifier.size(48.dp),
                        cornerRadius = 14.dp,
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Jeda dan keluar ujian",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Countdown Timer Pill
                    NeumorphicInsetBox(
                        cornerRadius = 14.dp,
                        backgroundColor = if (isCriticalTime) neu.dangerSoft else neu.background,
                        borderColor = if (isCriticalTime) neu.danger else neu.insetShadow,
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                        modifier = Modifier
                            .alpha(if (isCriticalTime) criticalAlpha else 1f)
                            .testTag("exam_timer_text")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = if (isCriticalTime) Icons.Rounded.WarningAmber else Icons.Rounded.Timer,
                                contentDescription = "Sisa waktu ujian",
                                tint = if (isCriticalTime) neu.danger else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = formatCountdownSeconds(examState.remainingSeconds),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = JetBrainsMono,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = if (isCriticalTime) neu.danger else MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        // Grid 100 Nomor Trigger
                        NeumorphicSurfaceButton(
                            onClick = { showGridSheet = true },
                            modifier = Modifier.testTag("grid_nav_button"),
                            cornerRadius = 14.dp,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Apps,
                                    contentDescription = "Buka grid navigasi 100 soal",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "${examState.answeredCount}/${examState.questions.size}",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontFamily = JetBrainsMono
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        // Submit Button
                        Button(
                            onClick = { showSubmitDialog = true },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("submit_exam_button"),
                            shape = RoundedCornerShape(14.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = neu.success)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DoneAll,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Selesai", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        },
        bottomBar = {
            Surface(
                color = neu.surface,
                tonalElevation = 4.dp,
                shadowElevation = 8.dp,
                shape = RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onPreviousQuestion,
                        enabled = examState.currentIndex > 0,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("prev_question_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Kembali", maxLines = 1)
                    }

                    // Ragu-ragu Toggle Button
                    val doubtfulBg by animateColorAsState(
                        targetValue = if (isDoubtful) neu.doubtfulSoft else neu.elevated,
                        label = "doubtful_bg"
                    )
                    OutlinedButton(
                        onClick = { onToggleDoubtful(question.id) },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("doubtful_toggle_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = doubtfulBg,
                            contentColor = if (isDoubtful) neu.doubtful else MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        border = BorderStroke(
                            width = 1.5.dp,
                            color = if (isDoubtful) neu.doubtful else neu.darkShadow
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Flag,
                            contentDescription = "Tandai ragu-ragu",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Ragu", fontWeight = FontWeight.Bold)
                    }

                    val isLast = examState.currentIndex == examState.questions.lastIndex
                    Button(
                        onClick = {
                            if (isLast) showSubmitDialog = true else onNextQuestion()
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("next_question_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isLast) neu.success else MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(if (isLast) "Selesai" else "Lanjut", maxLines = 1)
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = if (isLast) Icons.Rounded.DoneAll else Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Question Metadata Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Soal ${examState.currentIndex + 1} / ${examState.questions.size}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = JetBrainsMono,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        CategoryBadge(category = question.category)
                    }

                    if (isDoubtful) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = neu.doubtfulSoft
                        ) {
                            Text(
                                text = "Ragu-ragu",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = neu.doubtful,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Text(
                    text = question.subTopic,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Question Prompt Card
                NeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 20.dp,
                    contentPadding = PaddingValues(18.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        question.figuralKey?.let { key ->
                            FiguralPatternCard(figuralKey = key)
                        }
                        Text(
                            text = question.prompt,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // Shuffled A-E Options
                val letters = listOf("A", "B", "C", "D", "E")
                currentItem.shuffledOptions.forEachIndexed { idx, option ->
                    val letter = letters.getOrElse(idx) { "${idx + 1}" }
                    val isSelected = selectedOptionId == option.id
                    val cardBg by animateColorAsState(
                        targetValue = if (isSelected) MaterialTheme.colorScheme.primaryContainer else neu.surface,
                        label = "option_bg"
                    )
                    val borderColor by animateColorAsState(
                        targetValue = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                        label = "option_border"
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp)
                            .softNeumorphic(
                                cornerRadius = 16.dp,
                                shadowElevation = if (isSelected) 2.dp else 5.dp,
                                surfaceColor = cardBg
                            )
                            .then(
                                if (isSelected) {
                                    Modifier.border(
                                        width = 2.dp,
                                        color = borderColor,
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                } else {
                                    Modifier
                                }
                            )
                            .clickable { onSelectAnswer(question.id, option.id) }
                            .padding(horizontal = 14.dp, vertical = 12.dp)
                            .testTag("option_$letter"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary
                                    else neu.background
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = letter,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontFamily = JetBrainsMono,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Text(
                            text = option.text,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )

                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Pilihan terpilih",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    // Grid Navigasi 100 Nomor BottomSheet
    if (showGridSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        var filter by remember { mutableStateOf(GridFilter.ALL) }

        ModalBottomSheet(
            onDismissRequest = { showGridSheet = false },
            sheetState = sheetState,
            containerColor = neu.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Navigasi ${examState.questions.size} Nomor Soal",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "${examState.answeredCount}/${examState.questions.size} Dijawab",
                        style = MaterialTheme.typography.labelMedium,
                        color = neu.success
                    )
                }

                // Legend (Hijau, Kuning, Putih/Abu)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    GridLegendDot(color = neu.success, label = "Dijawab (${examState.answeredCount})")
                    GridLegendDot(color = neu.doubtful, label = "Ragu (${examState.doubtfulCount})")
                    GridLegendDot(color = neu.elevated, label = "Kosong (${examState.unansweredCount})", border = neu.darkShadow)
                }

                // Filter Chips
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = filter == GridFilter.ALL,
                        onClick = { filter = GridFilter.ALL },
                        label = { Text("Semua") }
                    )
                    FilterChip(
                        selected = filter == GridFilter.UNANSWERED,
                        onClick = { filter = GridFilter.UNANSWERED },
                        label = { Text("Kosong (${examState.unansweredCount})") }
                    )
                    FilterChip(
                        selected = filter == GridFilter.DOUBTFUL,
                        onClick = { filter = GridFilter.DOUBTFUL },
                        label = { Text("Ragu (${examState.doubtfulCount})") }
                    )
                }

                val filteredIndices = examState.questions.indices.filter { idx ->
                    val status = examState.statusOf(idx)
                    when (filter) {
                        GridFilter.ALL -> true
                        GridFilter.UNANSWERED -> status == QuestionMarkStatus.UNANSWERED
                        GridFilter.DOUBTFUL -> status == QuestionMarkStatus.DOUBTFUL
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 54.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filteredIndices, key = { it }) { idx ->
                        val status = examState.statusOf(idx)
                        val isCurrent = idx == examState.currentIndex

                        val tileBg = when (status) {
                            QuestionMarkStatus.DOUBTFUL -> neu.doubtful
                            QuestionMarkStatus.ANSWERED -> neu.success
                            QuestionMarkStatus.UNANSWERED -> neu.elevated
                        }
                        val tileTextColor = when (status) {
                            QuestionMarkStatus.DOUBTFUL, QuestionMarkStatus.ANSWERED -> Color.White
                            QuestionMarkStatus.UNANSWERED -> MaterialTheme.colorScheme.onSurface
                        }

                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(tileBg)
                                .border(
                                    width = if (isCurrent) 3.dp else 1.dp,
                                    color = if (isCurrent) MaterialTheme.colorScheme.primary else neu.darkShadow.copy(alpha = 0.4f),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clickable {
                                    onGoToQuestion(idx)
                                    showGridSheet = false
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontFamily = JetBrainsMono,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = tileTextColor,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }

    // Submit Confirmation Dialog
    if (showSubmitDialog) {
        AlertDialog(
            onDismissRequest = { showSubmitDialog = false },
            title = { Text("Akhiri & Nilai Ujian?") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Rekapitulasi jawaban Anda saat ini:")
                    Text("• Terjawab: ${examState.answeredCount} soal")
                    Text("• Ditandai Ragu-ragu: ${examState.doubtfulCount} soal")
                    Text("• Belum Dijawab (Kosong): ${examState.unansweredCount} soal")
                    if (examState.unansweredCount > 0) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Soal yang kosong bernilai 0 poin.",
                            style = MaterialTheme.typography.bodySmall,
                            color = neu.danger
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSubmitDialog = false
                        onSubmitExam()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = neu.success)
                ) {
                    Text("Kumpulkan Jawaban")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSubmitDialog = false }) {
                    Text("Lanjut Kerjakan")
                }
            }
        )
    }

    // Pause & Exit Dialog (Progress preserved!)
    if (showPauseExitDialog) {
        AlertDialog(
            onDismissRequest = { showPauseExitDialog = false },
            title = { Text("Jeda Ujian & Kembali?") },
            text = {
                Text("Progres jawaban, posisi opsi acak, dan sisa waktu (${formatCountdownSeconds(examState.remainingSeconds)}) tersimpan otomatis secara offline. Anda dapat melanjutkannya kapan saja.")
            },
            confirmButton = {
                Button(onClick = {
                    showPauseExitDialog = false
                    onPauseAndSaveTimer()
                    onExitToDashboard()
                }) {
                    Text("Simpan & Keluar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showPauseExitDialog = false }) {
                    Text("Tetap di Ujian")
                }
            }
        )
    }
}

@Composable
private fun GridLegendDot(
    color: Color,
    label: String,
    border: Color? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(14.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(color)
                .then(
                    if (border != null) Modifier.border(1.dp, border, RoundedCornerShape(4.dp))
                    else Modifier
                )
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
