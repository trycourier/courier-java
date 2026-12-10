// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElementalTextNodeTest {

    @Test
    fun create() {
        val elementalTextNode =
            ElementalTextNode.builder()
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
                .build()

        assertThat(elementalTextNode.channels().getOrNull()).containsExactly("string")
        assertThat(elementalTextNode.if_()).contains("if")
        assertThat(elementalTextNode.loop()).contains("loop")
        assertThat(elementalTextNode.ref()).contains("ref")
        assertThat(elementalTextNode.align()).contains(ElementalTextNode.Align.LEFT)
        assertThat(elementalTextNode.backgroundColor()).contains("background_color")
        assertThat(elementalTextNode.borderColor()).contains("border_color")
        assertThat(elementalTextNode.borderSize()).contains("border_size")
        assertThat(elementalTextNode.content()).contains("content")
        assertThat(elementalTextNode.elements().getOrNull())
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
        assertThat(elementalTextNode.fontSize()).contains("font_size")
        assertThat(elementalTextNode.format()).contains(ElementalTextNode.Format.MARKDOWN)
        assertThat(elementalTextNode.lineHeight()).contains("line_height")
        assertThat(elementalTextNode.locales())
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
        assertThat(elementalTextNode.padding()).contains("padding")
        assertThat(elementalTextNode.textStyle()).contains(TextStyle.TEXT)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalTextNode =
            ElementalTextNode.builder()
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
                .build()

        val roundtrippedElementalTextNode =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalTextNode),
                jacksonTypeRef<ElementalTextNode>(),
            )

        assertThat(roundtrippedElementalTextNode).isEqualTo(elementalTextNode)
    }
}
