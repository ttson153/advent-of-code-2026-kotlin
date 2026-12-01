fun main() {
     fun helper(input: List<String>, sortKey: (Int) -> Int): Long =
        input.groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { sortKey(it.value) }
            .take(3)
            .fold(1L) { acc, (key, _) -> acc * key.toLong() }

    fun part1(input: List<String>) = helper(input) { -it }

    fun part2(input: List<String>) = helper(input) { it }

    // Test if implementation meets criteria from the description, like:
    //check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276L)
    check(part2(testInput) == 193050L)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
