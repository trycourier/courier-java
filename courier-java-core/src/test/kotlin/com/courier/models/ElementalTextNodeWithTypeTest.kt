// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElementalTextNodeWithTypeTest {

    @Test
    fun create() {
        val elementalTextNodeWithType =
            ElementalTextNodeWithType.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .align(ElementalTextNode.Align.LEFT)
                .backgroundColor("background_color")
                .borderColor("border_color")
                .borderSize("border_size")
                .content("content")
                .addElement(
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
                )
                .fontSize("font_size")
                .format(ElementalTextNode.Format.MARKDOWN)
                .lineHeight("line_height")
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
                .padding("padding")
                .textStyle(TextStyle.TEXT)
                .type(ElementalTextNodeWithType.Type.TEXT)
                .build()

        assertThat(elementalTextNodeWithType.channels().getOrNull()).containsExactly("string")
        assertThat(elementalTextNodeWithType.if_()).contains("if")
        assertThat(elementalTextNodeWithType.loop()).contains("loop")
        assertThat(elementalTextNodeWithType.ref()).contains("ref")
        assertThat(elementalTextNodeWithType.align()).contains(ElementalTextNode.Align.LEFT)
        assertThat(elementalTextNodeWithType.backgroundColor()).contains("background_color")
        assertThat(elementalTextNodeWithType.borderColor()).contains("border_color")
        assertThat(elementalTextNodeWithType.borderSize()).contains("border_size")
        assertThat(elementalTextNodeWithType.content()).contains("content")
        assertThat(elementalTextNodeWithType.elements().getOrNull())
            .containsExactly(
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
            )
        assertThat(elementalTextNodeWithType.fontSize()).contains("font_size")
        assertThat(elementalTextNodeWithType.format()).contains(ElementalTextNode.Format.MARKDOWN)
        assertThat(elementalTextNodeWithType.lineHeight()).contains("line_height")
        assertThat(elementalTextNodeWithType.locales())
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
        assertThat(elementalTextNodeWithType.padding()).contains("padding")
        assertThat(elementalTextNodeWithType.textStyle()).contains(TextStyle.TEXT)
        assertThat(elementalTextNodeWithType.type()).isEqualTo(ElementalTextNodeWithType.Type.TEXT)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalTextNodeWithType =
            ElementalTextNodeWithType.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .align(ElementalTextNode.Align.LEFT)
                .backgroundColor("background_color")
                .borderColor("border_color")
                .borderSize("border_size")
                .content("content")
                .addElement(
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
                )
                .fontSize("font_size")
                .format(ElementalTextNode.Format.MARKDOWN)
                .lineHeight("line_height")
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
                .padding("padding")
                .textStyle(TextStyle.TEXT)
                .type(ElementalTextNodeWithType.Type.TEXT)
                .build()

        val roundtrippedElementalTextNodeWithType =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalTextNodeWithType),
                jacksonTypeRef<ElementalTextNodeWithType>(),
            )

        assertThat(roundtrippedElementalTextNodeWithType).isEqualTo(elementalTextNodeWithType)
    }
}
