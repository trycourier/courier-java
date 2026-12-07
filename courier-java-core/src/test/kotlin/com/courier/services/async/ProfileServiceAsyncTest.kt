// File generated from our OpenAPI spec by Stainless.

package com.courier.services.async

import com.courier.client.okhttp.CourierOkHttpClientAsync
import com.courier.core.JsonValue
import com.courier.models.profiles.ProfileCreateParams
import com.courier.models.profiles.ProfileReplaceParams
import com.courier.models.profiles.ProfileUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ProfileServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val profileServiceAsync = client.profiles()

        val profileFuture =
            profileServiceAsync.create(
                ProfileCreateParams.builder()
                    .userId("user_id")
                    .idempotencyKey("order-ORD-456-user-123")
                    .xIdempotencyExpiration("1785312000")
                    .profile(
                        ProfileCreateParams.Profile.builder()
                            .putAdditionalProperty("email", JsonValue.from("bar"))
                            .putAdditionalProperty("phone_number", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )

        val profile = profileFuture.get()
        profile.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val profileServiceAsync = client.profiles()

        val profileFuture = profileServiceAsync.retrieve("user_id")

        val profile = profileFuture.get()
        profile.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val profileServiceAsync = client.profiles()

        val future =
            profileServiceAsync.update(
                ProfileUpdateParams.builder()
                    .userId("user_id")
                    .addPatch(
                        ProfileUpdateParams.Patch.builder()
                            .op("replace")
                            .path("/email")
                            .from("from")
                            .value(JsonValue.from("jdoe@example.com"))
                            .build()
                    )
                    .build()
            )

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val profileServiceAsync = client.profiles()

        val future = profileServiceAsync.delete("user_id")

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun replace() {
        val client = CourierOkHttpClientAsync.builder().apiKey("My API Key").build()
        val profileServiceAsync = client.profiles()

        val responseFuture =
            profileServiceAsync.replace(
                ProfileReplaceParams.builder()
                    .userId("user_id")
                    .profile(
                        ProfileReplaceParams.Profile.builder()
                            .putAdditionalProperty("email", JsonValue.from("bar"))
                            .putAdditionalProperty("phone_number", JsonValue.from("bar"))
                            .putAdditionalProperty("locale", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
