package org.example.easy

/**
 * 349. Intersection of Two Arrays
 */
fun intersection(nums1: IntArray, nums2: IntArray): IntArray {

    val smallSet = if (nums1.size > nums2.size) nums2.toSet() else nums1.toSet()
    val longList = if (nums1.size > nums2.size) nums1 else nums2
    val result = mutableSetOf<Int>()
    for (num in longList) {
        if (smallSet.contains(num)) {
            result.add(num)
        }
    }

    return result.toIntArray()

}

fun main() {
    check(intersection(intArrayOf(1, 2, 2, 1), intArrayOf(2, 2)).contentEquals(intArrayOf(2)))
}