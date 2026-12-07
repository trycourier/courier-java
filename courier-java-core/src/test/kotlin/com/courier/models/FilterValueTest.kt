// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.courier.errors.CourierInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class FilterValueTest {

    @Test
    fun ofString() {
        val string = "string"

        val filterValue = FilterValue.ofString(string)

        assertThat(filterValue.string()).contains(string)
        assertThat(filterValue.number()).isEmpty
        assertThat(filterValue.bool()).isEmpty
    }

    @Test
    fun ofStringRoundtrip() {
        val jsonMapper = jsonMapper()
        val filterValue = FilterValue.ofString("string")

        val roundtrippedFilterValue =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(filterValue),
                jacksonTypeRef<FilterValue>(),
            )

        assertThat(roundtrippedFilterValue).isEqualTo(filterValue)
    }

    @Test
    fun ofNumber() {
        val number = 0.0

        val filterValue = FilterValue.ofNumber(number)

        assertThat(filterValue.string()).isEmpty
        assertThat(filterValue.number()).contains(number)
        assertThat(filterValue.bool()).isEmpty
    }

    @Test
    fun ofNumberRoundtrip() {
        val jsonMapper = jsonMapper()
        val filterValue = FilterValue.ofNumber(0.0)

        val roundtrippedFilterValue =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(filterValue),
                jacksonTypeRef<FilterValue>(),
            )

        assertThat(roundtrippedFilterValue).isEqualTo(filterValue)
    }

    @Test
    fun ofBool() {
        val bool = true

        val filterValue = FilterValue.ofBool(bool)

        assertThat(filterValue.string()).isEmpty
        assertThat(filterValue.number()).isEmpty
        assertThat(filterValue.bool()).contains(bool)
    }

    @Test
    fun ofBoolRoundtrip() {
        val jsonMapper = jsonMapper()
        val filterValue = FilterValue.ofBool(true)

        val roundtrippedFilterValue =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(filterValue),
                jacksonTypeRef<FilterValue>(),
            )

        assertThat(roundtrippedFilterValue).isEqualTo(filterValue)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        OBJECT(JsonValue.from(mapOf("invalid" to "object"))),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val filterValue = jsonMapper().convertValue(testCase.value, jacksonTypeRef<FilterValue>())

        val e = assertThrows<CourierInvalidDataException> { filterValue.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
