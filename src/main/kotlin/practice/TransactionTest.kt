package practice

/**
 * Challenge 1: Transaction Processing
 *
 * Difficulty: Medium
 * Time limit: 20-25 minutes
 *
 * A bank receives a stream of transactions.
 * Your task is to implement a function that calculates the
 * account balances after processing those transactions.
 *
 * Each transaction contains:
 * - id: Unique transaction identifier
 * - accountId: Account identifier
 * - amount: Transaction amount in pence
 * - timestamp: Transaction timestamp
 *
 * Positive amounts represent deposits.
 * Negative amounts represent withdrawals.
 *
 * Requirements:
 *
 * 1. Group transactions by account.
 * 2. Calculate the final balance for each account,
 *    starting from zero.
 * 3. Ignore duplicate transactions based on id
 *    (keep the first occurrence).
 * 4. Process transactions in ascending timestamp order.
 * 5. Reject withdrawals that would make an account
 *    balance negative.
 * 6. Return the final balances for all accounts
 *    that had transactions.
 *
 * Example:
 *
 * Input:
 *   tx1, A, +1000, 100
 *   tx2, A, -300,  200
 *   tx3, B, +500,  150
 *   tx4, A, -900,  300
 *   tx1, A, +1000, 100  (duplicate)
 *   tx5, B, -200,  250
 *
 * Expected output:
 *   A -> 700
 *   B -> 300
 *
 * Notes:
 * - Transaction tx1 is only processed once.
 * - Transaction tx4 is rejected due to insufficient funds.
 *
 * Bonus questions:
 * 1. What is the time complexity of your solution?
 * 2. How would you handle millions of transactions?
 * 3. What happens if two transactions have the same timestamp?
 * 4. How would you prevent Long overflow?
 */

data class Transaction(
    val id: String,
    val accountId: String,
    val amount: Long,
    val timestamp: Long
)

fun calculateBalances(
    transactions: List<Transaction>
): Map<String, Long> {
    val runningTotalAccounts = mutableMapOf<String, Long>()
    transactions.forEach { transaction ->

        if (runningTotalAccounts.containsKey(transaction.accountId)) {
            val delta = transaction.amount
            if (delta < 0) {
                runningTotalAccounts[transaction.accountId]?.minus(delta)
            } else {
                runningTotalAccounts[transaction.accountId]?.plus(delta)
            }
        } else {
            runningTotalAccounts[transaction.accountId] = transaction.amount
        }

    }

    return runningTotalAccounts
}

fun main() {
    val transactions = listOf(
        Transaction("tx1", "A", 1000, 100),
        Transaction("tx2", "A", -300, 200),
        Transaction("tx3", "B", 500, 150),
        Transaction("tx4", "A", -900, 300),
        Transaction("tx1", "A", 1000, 100),
        Transaction("tx5", "B", -200, 250)
    )

    val expected = mapOf(
        "A" to 700L,
        "B" to 300L
    )

    val actual = calculateBalances(transactions)

    println("Expected: $expected")
    println("Actual:   $actual")

    check(actual == expected) {
        "Test failed! Expected $expected but got $actual"
    }

    println("All tests passed!")
}