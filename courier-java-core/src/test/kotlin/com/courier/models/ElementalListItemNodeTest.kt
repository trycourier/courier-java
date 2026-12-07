// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElementalListItemNodeTest {

    @Test
    fun create() {
        val elementalListItemNode =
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

        assertThat(elementalListItemNode.elements())
            .containsExactly(
                ElementalListItemNode.Element.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(elementalListItemNode.type()).isEqualTo(ElementalListItemNode.Type.LIST_ITEM)
        assertThat(elementalListItemNode.id()).contains("id")
        assertThat(elementalListItemNode.backgroundColor()).contains("background_color")
        assertThat(elementalListItemNode.borderColor()).contains("border_color")
        assertThat(elementalListItemNode.borderSize()).contains("border_size")
        assertThat(elementalListItemNode.if_()).contains("if")
        assertThat(elementalListItemNode.locales())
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
        assertThat(elementalListItemNode.loop()).contains("loop")
        assertThat(elementalListItemNode.padding()).contains("padding")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalListItemNode =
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

        val roundtrippedElementalListItemNode =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalListItemNode),
                jacksonTypeRef<ElementalListItemNode>(),
            )

        assertThat(roundtrippedElementalListItemNode).isEqualTo(elementalListItemNode)
    }
}
