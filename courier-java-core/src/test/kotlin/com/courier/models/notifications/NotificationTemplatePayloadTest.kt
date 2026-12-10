// File generated from our OpenAPI spec by Stainless.

package com.courier.models.notifications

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

internal class NotificationTemplatePayloadTest {

    @Test
    fun create() {
        val notificationTemplatePayload =
            NotificationTemplatePayload.builder()
                .brand(NotificationTemplatePayload.Brand.builder().id("id").build())
                .content(
                    NotificationTemplateContent.builder()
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
                        .version("version")
                        .build()
                )
                .name("name")
                .routing(
                    NotificationTemplatePayload.Routing.builder().strategyId("strategy_id").build()
                )
                .subscription(
                    NotificationTemplatePayload.Subscription.builder().topicId("topic_id").build()
                )
                .addTag("string")
                .email(
                    NotificationTemplateEmail.builder()
                        .addBcc("string")
                        .addCc("string")
                        .from("from")
                        .replyTo("reply_to")
                        .build()
                )
                .build()

        assertThat(notificationTemplatePayload.brand())
            .contains(NotificationTemplatePayload.Brand.builder().id("id").build())
        assertThat(notificationTemplatePayload.content())
            .isEqualTo(
                NotificationTemplateContent.builder()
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
                    .version("version")
                    .build()
            )
        assertThat(notificationTemplatePayload.name()).isEqualTo("name")
        assertThat(notificationTemplatePayload.routing())
            .contains(
                NotificationTemplatePayload.Routing.builder().strategyId("strategy_id").build()
            )
        assertThat(notificationTemplatePayload.subscription())
            .contains(
                NotificationTemplatePayload.Subscription.builder().topicId("topic_id").build()
            )
        assertThat(notificationTemplatePayload.tags()).containsExactly("string")
        assertThat(notificationTemplatePayload.email())
            .contains(
                NotificationTemplateEmail.builder()
                    .addBcc("string")
                    .addCc("string")
                    .from("from")
                    .replyTo("reply_to")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val notificationTemplatePayload =
            NotificationTemplatePayload.builder()
                .brand(NotificationTemplatePayload.Brand.builder().id("id").build())
                .content(
                    NotificationTemplateContent.builder()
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
                        .version("version")
                        .build()
                )
                .name("name")
                .routing(
                    NotificationTemplatePayload.Routing.builder().strategyId("strategy_id").build()
                )
                .subscription(
                    NotificationTemplatePayload.Subscription.builder().topicId("topic_id").build()
                )
                .addTag("string")
                .email(
                    NotificationTemplateEmail.builder()
                        .addBcc("string")
                        .addCc("string")
                        .from("from")
                        .replyTo("reply_to")
                        .build()
                )
                .build()

        val roundtrippedNotificationTemplatePayload =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(notificationTemplatePayload),
                jacksonTypeRef<NotificationTemplatePayload>(),
            )

        assertThat(roundtrippedNotificationTemplatePayload).isEqualTo(notificationTemplatePayload)
    }
}
