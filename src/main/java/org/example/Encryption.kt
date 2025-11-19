package org.example

/**
 * A. Encrypts a string using a Caesar cipher.
 * Each letter is shifted by a given key. (a→b, b→c… z→a)
 */
fun encryptText(text: String, key: Int): String {
    val shift = key % 26
    val result = StringBuilder()

    for (ch in text) {
        when (ch) {
            in 'a'..'z' -> {
                val c = ((ch - 'a' + shift) % 26) + 'a'.code
                result.append(c.toChar())
            }
            in 'A'..'Z' -> {
                val c = ((ch - 'A' + shift) % 26) + 'A'.code
                result.append(c.toChar())
            }
            else -> result.append(ch) // keep punctuation, numbers, spaces
        }
    }
    return result.toString()
}
