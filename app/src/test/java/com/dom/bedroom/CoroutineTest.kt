package com.dom.bedroom

import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.junit.Test
import kotlin.system.measureTimeMillis

class CoroutineTest {

    @Test
    fun `test coroutine builder`() = runBlocking {
        val job1 = launch {
            delay(200)
            println("job1 finished")
        }

        val job2 = async {
            delay(500)
            println("job2 finished")
            "job 2 's result"
        }

        println(job2.await())
    }

    @Test
    fun `test coroutine join`() = runBlocking {
        val job1 = launch {
            delay(200)
            println("one")
        }
        job1.join()
        val job2 = launch {
            delay(100)
            println("two")
        }
        val job3 = launch {
            delay(50)
            println("three")
        }

    }

    @Test
    fun `test coroutine await`() = runBlocking {
        val job1 = async {
            delay(200)
            println("one")
        }
        job1.await()
        val job2 = async {
            delay(100)
            println("two")
        }
        val job3 = async {
            delay(50)
            println("three")
        }

    }

    @Test
    fun `test sync`() = runBlocking {
        val sum = async { doOne() }.await() + async { doTwo() }.await()

        println(sum)

        val time = measureTimeMillis {
            val job1 = async {
                doOne()
            }
            val job2 = async {
                doTwo()
            }

            job1.await() + job2.await()
//            doOne()
//            doTwo()

//            async { doTwo() }
        }
        println(time)
    }

    private suspend fun doOne(): Int{
        delay(100)
        return 5
    }

    private suspend fun doTwo(): Int{
        delay(200)
        return 16
    }

    @Test
    fun `test start mode`() = runBlocking {
        val job1 = launch(start = CoroutineStart.DEFAULT) {
            delay(3000)
            println("job1 finished")
        }
//        job1.cancel()

    }
}