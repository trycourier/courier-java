// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElementalListNodeTest {

    @Test
    fun create() {
        val elementalListNode =
            ElementalListNode.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .addElement(
                    ElementalListItemNode.builder()
                        .addElement(
                            ElementalListItemNode.Element.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .type(ElementalListItemNode.Type.LIST_ITEM)
                        .id("id")
                        .backgroundColor("background_color")
                        .borderColor("border_color")
                        .borderSize("border_size")
                        .if_("if")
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
                        .loop("loop")
                        .padding("padding")
                        .build()
                )
                .listType(ElementalListNode.ListType.ORDERED)
                .fontSize("font_size")
                .imgHref("imgHref")
                .imgSrc("imgSrc")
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
                .build()

        assertThat(elementalListNode.channels().getOrNull()).containsExactly("string")
        assertThat(elementalListNode.if_()).contains("if")
        assertThat(elementalListNode.loop()).contains("loop")
        assertThat(elementalListNode.ref()).contains("ref")
        assertThat(elementalListNode.elements())
            .containsExactly(
                ElementalListItemNode.builder()
                    .addElement(
                        ElementalListItemNode.Element.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .type(ElementalListItemNode.Type.LIST_ITEM)
                    .id("id")
                    .backgroundColor("background_color")
                    .borderColor("border_color")
                    .borderSize("border_size")
                    .if_("if")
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
                    .loop("loop")
                    .padding("padding")
                    .build()
            )
        assertThat(elementalListNode.listType()).isEqualTo(ElementalListNode.ListType.ORDERED)
        assertThat(elementalListNode.fontSize()).contains("font_size")
        assertThat(elementalListNode.imgHref()).contains("imgHref")
        assertThat(elementalListNode.imgSrc()).contains("imgSrc")
        assertThat(elementalListNode.lineHeight()).contains("line_height")
        assertThat(elementalListNode.locales())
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
        assertThat(elementalListNode.padding()).contains("padding")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalListNode =
            ElementalListNode.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .addElement(
                    ElementalListItemNode.builder()
                        .addElement(
                            ElementalListItemNode.Element.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .type(ElementalListItemNode.Type.LIST_ITEM)
                        .id("id")
                        .backgroundColor("background_color")
                        .borderColor("border_color")
                        .borderSize("border_size")
                        .if_("if")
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
                        .loop("loop")
                        .padding("padding")
                        .build()
                )
                .listType(ElementalListNode.ListType.ORDERED)
                .fontSize("font_size")
                .imgHref("imgHref")
                .imgSrc("imgSrc")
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
                .build()

        val roundtrippedElementalListNode =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalListNode),
                jacksonTypeRef<ElementalListNode>(),
            )

        assertThat(roundtrippedElementalListNode).isEqualTo(elementalListNode)
    }
}
