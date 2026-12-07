// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElementalMetaNodeWithTypeTest {

    @Test
    fun create() {
        val elementalMetaNodeWithType =
            ElementalMetaNodeWithType.builder()
                .addChannel("string")
                .loop("loop")
                .ref("ref")
                .title("title")
                .type(ElementalMetaNodeWithType.Type.META)
                .build()

        assertThat(elementalMetaNodeWithType.channels().getOrNull()).containsExactly("string")
        assertThat(elementalMetaNodeWithType.loop()).contains("loop")
        assertThat(elementalMetaNodeWithType.ref()).contains("ref")
        assertThat(elementalMetaNodeWithType.title()).contains("title")
        assertThat(elementalMetaNodeWithType.type()).isEqualTo(ElementalMetaNodeWithType.Type.META)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalMetaNodeWithType =
            ElementalMetaNodeWithType.builder()
                .addChannel("string")
                .loop("loop")
                .ref("ref")
                .title("title")
                .type(ElementalMetaNodeWithType.Type.META)
                .build()

        val roundtrippedElementalMetaNodeWithType =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalMetaNodeWithType),
                jacksonTypeRef<ElementalMetaNodeWithType>(),
            )

        assertThat(roundtrippedElementalMetaNodeWithType).isEqualTo(elementalMetaNodeWithType)
    }
}
