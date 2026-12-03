// File generated from our OpenAPI spec by Stainless.

package com.courier.services.blocking

import com.courier.core.ClientOptions
import com.courier.core.RequestOptions
import com.courier.core.http.HttpResponse
import com.courier.core.http.HttpResponseFor
import com.courier.models.notifications.NotificationArchiveParams
import com.courier.models.notifications.NotificationContentMutationResponse
import com.courier.models.notifications.NotificationCreateParams
import com.courier.models.notifications.NotificationGetMetricsParams
import com.courier.models.notifications.NotificationListParams
import com.courier.models.notifications.NotificationListResponse
import com.courier.models.notifications.NotificationListVersionsParams
import com.courier.models.notifications.NotificationMetricsResponse
import com.courier.models.notifications.NotificationPublishParams
import com.courier.models.notifications.NotificationPutContentParams
import com.courier.models.notifications.NotificationPutElementParams
import com.courier.models.notifications.NotificationPutLocaleParams
import com.courier.models.notifications.NotificationReplaceParams
import com.courier.models.notifications.NotificationRetrieveContentParams
import com.courier.models.notifications.NotificationRetrieveContentResponse
import com.courier.models.notifications.NotificationRetrieveParams
import com.courier.models.notifications.NotificationTemplateCreateRequest
import com.courier.models.notifications.NotificationTemplateResponse
import com.courier.models.notifications.NotificationTemplateVersionListResponse
import com.courier.services.blocking.notifications.CheckService
import com.courier.services.blocking.notifications.PreviewService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

