package kot

class TwoSum {
    fun twoSum(nums: IntArray, target: Int): IntArray? {
        val map = mutableMapOf<Int, Int>()

        for (i in nums.indices) {
            val diff = target - nums[i]

            if (map.containsKey(diff)) {
                return intArrayOf(map[diff]!!, i)   // ✅ fixed
            } else {
                map[nums[i]] = i
            }
        }
        return null
    }
}

fun main() {
    val ob = TwoSum()
    val arr = ob.twoSum(intArrayOf(1, 2, 3, 4, 7), 5)

    println(arr?.contentToString())   // ✅ proper print
}