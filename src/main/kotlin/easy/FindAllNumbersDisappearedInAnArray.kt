package org.example.easy

/**
 * 448. Find All Numbers Disappeared in an Array
 *
 */


fun findDisappearedNumbers(nums: IntArray): List<Int> {

    val set = nums.toSet()
    val result = mutableListOf<Int>()
    repeat(nums.size) { index ->

        if (!set.contains(index + 1))
            result.add(index + 1)

    }
    return result
}


fun main() {
    check(
        findDisappearedNumbers(intArrayOf(4, 3, 2, 7, 8, 2, 3, 1)) == listOf(5, 6)
    )
    check(findDisappearedNumbers(intArrayOf(1, 1)) == listOf(2))
}