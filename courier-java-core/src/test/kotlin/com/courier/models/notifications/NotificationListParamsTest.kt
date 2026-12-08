// File generated from our OpenAPI spec by Stainless.

package com.courier.models.notifications

import com.courier.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NotificationListParamsTest {

    @Test
    fun create() {
        NotificationListParams.builder()
            .cursor("cursor")
            .eventId("event_id")
            .limit(1L)
            .notes(true)
            .tags("tags")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            NotificationListParams.builder()
                .cursor("cursor")
                .eventId("event_id")
                .limit(1L)
                .notes(true)
                .tags("tags")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("cursor", "cursor")
                    .put("event_id", "event_id")
                    .put("limit", "1")
                    .put("notes", "true")
                    .put("tags", "tags")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = NotificationListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
