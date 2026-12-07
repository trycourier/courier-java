// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.ExcludeMissing
import com.courier.core.JsonField
import com.courier.core.JsonMissing
import com.courier.core.JsonValue
import com.courier.core.checkKnown
import com.courier.core.toImmutable
import com.courier.errors.CourierInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The audience's filter: a group of rules (`operator` and `filters`), or a single condition
 * (`operator`, `path` and `value`).
 */
class AudienceFilterConfig
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val filters: JsonField<List<FilterConfig>>,
    private val operator: JsonField<String>,
    private val path: JsonField<String>,
    private val value: JsonField<FilterValue>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("filters")
        @ExcludeMissing
        filters: JsonField<List<FilterConfig>> = JsonMissing.of(),
        @JsonProperty("operator") @ExcludeMissing operator: JsonField<String> = JsonMissing.of(),
        @JsonProperty("path") @ExcludeMissing path: JsonField<String> = JsonMissing.of(),
        @JsonProperty("value") @ExcludeMissing value: JsonField<FilterValue> = JsonMissing.of(),
    ) : this(filters, operator, path, value, mutableMapOf())

    /**
     * Array of filter rules (single conditions or nested groups). Used for a group.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun filters(): Optional<List<FilterConfig>> = filters.getOptional("filters")

    /**
     * For a group, the logical operator (AND/OR) combining the rules in `filters`. Required when
     * `filters` contains more than one rule. If omitted, the top-level `operator` field on the
     * request is used instead. For a single condition, a comparison operator such as `EQ` or `GT`.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun operator(): Optional<String> = operator.getOptional("operator")

    /**
     * The attribute path from the user profile to filter on. Used for a single condition.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun path(): Optional<String> = path.getOptional("path")

    /**
     * The value to compare against: a string, number or boolean. Send numbers and booleans as JSON
     * numbers and booleans, because `EQ` compares types too, so `"true"` doesn't match `true`.
     * Required for single filter conditions, not used for nested filter groups.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun value(): Optional<FilterValue> = value.getOptional("value")

    /**
     * Returns the raw JSON value of [filters].
     *
     * Unlike [filters], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("filters") @ExcludeMissing fun _filters(): JsonField<List<FilterConfig>> = filters

    /**
     * Returns the raw JSON value of [operator].
     *
     * Unlike [operator], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("operator") @ExcludeMissing fun _operator(): JsonField<String> = operator

    /**
     * Returns the raw JSON value of [path].
     *
     * Unlike [path], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("path") @ExcludeMissing fun _path(): JsonField<String> = path

    /**
     * Returns the raw JSON value of [value].
     *
     * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<FilterValue> = value

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [AudienceFilterConfig]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AudienceFilterConfig]. */
    class Builder internal constructor() {

        private var filters: JsonField<MutableList<FilterConfig>>? = null
        private var operator: JsonField<String> = JsonMissing.of()
        private var path: JsonField<String> = JsonMissing.of()
        private var value: JsonField<FilterValue> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(audienceFilterConfig: AudienceFilterConfig) = apply {
            filters = audienceFilterConfig.filters.map { it.toMutableList() }
            operator = audienceFilterConfig.operator
            path = audienceFilterConfig.path
            value = audienceFilterConfig.value
            additionalProperties = audienceFilterConfig.additionalProperties.toMutableMap()
        }

        /** Array of filter rules (single conditions or nested groups). Used for a group. */
        fun filters(filters: List<FilterConfig>) = filters(JsonField.of(filters))

        /**
         * Sets [Builder.filters] to an arbitrary JSON value.
         *
         * You should usually call [Builder.filters] with a well-typed `List<FilterConfig>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun filters(filters: JsonField<List<FilterConfig>>) = apply {
            this.filters = filters.map { it.toMutableList() }
        }

        /**
         * Adds a single [FilterConfig] to [filters].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilter(filter: FilterConfig) = apply {
            filters =
                (filters ?: JsonField.of(mutableListOf())).also {
                    checkKnown("filters", it).add(filter)
                }
        }

        /**
         * For a group, the logical operator (AND/OR) combining the rules in `filters`. Required
         * when `filters` contains more than one rule. If omitted, the top-level `operator` field on
         * the request is used instead. For a single condition, a comparison operator such as `EQ`
         * or `GT`.
         */
        fun operator(operator: String) = operator(JsonField.of(operator))

        /**
         * Sets [Builder.operator] to an arbitrary JSON value.
         *
         * You should usually call [Builder.operator] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun operator(operator: JsonField<String>) = apply { this.operator = operator }

        /** The attribute path from the user profile to filter on. Used for a single condition. */
        fun path(path: String) = path(JsonField.of(path))

        /**
         * Sets [Builder.path] to an arbitrary JSON value.
         *
         * You should usually call [Builder.path] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun path(path: JsonField<String>) = apply { this.path = path }

        /**
         * The value to compare against: a string, number or boolean. Send numbers and booleans as
         * JSON numbers and booleans, because `EQ` compares types too, so `"true"` doesn't match
         * `true`. Required for single filter conditions, not used for nested filter groups.
         */
        fun value(value: FilterValue) = value(JsonField.of(value))

        /**
         * Sets [Builder.value] to an arbitrary JSON value.
         *
         * You should usually call [Builder.value] with a well-typed [FilterValue] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun value(value: JsonField<FilterValue>) = apply { this.value = value }

        /** Alias for calling [value] with `FilterValue.ofString(string)`. */
        fun value(string: String) = value(FilterValue.ofString(string))

        /** Alias for calling [value] with `FilterValue.ofNumber(number)`. */
        fun value(number: Double) = value(FilterValue.ofNumber(number))

        /** Alias for calling [value] with `FilterValue.ofBool(bool)`. */
        fun value(bool: Boolean) = value(FilterValue.ofBool(bool))

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [AudienceFilterConfig].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): AudienceFilterConfig =
            AudienceFilterConfig(
                (filters ?: JsonMissing.of()).map { it.toImmutable() },
                operator,
                path,
                value,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws CourierInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): AudienceFilterConfig = apply {
        if (validated) {
            return@apply
        }

        filters().ifPresent { it.forEach { it.validate() } }
        operator()
        path()
        value().ifPresent { it.validate() }
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: CourierInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (filters.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (operator.asKnown().isPresent) 1 else 0) +
            (if (path.asKnown().isPresent) 1 else 0) +
            (value.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AudienceFilterConfig &&
            filters == other.filters &&
            operator == other.operator &&
            path == other.path &&
            value == other.value &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(filters, operator, path, value, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AudienceFilterConfig{filters=$filters, operator=$operator, path=$path, value=$value, additionalProperties=$additionalProperties}"
}
