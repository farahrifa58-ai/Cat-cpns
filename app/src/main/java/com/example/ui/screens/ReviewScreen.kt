package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.ExamResultSummary
import com.example.model.QuestionCategory
import com.example.model.ReviewItemSnapshot
import com.example.ui.components.CategoryBadge
import com.example.ui.components.FiguralPatternCard
import com.example.ui.components.NeumorphicCard
import com.example.ui.components.NeumorphicInsetBox
import com.example.ui.components.NeumorphicSurfaceButton
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.LocalNeuColors

private enum class ReviewFilter(val label: String) {
    ALL("Semua"),
    TWK("TWK"),
    TIU("TIU"),
    TKP("TKP"),
    IMPERFECT("Skor < 5"),
    DOUBTFUL("Ragu-ragu")
}

@Composable
fun ReviewScreen(
    result: ExamResultSummary?,
    onBack: () -> Unit
) {
    val neu = LocalNeuColors.current
    var selectedFilter by remember { mutableStateOf(ReviewFilter.ALL) }
    var currentPos by remember { mutableIntStateOf(0) }

    val filteredItems: List<ReviewItemSnapshot> = remember(result, selectedFilter) {
        val all = result?.reviewItems.orEmpty()
        when (selectedFilter) {
            ReviewFilter.ALL -> all
            ReviewFilter.TWK -> all.filter { it.category == QuestionCategory.TWK }
            ReviewFilter.TIU -> all.filter { it.category == QuestionCategory.TIU }
            ReviewFilter.TKP -> all.filter { it.category == QuestionCategory.TKP }
            ReviewFilter.IMPERFECT -> all.filter { it.earnedScore < 5 }
            ReviewFilter.DOUBTFUL -> all.filter { it.wasDoubtful }
        }
    }

    val safeIndex = currentPos.coerceIn(0, (filteredItems.size - 1).coerceAtLeast(0))
    val currentItem = filteredItems.getOrNull(safeIndex)

    Scaffold(
        containerColor = neu.background,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(neu.background)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        NeumorphicSurfaceButton(
                            onClick = onBack,
                            modifier = Modifier.size(48.dp),
                            cornerRadius = 14.dp,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Kembali ke hasil"
                            )
                        }
                        Column {
                            Text(
                                text = "Pembahasan Soal",
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = "${filteredItems.size} soal ditampilkan",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    result?.let {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = "Skor ${it.totalScore}/${it.maxTotalScore}",
                                style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMono),
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                // Filter Strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ReviewFilter.entries.forEach { filter ->
                        FilterChip(
                            selected = selectedFilter == filter,
                            onClick = {
                                selectedFilter = filter
                                currentPos = 0
                            },
                            label = { Text(filter.label) }
                        )
                    }
                }

                // Horizontal Number Quick-Jump Strip
                if (filteredItems.isNotEmpty()) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(vertical = 2.dp)
                    ) {
                        itemsIndexed(filteredItems) { idx, item ->
                            val isSelected = idx == safeIndex
                            val pillColor = when {
                                item.earnedScore == 5 -> neu.success
                                item.selectedOptionId == null -> neu.elevated
                                item.category == QuestionCategory.TKP && item.earnedScore >= 3 -> neu.doubtful
                                else -> neu.danger
                            }
                            val textColor = if (item.selectedOptionId == null) {
                                MaterialTheme.colorScheme.onSurface
                            } else {
                                Color.White
                            }

                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(pillColor)
                                    .border(
                                        width = if (isSelected) 2.5.dp else 0.dp,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .clickable { currentPos = idx },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${item.number}",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontFamily = JetBrainsMono,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = textColor
                                )
                            }
                        }
                    }
                }
            }
        },
        bottomBar = {
            if (filteredItems.isNotEmpty()) {
                Surface(
                    color = neu.surface,
                    shadowElevation = 8.dp,
                    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { if (safeIndex > 0) currentPos = safeIndex - 1 },
                            enabled = safeIndex > 0,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                            Spacer(modifier = Modifier.size(6.dp))
                            Text("Sebelumnya")
                        }

                        Button(
                            onClick = { if (safeIndex < filteredItems.lastIndex) currentPos = safeIndex + 1 },
                            enabled = safeIndex < filteredItems.lastIndex,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Berikutnya")
                            Spacer(modifier = Modifier.size(6.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        if (currentItem == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Tidak ada soal pada filter ini.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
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
                    .widthIn(max = 680.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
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
                            text = "Soal #${currentItem.number}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = JetBrainsMono,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        CategoryBadge(category = currentItem.category)
                    }

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (currentItem.earnedScore == 5) neu.successSoft
                        else if (currentItem.earnedScore > 0) neu.doubtfulSoft
                        else neu.dangerSoft
                    ) {
                        Text(
                            text = "Poin Anda: +${currentItem.earnedScore}",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontFamily = JetBrainsMono,
                                fontWeight = FontWeight.Bold
                            ),
                            color = if (currentItem.earnedScore == 5) neu.success
                            else if (currentItem.earnedScore > 0) neu.doubtful
                            else neu.danger,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Text(
                    text = currentItem.subTopic,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                NeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 20.dp,
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        currentItem.figuralKey?.let { key ->
                            FiguralPatternCard(figuralKey = key)
                        }
                        Text(
                            text = currentItem.prompt,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }

                val letters = listOf("A", "B", "C", "D", "E")
                currentItem.options.forEachIndexed { idx, opt ->
                    val letter = letters.getOrElse(idx) { "${idx + 1}" }
                    val isUserChoice = currentItem.selectedOptionId == opt.id
                    val isBestOption = opt.score == 5

                    val borderColor = when {
                        isBestOption -> neu.success
                        isUserChoice && !isBestOption -> neu.danger
                        else -> Color.Transparent
                    }
                    val bgColor = when {
                        isBestOption -> neu.successSoft.copy(alpha = 0.7f)
                        isUserChoice && !isBestOption -> neu.dangerSoft.copy(alpha = 0.7f)
                        else -> neu.surface
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(bgColor)
                            .then(
                                if (borderColor != Color.Transparent) {
                                    Modifier.border(1.5.dp, borderColor, RoundedCornerShape(16.dp))
                                } else Modifier
                            )
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isBestOption -> neu.success
                                        isUserChoice -> neu.danger
                                        else -> neu.background
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = letter,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = JetBrainsMono,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = if (isBestOption || isUserChoice) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = opt.text,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (isBestOption || isUserChoice) FontWeight.SemiBold else FontWeight.Normal
                            )
                            if (isUserChoice || isBestOption || currentItem.category == QuestionCategory.TKP) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    if (isUserChoice) {
                                        Text(
                                            text = "Jawaban Anda",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isBestOption) neu.success else neu.danger
                                        )
                                    }
                                    if (currentItem.category == QuestionCategory.TKP) {
                                        Text(
                                            text = "Bobot: ${opt.score} poin",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (opt.score == 5) neu.success else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    } else if (isBestOption) {
                                        Text(
                                            text = "Kunci Jawaban (+5)",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = neu.success
                                        )
                                    }
                                }
                            }
                        }

                        if (isBestOption) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Jawaban benar",
                                tint = neu.success
                            )
                        }
                    }
                }

                // Explanation Card
                NeumorphicInsetBox(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 18.dp,
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = null,
                                tint = neu.doubtful,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Pembahasan Lengkap",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = currentItem.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }
}
