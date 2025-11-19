package org.example

fun main() {

    println("=== A: Encryption ===")
    val encrypted = encryptText("Hello Kotlin", 2)
    println("Encrypted: $encrypted\n")

    println("=== B: Anagram Check ===")
    println("Are 'dusty' and 'study' anagrams? → ${areAnagrams("dusty", "study")}\n")

    println("===  C: Substring Check (manual) ===")
    println("Is 'gram' in 'programming'? → ${isSubstring("programming", "gram")}\n")

    println("=== D: Longest Word ===")
    val sentence = "Kotlin is a modern powerful programming language"
    println("Longest word: ${findLongestWord(sentence)}")
}
