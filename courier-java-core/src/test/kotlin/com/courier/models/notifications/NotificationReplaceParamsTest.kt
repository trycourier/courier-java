// File generated from our OpenAPI spec by Stainless.

package com.courier.models.notifications

import com.courier.core.JsonValue
import com.courier.models.ElementalChannelNode
import com.courier.models.ElementalChannelNodeWithType
import com.courier.models.ElementalNodeNonChannel
import com.courier.models.ElementalTextContent
import com.courier.models.ElementalTextNode
import com.courier.models.Locales
import com.courier.models.TextStyle
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NotificationReplaceParamsTest {

    @Test
    fun create() {
        NotificationReplaceParams.builder()
            .id("id")
            .notificationTemplateUpdateRequest(
                NotificationTemplateUpdateRequest.builder()
                    .notification(
                        NotificationTemplateWritePayload.builder()
                            .brand(NotificationTemplatePayload.Brand.builder().id("id").build())
                            .content(
                                NotificationTemplateContent.builder()
                                    .addElement(
                                        ElementalChannelNodeWithType.builder()
                                            .addChannel("string")
                                            .if_("if")
                                            .loop("loop")
                                            .ref("ref")
                                            .channel("email")
                                            .addElement(
                                                ElementalNodeNonChannel.UnionMember1.builder()
                                                    .addChannel("string")
                                                    .loop("loop")
                                                    .ref("ref")
                                                    .title("Updated")
                                                    .type(
                                                        ElementalNodeNonChannel.UnionMember1.Type
                                                            .META
                                                    )
                                                    .build()
                                            )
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
                                                    .content("Updated content.")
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
                                                                            listOf(
                                                                                mapOf(
                                                                                    "foo" to "bar"
                                                                                )
                                                                            ),
                                                                        "href" to "href",
                                                                        "raw" to
                                                                            mapOf("foo" to "bar"),
                                                                        "src" to "src",
                                                                        "title" to "title",
                                                                    )
                                                                ),
                                                            )
                                                            .build()
                                                    )
                                                    .padding("padding")
                                                    .textStyle(TextStyle.TEXT)
                                                    .type(
                                                        ElementalNodeNonChannel.UnionMember0.Type
                                                            .TEXT
                                                    )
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
                                            .raw(
                                                ElementalChannelNode.Raw.builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from("bar"),
                                                    )
                                                    .build()
                                            )
                                            .type(ElementalChannelNodeWithType.Type.CHANNEL)
                                            .build()
                                    )
                                    .version("2022-01-01")
                                    .build()
                            )
                            .name("Updated Name")
                            .routing(
                                NotificationTemplatePayload.Routing.builder()
                                    .strategyId("strategy_id")
                                    .build()
                            )
                            .subscription(
                                NotificationTemplatePayload.Subscription.builder()
                                    .topicId("topic_id")
                                    .build()
                            )
                            .addTag("updated")
                            .email(
                                NotificationTemplateEmail.builder()
                                    .addBcc("string")
                                    .addCc("string")
                                    .from("from")
                                    .replyTo("reply_to")
                                    .build()
                            )
                            .alias("alias")
                            .build()
                    )
                    .state(NotificationTemplateUpdateRequest.State.PUBLISHED)
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            NotificationReplaceParams.builder()
                .id("id")
                .notificationTemplateUpdateRequest(
                    NotificationTemplateUpdateRequest.builder()
                        .notification(
                            NotificationTemplateWritePayload.builder()
                                .brand(NotificationTemplatePayload.Brand.builder().id("id").build())
                                .content(
                                    NotificationTemplateContent.builder()
                                        .addElement(
                                            ElementalChannelNodeWithType.builder()
                                                .type(ElementalChannelNodeWithType.Type.CHANNEL)
                                                .build()
                                        )
                                        .version("2022-01-01")
                                        .build()
                                )
                                .name("Updated Name")
                                .routing(
                                    NotificationTemplatePayload.Routing.builder()
                                        .strategyId("strategy_id")
                                        .build()
                                )
                                .subscription(
                                    NotificationTemplatePayload.Subscription.builder()
                                        .topicId("topic_id")
                                        .build()
                                )
                                .addTag("updated")
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            NotificationReplaceParams.builder()
                .id("id")
                .notificationTemplateUpdateRequest(
                    NotificationTemplateUpdateRequest.builder()
                        .notification(
                            NotificationTemplateWritePayload.builder()
                                .brand(NotificationTemplatePayload.Brand.builder().id("id").build())
                                .content(
                                    NotificationTemplateContent.builder()
                                        .addElement(
                                            ElementalChannelNodeWithType.builder()
                                                .addChannel("string")
                                                .if_("if")
                                                .loop("loop")
                                                .ref("ref")
                                                .channel("email")
                                                .addElement(
                                                    ElementalNodeNonChannel.UnionMember1.builder()
                                                        .addChannel("string")
                                                        .loop("loop")
                                                        .ref("ref")
                                                        .title("Updated")
                                                        .type(
                                                            ElementalNodeNonChannel.UnionMember1
                                                                .Type
                                                                .META
                                                        )
                                                        .build()
                                                )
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
                                                        .content("Updated content.")
                                                        .addElement(
                                                            ElementalTextContent.builder()
                                                                .type(
                                                                    ElementalTextContent.Type.STRING
                                                                )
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
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "foo" to
                                                                                            "bar"
                                                                                    )
                                                                                ),
                                                                            "href" to "href",
                                                                            "raw" to
                                                                                mapOf(
                                                                                    "foo" to "bar"
                                                                                ),
                                                                            "src" to "src",
                                                                            "title" to "title",
                                                                        )
                                                                    ),
                                                                )
                                                                .build()
                                                        )
                                                        .padding("padding")
                                                        .textStyle(TextStyle.TEXT)
                                                        .type(
                                                            ElementalNodeNonChannel.UnionMember0
                                                                .Type
                                                                .TEXT
                                                        )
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
                                                                    "elements" to
                                                                        listOf(
                                                                            mapOf("foo" to "bar")
                                                                        ),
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
                                                        .putAdditionalProperty(
                                                            "foo",
                                                            JsonValue.from("bar"),
                                                        )
                                                        .build()
                                                )
                                                .type(ElementalChannelNodeWithType.Type.CHANNEL)
                                                .build()
                                        )
                                        .version("2022-01-01")
                                        .build()
                                )
                                .name("Updated Name")
                                .routing(
                                    NotificationTemplatePayload.Routing.builder()
                                        .strategyId("strategy_id")
                                        .build()
                                )
                                .subscription(
                                    NotificationTemplatePayload.Subscription.builder()
                                        .topicId("topic_id")
                                        .build()
                                )
                                .addTag("updated")
                                .email(
                                    NotificationTemplateEmail.builder()
                                        .addBcc("string")
                                        .addCc("string")
                                        .from("from")
                                        .replyTo("reply_to")
                                        .build()
                                )
                                .alias("alias")
                                .build()
                        )
                        .state(NotificationTemplateUpdateRequest.State.PUBLISHED)
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                NotificationTemplateUpdateRequest.builder()
                    .notification(
                        NotificationTemplateWritePayload.builder()
                            .brand(NotificationTemplatePayload.Brand.builder().id("id").build())
                            .content(
                                NotificationTemplateContent.builder()
                                    .addElement(
                                        ElementalChannelNodeWithType.builder()
                                            .addChannel("string")
                                            .if_("if")
                                            .loop("loop")
                                            .ref("ref")
                                            .channel("email")
                                            .addElement(
                                                ElementalNodeNonChannel.UnionMember1.builder()
                                                    .addChannel("string")
                                                    .loop("loop")
                                                    .ref("ref")
                                                    .title("Updated")
                                                    .type(
                                                        ElementalNodeNonChannel.UnionMember1.Type
                                                            .META
                                                    )
                                                    .build()
                                            )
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
                                                    .content("Updated content.")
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
                                                                            listOf(
                                                                                mapOf(
                                                                                    "foo" to "bar"
                                                                                )
                                                                            ),
                                                                        "href" to "href",
                                                                        "raw" to
                                                                            mapOf("foo" to "bar"),
                                                                        "src" to "src",
                                                                        "title" to "title",
                                                                    )
                                                                ),
                                                            )
                                                            .build()
                                                    )
                                                    .padding("padding")
                                                    .textStyle(TextStyle.TEXT)
                                                    .type(
                                                        ElementalNodeNonChannel.UnionMember0.Type
                                                            .TEXT
                                                    )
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
                                            .raw(
                                                ElementalChannelNode.Raw.builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from("bar"),
                                                    )
                                                    .build()
                                            )
                                            .type(ElementalChannelNodeWithType.Type.CHANNEL)
                                            .build()
                                    )
                                    .version("2022-01-01")
                                    .build()
                            )
                            .name("Updated Name")
                            .routing(
                                NotificationTemplatePayload.Routing.builder()
                                    .strategyId("strategy_id")
                                    .build()
                            )
                            .subscription(
                                NotificationTemplatePayload.Subscription.builder()
                                    .topicId("topic_id")
                                    .build()
                            )
                            .addTag("updated")
                            .email(
                                NotificationTemplateEmail.builder()
                                    .addBcc("string")
                                    .addCc("string")
                                    .from("from")
                                    .replyTo("reply_to")
                                    .build()
                            )
                            .alias("alias")
                            .build()
                    )
                    .state(NotificationTemplateUpdateRequest.State.PUBLISHED)
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            NotificationReplaceParams.builder()
                .id("id")
                .notificationTemplateUpdateRequest(
                    NotificationTemplateUpdateRequest.builder()
                        .notification(
                            NotificationTemplateWritePayload.builder()
                                .brand(NotificationTemplatePayload.Brand.builder().id("id").build())
                                .content(
                                    NotificationTemplateContent.builder()
                                        .addElement(
                                            ElementalChannelNodeWithType.builder()
                                                .type(ElementalChannelNodeWithType.Type.CHANNEL)
                                                .build()
                                        )
                                        .version("2022-01-01")
                                        .build()
                                )
                                .name("Updated Name")
                                .routing(
                                    NotificationTemplatePayload.Routing.builder()
                                        .strategyId("strategy_id")
                                        .build()
                                )
                                .subscription(
                                    NotificationTemplatePayload.Subscription.builder()
                                        .topicId("topic_id")
                                        .build()
                                )
                                .addTag("updated")
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                NotificationTemplateUpdateRequest.builder()
                    .notification(
                        NotificationTemplateWritePayload.builder()
                            .brand(NotificationTemplatePayload.Brand.builder().id("id").build())
                            .content(
                                NotificationTemplateContent.builder()
                                    .addElement(
                                        ElementalChannelNodeWithType.builder()
                                            .type(ElementalChannelNodeWithType.Type.CHANNEL)
                                            .build()
                                    )
                                    .version("2022-01-01")
                                    .build()
                            )
                            .name("Updated Name")
                            .routing(
                                NotificationTemplatePayload.Routing.builder()
                                    .strategyId("strategy_id")
                                    .build()
                            )
                            .subscription(
                                NotificationTemplatePayload.Subscription.builder()
                                    .topicId("topic_id")
                                    .build()
                            )
                            .addTag("updated")
                            .build()
                    )
                    .build()
            )
    }
}
