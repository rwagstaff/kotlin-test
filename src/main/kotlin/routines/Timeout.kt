package routines

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout

fun main() = runBlocking {
    withTimeout(2000) {
        delay(1000)
        println("I will be printed after 2 seconds")
    }
    println("I will be printed")
}