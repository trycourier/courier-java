// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElementalChannelNodeTest {

    @Test
    fun create() {
        val elementalChannelNode =
            ElementalChannelNode.builder()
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
                .build()

        assertThat(elementalChannelNode.channels().getOrNull()).containsExactly("string")
        assertThat(elementalChannelNode.if_()).contains("if")
        assertThat(elementalChannelNode.loop()).contains("loop")
        assertThat(elementalChannelNode.ref()).contains("ref")
        assertThat(elementalChannelNode.channel()).contains("email")
        assertThat(elementalChannelNode.elements().getOrNull())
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
        assertThat(elementalChannelNode.fontFamily()).contains("font_family")
        assertThat(elementalChannelNode.fontSize()).contains("font_size")
        assertThat(elementalChannelNode.lineHeight()).contains("line_height")
        assertThat(elementalChannelNode.locales())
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
        assertThat(elementalChannelNode.padding()).contains("padding")
        assertThat(elementalChannelNode.raw())
            .contains(
                ElementalChannelNode.Raw.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalChannelNode =
            ElementalChannelNode.builder()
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
                .build()

        val roundtrippedElementalChannelNode =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalChannelNode),
                jacksonTypeRef<ElementalChannelNode>(),
            )

        assertThat(roundtrippedElementalChannelNode).isEqualTo(elementalChannelNode)
    }
}
