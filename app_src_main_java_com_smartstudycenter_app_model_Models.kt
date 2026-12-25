package com.smartstudycenter.app.model

enum class Board(val displayName: String, val hindiName: String, val subtitle: String) {
    CBSE("CBSE", "सीबीएसई", "Classes 6 to 12 • NCERT Curriculum"),
    NIOS("NIOS", "एनआईओएस", "Classes 10 & 12 • Open Schooling")
}

enum class Medium(val displayName: String, val nativeLabel: String, val code: String) {
    ENGLISH("English Medium", "English", "en"),
    HINDI("Hindi Medium", "हिंदी माध्यम", "hi")
}

enum class Subject(
    val id: String,
    val englishName: String,
    val hindiName: String
) {
    HINDI("hindi", "Hindi", "हिंदी"),
    ENGLISH("english", "English", "अंग्रेज़ी"),
    SCIENCE("science", "Science", "विज्ञान"),
    SST("sst", "SST (Social Science)", "सामाजिक विज्ञान"),
    MATHS("maths", "Maths", "गणित");

    fun labelFor(medium: Medium): String =
        if (medium == Medium.HINDI) hindiName else englishName
}

data class McqQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class Chapter(
    val number: Int,
    val title: String,
    val pdfUrl: String,
    val localPdfAsset: String? = null,
    val notes: List<String> = emptyList(),
    val mcqs: List<McqQuestion> = emptyList()
)

data class AppSelection(
    val board: Board? = null,
    val medium: Medium? = null,
    val classNumber: Int? = null,
    val subject: Subject? = null,
    val chapter: Chapter? = null
)
