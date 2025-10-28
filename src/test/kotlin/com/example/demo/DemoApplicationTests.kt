package com.example.demo

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class DemoApplicationTests {

    @Test
    fun testNpeSemantics() {
        val nullStrings = listOf<String?>(null)
        assertThat(nullStrings).allSatisfy { str ->
            Assertions.assertEquals("null", str.toString())
        }
    }
}
