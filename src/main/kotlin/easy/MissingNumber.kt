package org.example.easy

/**
 * LeetCode #268
 * Missing Number
 */
fun missingNumber(nums: IntArray): Int {
    val expectedSum = nums.size * (nums.size + 1) / 2
    val acualSum = nums.sum()
    return expectedSum - acualSum
}


fun main() {
    check(missingNumber(intArrayOf(3, 0, 1)) == 2)
    check(missingNumber(intArrayOf(0, 1)) == 2)
    check(missingNumber(intArrayOf(9, 6, 4, 2, 3, 5, 7, 0, 1)) == 8)
}