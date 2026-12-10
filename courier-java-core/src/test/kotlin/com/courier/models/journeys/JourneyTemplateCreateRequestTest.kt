// File generated from our OpenAPI spec by Stainless.

package com.courier.models.journeys

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.courier.models.ElementalTextContent
import com.courier.models.ElementalTextNode
import com.courier.models.ElementalTextNodeWithType
import com.courier.models.Locales
import com.courier.models.TextStyle
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class JourneyTemplateCreateRequestTest {

    @Test
    fun create() {
        val journeyTemplateCreateRequest =
            JourneyTemplateCreateRequest.builder()
                .channel("x")
                .notification(
                    JourneyTemplateCreateRequest.Notification.builder()
                        .brand(
                            JourneyTemplateCreateRequest.Notification.Brand.builder()
                                .id("id")
                                .build()
                        )
                        .content(
                            JourneyTemplateCreateRequest.Notification.Content.builder()
                                .addElement(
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
                                                            "elements" to
                                                                listOf(mapOf("foo" to "bar")),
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
                                )
                                .version(
                                    JourneyTemplateCreateRequest.Notification.Content.Version
                                        ._2022_01_01
                                )
                                .build()
                        )
                        .name("name")
                        .subscription(
                            JourneyTemplateCreateRequest.Notification.Subscription.builder()
                                .topicId("topic_id")
                                .build()
                        )
                        .addTag("string")
                        .build()
                )
                .providerKey("x")
                .state("state")
                .build()

        assertThat(journeyTemplateCreateRequest.channel()).isEqualTo("x")
        assertThat(journeyTemplateCreateRequest.notification())
            .isEqualTo(
                JourneyTemplateCreateRequest.Notification.builder()
                    .brand(
                        JourneyTemplateCreateRequest.Notification.Brand.builder().id("id").build()
                    )
                    .content(
                        JourneyTemplateCreateRequest.Notification.Content.builder()
                            .addElement(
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
                            )
                            .version(
                                JourneyTemplateCreateRequest.Notification.Content.Version
                                    ._2022_01_01
                            )
                            .build()
                    )
                    .name("name")
                    .subscription(
                        JourneyTemplateCreateRequest.Notification.Subscription.builder()
                            .topicId("topic_id")
                            .build()
                    )
                    .addTag("string")
                    .build()
            )
        assertThat(journeyTemplateCreateRequest.providerKey()).contains("x")
        assertThat(journeyTemplateCreateRequest.state()).contains("state")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val journeyTemplateCreateRequest =
            JourneyTemplateCreateRequest.builder()
                .channel("x")
                .notification(
                    JourneyTemplateCreateRequest.Notification.builder()
                        .brand(
                            JourneyTemplateCreateRequest.Notification.Brand.builder()
                                .id("id")
                                .build()
                        )
                        .content(
                            JourneyTemplateCreateRequest.Notification.Content.builder()
                                .addElement(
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
                                                            "elements" to
                                                                listOf(mapOf("foo" to "bar")),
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
                                )
                                .version(
                                    JourneyTemplateCreateRequest.Notification.Content.Version
                                        ._2022_01_01
                                )
                                .build()
                        )
                        .name("name")
                        .subscription(
                            JourneyTemplateCreateRequest.Notification.Subscription.builder()
                                .topicId("topic_id")
                                .build()
                        )
                        .addTag("string")
                        .build()
                )
                .providerKey("x")
                .state("state")
                .build()

        val roundtrippedJourneyTemplateCreateRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(journeyTemplateCreateRequest),
                jacksonTypeRef<JourneyTemplateCreateRequest>(),
            )

        assertThat(roundtrippedJourneyTemplateCreateRequest).isEqualTo(journeyTemplateCreateRequest)
    }
}
