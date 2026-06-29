package com.kidsassamese.engine

import com.kidsassamese.domain.model.AssameseAlphabetEntry

object AssameseAlphabetBank {

    val all: List<AssameseAlphabetEntry> = listOf(
        entry("অ", "a", "অম", "Mango", "🥭", listOf("আ", "ই", "উ")),
        entry("আ", "aa", "আম", "Mango", "🥭", listOf("অ", "ঈ", "ঊ")),
        entry("ই", "i", "ইটা", "Brick", "🧱", listOf("ঈ", "এ", "অ")),
        entry("ঈ", "ii", "ঈশ্বৰ", "God", "🙏", listOf("ই", "ঐ", "ও")),
        entry("উ", "u", "উখিয়া", "Mouse", "🐭", listOf("ঊ", "অ", "এ")),
        entry("ঊ", "uu", "ঊঠ", "Camel", "🐫", listOf("উ", "ও", "আ")),
        entry("এ", "e", "এক", "One", "1️⃣", listOf("ঐ", "ই", "ও")),
        entry("ঐ", "ai", "ঐক্য", "Unity", "🤝", listOf("এ", "ও", "ঈ")),
        entry("ও", "o", "ওল", "Yam", "🍠", listOf("ঔ", "উ", "এ")),
        entry("ঔ", "au", "ঔষধ", "Medicine", "💊", listOf("ও", "আ", "ঐ")),
        entry("ক", "ka", "কবুতৰ", "Pigeon", "🐦", listOf("খ", "গ", "অ")),
        entry("খ", "kha", "খৰগোশ", "Rabbit", "🐰", listOf("ক", "গ", "ঘ")),
        entry("গ", "ga", "গাখীৰ", "Milk", "🥛", listOf("ক", "খ", "ঘ")),
    )

    fun byIndex(index: Int): AssameseAlphabetEntry = all[index.coerceIn(0, all.lastIndex)]

    fun byLetter(letter: String): AssameseAlphabetEntry? =
        all.firstOrNull { it.letter == letter }

    private fun entry(
        letter: String,
        romanization: String,
        exampleWord: String,
        meaning: String,
        emoji: String,
        distractors: List<String>
    ): AssameseAlphabetEntry = AssameseAlphabetEntry(
        letter = letter,
        romanization = romanization,
        exampleWord = exampleWord,
        meaning = meaning,
        emoji = emoji,
        quizDistractors = distractors
    )
}
