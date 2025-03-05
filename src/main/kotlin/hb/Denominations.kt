package hb

fun main() {

    // Coins

    val UK_COINS = "£1, 10p, 1p, £2, 20p, 2p, 50p, 5p"
    val EU_COINS = "1€, 10¢, 20¢, 5¢, 50¢, 2¢, 1¢"

    // Tests
    test(1, UK_COINS, "0.18", 4)
    test(2, UK_COINS, "10.00", 5)
    test(3, UK_COINS, "0.88", 6)
    test(4, UK_COINS, "0.99", 6)
    test(5, UK_COINS, "1000.99", 506)
    test(6, EU_COINS, "0.77", 4)
    test(7, EU_COINS, "0.02", 1)

    return

}

fun test(testNumber: Int, coins: String, desiredChange: String, expected: Int) {
    println("* TEST #${testNumber} *")
    try {
        val actual = calculateMinimumNumberOfCoinsForChange(coins, desiredChange)
        print("EXPECTED ${expected} | ACTUAL ${actual} ")
        if (expected == actual) {
            println("✅")
        } else {
            println("❌")
        }
        println("----------------------------")
    } catch (e: Exception) {
        println("- EXCEPTION ${e.message}")
        println("----------------------------")
    }
}

//TODO - complete this function
fun calculateMinimumNumberOfCoinsForChange(coins: String, desiredChange: String): Int {
    // These are here to prevent warnings of unused vars
    val coinValues = coins.split(",")
        .map { it.trim() }
        .map { coin ->
            if (coin.startsWith('£') || coin.endsWith('€')) {
                coin.replace("£", "").replace("€", "").toInt() * 100
            } else {
                coin.replace("p", "").replace("¢", "").toInt()
            }
        }
        .sortedDescending()

    var remaining = desiredChange.replace(".", "").toInt()
    var coinCount = 0

    for (coin in coinValues) {
        coinCount += remaining / coin
        remaining %= coin
    }

    return coinCount
}