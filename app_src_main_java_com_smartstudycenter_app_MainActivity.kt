package com.smartstudycenter.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.smartstudycenter.app.data.CurriculumRepository
import com.smartstudycenter.app.model.Board
import com.smartstudycenter.app.model.Chapter
import com.smartstudycenter.app.model.Medium
import com.smartstudycenter.app.model.Subject
import com.smartstudycenter.app.ui.*
import com.smartstudycenter.app.ui.theme.SmartStudyCenterTheme

enum class ScreenStep {
    BOARD,
    MEDIUM,
    CLASS,
    SUBJECT_CHAPTER,
    MODE,
    QUIZ,
    PDF,
    NOTES
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = CurriculumRepository(applicationContext)

        setContent {
            SmartStudyCenterTheme {
                SmartStudyCenterApp(repository = repository)
            }
        }
    }
}

@Composable
fun SmartStudyCenterApp(repository: CurriculumRepository) {
    var currentStep by remember { mutableStateOf(ScreenStep.BOARD) }
    var selectedBoard by remember { mutableStateOf<Board?>(null) }
    var selectedMedium by remember { mutableStateOf<Medium?>(null) }
    var selectedClass by remember { mutableStateOf<Int?>(null) }
    var selectedSubject by remember { mutableStateOf(Subject.HINDI) }
    var selectedChapter by remember { mutableStateOf<Chapter?>(null) }
    var showCreditsDialog by remember { mutableStateOf(false) }

    val navigateBack: () -> Unit = {
        currentStep = when (currentStep) {
            ScreenStep.BOARD -> ScreenStep.BOARD
            ScreenStep.MEDIUM -> ScreenStep.BOARD
            ScreenStep.CLASS -> ScreenStep.MEDIUM
            ScreenStep.SUBJECT_CHAPTER -> ScreenStep.CLASS
            ScreenStep.MODE -> ScreenStep.SUBJECT_CHAPTER
            ScreenStep.QUIZ, ScreenStep.PDF, ScreenStep.NOTES -> ScreenStep.MODE
        }
    }

    BackHandler(enabled = currentStep != ScreenStep.BOARD) {
        navigateBack()
    }

    val subtitle = buildList {
        selectedBoard?.let { add(it.displayName) }
        selectedMedium?.let { add(it.nativeLabel) }
        selectedClass?.let { add("Class $it") }
    }.joinToString(" • ").ifBlank { "Om Prakash Rai • Burari Nathu Pura" }

    Scaffold(
        topBar = {
            SmartTopBar(
                title = "Smart Study Center",
                subtitle = subtitle,
                canNavigateBack = currentStep != ScreenStep.BOARD,
                onBack = navigateBack,
                onShowCredits = { showCreditsDialog = true }
            )
        },
        bottomBar = {
            if (currentStep != ScreenStep.QUIZ && currentStep != ScreenStep.PDF) {
                CreditsFooter()
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentStep) {
                ScreenStep.BOARD -> {
                    BoardSelectionScreen(
                        onSelectBoard = { board ->
                            selectedBoard = board
                            currentStep = ScreenStep.MEDIUM
                        }
                    )
                }

                ScreenStep.MEDIUM -> {
                    val board = selectedBoard ?: Board.CBSE
                    MediumSelectionScreen(
                        board = board,
                        onSelectMedium = { medium ->
                            selectedMedium = medium
                            currentStep = ScreenStep.CLASS
                        }
                    )
                }

                ScreenStep.CLASS -> {
                    val board = selectedBoard ?: Board.CBSE
                    val medium = selectedMedium ?: Medium.ENGLISH
                    ClassSelectionScreen(
                        board = board,
                        medium = medium,
                        classes = repository.getClassesForBoard(board),
                        onSelectClass = { cls ->
                            selectedClass = cls
                            currentStep = ScreenStep.SUBJECT_CHAPTER
                        }
                    )
                }

                ScreenStep.SUBJECT_CHAPTER -> {
                    val board = selectedBoard ?: Board.CBSE
                    val medium = selectedMedium ?: Medium.ENGLISH
                    val cls = selectedClass ?: 10
                    val chapters = remember(board, medium, cls, selectedSubject) {
                        repository.getChapters(board, medium, cls, selectedSubject)
                    }
                    SubjectChapterSelectionScreen(
                        board = board,
                        medium = medium,
                        classNumber = cls,
                        subjects = repository.getSubjects(),
                        selectedSubject = selectedSubject,
                        chapters = chapters,
                        onSelectSubject = { selectedSubject = it },
                        onSelectChapter = { ch ->
                            selectedChapter = ch
                            currentStep = ScreenStep.MODE
                        }
                    )
                }

                ScreenStep.MODE -> {
                    val board = selectedBoard ?: Board.CBSE
                    val medium = selectedMedium ?: Medium.ENGLISH
                    val cls = selectedClass ?: 10
                    val chapter = selectedChapter
                    if (chapter != null) {
                        ModeSelectionScreen(
                            board = board,
                            medium = medium,
                            classNumber = cls,
                            subject = selectedSubject,
                            chapter = chapter,
                            onOpenMcq = { currentStep = ScreenStep.QUIZ },
                            onOpenPdf = { currentStep = ScreenStep.PDF },
                            onOpenNotes = { currentStep = ScreenStep.NOTES }
                        )
                    }
                }

                ScreenStep.QUIZ -> {
                    selectedChapter?.let { QuizScreen(chapter = it) }
                }

                ScreenStep.PDF -> {
                    selectedChapter?.let { PdfViewerScreen(chapter = it) }
                }

                ScreenStep.NOTES -> {
                    val medium = selectedMedium ?: Medium.ENGLISH
                    selectedChapter?.let {
                        NotesScreen(
                            chapter = it,
                            medium = medium,
                            onPracticeMcq = { currentStep = ScreenStep.QUIZ }
                        )
                    }
                }
            }
        }
    }

    if (showCreditsDialog) {
        CreditsDialog(onDismiss = { showCreditsDialog = false })
    }
}
