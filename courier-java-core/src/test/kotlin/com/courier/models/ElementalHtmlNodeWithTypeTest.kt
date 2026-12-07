// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElementalHtmlNodeWithTypeTest {

    @Test
    fun create() {
        val elementalHtmlNodeWithType =
            ElementalHtmlNodeWithType.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .content("content")
                .locales(
                    Locales.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "content" to "content",
                                    "elements" to listOf(mapOf("foo" to "bar")),
                                    "href" to "href",
                                    "raw" to mapOf("foo" to "bar"),
                                    "src" to "src",
                                    "title" to "title",
                                )
                            ),
                        )
                        .build()
                )
                .type(ElementalHtmlNodeWithType.Type.HTML)
                .build()

        assertThat(elementalHtmlNodeWithType.channels().getOrNull()).containsExactly("string")
        assertThat(elementalHtmlNodeWithType.if_()).contains("if")
        assertThat(elementalHtmlNodeWithType.loop()).contains("loop")
        assertThat(elementalHtmlNodeWithType.ref()).contains("ref")
        assertThat(elementalHtmlNodeWithType.content()).isEqualTo("content")
        assertThat(elementalHtmlNodeWithType.locales())
            .contains(
                Locales.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf(
                                "content" to "content",
                                "elements" to listOf(mapOf("foo" to "bar")),
                                "href" to "href",
                                "raw" to mapOf("foo" to "bar"),
                                "src" to "src",
                                "title" to "title",
                            )
                        ),
                    )
                    .build()
            )
        assertThat(elementalHtmlNodeWithType.type()).isEqualTo(ElementalHtmlNodeWithType.Type.HTML)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalHtmlNodeWithType =
            ElementalHtmlNodeWithType.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .content("content")
                .locales(
                    Locales.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "content" to "content",
                                    "elements" to listOf(mapOf("foo" to "bar")),
                                    "href" to "href",
                                    "raw" to mapOf("foo" to "bar"),
                                    "src" to "src",
                                    "title" to "title",
                                )
                            ),
                        )
                        .build()
                )
                .type(ElementalHtmlNodeWithType.Type.HTML)
                .build()

        val roundtrippedElementalHtmlNodeWithType =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalHtmlNodeWithType),
                jacksonTypeRef<ElementalHtmlNodeWithType>(),
            )

        assertThat(roundtrippedElementalHtmlNodeWithType).isEqualTo(elementalHtmlNodeWithType)
    }
}
