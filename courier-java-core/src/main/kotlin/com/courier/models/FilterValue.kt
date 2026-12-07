// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.BaseDeserializer
import com.courier.core.BaseSerializer
import com.courier.core.JsonValue
import com.courier.core.allMaxBy
import com.courier.core.getOrThrow
import com.courier.errors.CourierInvalidDataException
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Objects
import java.util.Optional

/**
 * The value to compare against: a string, number or boolean. Send numbers and booleans as JSON
 * numbers and booleans, because `EQ` compares types too, so `"true"` doesn't match `true`. Required
 * for single filter conditions, not used for nested filter groups.
 */
@JsonDeserialize(using = FilterValue.Deserializer::class)
@JsonSerialize(using = FilterValue.Serializer::class)
class FilterValue
private constructor(
    private val string: String? = null,
    private val number: Double? = null,
    private val bool: Boolean? = null,
    private val _json: JsonValue? = null,
) {

    fun string(): Optional<String> = Optional.ofNullable(string)

    fun number(): Optional<Double> = Optional.ofNullable(number)

    fun bool(): Optional<Boolean> = Optional.ofNullable(bool)

    fun isString(): Boolean = string != null

    fun isNumber(): Boolean = number != null

    fun isBool(): Boolean = bool != null

    fun asString(): String = string.getOrThrow("string")

    fun asNumber(): Double = number.getOrThrow("number")

    fun asBool(): Boolean = bool.getOrThrow("bool")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.courier.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = filterValue.accept(new FilterValue.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitString(String string) {
     *         return Optional.of(string.toString());
     *     }
     *
     *     // ...
     *
     *     @Override
     *     public Optional<String> unknown(JsonValue json) {
     *         // Or inspect the `json`.
     *         return Optional.empty();
     *     }
     * });
     * ```
     *
     * @throws CourierInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            string != null -> visitor.visitString(string)
            number != null -> visitor.visitNumber(number)
            bool != null -> visitor.visitBool(bool)
            else -> visitor.unknown(_json)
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
    fun validate(): FilterValue = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitString(string: String) {}

                override fun visitNumber(number: Double) {}

                override fun visitBool(bool: Boolean) {}
            }
        )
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
        accept(
            object : Visitor<Int> {
                override fun visitString(string: String) = 1

                override fun visitNumber(number: Double) = 1

                override fun visitBool(bool: Boolean) = 1

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FilterValue &&
            string == other.string &&
            number == other.number &&
            bool == other.bool
    }

    override fun hashCode(): Int = Objects.hash(string, number, bool)

    override fun toString(): String =
        when {
            string != null -> "FilterValue{string=$string}"
            number != null -> "FilterValue{number=$number}"
            bool != null -> "FilterValue{bool=$bool}"
            _json != null -> "FilterValue{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid FilterValue")
        }

    companion object {

        @JvmStatic fun ofString(string: String) = FilterValue(string = string)

        @JvmStatic fun ofNumber(number: Double) = FilterValue(number = number)

        @JvmStatic fun ofBool(bool: Boolean) = FilterValue(bool = bool)
    }

    /**
     * An interface that defines how to map each variant of [FilterValue] to a value of type [T].
     */
    interface Visitor<out T> {

        fun visitString(string: String): T

        fun visitNumber(number: Double): T

        fun visitBool(bool: Boolean): T

        /**
         * Maps an unknown variant of [FilterValue] to a value of type [T].
         *
         * An instance of [FilterValue] can contain an unknown variant if it was deserialized from
         * data that doesn't match any known variant. For example, if the SDK is on an older version
         * than the API, then the API may respond with new variants that the SDK is unaware of.
         *
         * @throws CourierInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw CourierInvalidDataException("Unknown FilterValue: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<FilterValue>(FilterValue::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): FilterValue {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<String>())?.let {
                            FilterValue(string = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                            FilterValue(number = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<Boolean>())?.let {
                            FilterValue(bool = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from object).
                0 -> FilterValue(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer : BaseSerializer<FilterValue>(FilterValue::class) {

        override fun serialize(
            value: FilterValue,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.string != null -> generator.writeObject(value.string)
                value.number != null -> generator.writeObject(value.number)
                value.bool != null -> generator.writeObject(value.bool)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid FilterValue")
            }
        }
    }
}
