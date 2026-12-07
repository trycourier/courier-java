// File generated from our OpenAPI spec by Stainless.

package com.courier.services.async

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
import com.courier.services.async.lists.SubscriptionServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Manage static groups of users that you subscribe explicitly, and send to them by list id or list
 * pattern.
 */
interface ListServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ListServiceAsync

    /**
     * Manage static groups of users that you subscribe explicitly, and send to them by list id or
     * list pattern.
     */
    fun subscriptions(): SubscriptionServiceAsync

    /**
     * Returns one list by id with its name and created and updated timestamps. Fetch its
     * subscribers separately with the subscriptions endpoint.
     */
    fun retrieve(listId: String): CompletableFuture<SubscriptionList> =
        retrieve(listId, ListRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        listId: String,
        params: ListRetrieveParams = ListRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionList> =
        retrieve(params.toBuilder().listId(listId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        listId: String,
        params: ListRetrieveParams = ListRetrieveParams.none(),
    ): CompletableFuture<SubscriptionList> = retrieve(listId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ListRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionList>

    /** @see retrieve */
    fun retrieve(params: ListRetrieveParams): CompletableFuture<SubscriptionList> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        listId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SubscriptionList> =
        retrieve(listId, ListRetrieveParams.none(), requestOptions)

    /**
     * Creates or replaces a list from a name and preferences. Subscribers are managed through the
     * separate subscriptions endpoints.
     *
     * This replaces the list's name and preferences: a field left out of the body is cleared. To
     * change one field, retrieve the list first and send it back with your change.
     */
    fun update(listId: String, params: ListUpdateParams): CompletableFuture<Void?> =
        update(listId, params, RequestOptions.none())

    /** @see update */
    fun update(
        listId: String,
        params: ListUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = update(params.toBuilder().listId(listId).build(), requestOptions)

    /** @see update */
    fun update(params: ListUpdateParams): CompletableFuture<Void?> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ListUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * Returns the workspace's lists, filterable by a pattern to fetch a subset such as every
     * regional list. Paged by cursor.
     */
    fun list(): CompletableFuture<ListListResponse> = list(ListListParams.none())

    /** @see list */
    fun list(
        params: ListListParams = ListListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ListListResponse>

    /** @see list */
    fun list(params: ListListParams = ListListParams.none()): CompletableFuture<ListListResponse> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ListListResponse> =
        list(ListListParams.none(), requestOptions)

    /**
     * Deletes a list, halting sends that target it. A previously deleted list can be brought back
     * with the companion restore endpoint.
     */
    fun delete(listId: String): CompletableFuture<Void?> = delete(listId, ListDeleteParams.none())

    /** @see delete */
    fun delete(
        listId: String,
        params: ListDeleteParams = ListDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = delete(params.toBuilder().listId(listId).build(), requestOptions)

    /** @see delete */
    fun delete(
        listId: String,
        params: ListDeleteParams = ListDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(listId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ListDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: ListDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(listId: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(listId, ListDeleteParams.none(), requestOptions)

    /**
     * Restores a previously deleted list along with its subscribers, so a list removed by mistake
     * can be brought back rather than rebuilt.
     */
    fun restore(listId: String, params: ListRestoreParams): CompletableFuture<Void?> =
        restore(listId, params, RequestOptions.none())

    /** @see restore */
    fun restore(
        listId: String,
        params: ListRestoreParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = restore(params.toBuilder().listId(listId).build(), requestOptions)

    /** @see restore */
    fun restore(params: ListRestoreParams): CompletableFuture<Void?> =
        restore(params, RequestOptions.none())

    /** @see restore */
    fun restore(
        params: ListRestoreParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** A view of [ListServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ListServiceAsync.WithRawResponse

        /**
         * Manage static groups of users that you subscribe explicitly, and send to them by list id
         * or list pattern.
         */
        fun subscriptions(): SubscriptionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /lists/{list_id}`, but is otherwise the same as
         * [ListServiceAsync.retrieve].
         */
        fun retrieve(listId: String): CompletableFuture<HttpResponseFor<SubscriptionList>> =
            retrieve(listId, ListRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            listId: String,
            params: ListRetrieveParams = ListRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionList>> =
            retrieve(params.toBuilder().listId(listId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            listId: String,
            params: ListRetrieveParams = ListRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionList>> =
            retrieve(listId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ListRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionList>>

        /** @see retrieve */
        fun retrieve(
            params: ListRetrieveParams
        ): CompletableFuture<HttpResponseFor<SubscriptionList>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            listId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SubscriptionList>> =
            retrieve(listId, ListRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /lists/{list_id}`, but is otherwise the same as
         * [ListServiceAsync.update].
         */
        fun update(listId: String, params: ListUpdateParams): CompletableFuture<HttpResponse> =
            update(listId, params, RequestOptions.none())

        /** @see update */
        fun update(
            listId: String,
            params: ListUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            update(params.toBuilder().listId(listId).build(), requestOptions)

        /** @see update */
        fun update(params: ListUpdateParams): CompletableFuture<HttpResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: ListUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `get /lists`, but is otherwise the same as
         * [ListServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ListListResponse>> =
            list(ListListParams.none())

        /** @see list */
        fun list(
            params: ListListParams = ListListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ListListResponse>>

        /** @see list */
        fun list(
            params: ListListParams = ListListParams.none()
        ): CompletableFuture<HttpResponseFor<ListListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ListListResponse>> =
            list(ListListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /lists/{list_id}`, but is otherwise the same as
         * [ListServiceAsync.delete].
         */
        fun delete(listId: String): CompletableFuture<HttpResponse> =
            delete(listId, ListDeleteParams.none())

        /** @see delete */
        fun delete(
            listId: String,
            params: ListDeleteParams = ListDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().listId(listId).build(), requestOptions)

        /** @see delete */
        fun delete(
            listId: String,
            params: ListDeleteParams = ListDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(listId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ListDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: ListDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            listId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> = delete(listId, ListDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /lists/{list_id}/restore`, but is otherwise the same
         * as [ListServiceAsync.restore].
         */
        fun restore(listId: String, params: ListRestoreParams): CompletableFuture<HttpResponse> =
            restore(listId, params, RequestOptions.none())

        /** @see restore */
        fun restore(
            listId: String,
            params: ListRestoreParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            restore(params.toBuilder().listId(listId).build(), requestOptions)

        /** @see restore */
        fun restore(params: ListRestoreParams): CompletableFuture<HttpResponse> =
            restore(params, RequestOptions.none())

        /** @see restore */
        fun restore(
            params: ListRestoreParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>
    }
}
