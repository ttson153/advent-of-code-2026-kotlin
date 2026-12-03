fun main() {
    fun isCorner(grid: List<String>, r: Int, c: Int) =
        r in grid.indices && c in grid[r].indices && grid[r][c] == '#'

    fun part1(input: List<String>): Int {

        var count = 0
        for (r in input.indices) {
            val cols = input[r].indices.filter { input[r][it] == '#' }
            for (i in cols.indices) {
                for (j in i + 1 until cols.size) {
                    val side = cols[j] - cols[i]
                    if (isCorner(input, r + side, cols[i]) && isCorner(input, r + side, cols[j])) count++
                }
            }
        }
        return count
    }

    fun part2(input: List<String>): Int {
        val points = buildList {
            input.forEachIndexed { r, row ->
                row.forEachIndexed { c, ch -> if (ch == '#') add(r to c) }
            }
        }

        var count = 0
        for ((r1, c1) in points) {
            for ((r2, c2) in points) {
                if (r1 == r2 && c1 == c2) continue
                val dr = r2 - r1
                val dc = c2 - c1
                if (isCorner(input, r2 - dc, c2 + dr) && isCorner(input, r1 - dc, c1 + dr)) count++
            }
        }
        return count / 4
    }

    // Test if implementation meets criteria from the description, like:
    //check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day03_test")
    check(part1(testInput) == 30)
    //check(part2(testInput) == )

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
