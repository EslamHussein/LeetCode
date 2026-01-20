package org.example.easy

/**
 * LeetCode #14
 * Longest Common Prefix
 */

fun longestCommonPrefix(strs: Array<String>): String {

    if (strs.isEmpty()) return ""
    if (strs.size == 1) return strs[0]
    val shortest = strs.minBy { it.length }

    for (i in shortest.indices) {
        for (j in strs.indices) {
            if (strs[j][i] != shortest[i]) {
                return shortest.substring(0, i)
            }
        }

    }
    return shortest
}

fun main() {
    check(longestCommonPrefix(arrayOf("flower", "flow", "flight")) == "fl")
    check(longestCommonPrefix(arrayOf("dog", "racecar", "car")) == "")
}