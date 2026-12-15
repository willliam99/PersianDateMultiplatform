package io.github.faridsolgi.persiandatetime

import io.github.faridsolgi.persiandatetime.domain.PersianDateTime
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

class PersianDateTimeSerializerTest {

    @Test
    fun `serialization round trip`() {
        val date = PersianDateTime(
            year = 1405,
            month = 8,
            day = 19,
            hour = 13,
            minute = 5,
            second = 9
        )
        assertEquals(
            expected = date,
            actual = Json.decodeFromString<PersianDateTime>(Json.encodeToString(date))
        )
    }
}