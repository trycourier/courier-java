// File generated from our OpenAPI spec by Stainless.

package com.courier.services.async.journeys

import com.courier.client.okhttp.CourierOkHttpClientAsync
import com.courier.core.JsonValue
import com.courier.models.ElementalChannelNode
import com.courier.models.ElementalChannelNodeWithType
import com.courier.models.ElementalNodeNonChannel
import com.courier.models.ElementalTextContent
import com.courier.models.ElementalTextNode
import com.courier.models.ElementalTextNodeWithType
import com.courier.models.Locales
import com.courier.models.TextStyle
import com.courier.models.journeys.JourneyTemplateCreateRequest
import com.courier.models.journeys.JourneyTemplatePublishRequest
import com.courier.models.journeys.JourneyTemplateReplaceRequest
import com.courier.models.journeys.templates.TemplateArchiveParams
import com.courier.models.journeys.templates.TemplateCreateParams
import com.courier.models.journeys.templates.TemplateListParams
import com.courier.models.journeys.templates.TemplateListVersionsParams
import com.courier.models.journeys.templates.TemplatePublishParams
import com.courier.models.journeys.templates.TemplatePutContentParams
import com.courier.models.journeys.templates.TemplatePutLocaleParams
import com.courier.models.journeys.templates.TemplateReplaceParams
import com.courier.models.journeys.templates.TemplateRetrieveContentParams
import com.courier.models.journeys.templates.TemplateRetrieveParams
import com.courier.models.notifications.NotificationContentPutRequest
import com.courier.models.notifications.NotificationLocalePutRequest
import com.courier.models.notifications.NotificationTemplateState
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TemplateServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.journeys().templates()

        val journeyTemplateGetResponseFuture =
            templateServiceAsync.create(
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
                                                            .content("Welcome!")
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
                                            .version(
                                                JourneyTemplateCreateRequest.Notification.Content
                                                    .Version
                                                    ._2022_01_01
                                            )
                                            .build()
                                    )
                                    .name("Welcome email")
                                    .subscription(
                                        JourneyTemplateCreateRequest.Notification.Subscription
                                            .builder()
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
            )

        val journeyTemplateGetResponse = journeyTemplateGetResponseFuture.get()
        journeyTemplateGetResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.journeys().templates()

        val journeyTemplateGetResponseFuture =
            templateServiceAsync.retrieve(
                TemplateRetrieveParams.builder()
                    .templateId("x")
                    .notificationId("x")
                    .version("version")
                    .build()
            )

        val journeyTemplateGetResponse = journeyTemplateGetResponseFuture.get()
        journeyTemplateGetResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.journeys().templates()

        val journeyTemplateListResponseFuture =
            templateServiceAsync.list(
                TemplateListParams.builder().templateId("x").cursor("cursor").limit(1L).build()
            )

        val journeyTemplateListResponse = journeyTemplateListResponseFuture.get()
        journeyTemplateListResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun archive() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.journeys().templates()

        val future =
            templateServiceAsync.archive(
                TemplateArchiveParams.builder().templateId("x").notificationId("x").build()
            )

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listVersions() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.journeys().templates()

        val notificationTemplateVersionListResponseFuture =
            templateServiceAsync.listVersions(
                TemplateListVersionsParams.builder().templateId("x").notificationId("x").build()
            )

        val notificationTemplateVersionListResponse =
            notificationTemplateVersionListResponseFuture.get()
        notificationTemplateVersionListResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun publish() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.journeys().templates()

        val future =
            templateServiceAsync.publish(
                TemplatePublishParams.builder()
                    .templateId("x")
                    .notificationId("x")
                    .idempotencyKey("order-ORD-456-user-123")
                    .xIdempotencyExpiration("604800")
                    .journeyTemplatePublishRequest(
                        JourneyTemplatePublishRequest.builder().version("v321669910225").build()
                    )
                    .build()
            )

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun putContent() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.journeys().templates()

        val notificationContentMutationResponseFuture =
            templateServiceAsync.putContent(
                TemplatePutContentParams.builder()
                    .templateId("x")
                    .notificationId("x")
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
    fun putLocale() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.journeys().templates()

        val notificationContentMutationResponseFuture =
            templateServiceAsync.putLocale(
                TemplatePutLocaleParams.builder()
                    .templateId("x")
                    .notificationId("x")
                    .localeId("x")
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
        val templateServiceAsync = client.journeys().templates()

        val journeyTemplateGetResponseFuture =
            templateServiceAsync.replace(
                TemplateReplaceParams.builder()
                    .templateId("x")
                    .notificationId("x")
                    .journeyTemplateReplaceRequest(
                        JourneyTemplateReplaceRequest.builder()
                            .notification(
                                JourneyTemplateReplaceRequest.Notification.builder()
                                    .brand(
                                        JourneyTemplateReplaceRequest.Notification.Brand.builder()
                                            .id("id")
                                            .build()
                                    )
                                    .content(
                                        JourneyTemplateReplaceRequest.Notification.Content.builder()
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
                                                    .type(ElementalTextNodeWithType.Type.TEXT)
                                                    .build()
                                            )
                                            .version(
                                                JourneyTemplateReplaceRequest.Notification.Content
                                                    .Version
                                                    ._2022_01_01
                                            )
                                            .build()
                                    )
                                    .name("name")
                                    .subscription(
                                        JourneyTemplateReplaceRequest.Notification.Subscription
                                            .builder()
                                            .topicId("topic_id")
                                            .build()
                                    )
                                    .addTag("string")
                                    .build()
                            )
                            .state("state")
                            .build()
                    )
                    .build()
            )

        val journeyTemplateGetResponse = journeyTemplateGetResponseFuture.get()
        journeyTemplateGetResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveContent() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.journeys().templates()

        val notificationContentGetResponseFuture =
            templateServiceAsync.retrieveContent(
                TemplateRetrieveContentParams.builder()
                    .templateId("x")
                    .notificationId("x")
                    .version("version")
                    .build()
            )

        val notificationContentGetResponse = notificationContentGetResponseFuture.get()
        notificationContentGetResponse.validate()
    }
}
