package org.example.easy


/**
 * 414. Third Maximum Number
 */
fun thirdMax(nums: IntArray): Int {

    if (nums.isEmpty()) return 0
    if (nums.size == 1) return nums[0]

    var first: Int? = null
    var second: Int? = null
    var third: Int? = null

    for (num in nums) {

        if (num == first || num == second || num == third) continue

        if (first == null || num > first) {

            third = second
            second = first
            first = num
        } else if (second == null || num > second) {
            third = second
            second = num
        } else if (third == null || num > third) {
            third = num
        }

    }
    return third ?: first!!
}


fun main() {
    println(thirdMax(intArrayOf(3, 2, 1)))
    println(thirdMax(intArrayOf(1, 2)))
    println(thirdMax(intArrayOf(2, 2, 3, 1)))
}