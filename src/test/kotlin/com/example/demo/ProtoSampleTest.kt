package com.example.demo

import com.google.protobuf.LazyStringArrayList
import org.junit.jupiter.api.Test
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock

class ProtoSampleTest {

    @Test
    fun repro() {
        val event = mock<ProtoSample> {
            on { featuresRemovedList } doReturn LazyStringArrayList(1)
        }
        event.featuresRemovedList.forEach { }
    }

}