package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.ExamResultSummary
import com.example.ui.components.NeumorphicCard
import com.example.ui.components.NeumorphicInsetBox
import com.example.ui.components.formatDurationIndonesian
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.LocalNeuColors
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(
    history: List<ExamResultSummary>,
    onOpenResult: (String) -> Unit,
    onDeleteItem: (String) -> Unit,
    onClearAllHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val neu = LocalNeuColors.current
    var showClearDialog by remember { mutableStateOf(false) }

    val dateFormatter = remember {
        SimpleDateFormat("dd MMM yyyy • HH:mm", Locale.forLanguageTag("id-ID"))
    }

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
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Riwayat Tryout",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = "Tersimpan lokal 100% offline di perangkat",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (history.isNotEmpty()) {
                    TextButton(onClick = { showClearDialog = true }) {
                        Text("Hapus Semua", color = neu.danger)
                    }
                }
            }

            if (history.isEmpty()) {
                NeumorphicCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    cornerRadius = 24.dp,
                    contentPadding = PaddingValues(28.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        NeumorphicInsetBox(
                            cornerRadius = 18.dp,
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Assessment,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(36.dp)
                            )
                        }
                        Text(
                            text = "Belum Ada Riwayat Ujian",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Selesaikan simulasi CAT CPNS dari tab Beranda untuk melihat grafik perkembangan skor TWK, TIU, TKP, dan pembahasan lengkap.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                // Summary Stats Row
                val bestScore = history.maxOf { it.totalScore }
                val avgScore = history.map { it.totalScore }.average().toInt()
                val passedCount = history.count { it.isPassed }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SummaryStatTile(
                        title = "Tertinggi",
                        value = "$bestScore",
                        modifier = Modifier.weight(1f)
                    )
                    SummaryStatTile(
                        title = "Rata-rata",
                        value = "$avgScore",
                        modifier = Modifier.weight(1f)
                    )
                    SummaryStatTile(
                        title = "Lulus PG",
                        value = "$passedCount/${history.size}",
                        modifier = Modifier.weight(1f)
                    )
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(history, key = { it.id }) { item ->
                        NeumorphicCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenResult(item.id) },
                            cornerRadius = 20.dp,
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.EmojiEvents,
                                            contentDescription = null,
                                            tint = if (item.isPassed) neu.success else MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Text(
                                            text = dateFormatter.format(Date(item.completedAtMillis)),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = if (item.isPassed) neu.successSoft else neu.dangerSoft
                                        ) {
                                            Text(
                                                text = if (item.isPassed) "LULUS PG" else "TIDAK LULUS",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = if (item.isPassed) neu.success else neu.danger,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                        IconButton(
                                            onClick = { onDeleteItem(item.id) },
                                            modifier = Modifier.size(48.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.DeleteOutline,
                                                contentDescription = "Hapus riwayat",
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Bottom
                                ) {
                                    val prefix = item.practiceCategory?.let { "Latihan ${it.code} • " } ?: ""
                                    Text(
                                        text = "${prefix}Skor ${item.totalScore} / ${item.maxTotalScore}",
                                        style = MaterialTheme.typography.titleLarge.copy(
                                            fontFamily = JetBrainsMono,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = formatDurationIndonesian(item.durationUsedSeconds),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                NeumorphicInsetBox(
                                    modifier = Modifier.fillMaxWidth(),
                                    cornerRadius = 12.dp,
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                                ) {
                                    if (item.practiceCategory != null) {
                                        Text(
                                            text = "${item.practiceCategory.code}: ${item.totalScore} / ${item.maxTotalScore} (PG: ${item.practiceCategory.passingGrade})",
                                            style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMono)
                                        )
                                    } else {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                text = "TWK: ${item.twkScore}",
                                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMono)
                                            )
                                            Text(
                                                text = "TIU: ${item.tiuScore}",
                                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMono)
                                            )
                                            Text(
                                                text = "TKP: ${item.tkpScore}",
                                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMono)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text("Hapus Semua Riwayat?") },
            text = { Text("Seluruh catatan skor dan pembahasan riwayat ujian lokal akan dihapus permanen.") },
            confirmButton = {
                Button(
                    onClick = {
                        showClearDialog = false
                        onClearAllHistory()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = neu.danger)
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun SummaryStatTile(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    NeumorphicCard(
        modifier = modifier,
        cornerRadius = 16.dp,
        contentPadding = PaddingValues(12.dp)
    ) {
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = JetBrainsMono,
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
