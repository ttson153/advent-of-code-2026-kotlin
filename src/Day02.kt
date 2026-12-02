fun main() {
    fun part1(input: List<String>, pattern: String = "roygbv"): Int {
        val n = pattern.length
        var pos = 0
        for (c in input[0]) {
            val target = pattern.indexOf(c)
            val step = ((target - pos % n - 1) % n + n) % n + 1
            pos += step
        }
        return pos
    }

    fun part2(input: List<String>, pattern: String = "roygbv"): Int {
        val n = pattern.length
        val count = input[0].groupingBy { pattern.indexOf(it) }.eachCount()

        return (n - 1 downTo 1)
            .mapNotNull { i -> count[i]?.let { i to it } }
            .fold(n * (count[0] ?: 0) to 0) { (total, cur), (idx, k) ->
                val step = Math.floorMod(idx - cur - 1, n) + 1
                (total + step + n * (k - 1)) to idx
            }
            .first
    }

    // Test if implementation meets criteria from the description, like:
    //check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day02_test")
    check(part1(testInput) == 11)
    //check(part2(testInput) == )

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
