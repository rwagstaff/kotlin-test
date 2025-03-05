package routines

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

fun main() {
    val mutex = Mutex()
    var counter = 0
    val list = mutableListOf<Int>()
    val jobs = arrayListOf<Job>()

    // Launch multiple coroutines
    repeat(10000) {
        val job = GlobalScope.launch {
            // Use Mutex to protect the counter
            mutex.withLock {
                counter++
                list.add(counter)
            }
        }
        jobs.add(job)
    }

    // Wait for all coroutines to finish
    runBlocking {
        jobs.forEach { it.join() }
        println(counter)
        println(list.sorted() == list)

    }

}