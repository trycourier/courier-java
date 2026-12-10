// File generated from our OpenAPI spec by Stainless.

package com.courier.models.journeys.templates

import com.courier.core.JsonValue
import com.courier.core.http.Headers
import com.courier.models.ElementalChannelNode
import com.courier.models.ElementalChannelNodeWithType
import com.courier.models.ElementalNodeNonChannel
import com.courier.models.ElementalTextContent
import com.courier.models.ElementalTextNode
import com.courier.models.Locales
import com.courier.models.TextStyle
import com.courier.models.journeys.JourneyTemplateCreateRequest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateCreateParamsTest {

    @Test
    fun create() {
        TemplateCreateParams.builder()
            .templateId("x")
            .idempotencyKey("order-ORD-456-user-123")
            .xIdempotencyExpiration("604800")
            .journeyTemplateCreateRequest(
                JourneyTemplateCreateRequest.builder()
                    .channel("email")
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
                                                    .content("Welcome!")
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
                                    .version(
                                        JourneyTemplateCreateRequest.Notification.Content.Version
                                            ._2022_01_01
                                    )
                                    .build()
                            )
                            .name("Welcome email")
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
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            TemplateCreateParams.builder()
                .templateId("x")
                .journeyTemplateCreateRequest(
                    JourneyTemplateCreateRequest.builder()
                        .channel("email")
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
                                            ElementalChannelNodeWithType.builder()
                                                .type(ElementalChannelNodeWithType.Type.CHANNEL)
                                                .build()
                                        )
                                        .version(
                                            JourneyTemplateCreateRequest.Notification.Content
                                                .Version
                                                ._2022_01_01
                                        )
                                        .build()
                                )
                                .name("Welcome email")
                                .subscription(
                                    JourneyTemplateCreateRequest.Notification.Subscription.builder()
                                        .topicId("topic_id")
                                        .build()
                                )
                                .addTag("string")
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("x")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            TemplateCreateParams.builder()
                .templateId("x")
                .idempotencyKey("order-ORD-456-user-123")
                .xIdempotencyExpiration("604800")
                .journeyTemplateCreateRequest(
                    JourneyTemplateCreateRequest.builder()
                        .channel("email")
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
                                                        .content("Welcome!")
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
                                        .version(
                                            JourneyTemplateCreateRequest.Notification.Content
                                                .Version
                                                ._2022_01_01
                                        )
                                        .build()
                                )
                                .name("Welcome email")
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
                )
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put("Idempotency-Key", "order-ORD-456-user-123")
                    .put("x-idempotency-expiration", "604800")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            TemplateCreateParams.builder()
                .templateId("x")
                .journeyTemplateCreateRequest(
                    JourneyTemplateCreateRequest.builder()
                        .channel("email")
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
                                            ElementalChannelNodeWithType.builder()
                                                .type(ElementalChannelNodeWithType.Type.CHANNEL)
                                                .build()
                                        )
                                        .version(
                                            JourneyTemplateCreateRequest.Notification.Content
                                                .Version
                                                ._2022_01_01
                                        )
                                        .build()
                                )
                                .name("Welcome email")
                                .subscription(
                                    JourneyTemplateCreateRequest.Notification.Subscription.builder()
                                        .topicId("topic_id")
                                        .build()
                                )
                                .addTag("string")
                                .build()
                        )
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            TemplateCreateParams.builder()
                .templateId("x")
                .idempotencyKey("order-ORD-456-user-123")
                .xIdempotencyExpiration("604800")
                .journeyTemplateCreateRequest(
                    JourneyTemplateCreateRequest.builder()
                        .channel("email")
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
                                                        .content("Welcome!")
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
                                        .version(
                                            JourneyTemplateCreateRequest.Notification.Content
                                                .Version
                                                ._2022_01_01
                                        )
                                        .build()
                                )
                                .name("Welcome email")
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
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                JourneyTemplateCreateRequest.builder()
                    .channel("email")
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
                                                    .content("Welcome!")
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
                                    .version(
                                        JourneyTemplateCreateRequest.Notification.Content.Version
                                            ._2022_01_01
                                    )
                                    .build()
                            )
                            .name("Welcome email")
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
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TemplateCreateParams.builder()
                .templateId("x")
                .journeyTemplateCreateRequest(
                    JourneyTemplateCreateRequest.builder()
                        .channel("email")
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
                                            ElementalChannelNodeWithType.builder()
                                                .type(ElementalChannelNodeWithType.Type.CHANNEL)
                                                .build()
                                        )
                                        .version(
                                            JourneyTemplateCreateRequest.Notification.Content
                                                .Version
                                                ._2022_01_01
                                        )
                                        .build()
                                )
                                .name("Welcome email")
                                .subscription(
                                    JourneyTemplateCreateRequest.Notification.Subscription.builder()
                                        .topicId("topic_id")
                                        .build()
                                )
                                .addTag("string")
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                JourneyTemplateCreateRequest.builder()
                    .channel("email")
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
                                        ElementalChannelNodeWithType.builder()
                                            .type(ElementalChannelNodeWithType.Type.CHANNEL)
                                            .build()
                                    )
                                    .version(
                                        JourneyTemplateCreateRequest.Notification.Content.Version
                                            ._2022_01_01
                                    )
                                    .build()
                            )
                            .name("Welcome email")
                            .subscription(
                                JourneyTemplateCreateRequest.Notification.Subscription.builder()
                                    .topicId("topic_id")
                                    .build()
                            )
                            .addTag("string")
                            .build()
                    )
                    .build()
            )
    }
}
