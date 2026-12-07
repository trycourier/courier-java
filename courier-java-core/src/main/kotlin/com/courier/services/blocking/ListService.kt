// File generated from our OpenAPI spec by Stainless.

package com.courier.services.blocking

import com.courier.core.ClientOptions
import com.courier.core.RequestOptions
import com.courier.core.http.HttpResponse
import com.courier.core.http.HttpResponseFor
import com.courier.models.lists.ListDeleteParams
import com.courier.models.lists.ListListParams
import com.courier.models.lists.ListListResponse
import com.courier.models.lists.ListRestoreParams
import com.courier.models.lists.ListRetrieveParams
import com.courier.models.lists.ListUpdateParams
import com.courier.models.lists.SubscriptionList
import com.courier.services.blocking.lists.SubscriptionService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

/**
 * Manage static groups of users that you subscribe explicitly, and send to them by list id or list
 * pattern.
 */
interface ListService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ListService

    /**
     * Manage static groups of users that you subscribe explicitly, and send to them by list id or
     * list pattern.
     */
    fun subscriptions(): SubscriptionService

    /**
     * Returns one list by id with its name and created and updated timestamps. Fetch its
     * subscribers separately with the subscriptions endpoint.
     */
    fun retrieve(listId: String): SubscriptionList = retrieve(listId, ListRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        listId: String,
        params: ListRetrieveParams = ListRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SubscriptionList = retrieve(params.toBuilder().listId(listId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        listId: String,
        params: ListRetrieveParams = ListRetrieveParams.none(),
    ): SubscriptionList = retrieve(listId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ListRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SubscriptionList

    /** @see retrieve */
    fun retrieve(params: ListRetrieveParams): SubscriptionList =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(listId: String, requestOptions: RequestOptions): SubscriptionList =
        retrieve(listId, ListRetrieveParams.none(), requestOptions)

    /**
     * Creates or replaces a list from a name and preferences. Subscribers are managed through the
     * separate subscriptions endpoints.
     *
     * This replaces the list's name and preferences: a field left out of the body is cleared. To
     * change one field, retrieve the list first and send it back with your change.
     */
    fun update(listId: String, params: ListUpdateParams) =
        update(listId, params, RequestOptions.none())

    /** @see update */
    fun update(
        listId: String,
        params: ListUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = update(params.toBuilder().listId(listId).build(), requestOptions)

    /** @see update */
    fun update(params: ListUpdateParams) = update(params, RequestOptions.none())

    /** @see update */
    fun update(params: ListUpdateParams, requestOptions: RequestOptions = RequestOptions.none())

    /**
     * Returns the workspace's lists, filterable by a pattern to fetch a subset such as every
     * regional list. Paged by cursor.
     */
    fun list(): ListListResponse = list(ListListParams.none())

    /** @see list */
    fun list(
        params: ListListParams = ListListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ListListResponse

    /** @see list */
    fun list(params: ListListParams = ListListParams.none()): ListListResponse =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): ListListResponse =
        list(ListListParams.none(), requestOptions)

    /**
     * Deletes a list, halting sends that target it. A previously deleted list can be brought back
     * with the companion restore endpoint.
     */
    fun delete(listId: String) = delete(listId, ListDeleteParams.none())

    /** @see delete */
    fun delete(
        listId: String,
        params: ListDeleteParams = ListDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().listId(listId).build(), requestOptions)

    /** @see delete */
    fun delete(listId: String, params: ListDeleteParams = ListDeleteParams.none()) =
        delete(listId, params, RequestOptions.none())

    /** @see delete */
    fun delete(params: ListDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** @see delete */
    fun delete(params: ListDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(listId: String, requestOptions: RequestOptions) =
        delete(listId, ListDeleteParams.none(), requestOptions)

    /**
     * Restores a previously deleted list along with its subscribers, so a list removed by mistake
     * can be brought back rather than rebuilt.
     */
    fun restore(listId: String, params: ListRestoreParams) =
        restore(listId, params, RequestOptions.none())

    /** @see restore */
    fun restore(
        listId: String,
        params: ListRestoreParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = restore(params.toBuilder().listId(listId).build(), requestOptions)

    /** @see restore */
    fun restore(params: ListRestoreParams) = restore(params, RequestOptions.none())

    /** @see restore */
    fun restore(params: ListRestoreParams, requestOptions: RequestOptions = RequestOptions.none())

    /** A view of [ListService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ListService.WithRawResponse

        /**
         * Manage static groups of users that you subscribe explicitly, and send to them by list id
         * or list pattern.
         */
        fun subscriptions(): SubscriptionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /lists/{list_id}`, but is otherwise the same as
         * [ListService.retrieve].
         */
        @MustBeClosed
        fun retrieve(listId: String): HttpResponseFor<SubscriptionList> =
            retrieve(listId, ListRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            listId: String,
            params: ListRetrieveParams = ListRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SubscriptionList> =
            retrieve(params.toBuilder().listId(listId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            listId: String,
            params: ListRetrieveParams = ListRetrieveParams.none(),
        ): HttpResponseFor<SubscriptionList> = retrieve(listId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ListRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SubscriptionList>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: ListRetrieveParams): HttpResponseFor<SubscriptionList> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            listId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SubscriptionList> =
            retrieve(listId, ListRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /lists/{list_id}`, but is otherwise the same as
         * [ListService.update].
         */
        @MustBeClosed
        fun update(listId: String, params: ListUpdateParams): HttpResponse =
            update(listId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            listId: String,
            params: ListUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = update(params.toBuilder().listId(listId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: ListUpdateParams): HttpResponse = update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: ListUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /**
         * Returns a raw HTTP response for `get /lists`, but is otherwise the same as
         * [ListService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<ListListResponse> = list(ListListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ListListParams = ListListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ListListResponse>

        /** @see list */
        @MustBeClosed
        fun list(
            params: ListListParams = ListListParams.none()
        ): HttpResponseFor<ListListResponse> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ListListResponse> =
            list(ListListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /lists/{list_id}`, but is otherwise the same as
         * [ListService.delete].
         */
        @MustBeClosed
        fun delete(listId: String): HttpResponse = delete(listId, ListDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            listId: String,
            params: ListDeleteParams = ListDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().listId(listId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            listId: String,
            params: ListDeleteParams = ListDeleteParams.none(),
        ): HttpResponse = delete(listId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: ListDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: ListDeleteParams): HttpResponse = delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(listId: String, requestOptions: RequestOptions): HttpResponse =
            delete(listId, ListDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /lists/{list_id}/restore`, but is otherwise the same
         * as [ListService.restore].
         */
        @MustBeClosed
        fun restore(listId: String, params: ListRestoreParams): HttpResponse =
            restore(listId, params, RequestOptions.none())

        /** @see restore */
        @MustBeClosed
        fun restore(
            listId: String,
            params: ListRestoreParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = restore(params.toBuilder().listId(listId).build(), requestOptions)

        /** @see restore */
        @MustBeClosed
        fun restore(params: ListRestoreParams): HttpResponse =
            restore(params, RequestOptions.none())

        /** @see restore */
        @MustBeClosed
        fun restore(
            params: ListRestoreParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse
    }
}
