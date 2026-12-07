// File generated from our OpenAPI spec by Stainless.

package com.courier.services.async

import com.courier.core.ClientOptions
import com.courier.core.RequestOptions
import com.courier.core.http.HttpResponse
import com.courier.core.http.HttpResponseFor
import com.courier.models.translations.TranslationRetrieveParams
import com.courier.models.translations.TranslationUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Store and retrieve the translation strings Courier uses to render localized template content. */
interface TranslationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TranslationServiceAsync

    /**
     * Returns the translation strings stored for one domain and locale, for use in localized
     * notification content.
     */
    fun retrieve(locale: String, params: TranslationRetrieveParams): CompletableFuture<String> =
        retrieve(locale, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        locale: String,
        params: TranslationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<String> =
        retrieve(params.toBuilder().locale(locale).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: TranslationRetrieveParams): CompletableFuture<String> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: TranslationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<String>

    /**
     * Uploads the translation strings for one domain and locale. Courier uses them to render
     * localized content for recipients in that locale.
     *
     * This replaces the whole `.po` file for the locale: any string left out of the body is
     * removed. To add or change one string, retrieve the current file first and send it back with
     * your change.
     */
    fun update(locale: String, params: TranslationUpdateParams): CompletableFuture<Void?> =
        update(locale, params, RequestOptions.none())

    /** @see update */
    fun update(
        locale: String,
        params: TranslationUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = update(params.toBuilder().locale(locale).build(), requestOptions)

    /** @see update */
    fun update(params: TranslationUpdateParams): CompletableFuture<Void?> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: TranslationUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * A view of [TranslationServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TranslationServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /translations/{domain}/{locale}`, but is otherwise
         * the same as [TranslationServiceAsync.retrieve].
         */
        fun retrieve(
            locale: String,
            params: TranslationRetrieveParams,
        ): CompletableFuture<HttpResponseFor<String>> =
            retrieve(locale, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            locale: String,
            params: TranslationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<String>> =
            retrieve(params.toBuilder().locale(locale).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: TranslationRetrieveParams
        ): CompletableFuture<HttpResponseFor<String>> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: TranslationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<String>>

        /**
         * Returns a raw HTTP response for `put /translations/{domain}/{locale}`, but is otherwise
         * the same as [TranslationServiceAsync.update].
         */
        fun update(
            locale: String,
            params: TranslationUpdateParams,
        ): CompletableFuture<HttpResponse> = update(locale, params, RequestOptions.none())

        /** @see update */
        fun update(
            locale: String,
            params: TranslationUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            update(params.toBuilder().locale(locale).build(), requestOptions)

        /** @see update */
        fun update(params: TranslationUpdateParams): CompletableFuture<HttpResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: TranslationUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>
    }
}