/** Create, update, version, publish, and localize notification templates and their content. */
interface NotificationService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): NotificationService

    /** Create, update, version, publish, and localize notification templates and their content. */
    fun checks(): CheckService

    fun previews(): PreviewService

    /**
     * Create a notification template. Requires all fields in the notification object. Templates are
     * created in draft state by default.
     *
     * Content must place its elements inside a channel block — `{ "type": "channel", "channel":
     * "email", "elements": [...] }` — or the request returns `400`. The template designer renders
     * only the channel block matching the tab it draws, so content stored without one cannot be
     * opened. An empty `elements` array is accepted, and the requirement applies to creation only:
     * `PUT /notifications/{id}` still accepts unwrapped content. Note this endpoint takes versioned
     * content only — the `{ title, body }` shorthand accepted by `/send` is rejected here with an
     * `invalid_request_error` on `notification.content.version`.
     */
    fun create(params: NotificationCreateParams): NotificationTemplateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: NotificationCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationTemplateResponse

    /** @see create */
    fun create(
        notificationTemplateCreateRequest: NotificationTemplateCreateRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationTemplateResponse =
        create(
            NotificationCreateParams.builder()
                .notificationTemplateCreateRequest(notificationTemplateCreateRequest)
                .build(),
            requestOptions,
        )

    /** @see create */
    fun create(
        notificationTemplateCreateRequest: NotificationTemplateCreateRequest
    ): NotificationTemplateResponse =
        create(notificationTemplateCreateRequest, RequestOptions.none())

    /**
     * Retrieve a notification template by ID. Returns the published version by default. Pass
     * version=draft to retrieve an unpublished template.
     */
    fun retrieve(id: String): NotificationTemplateResponse =
        retrieve(id, NotificationRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: NotificationRetrieveParams = NotificationRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationTemplateResponse = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: NotificationRetrieveParams = NotificationRetrieveParams.none(),
    ): NotificationTemplateResponse = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: NotificationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationTemplateResponse

    /** @see retrieve */
    fun retrieve(params: NotificationRetrieveParams): NotificationTemplateResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): NotificationTemplateResponse =
        retrieve(id, NotificationRetrieveParams.none(), requestOptions)

    /**
     * Lists the workspace's notification templates. Each carries a name, tags, brand, routing, and
     * its draft or published state.
     */
    fun list(): NotificationListResponse = list(NotificationListParams.none())

    /** @see list */
    fun list(
        params: NotificationListParams = NotificationListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationListResponse

    /** @see list */
    fun list(
        params: NotificationListParams = NotificationListParams.none()
    ): NotificationListResponse = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): NotificationListResponse =
        list(NotificationListParams.none(), requestOptions)

    /**
     * Archives a notification template, preventing new sends from referencing it. An archived
     * template can't be retrieved afterwards: `GET /notifications/{id}` returns 404.
     */
    fun archive(id: String) = archive(id, NotificationArchiveParams.none())

    /** @see archive */
    fun archive(
        id: String,
        params: NotificationArchiveParams = NotificationArchiveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = archive(params.toBuilder().id(id).build(), requestOptions)

    /** @see archive */
    fun archive(id: String, params: NotificationArchiveParams = NotificationArchiveParams.none()) =
        archive(id, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: NotificationArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see archive */
    fun archive(params: NotificationArchiveParams) = archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(id: String, requestOptions: RequestOptions) =
        archive(id, NotificationArchiveParams.none(), requestOptions)

    /**
     * Fetch the delivery funnel for one Notification Template as a time series — sent, delivered,
     * opened, clicked, errors, and undeliverable — broken out per provider and channel inside each
     * bucket. Sum the entries in a bucket for its totals; there is no bucket-level total.
     *
     * Choose the window absolutely with `start` and `end`, or relatively with `lookback` (an ISO
     * 8601 duration), not both: a request carrying a `lookback` and a `start`/`end` pair returns
     * `400`. A request carrying neither uses the last 30 days (`lookback=P30D`). The window is
     * snapped outwards onto the `granularity` grid so every bucket it overlaps is returned whole,
     * and the snapped boundaries come back as `start` and `end` — align a chart on those rather
     * than on what was requested. Every boundary is UTC; there is no timezone support.
     *
     * Every bucket in the window is returned, including the quiet ones, whose `data` array is
     * empty, so a series is directly plottable with no gap filling client-side. An unknown template
     * id returns `200` with an all-empty series rather than `404`, and messages sent without a
     * Notification Template never appear here.
     *
     * Available in the US region only.
     */
    fun getMetrics(id: String): NotificationMetricsResponse =
        getMetrics(id, NotificationGetMetricsParams.none())

    /** @see getMetrics */
    fun getMetrics(
        id: String,
        params: NotificationGetMetricsParams = NotificationGetMetricsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationMetricsResponse = getMetrics(params.toBuilder().id(id).build(), requestOptions)

    /** @see getMetrics */
    fun getMetrics(
        id: String,
        params: NotificationGetMetricsParams = NotificationGetMetricsParams.none(),
    ): NotificationMetricsResponse = getMetrics(id, params, RequestOptions.none())

    /** @see getMetrics */
    fun getMetrics(
        params: NotificationGetMetricsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationMetricsResponse

    /** @see getMetrics */
    fun getMetrics(params: NotificationGetMetricsParams): NotificationMetricsResponse =
        getMetrics(params, RequestOptions.none())

    /** @see getMetrics */
    fun getMetrics(id: String, requestOptions: RequestOptions): NotificationMetricsResponse =
        getMetrics(id, NotificationGetMetricsParams.none(), requestOptions)

    /**
     * Returns a notification template's published versions, most recent first, for comparison or
     * rollback. Paged.
     */
    fun listVersions(id: String): NotificationTemplateVersionListResponse =
        listVersions(id, NotificationListVersionsParams.none())

    /** @see listVersions */
    fun listVersions(
        id: String,
        params: NotificationListVersionsParams = NotificationListVersionsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationTemplateVersionListResponse =
        listVersions(params.toBuilder().id(id).build(), requestOptions)

    /** @see listVersions */
    fun listVersions(
        id: String,
        params: NotificationListVersionsParams = NotificationListVersionsParams.none(),
    ): NotificationTemplateVersionListResponse = listVersions(id, params, RequestOptions.none())

    /** @see listVersions */
    fun listVersions(
        params: NotificationListVersionsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationTemplateVersionListResponse

    /** @see listVersions */
    fun listVersions(
        params: NotificationListVersionsParams
    ): NotificationTemplateVersionListResponse = listVersions(params, RequestOptions.none())

    /** @see listVersions */
    fun listVersions(
        id: String,
        requestOptions: RequestOptions,
    ): NotificationTemplateVersionListResponse =
        listVersions(id, NotificationListVersionsParams.none(), requestOptions)

    /**
     * Publish a notification template. Publishes the current draft by default. Pass a version in
     * the request body to publish a specific historical version. Publishing a historical version
     * restores that version's content to the draft and publishes it as a new version, so
     * unpublished content changes are lost. The template's name and tags aren't versioned and stay
     * as they are.
     */
    fun publish(id: String) = publish(id, NotificationPublishParams.none())

    /** @see publish */
    fun publish(
        id: String,
        params: NotificationPublishParams = NotificationPublishParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = publish(params.toBuilder().id(id).build(), requestOptions)

    /** @see publish */
    fun publish(id: String, params: NotificationPublishParams = NotificationPublishParams.none()) =
        publish(id, params, RequestOptions.none())

    /** @see publish */
    fun publish(
        params: NotificationPublishParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see publish */
    fun publish(params: NotificationPublishParams) = publish(params, RequestOptions.none())

    /** @see publish */
    fun publish(id: String, requestOptions: RequestOptions) =
        publish(id, NotificationPublishParams.none(), requestOptions)

    /**
     * Replaces all Elemental content in a template, overwriting every existing element. Supported
     * for V2 templates only, not V1 blocks and channels. To edit, start from the draft's content
     * (`GET /notifications/{id}/content?version=draft`), or unpublished changes are lost.
     */
    fun putContent(
        id: String,
        params: NotificationPutContentParams,
    ): NotificationContentMutationResponse = putContent(id, params, RequestOptions.none())

    /** @see putContent */
    fun putContent(
        id: String,
        params: NotificationPutContentParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationContentMutationResponse =
        putContent(params.toBuilder().id(id).build(), requestOptions)

    /** @see putContent */
    fun putContent(params: NotificationPutContentParams): NotificationContentMutationResponse =
        putContent(params, RequestOptions.none())

    /** @see putContent */
    fun putContent(
        params: NotificationPutContentParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationContentMutationResponse

    /**
     * Replaces one Elemental element in a template, addressed by its element id. Supported for V2
     * templates only, not V1 blocks and channels.
     */
    fun putElement(
        elementId: String,
        params: NotificationPutElementParams,
    ): NotificationContentMutationResponse = putElement(elementId, params, RequestOptions.none())

    /** @see putElement */
    fun putElement(
        elementId: String,
        params: NotificationPutElementParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationContentMutationResponse =
        putElement(params.toBuilder().elementId(elementId).build(), requestOptions)

    /** @see putElement */
    fun putElement(params: NotificationPutElementParams): NotificationContentMutationResponse =
        putElement(params, RequestOptions.none())

    /** @see putElement */
    fun putElement(
        params: NotificationPutElementParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationContentMutationResponse

    /**
     * Sets locale-specific content overrides for a template. Each override must reference an
     * element that already exists in the default content.
     */
    fun putLocale(
        localeId: String,
        params: NotificationPutLocaleParams,
    ): NotificationContentMutationResponse = putLocale(localeId, params, RequestOptions.none())

    /** @see putLocale */
    fun putLocale(
        localeId: String,
        params: NotificationPutLocaleParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationContentMutationResponse =
        putLocale(params.toBuilder().localeId(localeId).build(), requestOptions)

    /** @see putLocale */
    fun putLocale(params: NotificationPutLocaleParams): NotificationContentMutationResponse =
        putLocale(params, RequestOptions.none())

    /** @see putLocale */
    fun putLocale(
        params: NotificationPutLocaleParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationContentMutationResponse

    /**
     * Replaces a notification template in full, so send every field rather than only the ones you
     * want changed. The name and tags take effect right away, on the published template too.
     * Content changes stay on the draft until you publish. To edit content, start from the draft
     * (`GET /notifications/{id}?version=draft`), not the published version, or unpublished content
     * changes are lost.
     */
    fun replace(id: String, params: NotificationReplaceParams): NotificationTemplateResponse =
        replace(id, params, RequestOptions.none())

    /** @see replace */
    fun replace(
        id: String,
        params: NotificationReplaceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationTemplateResponse = replace(params.toBuilder().id(id).build(), requestOptions)

    /** @see replace */
    fun replace(params: NotificationReplaceParams): NotificationTemplateResponse =
        replace(params, RequestOptions.none())

    /** @see replace */
    fun replace(
        params: NotificationReplaceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationTemplateResponse

    /**
     * Returns a template's content and checksum. V2 templates return Elemental elements, while V1
     * templates return blocks and channels instead.
     */
    fun retrieveContent(id: String): NotificationRetrieveContentResponse =
        retrieveContent(id, NotificationRetrieveContentParams.none())

    /** @see retrieveContent */
    fun retrieveContent(
        id: String,
        params: NotificationRetrieveContentParams = NotificationRetrieveContentParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationRetrieveContentResponse =
        retrieveContent(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieveContent */
    fun retrieveContent(
        id: String,
        params: NotificationRetrieveContentParams = NotificationRetrieveContentParams.none(),
    ): NotificationRetrieveContentResponse = retrieveContent(id, params, RequestOptions.none())

    /** @see retrieveContent */
    fun retrieveContent(
        params: NotificationRetrieveContentParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NotificationRetrieveContentResponse

    /** @see retrieveContent */
    fun retrieveContent(
        params: NotificationRetrieveContentParams
    ): NotificationRetrieveContentResponse = retrieveContent(params, RequestOptions.none())

    /** @see retrieveContent */
    fun retrieveContent(
        id: String,
        requestOptions: RequestOptions,
    ): NotificationRetrieveContentResponse =
        retrieveContent(id, NotificationRetrieveContentParams.none(), requestOptions)

    /**
     * A view of [NotificationService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): NotificationService.WithRawResponse

        /**
         * Create, update, version, publish, and localize notification templates and their content.
         */
        fun checks(): CheckService.WithRawResponse

        fun previews(): PreviewService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /notifications`, but is otherwise the same as
         * [NotificationService.create].
         */
        @MustBeClosed
        fun create(
            params: NotificationCreateParams
        ): HttpResponseFor<NotificationTemplateResponse> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: NotificationCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationTemplateResponse>

        /** @see create */
        @MustBeClosed
        fun create(
            notificationTemplateCreateRequest: NotificationTemplateCreateRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationTemplateResponse> =
            create(
                NotificationCreateParams.builder()
                    .notificationTemplateCreateRequest(notificationTemplateCreateRequest)
                    .build(),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        fun create(
            notificationTemplateCreateRequest: NotificationTemplateCreateRequest
        ): HttpResponseFor<NotificationTemplateResponse> =
            create(notificationTemplateCreateRequest, RequestOptions.none())

        /**
         * Returns a raw HTTP response for `get /notifications/{id}`, but is otherwise the same as
         * [NotificationService.retrieve].
         */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<NotificationTemplateResponse> =
            retrieve(id, NotificationRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: NotificationRetrieveParams = NotificationRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationTemplateResponse> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: NotificationRetrieveParams = NotificationRetrieveParams.none(),
        ): HttpResponseFor<NotificationTemplateResponse> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: NotificationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationTemplateResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: NotificationRetrieveParams
        ): HttpResponseFor<NotificationTemplateResponse> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NotificationTemplateResponse> =
            retrieve(id, NotificationRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /notifications`, but is otherwise the same as
         * [NotificationService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<NotificationListResponse> = list(NotificationListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: NotificationListParams = NotificationListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationListResponse>

        /** @see list */
        @MustBeClosed
        fun list(
            params: NotificationListParams = NotificationListParams.none()
        ): HttpResponseFor<NotificationListResponse> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<NotificationListResponse> =
            list(NotificationListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /notifications/{id}`, but is otherwise the same
         * as [NotificationService.archive].
         */
        @MustBeClosed
        fun archive(id: String): HttpResponse = archive(id, NotificationArchiveParams.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            id: String,
            params: NotificationArchiveParams = NotificationArchiveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = archive(params.toBuilder().id(id).build(), requestOptions)

        /** @see archive */
        @MustBeClosed
        fun archive(
            id: String,
            params: NotificationArchiveParams = NotificationArchiveParams.none(),
        ): HttpResponse = archive(id, params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            params: NotificationArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see archive */
        @MustBeClosed
        fun archive(params: NotificationArchiveParams): HttpResponse =
            archive(params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(id: String, requestOptions: RequestOptions): HttpResponse =
            archive(id, NotificationArchiveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /notifications/{id}/metrics`, but is otherwise the
         * same as [NotificationService.getMetrics].
         */
        @MustBeClosed
        fun getMetrics(id: String): HttpResponseFor<NotificationMetricsResponse> =
            getMetrics(id, NotificationGetMetricsParams.none())

        /** @see getMetrics */
        @MustBeClosed
        fun getMetrics(
            id: String,
            params: NotificationGetMetricsParams = NotificationGetMetricsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationMetricsResponse> =
            getMetrics(params.toBuilder().id(id).build(), requestOptions)

        /** @see getMetrics */
        @MustBeClosed
        fun getMetrics(
            id: String,
            params: NotificationGetMetricsParams = NotificationGetMetricsParams.none(),
        ): HttpResponseFor<NotificationMetricsResponse> =
            getMetrics(id, params, RequestOptions.none())

        /** @see getMetrics */
        @MustBeClosed
        fun getMetrics(
            params: NotificationGetMetricsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationMetricsResponse>

        /** @see getMetrics */
        @MustBeClosed
        fun getMetrics(
            params: NotificationGetMetricsParams
        ): HttpResponseFor<NotificationMetricsResponse> = getMetrics(params, RequestOptions.none())

        /** @see getMetrics */
        @MustBeClosed
        fun getMetrics(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NotificationMetricsResponse> =
            getMetrics(id, NotificationGetMetricsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /notifications/{id}/versions`, but is otherwise the
         * same as [NotificationService.listVersions].
         */
        @MustBeClosed
        fun listVersions(id: String): HttpResponseFor<NotificationTemplateVersionListResponse> =
            listVersions(id, NotificationListVersionsParams.none())

        /** @see listVersions */
        @MustBeClosed
        fun listVersions(
            id: String,
            params: NotificationListVersionsParams = NotificationListVersionsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationTemplateVersionListResponse> =
            listVersions(params.toBuilder().id(id).build(), requestOptions)

        /** @see listVersions */
        @MustBeClosed
        fun listVersions(
            id: String,
            params: NotificationListVersionsParams = NotificationListVersionsParams.none(),
        ): HttpResponseFor<NotificationTemplateVersionListResponse> =
            listVersions(id, params, RequestOptions.none())

        /** @see listVersions */
        @MustBeClosed
        fun listVersions(
            params: NotificationListVersionsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationTemplateVersionListResponse>

        /** @see listVersions */
        @MustBeClosed
        fun listVersions(
            params: NotificationListVersionsParams
        ): HttpResponseFor<NotificationTemplateVersionListResponse> =
            listVersions(params, RequestOptions.none())

        /** @see listVersions */
        @MustBeClosed
        fun listVersions(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NotificationTemplateVersionListResponse> =
            listVersions(id, NotificationListVersionsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /notifications/{id}/publish`, but is otherwise the
         * same as [NotificationService.publish].
         */
        @MustBeClosed
        fun publish(id: String): HttpResponse = publish(id, NotificationPublishParams.none())

        /** @see publish */
        @MustBeClosed
        fun publish(
            id: String,
            params: NotificationPublishParams = NotificationPublishParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = publish(params.toBuilder().id(id).build(), requestOptions)

        /** @see publish */
        @MustBeClosed
        fun publish(
            id: String,
            params: NotificationPublishParams = NotificationPublishParams.none(),
        ): HttpResponse = publish(id, params, RequestOptions.none())

        /** @see publish */
        @MustBeClosed
        fun publish(
            params: NotificationPublishParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see publish */
        @MustBeClosed
        fun publish(params: NotificationPublishParams): HttpResponse =
            publish(params, RequestOptions.none())

        /** @see publish */
        @MustBeClosed
        fun publish(id: String, requestOptions: RequestOptions): HttpResponse =
            publish(id, NotificationPublishParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /notifications/{id}/content`, but is otherwise the
         * same as [NotificationService.putContent].
         */
        @MustBeClosed
        fun putContent(
            id: String,
            params: NotificationPutContentParams,
        ): HttpResponseFor<NotificationContentMutationResponse> =
            putContent(id, params, RequestOptions.none())

        /** @see putContent */
        @MustBeClosed
        fun putContent(
            id: String,
            params: NotificationPutContentParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationContentMutationResponse> =
            putContent(params.toBuilder().id(id).build(), requestOptions)

        /** @see putContent */
        @MustBeClosed
        fun putContent(
            params: NotificationPutContentParams
        ): HttpResponseFor<NotificationContentMutationResponse> =
            putContent(params, RequestOptions.none())

        /** @see putContent */
        @MustBeClosed
        fun putContent(
            params: NotificationPutContentParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationContentMutationResponse>

        /**
         * Returns a raw HTTP response for `put /notifications/{id}/elements/{elementId}`, but is
         * otherwise the same as [NotificationService.putElement].
         */
        @MustBeClosed
        fun putElement(
            elementId: String,
            params: NotificationPutElementParams,
        ): HttpResponseFor<NotificationContentMutationResponse> =
            putElement(elementId, params, RequestOptions.none())

        /** @see putElement */
        @MustBeClosed
        fun putElement(
            elementId: String,
            params: NotificationPutElementParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationContentMutationResponse> =
            putElement(params.toBuilder().elementId(elementId).build(), requestOptions)

        /** @see putElement */
        @MustBeClosed
        fun putElement(
            params: NotificationPutElementParams
        ): HttpResponseFor<NotificationContentMutationResponse> =
            putElement(params, RequestOptions.none())

        /** @see putElement */
        @MustBeClosed
        fun putElement(
            params: NotificationPutElementParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationContentMutationResponse>

        /**
         * Returns a raw HTTP response for `put /notifications/{id}/locales/{localeId}`, but is
         * otherwise the same as [NotificationService.putLocale].
         */
        @MustBeClosed
        fun putLocale(
            localeId: String,
            params: NotificationPutLocaleParams,
        ): HttpResponseFor<NotificationContentMutationResponse> =
            putLocale(localeId, params, RequestOptions.none())

        /** @see putLocale */
        @MustBeClosed
        fun putLocale(
            localeId: String,
            params: NotificationPutLocaleParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationContentMutationResponse> =
            putLocale(params.toBuilder().localeId(localeId).build(), requestOptions)

        /** @see putLocale */
        @MustBeClosed
        fun putLocale(
            params: NotificationPutLocaleParams
        ): HttpResponseFor<NotificationContentMutationResponse> =
            putLocale(params, RequestOptions.none())

        /** @see putLocale */
        @MustBeClosed
        fun putLocale(
            params: NotificationPutLocaleParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationContentMutationResponse>

        /**
         * Returns a raw HTTP response for `put /notifications/{id}`, but is otherwise the same as
         * [NotificationService.replace].
         */
        @MustBeClosed
        fun replace(
            id: String,
            params: NotificationReplaceParams,
        ): HttpResponseFor<NotificationTemplateResponse> =
            replace(id, params, RequestOptions.none())

        /** @see replace */
        @MustBeClosed
        fun replace(
            id: String,
            params: NotificationReplaceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationTemplateResponse> =
            replace(params.toBuilder().id(id).build(), requestOptions)

        /** @see replace */
        @MustBeClosed
        fun replace(
            params: NotificationReplaceParams
        ): HttpResponseFor<NotificationTemplateResponse> = replace(params, RequestOptions.none())

        /** @see replace */
        @MustBeClosed
        fun replace(
            params: NotificationReplaceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationTemplateResponse>

        /**
         * Returns a raw HTTP response for `get /notifications/{id}/content`, but is otherwise the
         * same as [NotificationService.retrieveContent].
         */
        @MustBeClosed
        fun retrieveContent(id: String): HttpResponseFor<NotificationRetrieveContentResponse> =
            retrieveContent(id, NotificationRetrieveContentParams.none())

        /** @see retrieveContent */
        @MustBeClosed
        fun retrieveContent(
            id: String,
            params: NotificationRetrieveContentParams = NotificationRetrieveContentParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationRetrieveContentResponse> =
            retrieveContent(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieveContent */
        @MustBeClosed
        fun retrieveContent(
            id: String,
            params: NotificationRetrieveContentParams = NotificationRetrieveContentParams.none(),
        ): HttpResponseFor<NotificationRetrieveContentResponse> =
            retrieveContent(id, params, RequestOptions.none())

        /** @see retrieveContent */
        @MustBeClosed
        fun retrieveContent(
            params: NotificationRetrieveContentParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NotificationRetrieveContentResponse>

        /** @see retrieveContent */
        @MustBeClosed
        fun retrieveContent(
            params: NotificationRetrieveContentParams
        ): HttpResponseFor<NotificationRetrieveContentResponse> =
            retrieveContent(params, RequestOptions.none())

        /** @see retrieveContent */
        @MustBeClosed
        fun retrieveContent(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NotificationRetrieveContentResponse> =
            retrieveContent(id, NotificationRetrieveContentParams.none(), requestOptions)
    }
}
