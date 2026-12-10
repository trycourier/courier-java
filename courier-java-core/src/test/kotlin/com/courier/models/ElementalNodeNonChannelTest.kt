// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.courier.errors.CourierInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ElementalNodeNonChannelTest {

    @Test
    fun ofUnionMember0() {
        val unionMember0 =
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

        val elementalNodeNonChannel = ElementalNodeNonChannel.ofUnionMember0(unionMember0)

        assertThat(elementalNodeNonChannel.unionMember0()).contains(unionMember0)
        assertThat(elementalNodeNonChannel.unionMember1()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember2()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember3()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember4()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember5()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember6()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember7()).isEmpty
    }

    @Test
    fun ofUnionMember0Roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalNodeNonChannel =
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

        val roundtrippedElementalNodeNonChannel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalNodeNonChannel),
                jacksonTypeRef<ElementalNodeNonChannel>(),
            )

        assertThat(roundtrippedElementalNodeNonChannel).isEqualTo(elementalNodeNonChannel)
    }

    @Test
    fun ofUnionMember1() {
        val unionMember1 =
            ElementalNodeNonChannel.UnionMember1.builder()
                .addChannel("string")
                .loop("loop")
                .ref("ref")
                .title("title")
                .type(ElementalNodeNonChannel.UnionMember1.Type.META)
                .build()

        val elementalNodeNonChannel = ElementalNodeNonChannel.ofUnionMember1(unionMember1)

        assertThat(elementalNodeNonChannel.unionMember0()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember1()).contains(unionMember1)
        assertThat(elementalNodeNonChannel.unionMember2()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember3()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember4()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember5()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember6()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember7()).isEmpty
    }

    @Test
    fun ofUnionMember1Roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalNodeNonChannel =
            ElementalNodeNonChannel.ofUnionMember1(
                ElementalNodeNonChannel.UnionMember1.builder()
                    .addChannel("string")
                    .loop("loop")
                    .ref("ref")
                    .title("title")
                    .type(ElementalNodeNonChannel.UnionMember1.Type.META)
                    .build()
            )

        val roundtrippedElementalNodeNonChannel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalNodeNonChannel),
                jacksonTypeRef<ElementalNodeNonChannel>(),
            )

        assertThat(roundtrippedElementalNodeNonChannel).isEqualTo(elementalNodeNonChannel)
    }

    @Test
    fun ofUnionMember2() {
        val unionMember2 =
            ElementalNodeNonChannel.UnionMember2.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .src("src")
                .align(Alignment.CENTER)
                .altText("alt_text")
                .borderColor("border_color")
                .borderSize("border_size")
                .href("href")
                .padding("padding")
                .width("width")
                .type(ElementalNodeNonChannel.UnionMember2.Type.IMAGE)
                .build()

        val elementalNodeNonChannel = ElementalNodeNonChannel.ofUnionMember2(unionMember2)

        assertThat(elementalNodeNonChannel.unionMember0()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember1()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember2()).contains(unionMember2)
        assertThat(elementalNodeNonChannel.unionMember3()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember4()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember5()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember6()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember7()).isEmpty
    }

    @Test
    fun ofUnionMember2Roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalNodeNonChannel =
            ElementalNodeNonChannel.ofUnionMember2(
                ElementalNodeNonChannel.UnionMember2.builder()
                    .addChannel("string")
                    .if_("if")
                    .loop("loop")
                    .ref("ref")
                    .src("src")
                    .align(Alignment.CENTER)
                    .altText("alt_text")
                    .borderColor("border_color")
                    .borderSize("border_size")
                    .href("href")
                    .padding("padding")
                    .width("width")
                    .type(ElementalNodeNonChannel.UnionMember2.Type.IMAGE)
                    .build()
            )

        val roundtrippedElementalNodeNonChannel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalNodeNonChannel),
                jacksonTypeRef<ElementalNodeNonChannel>(),
            )

        assertThat(roundtrippedElementalNodeNonChannel).isEqualTo(elementalNodeNonChannel)
    }

    @Test
    fun ofUnionMember3() {
        val unionMember3 =
            ElementalNodeNonChannel.UnionMember3.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .content("content")
                .href("href")
                .actionId("action_id")
                .align(Alignment.CENTER)
                .backgroundColor("background_color")
                .borderRadius("border_radius")
                .borderSize("border_size")
                .disableTracking(true)
                .fontSize("font_size")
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
                .style(ElementalActionNode.Style.BUTTON)
                .type(ElementalNodeNonChannel.UnionMember3.Type.ACTION)
                .build()

        val elementalNodeNonChannel = ElementalNodeNonChannel.ofUnionMember3(unionMember3)

        assertThat(elementalNodeNonChannel.unionMember0()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember1()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember2()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember3()).contains(unionMember3)
        assertThat(elementalNodeNonChannel.unionMember4()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember5()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember6()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember7()).isEmpty
    }

    @Test
    fun ofUnionMember3Roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalNodeNonChannel =
            ElementalNodeNonChannel.ofUnionMember3(
                ElementalNodeNonChannel.UnionMember3.builder()
                    .addChannel("string")
                    .if_("if")
                    .loop("loop")
                    .ref("ref")
                    .content("content")
                    .href("href")
                    .actionId("action_id")
                    .align(Alignment.CENTER)
                    .backgroundColor("background_color")
                    .borderRadius("border_radius")
                    .borderSize("border_size")
                    .disableTracking(true)
                    .fontSize("font_size")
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
                    .style(ElementalActionNode.Style.BUTTON)
                    .type(ElementalNodeNonChannel.UnionMember3.Type.ACTION)
                    .build()
            )

        val roundtrippedElementalNodeNonChannel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalNodeNonChannel),
                jacksonTypeRef<ElementalNodeNonChannel>(),
            )

        assertThat(roundtrippedElementalNodeNonChannel).isEqualTo(elementalNodeNonChannel)
    }

    @Test
    fun ofUnionMember4() {
        val unionMember4 =
            ElementalNodeNonChannel.UnionMember4.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .color("color")
                .type(ElementalNodeNonChannel.UnionMember4.Type.DIVIDER)
                .build()

        val elementalNodeNonChannel = ElementalNodeNonChannel.ofUnionMember4(unionMember4)

        assertThat(elementalNodeNonChannel.unionMember0()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember1()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember2()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember3()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember4()).contains(unionMember4)
        assertThat(elementalNodeNonChannel.unionMember5()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember6()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember7()).isEmpty
    }

    @Test
    fun ofUnionMember4Roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalNodeNonChannel =
            ElementalNodeNonChannel.ofUnionMember4(
                ElementalNodeNonChannel.UnionMember4.builder()
                    .addChannel("string")
                    .if_("if")
                    .loop("loop")
                    .ref("ref")
                    .color("color")
                    .type(ElementalNodeNonChannel.UnionMember4.Type.DIVIDER)
                    .build()
            )

        val roundtrippedElementalNodeNonChannel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalNodeNonChannel),
                jacksonTypeRef<ElementalNodeNonChannel>(),
            )

        assertThat(roundtrippedElementalNodeNonChannel).isEqualTo(elementalNodeNonChannel)
    }

    @Test
    fun ofUnionMember5() {
        val unionMember5 =
            ElementalNodeNonChannel.UnionMember5.builder()
                .addChannel("string")
                .if_("if")
                .loop("loop")
                .ref("ref")
                .content("content")
                .align(Alignment.CENTER)
                .borderColor("border_color")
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
                .textStyle(TextStyle.TEXT)
                .type(ElementalNodeNonChannel.UnionMember5.Type.QUOTE)
                .build()

        val elementalNodeNonChannel = ElementalNodeNonChannel.ofUnionMember5(unionMember5)

        assertThat(elementalNodeNonChannel.unionMember0()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember1()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember2()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember3()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember4()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember5()).contains(unionMember5)
        assertThat(elementalNodeNonChannel.unionMember6()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember7()).isEmpty
    }

    @Test
    fun ofUnionMember5Roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalNodeNonChannel =
            ElementalNodeNonChannel.ofUnionMember5(
                ElementalNodeNonChannel.UnionMember5.builder()
                    .addChannel("string")
                    .if_("if")
                    .loop("loop")
                    .ref("ref")
                    .content("content")
                    .align(Alignment.CENTER)
                    .borderColor("border_color")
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
                    .textStyle(TextStyle.TEXT)
                    .type(ElementalNodeNonChannel.UnionMember5.Type.QUOTE)
                    .build()
            )

        val roundtrippedElementalNodeNonChannel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalNodeNonChannel),
                jacksonTypeRef<ElementalNodeNonChannel>(),
            )

        assertThat(roundtrippedElementalNodeNonChannel).isEqualTo(elementalNodeNonChannel)
    }

    @Test
    fun ofUnionMember6() {
        val unionMember6 =
            ElementalNodeNonChannel.UnionMember6.builder()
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
                .type(ElementalNodeNonChannel.UnionMember6.Type.LIST)
                .build()

        val elementalNodeNonChannel = ElementalNodeNonChannel.ofUnionMember6(unionMember6)

        assertThat(elementalNodeNonChannel.unionMember0()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember1()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember2()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember3()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember4()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember5()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember6()).contains(unionMember6)
        assertThat(elementalNodeNonChannel.unionMember7()).isEmpty
    }

    @Test
    fun ofUnionMember6Roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalNodeNonChannel =
            ElementalNodeNonChannel.ofUnionMember6(
                ElementalNodeNonChannel.UnionMember6.builder()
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
                    .type(ElementalNodeNonChannel.UnionMember6.Type.LIST)
                    .build()
            )

        val roundtrippedElementalNodeNonChannel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalNodeNonChannel),
                jacksonTypeRef<ElementalNodeNonChannel>(),
            )

        assertThat(roundtrippedElementalNodeNonChannel).isEqualTo(elementalNodeNonChannel)
    }

    @Test
    fun ofUnionMember7() {
        val unionMember7 =
            ElementalNodeNonChannel.UnionMember7.builder()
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
                .type(ElementalNodeNonChannel.UnionMember7.Type.HTML)
                .build()

        val elementalNodeNonChannel = ElementalNodeNonChannel.ofUnionMember7(unionMember7)

        assertThat(elementalNodeNonChannel.unionMember0()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember1()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember2()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember3()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember4()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember5()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember6()).isEmpty
        assertThat(elementalNodeNonChannel.unionMember7()).contains(unionMember7)
    }

    @Test
    fun ofUnionMember7Roundtrip() {
        val jsonMapper = jsonMapper()
        val elementalNodeNonChannel =
            ElementalNodeNonChannel.ofUnionMember7(
                ElementalNodeNonChannel.UnionMember7.builder()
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
                    .type(ElementalNodeNonChannel.UnionMember7.Type.HTML)
                    .build()
            )

        val roundtrippedElementalNodeNonChannel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elementalNodeNonChannel),
                jacksonTypeRef<ElementalNodeNonChannel>(),
            )

        assertThat(roundtrippedElementalNodeNonChannel).isEqualTo(elementalNodeNonChannel)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val elementalNodeNonChannel =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ElementalNodeNonChannel>())

        val e = assertThrows<CourierInvalidDataException> { elementalNodeNonChannel.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
