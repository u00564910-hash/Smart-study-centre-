package com.smartstudycenter.app.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.smartstudycenter.app.model.Board
import com.smartstudycenter.app.model.Chapter
import com.smartstudycenter.app.model.McqQuestion
import com.smartstudycenter.app.model.Medium
import com.smartstudycenter.app.model.Subject
import java.io.InputStreamReader

data class ChapterJson(
    val number: Int,
    val title: String,
    val pdfUrl: String,
    val localPdfAsset: String? = null,
    val notes: List<String> = emptyList(),
    val mcqs: List<McqQuestion> = emptyList()
)

class CurriculumRepository(private val context: Context) {

    private val gson = Gson()
    private val chapterCache = mutableMapOf<String, List<Chapter>>()

    fun getClassesForBoard(board: Board): List<Int> {
        return when (board) {
            Board.CBSE -> listOf(6, 7, 8, 9, 10, 11, 12)
            Board.NIOS -> listOf(10, 12)
        }
    }

    fun getSubjects(): List<Subject> {
        // Strictly 5 subjects on both CBSE and NIOS
        return listOf(
            Subject.HINDI,
            Subject.ENGLISH,
            Subject.SCIENCE,
            Subject.SST,
            Subject.MATHS
        )
    }

    fun getChapters(
        board: Board,
        medium: Medium,
        classNumber: Int,
        subject: Subject
    ): List<Chapter> {
        val key = "${board.name.lowercase()}_${medium.code}_${classNumber}_${subject.id}"
        chapterCache[key]?.let { return it }

        val assetPath = "curriculum/${board.name.lowercase()}/${medium.code}/class_${classNumber}/${subject.id}.json"
        val loaded = try {
            context.assets.open(assetPath).use { stream ->
                InputStreamReader(stream, Charsets.UTF_8).use { reader ->
                    val listType = object : TypeToken<List<ChapterJson>>() {}.type
                    val parsed: List<ChapterJson> = gson.fromJson(reader, listType) ?: emptyList()
                    parsed.map { item ->
                        Chapter(
                            number = item.number,
                            title = item.title,
                            pdfUrl = item.pdfUrl,
                            localPdfAsset = item.localPdfAsset,
                            notes = item.notes,
                            mcqs = item.mcqs.take(30)
                        )
                    }
                }
            }
        } catch (_: Exception) {
            emptyList()
        }

        chapterCache[key] = loaded
        return loaded
    }
}
