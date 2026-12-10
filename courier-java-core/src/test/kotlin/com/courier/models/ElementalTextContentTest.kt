// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElementalTextContentTest {

    @Test
    fun create() {
        val elementalTextContent =
            ElementalTextContent.builder()
                .type(ElementalTextContent.Type.STRING)
                .altText("alt_text")
                .backgroundColor("background_color")
                .bold(true)
                .color("color")
                .content("content")
                .disableTracking(true)
                .fontSize("font_size")
                .highlight("highlight")
                .href("href")
                .italic(true)
                .src("src")
                .strikethrough(true)
                .underline(true)
                .width("width")
                .build()

        assertThat(elementalTextContent.type()).isEqualTo(ElementalTextContent.Type.STRING)
        assertThat(elementalTextContent.altText()).contains("alt_text")
        assertThat(elementalTextContent.backgroundColor()).contains("background_color")
        assertThat(elementalTextContent.bold()).contains(true)
        assertThat(elementalTextContent.color()).contains("color")
        assertThat(elementalTextContent.content()).contains("content")
        assertThat(elementalTextContent.disableTracking()).contains(true)
        assertThat(elementalTextContent.fontSize()).contains("font_size")
        assertThat(elementalTextContent.highlight()).contains("highlight")
        assertThat(elementalTextContent.href()).contains("href")
        assertThat(elementalTextContent.italic()).contains(true)
        assertThat(elementalTextContent.src()).contains("src")
        assertThat(elementalTextContent.strikethrough()).contains(true)
        assertThat(elementalTextContent.underline()).contains(true)
        assertThat(elementalTextContent.width()).contains("width")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalTextContent =
            ElementalTextContent.builder()
                .type(ElementalTextContent.Type.STRING)
                .altText("alt_text")
                .backgroundColor("background_color")
                .bold(true)
                .color("color")
                .content("content")
                .disableTracking(true)
                .fontSize("font_size")
                .highlight("highlight")
                .href("href")
                .italic(true)
                .src("src")
                .strikethrough(true)
                .underline(true)
                .width("width")
                .build()

        val roundtrippedElementalTextContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalTextContent),
                jacksonTypeRef<ElementalTextContent>(),
            )

        assertThat(roundtrippedElementalTextContent).isEqualTo(elementalTextContent)
    }
}
