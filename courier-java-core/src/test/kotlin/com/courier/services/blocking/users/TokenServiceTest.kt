// File generated from our OpenAPI spec by Stainless.

package com.courier.services.blocking.users

import com.courier.client.okhttp.CourierOkHttpClient
import com.courier.core.JsonValue
import com.courier.models.users.tokens.TokenAddMultipleParams
import com.courier.models.users.tokens.TokenAddSingleParams
import com.courier.models.users.tokens.TokenDeleteParams
import com.courier.models.users.tokens.TokenRetrieveParams
import com.courier.models.users.tokens.TokenUpdateParams
import com.courier.models.users.tokens.UserToken
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TokenServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.users().tokens()

        val token =
            tokenService.retrieve(
                TokenRetrieveParams.builder().userId("user_id").token("token").build()
            )

        token.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.users().tokens()

        tokenService.update(
            TokenUpdateParams.builder()
                .userId("user_id")
                .token("token")
                .addPatch(
                    TokenUpdateParams.Patch.builder()
                        .op("replace")
                        .path("/expiry_date")
                        .value("2024-12-31T00:00:00.000Z")
                        .build()
                )
                .build()
        )
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.users().tokens()

        val tokens = tokenService.list("user_id")

        tokens.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.users().tokens()

        tokenService.delete(TokenDeleteParams.builder().userId("user_id").token("token").build())
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun addMultiple() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.users().tokens()

        tokenService.addMultiple(
            TokenAddMultipleParams.builder()
                .userId("user_id")
                .addToken(
                    UserToken.builder()
                        .token("token")
                        .providerKey(UserToken.ProviderKey.FIREBASE_FCM)
                        .device(
                            UserToken.Device.builder()
                                .adId("ad_id")
                                .appId("app_id")
                                .deviceId("device_id")
                                .manufacturer("manufacturer")
                                .model("model")
                                .platform("platform")
                                .build()
                        )
                        .expiryDate("string")
                        .properties(JsonValue.from(mapOf<String, Any>()))
                        .tracking(
                            UserToken.Tracking.builder()
                                .ip("ip")
                                .lat("lat")
                                .long_("long")
                                .osVersion("os_version")
                                .build()
                        )
                        .build()
                )
                .build()
        )
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun addSingle() {
        val client = CourierOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.users().tokens()

        tokenService.addSingle(
            TokenAddSingleParams.builder()
                .userId("user_id")
                .token("token")
                .providerKey(TokenAddSingleParams.ProviderKey.FIREBASE_FCM)
                .device(
                    TokenAddSingleParams.Device.builder()
                        .adId("ad_id")
                        .appId("com.example.app")
                        .deviceId("device_id")
                        .manufacturer("manufacturer")
                        .model("model")
                        .platform("platform")
                        .build()
                )
                .expiryDate("string")
                .properties(JsonValue.from(mapOf<String, Any>()))
                .tracking(
                    TokenAddSingleParams.Tracking.builder()
                        .ip("ip")
                        .lat("lat")
                        .long_("long")
                        .osVersion("os_version")
                        .build()
                )
                .build()
        )
    }
}
