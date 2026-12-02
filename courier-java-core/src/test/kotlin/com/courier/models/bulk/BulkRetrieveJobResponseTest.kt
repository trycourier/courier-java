// File generated from our OpenAPI spec by Stainless.

package com.courier.models.bulk

import com.courier.core.JsonValue
import com.courier.core.jsonMapper
import com.courier.models.ElementalContentSugar
import com.courier.models.MessageChannels
import com.courier.models.MessageProviders
import com.courier.models.MessageRouting
import com.courier.models.Utm
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BulkRetrieveJobResponseTest {

    @Test
    fun create() {
        val bulkRetrieveJobResponse =
            BulkRetrieveJobResponse.builder()
                .job(
                    BulkRetrieveJobResponse.Job.builder()
                        .definition(
                            InboundBulkMessage.builder()
                                .event("event")
                                .brand("brand")
                                .content(
                                    ElementalContentSugar.builder()
                                        .body("body")
                                        .title("title")
                                        .build()
                                )
                                .data(
                                    InboundBulkMessage.Data.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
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
                                                                            "campaign" to
                                                                                "campaign",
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
                                                                mapOf(
                                                                    "channel" to 0,
                                                                    "provider" to 0,
                                                                ),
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
                                                                            "campaign" to
                                                                                "campaign",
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
                        .enqueued(0L)
                        .failures(0L)
                        .received(0L)
                        .status(BulkRetrieveJobResponse.Job.Status.CREATED)
                        .build()
                )
                .build()

        assertThat(bulkRetrieveJobResponse.job())
            .isEqualTo(
                BulkRetrieveJobResponse.Job.builder()
                    .definition(
                        InboundBulkMessage.builder()
                            .event("event")
                            .brand("brand")
                            .content(
                                ElementalContentSugar.builder().body("body").title("title").build()
                            )
                            .data(
                                InboundBulkMessage.Data.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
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
                    .enqueued(0L)
                    .failures(0L)
                    .received(0L)
                    .status(BulkRetrieveJobResponse.Job.Status.CREATED)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val bulkRetrieveJobResponse =
            BulkRetrieveJobResponse.builder()
                .job(
                    BulkRetrieveJobResponse.Job.builder()
                        .definition(
                            InboundBulkMessage.builder()
                                .event("event")
                                .brand("brand")
                                .content(
                                    ElementalContentSugar.builder()
                                        .body("body")
                                        .title("title")
                                        .build()
                                )
                                .data(
                                    InboundBulkMessage.Data.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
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
                                                                            "campaign" to
                                                                                "campaign",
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
                                                                mapOf(
                                                                    "channel" to 0,
                                                                    "provider" to 0,
                                                                ),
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
                                                                            "campaign" to
                                                                                "campaign",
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
                        .enqueued(0L)
                        .failures(0L)
                        .received(0L)
                        .status(BulkRetrieveJobResponse.Job.Status.CREATED)
                        .build()
                )
                .build()

        val roundtrippedBulkRetrieveJobResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(bulkRetrieveJobResponse),
                jacksonTypeRef<BulkRetrieveJobResponse>(),
            )

        assertThat(roundtrippedBulkRetrieveJobResponse).isEqualTo(bulkRetrieveJobResponse)
    }
}
