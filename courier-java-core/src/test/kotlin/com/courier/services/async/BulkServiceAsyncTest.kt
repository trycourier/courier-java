// File generated from our OpenAPI spec by Stainless.

package com.courier.services.async

import com.courier.client.okhttp.CourierOkHttpClientAsync
import com.courier.core.JsonValue
import com.courier.models.ElementalContentSugar
import com.courier.models.MessageChannels
import com.courier.models.MessageContext
import com.courier.models.MessageProviders
import com.courier.models.MessageRouting
import com.courier.models.RecipientPreferences
import com.courier.models.UserRecipient
import com.courier.models.Utm
import com.courier.models.bulk.BulkAddUsersParams
import com.courier.models.bulk.BulkCreateJobParams
import com.courier.models.bulk.BulkListUsersParams
import com.courier.models.bulk.InboundBulkMessage
import com.courier.models.bulk.InboundBulkMessageUser
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class BulkServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun addUsers() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val bulkServiceAsync = client.bulk()

        val future =
            bulkServiceAsync.addUsers(
                BulkAddUsersParams.builder()
                    .jobId("job_id")
                    .addUser(
                        InboundBulkMessageUser.builder()
                            .data(JsonValue.from(mapOf("name" to "Jane")))
                            .preferences(
                                RecipientPreferences.builder()
                                    .categories(
                                        RecipientPreferences.Categories.builder()
                                            .putAdditionalProperty(
                                                "foo",
                                                JsonValue.from(
                                                    mapOf(
                                                        "status" to "OPTED_IN",
                                                        "channel_preferences" to
                                                            listOf(
                                                                mapOf("channel" to "direct_message")
                                                            ),
                                                        "rules" to
                                                            listOf(
                                                                mapOf(
                                                                    "until" to "until",
                                                                    "start" to "start",
                                                                )
                                                            ),
                                                    )
                                                ),
                                            )
                                            .build()
                                    )
                                    .notifications(
                                        RecipientPreferences.Notifications.builder()
                                            .putAdditionalProperty(
                                                "foo",
                                                JsonValue.from(
                                                    mapOf(
                                                        "status" to "OPTED_IN",
                                                        "channel_preferences" to
                                                            listOf(
                                                                mapOf("channel" to "direct_message")
                                                            ),
                                                        "rules" to
                                                            listOf(
                                                                mapOf(
                                                                    "until" to "until",
                                                                    "start" to "start",
                                                                )
                                                            ),
                                                    )
                                                ),
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .profile(
                                InboundBulkMessageUser.Profile.builder()
                                    .putAdditionalProperty("email", JsonValue.from("bar"))
                                    .build()
                            )
                            .recipient("user_abc")
                            .to(
                                UserRecipient.builder()
                                    .accountId("account_id")
                                    .context(MessageContext.builder().tenantId("tenant_id").build())
                                    .data(
                                        UserRecipient.Data.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .email("email")
                                    .listId("list_id")
                                    .locale("locale")
                                    .phoneNumber("phone_number")
                                    .preferences(
                                        UserRecipient.Preferences.builder()
                                            .notifications(
                                                UserRecipient.Preferences.Notifications.builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(
                                                            mapOf(
                                                                "status" to "OPTED_IN",
                                                                "channel_preferences" to
                                                                    listOf(
                                                                        mapOf(
                                                                            "channel" to
                                                                                "direct_message"
                                                                        )
                                                                    ),
                                                                "rules" to
                                                                    listOf(
                                                                        mapOf(
                                                                            "until" to "until",
                                                                            "start" to "start",
                                                                        )
                                                                    ),
                                                                "source" to "subscription",
                                                            )
                                                        ),
                                                    )
                                                    .build()
                                            )
                                            .categories(
                                                UserRecipient.Preferences.Categories.builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from(
                                                            mapOf(
                                                                "status" to "OPTED_IN",
                                                                "channel_preferences" to
                                                                    listOf(
                                                                        mapOf(
                                                                            "channel" to
                                                                                "direct_message"
                                                                        )
                                                                    ),
                                                                "rules" to
                                                                    listOf(
                                                                        mapOf(
                                                                            "until" to "until",
                                                                            "start" to "start",
                                                                        )
                                                                    ),
                                                                "source" to "subscription",
                                                            )
                                                        ),
                                                    )
                                                    .build()
                                            )
                                            .templateId("templateId")
                                            .build()
                                    )
                                    .tenantId("tenant_id")
                                    .userId("user_id")
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun createJob() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val bulkServiceAsync = client.bulk()

        val responseFuture =
            bulkServiceAsync.createJob(
                BulkCreateJobParams.builder()
                    .message(
                        InboundBulkMessage.builder()
                            .event("welcome-series")
                            .brand("bnd_01kx4mrd0pfzw8wt7pn7p2fzag")
                            .content(
                                ElementalContentSugar.builder().body("body").title("title").build()
                            )
                            .data(
                                InboundBulkMessage.Data.builder()
                                    .putAdditionalProperty("campaign", JsonValue.from("bar"))
                                    .build()
                            )
                            .locale(
                                InboundBulkMessage.Locale.builder()
                                    .putAdditionalProperty(
                                        "foo",
                                        JsonValue.from(mapOf("foo" to "bar")),
                                    )
                                    .build()
                            )
                            .message(
                                InboundBulkMessage.Message.builder()
                                    .brandId("brand_id")
                                    .channels(
                                        MessageChannels.builder()
                                            .putAdditionalProperty(
                                                "foo",
                                                JsonValue.from(
                                                    mapOf(
                                                        "brand_id" to "brand_id",
                                                        "if" to "if",
                                                        "metadata" to
                                                            mapOf(
                                                                "utm" to
                                                                    mapOf(
                                                                        "campaign" to "campaign",
                                                                        "content" to "content",
                                                                        "medium" to "medium",
                                                                        "source" to "source",
                                                                        "term" to "term",
                                                                    )
                                                            ),
                                                        "override" to mapOf("foo" to "bar"),
                                                        "providers" to listOf("string"),
                                                        "routing_method" to "all",
                                                        "timeouts" to
                                                            mapOf("channel" to 0, "provider" to 0),
                                                    )
                                                ),
                                            )
                                            .build()
                                    )
                                    .content(
                                        ElementalContentSugar.builder()
                                            .body("body")
                                            .title("title")
                                            .build()
                                    )
                                    .data(
                                        InboundBulkMessage.Message.Data.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .metadata(
                                        InboundBulkMessage.Message.Metadata.builder()
                                            .event("event")
                                            .addTag("string")
                                            .traceId("trace_id")
                                            .utm(
                                                Utm.builder()
                                                    .campaign("campaign")
                                                    .content("content")
                                                    .medium("medium")
                                                    .source("source")
                                                    .term("term")
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .providers(
                                        MessageProviders.builder()
                                            .putAdditionalProperty(
                                                "foo",
                                                JsonValue.from(
                                                    mapOf(
                                                        "if" to "if",
                                                        "metadata" to
                                                            mapOf(
                                                                "utm" to
                                                                    mapOf(
                                                                        "campaign" to "campaign",
                                                                        "content" to "content",
                                                                        "medium" to "medium",
                                                                        "source" to "source",
                                                                        "term" to "term",
                                                                    )
                                                            ),
                                                        "override" to mapOf("foo" to "bar"),
                                                        "timeouts" to 0,
                                                    )
                                                ),
                                            )
                                            .build()
                                    )
                                    .routing(
                                        MessageRouting.builder()
                                            .addChannel("string")
                                            .method(MessageRouting.Method.ALL)
                                            .build()
                                    )
                                    .template("template")
                                    .build()
                            )
                            .override(
                                InboundBulkMessage.Override.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .template("template")
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listUsers() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val bulkServiceAsync = client.bulk()

        val responseFuture =
            bulkServiceAsync.listUsers(
                BulkListUsersParams.builder().jobId("job_id").cursor("cursor").build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveJob() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val bulkServiceAsync = client.bulk()

        val responseFuture = bulkServiceAsync.retrieveJob("job_id")

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun runJob() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val bulkServiceAsync = client.bulk()

        val future = bulkServiceAsync.runJob("job_id")

        val response = future.get()
    }
}
