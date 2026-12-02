// File generated from our OpenAPI spec by Stainless.

package com.courier.models.notifications

import com.courier.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NotificationPutLocaleParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun pathParams() {
        val params =
            NotificationPutLocaleParams.builder()
                .id("id")
                .localeId("localeId")
                .notificationLocalePutRequest(
                    NotificationLocalePutRequest.builder()
                        .addElement(
                            NotificationLocalePutRequest.Element.builder().id("elem_1").build()
                        )
                        .addElement(
                            NotificationLocalePutRequest.Element.builder().id("elem_2").build()
                        )
                        .build()
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("id")
        assertThat(params._pathParam(1)).isEqualTo("localeId")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body)
            .isEqualTo(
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
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            NotificationPutLocaleParams.builder()
                .id("id")
                .localeId("localeId")
                .notificationLocalePutRequest(
                    NotificationLocalePutRequest.builder()
                        .addElement(
                            NotificationLocalePutRequest.Element.builder().id("elem_1").build()
                        )
                        .addElement(
                            NotificationLocalePutRequest.Element.builder().id("elem_2").build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                NotificationLocalePutRequest.builder()
                    .addElement(NotificationLocalePutRequest.Element.builder().id("elem_1").build())
                    .addElement(NotificationLocalePutRequest.Element.builder().id("elem_2").build())
                    .build()
            )
    }
}
