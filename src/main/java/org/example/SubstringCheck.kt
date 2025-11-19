package org.example

/**
 * C. Returns true if 'part' is inside 'full', without using String.contains.
 */
fun isSubstring(full: String, part: String): Boolean {
    if (part.isEmpty() || part.length > full.length) return false

    for (i in 0..full.length - part.length) {
        var match = true
        for (j in part.indices) {
            if (full[i + j] != part[j]) {
                match = false
                break
            }
        }
        if (match) return true
    }
    return false
}
