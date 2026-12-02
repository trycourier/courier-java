// File generated from our OpenAPI spec by Stainless.

package com.courier.services.async.journeys

import com.courier.core.ClientOptions
import com.courier.core.RequestOptions
import com.courier.core.http.HttpResponse
import com.courier.core.http.HttpResponseFor
import com.courier.models.journeys.JourneyTemplateGetResponse
import com.courier.models.journeys.JourneyTemplateListResponse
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
import com.courier.models.notifications.NotificationContentGetResponse
import com.courier.models.notifications.NotificationContentMutationResponse
import com.courier.models.notifications.NotificationTemplateVersionListResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Build, version, publish, invoke, and cancel multi-step notification workflows, along with the
 * templates scoped to them.
 */
interface TemplateServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TemplateServiceAsync

    /**
     * Create a notification template scoped to this journey. Defaults to `DRAFT` state; pass
     * `state: "PUBLISHED"` to publish on create.
     *
     * The content tree must contain exactly one channel block whose `channel` matches the `channel`
     * on the request — a journey-scoped template carries a single channel. Top-level elements, or a
     * block for a different channel, return `400`. The template designer renders only the channel
     * block matching the tab it draws, so content stored without one cannot be opened. An empty
     * `elements` array is accepted.
     */
    fun create(
        templateId: String,
        params: TemplateCreateParams,
    ): CompletableFuture<JourneyTemplateGetResponse> =
        create(templateId, params, RequestOptions.none())

    /** @see create */
    fun create(
        templateId: String,
        params: TemplateCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JourneyTemplateGetResponse> =
        create(params.toBuilder().templateId(templateId).build(), requestOptions)

    /** @see create */
    fun create(params: TemplateCreateParams): CompletableFuture<JourneyTemplateGetResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: TemplateCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JourneyTemplateGetResponse>

    /**
     * Returns a journey's own notification template with its name, brand, subscription topic, and
     * content. Defaults to the published version. Pass `version: draft` for a template that was
     * never published.
     */
    fun retrieve(
        notificationId: String,
        params: TemplateRetrieveParams,
    ): CompletableFuture<JourneyTemplateGetResponse> =
        retrieve(notificationId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        notificationId: String,
        params: TemplateRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JourneyTemplateGetResponse> =
        retrieve(params.toBuilder().notificationId(notificationId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: TemplateRetrieveParams): CompletableFuture<JourneyTemplateGetResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: TemplateRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JourneyTemplateGetResponse>

    /**
     * List notification templates scoped to this journey. Journey-scoped notification templates can
     * only be referenced from `send` nodes within the same journey.
     */
    fun list(templateId: String): CompletableFuture<JourneyTemplateListResponse> =
        list(templateId, TemplateListParams.none())

    /** @see list */
    fun list(
        templateId: String,
        params: TemplateListParams = TemplateListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JourneyTemplateListResponse> =
        list(params.toBuilder().templateId(templateId).build(), requestOptions)

    /** @see list */
    fun list(
        templateId: String,
        params: TemplateListParams = TemplateListParams.none(),
    ): CompletableFuture<JourneyTemplateListResponse> =
        list(templateId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: TemplateListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JourneyTemplateListResponse>

    /** @see list */
    fun list(params: TemplateListParams): CompletableFuture<JourneyTemplateListResponse> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        templateId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<JourneyTemplateListResponse> =
        list(templateId, TemplateListParams.none(), requestOptions)

    /**
     * Archives one journey's notification template, preventing further sends. Detach any send node
     * referencing it beforehand.
     */
    fun archive(notificationId: String, params: TemplateArchiveParams): CompletableFuture<Void?> =
        archive(notificationId, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        notificationId: String,
        params: TemplateArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        archive(params.toBuilder().notificationId(notificationId).build(), requestOptions)

    /** @see archive */
    fun archive(params: TemplateArchiveParams): CompletableFuture<Void?> =
        archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: TemplateArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * Lists the published versions of a template that belongs to a journey, most recent first.
     * Paged by cursor.
     */
    fun listVersions(
        notificationId: String,
        params: TemplateListVersionsParams,
    ): CompletableFuture<NotificationTemplateVersionListResponse> =
        listVersions(notificationId, params, RequestOptions.none())

    /** @see listVersions */
    fun listVersions(
        notificationId: String,
        params: TemplateListVersionsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NotificationTemplateVersionListResponse> =
        listVersions(params.toBuilder().notificationId(notificationId).build(), requestOptions)

    /** @see listVersions */
    fun listVersions(
        params: TemplateListVersionsParams
    ): CompletableFuture<NotificationTemplateVersionListResponse> =
        listVersions(params, RequestOptions.none())

    /** @see listVersions */
    fun listVersions(
        params: TemplateListVersionsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NotificationTemplateVersionListResponse>

    /**
     * Publishes a journey-scoped template's draft as a new version. Pass a version instead to roll
     * back the template to an earlier publish.
     */
    fun publish(notificationId: String, params: TemplatePublishParams): CompletableFuture<Void?> =
        publish(notificationId, params, RequestOptions.none())

    /** @see publish */
    fun publish(
        notificationId: String,
        params: TemplatePublishParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        publish(params.toBuilder().notificationId(notificationId).build(), requestOptions)

    /** @see publish */
    fun publish(params: TemplatePublishParams): CompletableFuture<Void?> =
        publish(params, RequestOptions.none())

    /** @see publish */
    fun publish(
        params: TemplatePublishParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * Replace the elemental content of a journey-scoped notification template. Overwrites all
     * elements in the template draft with the provided content.
     */
    fun putContent(
        notificationId: String,
        params: TemplatePutContentParams,
    ): CompletableFuture<NotificationContentMutationResponse> =
        putContent(notificationId, params, RequestOptions.none())

    /** @see putContent */
    fun putContent(
        notificationId: String,
        params: TemplatePutContentParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NotificationContentMutationResponse> =
        putContent(params.toBuilder().notificationId(notificationId).build(), requestOptions)

    /** @see putContent */
    fun putContent(
        params: TemplatePutContentParams
    ): CompletableFuture<NotificationContentMutationResponse> =
        putContent(params, RequestOptions.none())

    /** @see putContent */
    fun putContent(
        params: TemplatePutContentParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NotificationContentMutationResponse>

    /**
     * Set locale-specific content overrides for a journey-scoped notification template. Each
     * element override must reference an existing element by ID.
     */
    fun putLocale(
        localeId: String,
        params: TemplatePutLocaleParams,
    ): CompletableFuture<NotificationContentMutationResponse> =
        putLocale(localeId, params, RequestOptions.none())

    /** @see putLocale */
    fun putLocale(
        localeId: String,
        params: TemplatePutLocaleParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NotificationContentMutationResponse> =
        putLocale(params.toBuilder().localeId(localeId).build(), requestOptions)

    /** @see putLocale */
    fun putLocale(
        params: TemplatePutLocaleParams
    ): CompletableFuture<NotificationContentMutationResponse> =
        putLocale(params, RequestOptions.none())

    /** @see putLocale */
    fun putLocale(
        params: TemplatePutLocaleParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NotificationContentMutationResponse>

    /**
     * Replaces the draft content of one journey's notification template. Publish it before send
     * nodes referencing it render the change.
     */
    fun replace(
        notificationId: String,
        params: TemplateReplaceParams,
    ): CompletableFuture<JourneyTemplateGetResponse> =
        replace(notificationId, params, RequestOptions.none())

    /** @see replace */
    fun replace(
        notificationId: String,
        params: TemplateReplaceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JourneyTemplateGetResponse> =
        replace(params.toBuilder().notificationId(notificationId).build(), requestOptions)

    /** @see replace */
    fun replace(params: TemplateReplaceParams): CompletableFuture<JourneyTemplateGetResponse> =
        replace(params, RequestOptions.none())

    /** @see replace */
    fun replace(
        params: TemplateReplaceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JourneyTemplateGetResponse>

    /**
     * Returns the Elemental elements and version of a journey-scoped template's content. Compare
     * versions to see what changed between publishes.
     */
    fun retrieveContent(
        notificationId: String,
        params: TemplateRetrieveContentParams,
    ): CompletableFuture<NotificationContentGetResponse> =
        retrieveContent(notificationId, params, RequestOptions.none())

    /** @see retrieveContent */
    fun retrieveContent(
        notificationId: String,
        params: TemplateRetrieveContentParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NotificationContentGetResponse> =
        retrieveContent(params.toBuilder().notificationId(notificationId).build(), requestOptions)

    /** @see retrieveContent */
    fun retrieveContent(
        params: TemplateRetrieveContentParams
    ): CompletableFuture<NotificationContentGetResponse> =
        retrieveContent(params, RequestOptions.none())

    /** @see retrieveContent */
    fun retrieveContent(
        params: TemplateRetrieveContentParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NotificationContentGetResponse>

    /**
     * A view of [TemplateServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TemplateServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /journeys/{templateId}/templates`, but is otherwise
         * the same as [TemplateServiceAsync.create].
         */
        fun create(
            templateId: String,
            params: TemplateCreateParams,
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>> =
            create(templateId, params, RequestOptions.none())

        /** @see create */
        fun create(
            templateId: String,
            params: TemplateCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>> =
            create(params.toBuilder().templateId(templateId).build(), requestOptions)

        /** @see create */
        fun create(
            params: TemplateCreateParams
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: TemplateCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>>

        /**
         * Returns a raw HTTP response for `get /journeys/{templateId}/templates/{notificationId}`,
         * but is otherwise the same as [TemplateServiceAsync.retrieve].
         */
        fun retrieve(
            notificationId: String,
            params: TemplateRetrieveParams,
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>> =
            retrieve(notificationId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            notificationId: String,
            params: TemplateRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>> =
            retrieve(params.toBuilder().notificationId(notificationId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: TemplateRetrieveParams
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: TemplateRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>>

        /**
         * Returns a raw HTTP response for `get /journeys/{templateId}/templates`, but is otherwise
         * the same as [TemplateServiceAsync.list].
         */
        fun list(
            templateId: String
        ): CompletableFuture<HttpResponseFor<JourneyTemplateListResponse>> =
            list(templateId, TemplateListParams.none())

        /** @see list */
        fun list(
            templateId: String,
            params: TemplateListParams = TemplateListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JourneyTemplateListResponse>> =
            list(params.toBuilder().templateId(templateId).build(), requestOptions)

        /** @see list */
        fun list(
            templateId: String,
            params: TemplateListParams = TemplateListParams.none(),
        ): CompletableFuture<HttpResponseFor<JourneyTemplateListResponse>> =
            list(templateId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: TemplateListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JourneyTemplateListResponse>>

        /** @see list */
        fun list(
            params: TemplateListParams
        ): CompletableFuture<HttpResponseFor<JourneyTemplateListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            templateId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<JourneyTemplateListResponse>> =
            list(templateId, TemplateListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /journeys/{templateId}/templates/{notificationId}`, but is otherwise the same as
         * [TemplateServiceAsync.archive].
         */
        fun archive(
            notificationId: String,
            params: TemplateArchiveParams,
        ): CompletableFuture<HttpResponse> = archive(notificationId, params, RequestOptions.none())

        /** @see archive */
        fun archive(
            notificationId: String,
            params: TemplateArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            archive(params.toBuilder().notificationId(notificationId).build(), requestOptions)

        /** @see archive */
        fun archive(params: TemplateArchiveParams): CompletableFuture<HttpResponse> =
            archive(params, RequestOptions.none())

        /** @see archive */
        fun archive(
            params: TemplateArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `get
         * /journeys/{templateId}/templates/{notificationId}/versions`, but is otherwise the same as
         * [TemplateServiceAsync.listVersions].
         */
        fun listVersions(
            notificationId: String,
            params: TemplateListVersionsParams,
        ): CompletableFuture<HttpResponseFor<NotificationTemplateVersionListResponse>> =
            listVersions(notificationId, params, RequestOptions.none())

        /** @see listVersions */
        fun listVersions(
            notificationId: String,
            params: TemplateListVersionsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NotificationTemplateVersionListResponse>> =
            listVersions(params.toBuilder().notificationId(notificationId).build(), requestOptions)

        /** @see listVersions */
        fun listVersions(
            params: TemplateListVersionsParams
        ): CompletableFuture<HttpResponseFor<NotificationTemplateVersionListResponse>> =
            listVersions(params, RequestOptions.none())

        /** @see listVersions */
        fun listVersions(
            params: TemplateListVersionsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NotificationTemplateVersionListResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /journeys/{templateId}/templates/{notificationId}/publish`, but is otherwise the same as
         * [TemplateServiceAsync.publish].
         */
        fun publish(
            notificationId: String,
            params: TemplatePublishParams,
        ): CompletableFuture<HttpResponse> = publish(notificationId, params, RequestOptions.none())

        /** @see publish */
        fun publish(
            notificationId: String,
            params: TemplatePublishParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            publish(params.toBuilder().notificationId(notificationId).build(), requestOptions)

        /** @see publish */
        fun publish(params: TemplatePublishParams): CompletableFuture<HttpResponse> =
            publish(params, RequestOptions.none())

        /** @see publish */
        fun publish(
            params: TemplatePublishParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `put
         * /journeys/{templateId}/templates/{notificationId}/content`, but is otherwise the same as
         * [TemplateServiceAsync.putContent].
         */
        fun putContent(
            notificationId: String,
            params: TemplatePutContentParams,
        ): CompletableFuture<HttpResponseFor<NotificationContentMutationResponse>> =
            putContent(notificationId, params, RequestOptions.none())

        /** @see putContent */
        fun putContent(
            notificationId: String,
            params: TemplatePutContentParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NotificationContentMutationResponse>> =
            putContent(params.toBuilder().notificationId(notificationId).build(), requestOptions)

        /** @see putContent */
        fun putContent(
            params: TemplatePutContentParams
        ): CompletableFuture<HttpResponseFor<NotificationContentMutationResponse>> =
            putContent(params, RequestOptions.none())

        /** @see putContent */
        fun putContent(
            params: TemplatePutContentParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NotificationContentMutationResponse>>

        /**
         * Returns a raw HTTP response for `put
         * /journeys/{templateId}/templates/{notificationId}/locales/{localeId}`, but is otherwise
         * the same as [TemplateServiceAsync.putLocale].
         */
        fun putLocale(
            localeId: String,
            params: TemplatePutLocaleParams,
        ): CompletableFuture<HttpResponseFor<NotificationContentMutationResponse>> =
            putLocale(localeId, params, RequestOptions.none())

        /** @see putLocale */
        fun putLocale(
            localeId: String,
            params: TemplatePutLocaleParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NotificationContentMutationResponse>> =
            putLocale(params.toBuilder().localeId(localeId).build(), requestOptions)

        /** @see putLocale */
        fun putLocale(
            params: TemplatePutLocaleParams
        ): CompletableFuture<HttpResponseFor<NotificationContentMutationResponse>> =
            putLocale(params, RequestOptions.none())

        /** @see putLocale */
        fun putLocale(
            params: TemplatePutLocaleParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NotificationContentMutationResponse>>

        /**
         * Returns a raw HTTP response for `put /journeys/{templateId}/templates/{notificationId}`,
         * but is otherwise the same as [TemplateServiceAsync.replace].
         */
        fun replace(
            notificationId: String,
            params: TemplateReplaceParams,
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>> =
            replace(notificationId, params, RequestOptions.none())

        /** @see replace */
        fun replace(
            notificationId: String,
            params: TemplateReplaceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>> =
            replace(params.toBuilder().notificationId(notificationId).build(), requestOptions)

        /** @see replace */
        fun replace(
            params: TemplateReplaceParams
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>> =
            replace(params, RequestOptions.none())

        /** @see replace */
        fun replace(
            params: TemplateReplaceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JourneyTemplateGetResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /journeys/{templateId}/templates/{notificationId}/content`, but is otherwise the same as
         * [TemplateServiceAsync.retrieveContent].
         */
        fun retrieveContent(
            notificationId: String,
            params: TemplateRetrieveContentParams,
        ): CompletableFuture<HttpResponseFor<NotificationContentGetResponse>> =
            retrieveContent(notificationId, params, RequestOptions.none())

        /** @see retrieveContent */
        fun retrieveContent(
            notificationId: String,
            params: TemplateRetrieveContentParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NotificationContentGetResponse>> =
            retrieveContent(
                params.toBuilder().notificationId(notificationId).build(),
                requestOptions,
            )

        /** @see retrieveContent */
        fun retrieveContent(
            params: TemplateRetrieveContentParams
        ): CompletableFuture<HttpResponseFor<NotificationContentGetResponse>> =
            retrieveContent(params, RequestOptions.none())

        /** @see retrieveContent */
        fun retrieveContent(
            params: TemplateRetrieveContentParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NotificationContentGetResponse>>
    }
}
