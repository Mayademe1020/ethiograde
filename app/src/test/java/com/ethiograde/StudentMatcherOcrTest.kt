package com.ethiograde

import com.ethiograde.model.Student
import com.ethiograde.service.StudentMatcher
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class StudentMatcherOcrTest {
    private val shortId = Student(id = "s1", studentId = "12", firstName = "Abel")
    private val longId = Student(id = "s2", studentId = "123", firstName = "Sara")

    @Test
    fun ocrMatchesWholeIdWhenRosterContainsShorterPrefix() {
        val result = StudentMatcher.matchFromOcr("ID: 123", listOf(shortId, longId))
        assertEquals(longId, result.matchedStudent)
    }

    @Test
    fun ocrDoesNotMatchIdInsideLongerUnknownNumber() {
        val result = StudentMatcher.matchFromOcr("ID: 91234", listOf(shortId, longId))
        assertFalse(result.hasMatch)
    }

    @Test
    fun ocrMatchesIdBesidePunctuation() {
        val result = StudentMatcher.matchFromOcr("ID: (123)", listOf(shortId, longId))
        assertEquals(longId, result.matchedStudent)
    }
}
