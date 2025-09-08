package com.dom.bedroom

import org.junit.Test

class TestUndoCommit {
    val method01 = { str: String -> println(str) }
    val method02 = { x: Int, y: Int -> println(x / y) }

    @Test
    fun main() {
        method01("!!!!")
        method02(5, 2)
    }
}