// File generated from our OpenAPI spec by Stainless.

package com.courier.services.async

import com.courier.client.okhttp.CourierOkHttpClientAsync
import com.courier.core.JsonValue
import com.courier.models.ElementalMetaNodeWithType
import com.courier.models.ElementalTextContent
import com.courier.models.ElementalTextNode
import com.courier.models.ElementalTextNodeWithType
import com.courier.models.Locales
import com.courier.models.TextStyle
import com.courier.models.broadcasts.BroadcastListParams
import com.courier.models.broadcasts.BroadcastPutContentParams
import com.courier.models.broadcasts.BroadcastRetrieveContentParams
import com.courier.models.broadcasts.BroadcastScheduleParams
import com.courier.models.broadcasts.BroadcastSendParams
import com.courier.models.broadcasts.BroadcastUpdateParams
import com.courier.models.broadcasts.CreateBroadcastRequest
import com.courier.models.broadcasts.ScheduleBroadcastRequest
import com.courier.models.broadcasts.SendBroadcastRequest
import com.courier.models.broadcasts.UpdateBroadcastRequest
import com.courier.models.notifications.NotificationContentPutRequest
import com.courier.models.notifications.NotificationTemplateState
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class BroadcastServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val broadcastFuture =
            broadcastServiceAsync.create(
                CreateBroadcastRequest.builder()
                    .channel(CreateBroadcastRequest.Channel.EMAIL)
                    .name("Spring Sale Announcement")
                    .build()
            )

        val broadcast = broadcastFuture.get()
        broadcast.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val broadcastFuture = broadcastServiceAsync.retrieve("broadcastId")

        val broadcast = broadcastFuture.get()
        broadcast.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val broadcastFuture =
            broadcastServiceAsync.update(
                BroadcastUpdateParams.builder()
                    .broadcastId("broadcastId")
                    .updateBroadcastRequest(
                        UpdateBroadcastRequest.builder()
                            .name("Spring Sale Announcement (v2)")
                            .build()
                    )
                    .build()
            )

        val broadcast = broadcastFuture.get()
        broadcast.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val broadcastListResponseFuture =
            broadcastServiceAsync.list(
                BroadcastListParams.builder().cursor("cursor").limit(1L).build()
            )

        val broadcastListResponse = broadcastListResponseFuture.get()
        broadcastListResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun archive() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val broadcastFuture = broadcastServiceAsync.archive("broadcastId")

        val broadcast = broadcastFuture.get()
        broadcast.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun cancel() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val broadcastFuture = broadcastServiceAsync.cancel("broadcastId")

        val broadcast = broadcastFuture.get()
        broadcast.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun duplicate() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val broadcastFuture = broadcastServiceAsync.duplicate("broadcastId")

        val broadcast = broadcastFuture.get()
        broadcast.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun putContent() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val notificationContentMutationResponseFuture =
            broadcastServiceAsync.putContent(
                BroadcastPutContentParams.builder()
                    .broadcastId("broadcastId")
                    .notificationContentPutRequest(
                        NotificationContentPutRequest.builder()
                            .content(
                                NotificationContentPutRequest.Content.builder()
                                    .addElement(
                                        ElementalMetaNodeWithType.builder()
                                            .addChannel("string")
                                            .loop("loop")
                                            .ref("ref")
                                            .title("Spring Sale is here")
                                            .type(ElementalMetaNodeWithType.Type.META)
                                            .build()
                                    )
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
                                            .content("Hello! Check out our spring sale.")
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
    fun retrieveContent() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val notificationContentGetResponseFuture =
            broadcastServiceAsync.retrieveContent(
                BroadcastRetrieveContentParams.builder()
                    .broadcastId("broadcastId")
                    .version("version")
                    .build()
            )

        val notificationContentGetResponse = notificationContentGetResponseFuture.get()
        notificationContentGetResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun schedule() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val broadcastFuture =
            broadcastServiceAsync.schedule(
                BroadcastScheduleParams.builder()
                    .broadcastId("broadcastId")
                    .scheduleBroadcastRequest(
                        ScheduleBroadcastRequest.builder()
                            .recipientId("active-business-users")
                            .recipientType(ScheduleBroadcastRequest.RecipientType.AUDIENCE)
                            .scheduledTo("2026-08-01T15:00:00")
                            .timezone("America/New_York")
                            .build()
                    )
                    .build()
            )

        val broadcast = broadcastFuture.get()
        broadcast.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun send() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val broadcastServiceAsync = client.broadcasts()

        val broadcastFuture =
            broadcastServiceAsync.send(
                BroadcastSendParams.builder()
                    .broadcastId("broadcastId")
                    .sendBroadcastRequest(
                        SendBroadcastRequest.builder()
                            .recipientId("cool-customers")
                            .recipientType(SendBroadcastRequest.RecipientType.LIST)
                            .build()
                    )
                    .build()
            )

        val broadcast = broadcastFuture.get()
        broadcast.validate()
    }
}
