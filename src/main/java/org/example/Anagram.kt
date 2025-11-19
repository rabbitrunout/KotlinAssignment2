package org.example

/**
 * B. Returns true if two words are anagrams.
 * Words are anagrams when sorted characters are identical.
 */
fun areAnagrams(first: String, second: String): Boolean {
    val f = first.lowercase().toCharArray().sorted()
    val s = second.lowercase().toCharArray().sorted()
    return f == s
}
