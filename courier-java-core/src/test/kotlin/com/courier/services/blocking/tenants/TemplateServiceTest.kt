// File generated from our OpenAPI spec by Stainless.

package com.courier.services.blocking.tenants

import com.courier.client.okhttp.CourierOkHttpClient
import com.courier.core.JsonValue
import com.courier.models.ElementalChannelNode
import com.courier.models.ElementalChannelNodeWithType
import com.courier.models.ElementalContent
import com.courier.models.ElementalNodeNonChannel
import com.courier.models.ElementalTextContent
import com.courier.models.ElementalTextNode
import com.courier.models.Locales
import com.courier.models.MessageChannels
import com.courier.models.MessageProviders
import com.courier.models.MessageRouting
import com.courier.models.TextStyle
import com.courier.models.tenants.PostTenantTemplatePublishRequest
import com.courier.models.tenants.PutTenantTemplateRequest
import com.courier.models.tenants.TenantTemplateInput
import com.courier.models.tenants.templates.TemplateDeleteParams
import com.courier.models.tenants.templates.TemplateListParams
import com.courier.models.tenants.templates.TemplatePublishParams
import com.courier.models.tenants.templates.TemplateReplaceParams
import com.courier.models.tenants.templates.TemplateRetrieveParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TemplateServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val templateService = client.tenants().templates()

        val baseTemplateTenantAssociation =
            templateService.retrieve(
                TemplateRetrieveParams.builder()
                    .tenantId("tenant_id")
                    .templateId("template_id")
                    .build()
            )

        baseTemplateTenantAssociation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val templateService = client.tenants().templates()

        val templates =
            templateService.list(
                TemplateListParams.builder()
                    .tenantId("tenant_id")
                    .cursor("cursor")
                    .limit(0L)
                    .build()
            )

        templates.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val templateService = client.tenants().templates()

        templateService.delete(
            TemplateDeleteParams.builder().tenantId("tenant_id").templateId("template_id").build()
        )
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun publish() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val templateService = client.tenants().templates()

        val postTenantTemplatePublishResponse =
            templateService.publish(
                TemplatePublishParams.builder()
                    .tenantId("tenant_id")
                    .templateId("template_id")
                    .postTenantTemplatePublishRequest(
                        PostTenantTemplatePublishRequest.builder().version("latest").build()
                    )
                    .build()
            )

        postTenantTemplatePublishResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun replace() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val templateService = client.tenants().templates()

        val putTenantTemplateResponse =
            templateService.replace(
                TemplateReplaceParams.builder()
                    .tenantId("tenant_id")
                    .templateId("template_id")
                    .putTenantTemplateRequest(
                        PutTenantTemplateRequest.builder()
                            .template(
                                TenantTemplateInput.builder()
                                    .content(
                                        ElementalContent.builder()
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
                                                            .content("Hello {{name}}")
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
                                            .scope(ElementalContent.Scope.DEFAULT)
                                            .build()
                                    )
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
                                            .addChannel("email")
                                            .method(MessageRouting.Method.SINGLE)
                                            .build()
                                    )
                                    .build()
                            )
                            .published(true)
                            .build()
                    )
                    .build()
            )

        putTenantTemplateResponse.validate()
    }
}
