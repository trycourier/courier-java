// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElementalChannelNodeWithTypeTest {

    @Test
    fun create() {
        val elementalChannelNodeWithType =
            ElementalChannelNodeWithType.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .channel("email")
                .addElement(
                    ElementalNodeNonChannel.UnionMember0.builder()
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
                        .type(ElementalNodeNonChannel.UnionMember0.Type.TEXT)
                        .build()
                )
                .fontFamily("font_family")
                .fontSize("font_size")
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
                .raw(
                    ElementalChannelNode.Raw.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .type(ElementalChannelNodeWithType.Type.CHANNEL)
                .build()

        assertThat(elementalChannelNodeWithType.channels().getOrNull()).containsExactly("string")
        assertThat(elementalChannelNodeWithType.if_()).contains("if")
        assertThat(elementalChannelNodeWithType.loop()).contains("loop")
        assertThat(elementalChannelNodeWithType.ref()).contains("ref")
        assertThat(elementalChannelNodeWithType.channel()).contains("email")
        assertThat(elementalChannelNodeWithType.elements().getOrNull())
            .containsExactly(
                ElementalNodeNonChannel.ofUnionMember0(
                    ElementalNodeNonChannel.UnionMember0.builder()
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
                        .type(ElementalNodeNonChannel.UnionMember0.Type.TEXT)
                        .build()
                )
            )
        assertThat(elementalChannelNodeWithType.fontFamily()).contains("font_family")
        assertThat(elementalChannelNodeWithType.fontSize()).contains("font_size")
        assertThat(elementalChannelNodeWithType.lineHeight()).contains("line_height")
        assertThat(elementalChannelNodeWithType.locales())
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
        assertThat(elementalChannelNodeWithType.padding()).contains("padding")
        assertThat(elementalChannelNodeWithType.raw())
            .contains(
                ElementalChannelNode.Raw.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(elementalChannelNodeWithType.type())
            .isEqualTo(ElementalChannelNodeWithType.Type.CHANNEL)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalChannelNodeWithType =
            ElementalChannelNodeWithType.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .channel("email")
                .addElement(
                    ElementalNodeNonChannel.UnionMember0.builder()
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
                        .type(ElementalNodeNonChannel.UnionMember0.Type.TEXT)
                        .build()
                )
                .fontFamily("font_family")
                .fontSize("font_size")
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
                .raw(
                    ElementalChannelNode.Raw.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .type(ElementalChannelNodeWithType.Type.CHANNEL)
                .build()

        val roundtrippedElementalChannelNodeWithType =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalChannelNodeWithType),
                jacksonTypeRef<ElementalChannelNodeWithType>(),
            )

        assertThat(roundtrippedElementalChannelNodeWithType).isEqualTo(elementalChannelNodeWithType)
    }
}
