// File generated from our OpenAPI spec by Stainless.

package com.courier.services.async

import com.courier.client.okhttp.CourierOkHttpClientAsync
import com.courier.core.JsonValue
import com.courier.models.ElementalChannelNode
import com.courier.models.ElementalChannelNodeWithType
import com.courier.models.ElementalNodeNonChannel
import com.courier.models.ElementalTextContent
import com.courier.models.ElementalTextNode
import com.courier.models.Locales
import com.courier.models.TextStyle
import com.courier.models.notifications.NotificationContentPutRequest
import com.courier.models.notifications.NotificationCreateParams
import com.courier.models.notifications.NotificationElementPutRequest
import com.courier.models.notifications.NotificationGetMetricsParams
import com.courier.models.notifications.NotificationListParams
import com.courier.models.notifications.NotificationListVersionsParams
import com.courier.models.notifications.NotificationLocalePutRequest
import com.courier.models.notifications.NotificationPublishParams
import com.courier.models.notifications.NotificationPutContentParams
import com.courier.models.notifications.NotificationPutElementParams
import com.courier.models.notifications.NotificationPutLocaleParams
import com.courier.models.notifications.NotificationReplaceParams
import com.courier.models.notifications.NotificationRetrieveContentParams
import com.courier.models.notifications.NotificationRetrieveParams
import com.courier.models.notifications.NotificationTemplateContent
import com.courier.models.notifications.NotificationTemplateCreateRequest
import com.courier.models.notifications.NotificationTemplateEmail
import com.courier.models.notifications.NotificationTemplatePayload
import com.courier.models.notifications.NotificationTemplatePublishRequest
import com.courier.models.notifications.NotificationTemplateState
import com.courier.models.notifications.NotificationTemplateUpdateRequest
import com.courier.models.notifications.NotificationTemplateWritePayload
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class NotificationServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val notificationTemplateResponseFuture =
            notificationServiceAsync.create(
                NotificationCreateParams.builder()
                    .idempotencyKey("order-ORD-456-user-123")
                    .xIdempotencyExpiration("604800")
                    .notificationTemplateCreateRequest(
                        NotificationTemplateCreateRequest.builder()
                            .notification(
                                NotificationTemplateWritePayload.builder()
                                    .brand(
                                        NotificationTemplatePayload.Brand.builder()
                                            .id("bnd_01kx4mrd0pfzw8wt7pn7p2fzag")
                                            .build()
                                    )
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
                                                        ElementalNodeNonChannel.UnionMember1
                                                            .builder()
                                                            .addChannel("string")
                                                            .loop("loop")
                                                            .ref("ref")
                                                            .title("Welcome!")
                                                            .type(
                                                                ElementalNodeNonChannel.UnionMember1
                                                                    .Type
                                                                    .META
                                                            )
                                                            .build()
                                                    )
                                                    .addElement(
                                                        ElementalNodeNonChannel.UnionMember0
                                                            .builder()
                                                            .addChannel("string")
                                                            .if_("if")
                                                            .loop("loop")
                                                            .ref("ref")
                                                            .align(ElementalTextNode.Align.LEFT)
                                                            .backgroundColor("background_color")
                                                            .borderColor("border_color")
                                                            .borderSize("border_size")
                                                            .content("Hello {{data.name}}.")
                                                            .addElement(
                                                                ElementalTextContent.builder()
                                                                    .type(
                                                                        ElementalTextContent.Type
                                                                            .STRING
                                                                    )
                                                                    .altText("alt_text")
                                                                    .backgroundColor(
                                                                        "background_color"
                                                                    )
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
                                                            .format(
                                                                ElementalTextNode.Format.MARKDOWN
                                                            )
                                                            .lineHeight("line_height")
                                                            .locales(
                                                                Locales.builder()
                                                                    .putAdditionalProperty(
                                                                        "foo",
                                                                        JsonValue.from(
                                                                            mapOf(
                                                                                "content" to
                                                                                    "content",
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
                                                                                        "foo" to
                                                                                            "bar"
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
                                    .name("Welcome Email")
                                    .routing(
                                        NotificationTemplatePayload.Routing.builder()
                                            .strategyId("rs_01kx4h2jdafq8bk9amzvy6hbv0")
                                            .build()
                                    )
                                    .subscription(
                                        NotificationTemplatePayload.Subscription.builder()
                                            .topicId("pt_01kx4h2jdafq8bk9a26x0kvd1t")
                                            .build()
                                    )
                                    .addTag("onboarding")
                                    .addTag("welcome")
                                    .email(
                                        NotificationTemplateEmail.builder()
                                            .addBcc("string")
                                            .addCc("string")
                                            .from("from")
                                            .replyTo("reply_to")
                                            .build()
                                    )
                                    .alias("welcome")
                                    .build()
                            )
                            .state(NotificationTemplateCreateRequest.State.DRAFT)
                            .build()
                    )
                    .build()
            )

        val notificationTemplateResponse = notificationTemplateResponseFuture.get()
        notificationTemplateResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val notificationTemplateResponseFuture =
            notificationServiceAsync.retrieve(
                NotificationRetrieveParams.builder().id("id").version("version").build()
            )

        val notificationTemplateResponse = notificationTemplateResponseFuture.get()
        notificationTemplateResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val notificationsFuture =
            notificationServiceAsync.list(
                NotificationListParams.builder()
                    .cursor("cursor")
                    .eventId("event_id")
                    .limit(1L)
                    .notes(true)
                    .tags("tags")
                    .build()
            )

        val notifications = notificationsFuture.get()
        notifications.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun archive() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val future = notificationServiceAsync.archive("id")

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun getMetrics() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val notificationMetricsResponseFuture =
            notificationServiceAsync.getMetrics(
                NotificationGetMetricsParams.builder()
                    .id("x")
                    .end(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .granularity(NotificationGetMetricsParams.Granularity.HOUR)
                    .lookback("lookback")
                    .start(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val notificationMetricsResponse = notificationMetricsResponseFuture.get()
        notificationMetricsResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listVersions() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val notificationTemplateVersionListResponseFuture =
            notificationServiceAsync.listVersions(
                NotificationListVersionsParams.builder()
                    .id("id")
                    .cursor("cursor")
                    .limit(10L)
                    .build()
            )

        val notificationTemplateVersionListResponse =
            notificationTemplateVersionListResponseFuture.get()
        notificationTemplateVersionListResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun publish() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val future =
            notificationServiceAsync.publish(
                NotificationPublishParams.builder()
                    .id("id")
                    .idempotencyKey("order-ORD-456-user-123")
                    .xIdempotencyExpiration("604800")
                    .notificationTemplatePublishRequest(
                        NotificationTemplatePublishRequest.builder()
                            .version("v321669910225")
                            .build()
                    )
                    .build()
            )

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun putContent() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val notificationContentMutationResponseFuture =
            notificationServiceAsync.putContent(
                NotificationPutContentParams.builder()
                    .id("id")
                    .notificationContentPutRequest(
                        NotificationContentPutRequest.builder()
                            .content(
                                NotificationContentPutRequest.Content.builder()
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
                                                    .title("Welcome!")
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
                                                    .content("Hello {{data.name}}.")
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
                            .state(NotificationTemplateState.DRAFT)
                            .build()
                    )
                    .build()
            )

        val notificationContentMutationResponse = notificationContentMutationResponseFuture.get()
        notificationContentMutationResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun putElement() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val notificationContentMutationResponseFuture =
            notificationServiceAsync.putElement(
                NotificationPutElementParams.builder()
                    .id("id")
                    .elementId("elementId")
                    .notificationElementPutRequest(
                        NotificationElementPutRequest.builder()
                            .type("text")
                            .addChannel("string")
                            .data(
                                NotificationElementPutRequest.Data.builder()
                                    .putAdditionalProperty("content", JsonValue.from("bar"))
                                    .build()
                            )
                            .if_("if")
                            .loop("loop")
                            .ref("ref")
                            .state(NotificationTemplateState.DRAFT)
                            .build()
                    )
                    .build()
            )

        val notificationContentMutationResponse = notificationContentMutationResponseFuture.get()
        notificationContentMutationResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun putLocale() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val notificationContentMutationResponseFuture =
            notificationServiceAsync.putLocale(
                NotificationPutLocaleParams.builder()
                    .id("id")
                    .localeId("localeId")
                    .notificationLocalePutRequest(
                        NotificationLocalePutRequest.builder()
                            .addElement(
                                NotificationLocalePutRequest.Element.builder()
                                    .id("elem_1")
                                    .content("Hola {{data.name}}.")
                                    .addElement(
                                        NotificationLocalePutRequest.Element.InnerElement.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .href("href")
                                    .raw(
                                        NotificationLocalePutRequest.Element.Raw.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .src("src")
                                    .title("title")
                                    .build()
                            )
                            .addElement(
                                NotificationLocalePutRequest.Element.builder()
                                    .id("elem_2")
                                    .content("content")
                                    .addElement(
                                        NotificationLocalePutRequest.Element.InnerElement.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .href("href")
                                    .raw(
                                        NotificationLocalePutRequest.Element.Raw.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .src("src")
                                    .title("Bienvenido!")
                                    .build()
                            )
                            .state(NotificationTemplateState.DRAFT)
                            .build()
                    )
                    .build()
            )

        val notificationContentMutationResponse = notificationContentMutationResponseFuture.get()
        notificationContentMutationResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun replace() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val notificationTemplateResponseFuture =
            notificationServiceAsync.replace(
                NotificationReplaceParams.builder()
                    .id("id")
                    .notificationTemplateUpdateRequest(
                        NotificationTemplateUpdateRequest.builder()
                            .notification(
                                NotificationTemplateWritePayload.builder()
                                    .brand(
                                        NotificationTemplatePayload.Brand.builder().id("id").build()
                                    )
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
                                                        ElementalNodeNonChannel.UnionMember1
                                                            .builder()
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
                                                        ElementalNodeNonChannel.UnionMember0
                                                            .builder()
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
                                                                        ElementalTextContent.Type
                                                                            .STRING
                                                                    )
                                                                    .altText("alt_text")
                                                                    .backgroundColor(
                                                                        "background_color"
                                                                    )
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
                                                            .format(
                                                                ElementalTextNode.Format.MARKDOWN
                                                            )
                                                            .lineHeight("line_height")
                                                            .locales(
                                                                Locales.builder()
                                                                    .putAdditionalProperty(
                                                                        "foo",
                                                                        JsonValue.from(
                                                                            mapOf(
                                                                                "content" to
                                                                                    "content",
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
                                                                                        "foo" to
                                                                                            "bar"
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
            )

        val notificationTemplateResponse = notificationTemplateResponseFuture.get()
        notificationTemplateResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveContent() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val notificationServiceAsync = client.notifications()

        val responseFuture =
            notificationServiceAsync.retrieveContent(
                NotificationRetrieveContentParams.builder().id("id").version("version").build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
