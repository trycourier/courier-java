// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElementalListNodeWithTypeTest {

    @Test
    fun create() {
        val elementalListNodeWithType =
            ElementalListNodeWithType.builder()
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
                .type(ElementalListNodeWithType.Type.LIST)
                .build()

        assertThat(elementalListNodeWithType.channels().getOrNull()).containsExactly("string")
        assertThat(elementalListNodeWithType.if_()).contains("if")
        assertThat(elementalListNodeWithType.loop()).contains("loop")
        assertThat(elementalListNodeWithType.ref()).contains("ref")
        assertThat(elementalListNodeWithType.elements())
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
        assertThat(elementalListNodeWithType.listType())
            .isEqualTo(ElementalListNode.ListType.ORDERED)
        assertThat(elementalListNodeWithType.fontSize()).contains("font_size")
        assertThat(elementalListNodeWithType.imgHref()).contains("imgHref")
        assertThat(elementalListNodeWithType.imgSrc()).contains("imgSrc")
        assertThat(elementalListNodeWithType.lineHeight()).contains("line_height")
        assertThat(elementalListNodeWithType.locales())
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
        assertThat(elementalListNodeWithType.padding()).contains("padding")
        assertThat(elementalListNodeWithType.type()).isEqualTo(ElementalListNodeWithType.Type.LIST)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalListNodeWithType =
            ElementalListNodeWithType.builder()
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
                .type(ElementalListNodeWithType.Type.LIST)
                .build()

        val roundtrippedElementalListNodeWithType =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalListNodeWithType),
                jacksonTypeRef<ElementalListNodeWithType>(),
            )

        assertThat(roundtrippedElementalListNodeWithType).isEqualTo(elementalListNodeWithType)
    }
}
