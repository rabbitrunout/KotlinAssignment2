package org.example

/**
 * D. Finds and returns the longest word in a sentence.
 */
fun findLongestWord(sentence: String): String {
    val words = sentence.split(" ", ",", ".", "!", "?")
        .filter { it.isNotBlank() }

    var longest = ""

    for (word in words) {
        if (word.length > longest.length) {
            longest = word
        }
    }

    return longest
}
