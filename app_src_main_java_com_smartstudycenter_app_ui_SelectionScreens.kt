package com.smartstudycenter.app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartstudycenter.app.R
import com.smartstudycenter.app.model.Board
import com.smartstudycenter.app.model.Chapter
import com.smartstudycenter.app.model.Medium
import com.smartstudycenter.app.model.Subject
import com.smartstudycenter.app.ui.theme.EmeraldGreen
import com.smartstudycenter.app.ui.theme.RoyalBlue
import com.smartstudycenter.app.ui.theme.RoyalBlueDark
import com.smartstudycenter.app.ui.theme.SaffronGold
import com.smartstudycenter.app.ui.theme.TextSecondary

@Composable
fun BoardSelectionScreen(onSelectBoard: (Board) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.linearGradient(listOf(RoyalBlue, RoyalBlueDark)))
                        .padding(18.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.app_logo),
                            contentDescription = "Smart Study Center",
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = "SMART STUDY CENTER",
                                color = SaffronGold,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 18.sp
                            )
                            Text(
                                text = "30 MCQs / Chapter • Textbook PDFs",
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "By Om Prakash Rai • Burari Nathu Pura",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }

        item {
            StepProgressHeader(
                stepNumber = 1,
                heading = "Select Your Board",
                subheading = "Choose CBSE (Class 6–12) or NIOS (Class 10 & 12)"
            )
        }

        items(Board.entries) { board ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectBoard(board) },
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = RoyalBlue.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.size(54.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.School,
                                contentDescription = null,
                                tint = RoyalBlue,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${board.displayName} (${board.hindiName})",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = RoyalBlueDark
                        )
                        Text(
                            text = board.subtitle,
                            fontSize = 13.sp,
                            color = TextSecondary
                        )
                        Text(
                            text = "5 Subjects: Hindi, English, Science, SST, Maths",
                            fontSize = 11.sp,
                            color = EmeraldGreen,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MediumSelectionScreen(
    board: Board,
    onSelectMedium: (Medium) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        StepProgressHeader(
            stepNumber = 2,
            heading = "Select Language / Medium",
            subheading = "Board: ${board.displayName} • Choose Hindi or English Medium"
        )

        Medium.entries.forEach { medium ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectMedium(medium) },
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = SaffronGold.copy(alpha = 0.18f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.size(52.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Translate,
                                contentDescription = null,
                                tint = RoyalBlueDark,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = medium.displayName,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = RoyalBlueDark
                        )
                        Text(
                            text = medium.nativeLabel,
                            fontSize = 14.sp,
                            color = TextSecondary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ClassSelectionScreen(
    board: Board,
    medium: Medium,
    classes: List<Int>,
    onSelectClass: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        StepProgressHeader(
            stepNumber = 3,
            heading = if (medium == Medium.HINDI) "कक्षा चुनें (Select Class)" else "Select Your Class",
            subheading = "${board.displayName} • ${medium.displayName}"
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(classes) { cls ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectClass(cls) },
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 22.dp, horizontal = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "$cls",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = RoyalBlue
                        )
                        Text(
                            text = if (medium == Medium.HINDI) "कक्षा $cls" else "Class $cls",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = RoyalBlueDark
                        )
                        Text(
                            text = "5 Subjects",
                            fontSize = 11.sp,
                            color = TextSecondary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SubjectChapterSelectionScreen(
    board: Board,
    medium: Medium,
    classNumber: Int,
    subjects: List<Subject>,
    selectedSubject: Subject,
    chapters: List<Chapter>,
    onSelectSubject: (Subject) -> Unit,
    onSelectChapter: (Chapter) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        StepProgressHeader(
            stepNumber = 4,
            heading = if (medium == Medium.HINDI) "विषय और अध्याय चुनें" else "Select Subject & Chapter",
            subheading = "${board.displayName} • Class $classNumber • ${medium.displayName}"
        )

        // 5 Subjects selector bar
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            items(subjects) { subject ->
                val isSelected = subject == selectedSubject
                FilterChip(
                    selected = isSelected,
                    onClick = { onSelectSubject(subject) },
                    label = {
                        Text(
                            text = subject.labelFor(medium),
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = RoyalBlue,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(chapters) { chapter ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectChapter(chapter) },
                    shape = RoundedCornerShape(14.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = RoyalBlue.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.size(42.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${chapter.number}",
                                    fontWeight = FontWeight.ExtraBold,
                                    color = RoyalBlue,
                                    fontSize = 16.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = chapter.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = RoyalBlueDark,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${chapter.mcqs.size} MCQs • Textbook PDF",
                                fontSize = 12.sp,
                                color = EmeraldGreen,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ModeSelectionScreen(
    board: Board,
    medium: Medium,
    classNumber: Int,
    subject: Subject,
    chapter: Chapter,
    onOpenMcq: () -> Unit,
    onOpenPdf: () -> Unit,
    onOpenNotes: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        StepProgressHeader(
            stepNumber = 5,
            heading = if (medium == Medium.HINDI) "अध्ययन मोड चुनें" else "Choose Study Mode",
            subheading = "${board.displayName} Class $classNumber • ${subject.labelFor(medium)} • Ch ${chapter.number}"
        )

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = RoyalBlue.copy(alpha = 0.08f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                    contentDescription = null,
                    tint = RoyalBlue
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = chapter.title,
                    fontWeight = FontWeight.Bold,
                    color = RoyalBlueDark,
                    fontSize = 15.sp
                )
            }
        }

        // Option 1: 30 MCQs
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onOpenMcq() },
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = RoyalBlue,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.size(58.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (medium == Medium.HINDI) "MCQ अभ्यास (30 प्रश्न)" else "Practice 30 MCQs",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = RoyalBlueDark
                    )
                    Text(
                        text = "Interactive test with timer, instant explanation & score card",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = EmeraldGreen
                )
            }
        }

        // Option 2: Textbook PDF
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onOpenPdf() },
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = SaffronGold,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.size(58.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.PictureAsPdf,
                            contentDescription = null,
                            tint = RoyalBlueDark,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (medium == Medium.HINDI) "पाठ्यपुस्तक PDF" else "Chapter Textbook PDF",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = RoyalBlueDark
                    )
                    Text(
                        text = "Read full NCERT / NIOS chapter textbook PDF",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }
        }

        // Option 3: Chapter Revision Notes
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onOpenNotes() },
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = EmeraldGreen,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.size(58.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.EditNote,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (medium == Medium.HINDI) "अध्याय नोट्स (Revision Notes)" else "Chapter Revision Notes",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = RoyalBlueDark
                    )
                    Text(
                        text = "Key points, definitions & quick exam revision",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}
