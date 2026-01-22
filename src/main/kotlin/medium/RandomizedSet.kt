package medium

/**
 * 380. Insert Delete GetRandom O(1)
 */
class RandomizedSet() {

    val positions = mutableMapOf<Int, Int>()
    val values = mutableListOf<Int>()

    fun insert(`val`: Int): Boolean {
        if (positions.contains(`val`)) return false

        values.add(`val`)
        positions[`val`] = values.size - 1
        return true
    }


    fun remove(`val`: Int): Boolean {
        val posToRemove = positions[`val`] ?: return false
        val valueOfLast = values.last()
        if (posToRemove != values.lastIndex) {
            values[posToRemove] = valueOfLast
            positions[valueOfLast] = posToRemove
        }
        values.removeLast()
        positions.remove(`val`) // remove from the map
        return true

    }

    fun getRandom(): Int {
        if (values.size == 1) return values[0]
        return values.random()
    }

}

fun main() {

    RandomizedSet().apply {
        println("remove 1" + remove(1))
        println("remove 1" + remove(1))
        println("insert 1" + insert(1))
        println("get random" + getRandom())
        println("remove 1" + remove(1))
        println("insert 1" + insert(1))

    }


}