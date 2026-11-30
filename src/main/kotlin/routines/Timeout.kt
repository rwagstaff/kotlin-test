package routines

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout

fun main() = runBlocking {
    withTimeout(2000) {
        delay(1000)
        println("I will after 1 second")
        delay(1500)
        println("I will never be printed")
    }
    println("I will be printed")
}