package hb

/*
 Find Duplicate Integers and Return String in Ascending Order

 Example Input: [5, 2, 4, 7, 5, 7, 5]
 Example Return Value: "5, 7"

 Feel free to use google to look up imports, functions, syntax, etc but not to
 solve the actual challenge please :-)
*/

fun findOrderedDuplicateString(integers: List<Int>): String {
    return integers.groupBy { it }
        .filterValues { it.size > 1 }
        .map { it.key }
        .sorted()
        .joinToString(", ")
}

fun main() {
    listOf(
        Test(
            id = 1,
            input = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 1),
            expected = "1"
        ),
        Test(
            id = 2,
            input = listOf(4, 4, 4, 4, 4, 4, 4),
            expected = "4"
        ),
        Test(
            id = 3,
            input = listOf(5, 45, 4, 5, 5, 4, 5),
            expected = "4, 5"
        ),

        Test(
            id = 4,
            input = listOf(100, 10, 1, 100, 10, 1, 45, 43, 10, 1),
            expected = "1, 10, 100"
        ),

        Test(
            id = 5,
            input = listOf(6, 5, 4, 3, 2, 1, 1, 2, 3, 4, 5),
            expected = "1, 2, 3, 4, 5"
        ),

        Test(
            id = 6,
            input = listOf(1, 3, 4, 5, 7),
            expected = ""
        )
    ).partition { executeTest(it) }
        .apply {
            print("""
            =========================
                Total:
                ${first.size} PASS
                ${second.size} FAIL """.trimIndent()
            )
        }
}


private data class Test(val id: Int, val input: List<Int>, val expected: String)

private fun executeTest(test: Test): Boolean {
    test.run {
        val actual = findOrderedDuplicateString(input)
        val isPass = actual == expected
        print("""
            =========================
                Test: $id
                Input: $input
                Expected: $expected
                Actual: $actual
                Result: ${if (isPass) "PASS" else "FAIL"}   

            """.trimIndent())
        return isPass
    }
}