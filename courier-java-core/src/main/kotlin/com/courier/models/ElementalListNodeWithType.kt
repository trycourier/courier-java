// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.Enum
import com.courier.core.ExcludeMissing
import com.courier.core.JsonField
import com.courier.core.JsonMissing
import com.courier.core.JsonValue
import com.courier.core.checkKnown
import com.courier.core.checkRequired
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
 * Renders an ordered (numbered) or unordered (bulleted) list. Each child is a `list-item`. Lists
 * nest up to 5 levels deep.
 */
class ElementalListNodeWithType
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val channels: JsonField<List<String>>,
    private val if_: JsonField<String>,
    private val loop: JsonField<String>,
    private val ref: JsonField<String>,
    private val elements: JsonField<List<ElementalListItemNode>>,
    private val listType: JsonField<ElementalListNode.ListType>,
    private val fontSize: JsonField<String>,
    private val imgHref: JsonField<String>,
    private val imgSrc: JsonField<String>,
    private val lineHeight: JsonField<String>,
    private val locales: JsonField<Locales>,
    private val padding: JsonField<String>,
    private val type: JsonField<Type>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("channels")
        @ExcludeMissing
        channels: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("if") @ExcludeMissing if_: JsonField<String> = JsonMissing.of(),
        @JsonProperty("loop") @ExcludeMissing loop: JsonField<String> = JsonMissing.of(),
        @JsonProperty("ref") @ExcludeMissing ref: JsonField<String> = JsonMissing.of(),
        @JsonProperty("elements")
        @ExcludeMissing
        elements: JsonField<List<ElementalListItemNode>> = JsonMissing.of(),
        @JsonProperty("list_type")
        @ExcludeMissing
        listType: JsonField<ElementalListNode.ListType> = JsonMissing.of(),
        @JsonProperty("font_size") @ExcludeMissing fontSize: JsonField<String> = JsonMissing.of(),
        @JsonProperty("imgHref") @ExcludeMissing imgHref: JsonField<String> = JsonMissing.of(),
        @JsonProperty("imgSrc") @ExcludeMissing imgSrc: JsonField<String> = JsonMissing.of(),
        @JsonProperty("line_height")
        @ExcludeMissing
        lineHeight: JsonField<String> = JsonMissing.of(),
        @JsonProperty("locales") @ExcludeMissing locales: JsonField<Locales> = JsonMissing.of(),
        @JsonProperty("padding") @ExcludeMissing padding: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
    ) : this(
        channels,
        if_,
        loop,
        ref,
        elements,
        listType,
        fontSize,
        imgHref,
        imgSrc,
        lineHeight,
        locales,
        padding,
        type,
        mutableMapOf(),
    )

    fun toElementalListNode(): ElementalListNode =
        ElementalListNode.builder()
            .channels(channels)
            .if_(if_)
            .loop(loop)
            .ref(ref)
            .elements(elements)
            .listType(listType)
            .fontSize(fontSize)
            .imgHref(imgHref)
            .imgSrc(imgSrc)
            .lineHeight(lineHeight)
            .locales(locales)
            .padding(padding)
            .build()

    /**
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun channels(): Optional<List<String>> = channels.getOptional("channels")

    /**
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun if_(): Optional<String> = if_.getOptional("if")

    /**
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun loop(): Optional<String> = loop.getOptional("loop")

    /**
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ref(): Optional<String> = ref.getOptional("ref")

    /**
     * The list's items.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun elements(): List<ElementalListItemNode> = elements.getRequired("elements")

    /**
     * Whether the list is numbered (`ordered`) or bulleted (`unordered`).
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun listType(): ElementalListNode.ListType = listType.getRequired("list_type")

    /**
     * CSS px font size for the whole list, e.g. `16px`. Email only.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fontSize(): Optional<String> = fontSize.getOptional("font_size")

    /**
     * A link URL for the bullet image.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun imgHref(): Optional<String> = imgHref.getOptional("imgHref")

    /**
     * The URL of an image to use as the bullet.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun imgSrc(): Optional<String> = imgSrc.getOptional("imgSrc")

    /**
     * CSS line height for the whole list, as a px value or a unitless multiplier, e.g. `24px` or
     * `1.5`. Email only.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun lineHeight(): Optional<String> = lineHeight.getOptional("line_height")

    /**
     * Region specific content. See
     * [locales docs](https://www.courier.com/docs/platform/content/elemental/locales/) for more
     * details.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun locales(): Optional<Locales> = locales.getOptional("locales")

    /**
     * CSS padding for the list.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun padding(): Optional<String> = padding.getOptional("padding")

    /**
     * @throws CourierInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): Type = type.getRequired("type")

    /**
     * Returns the raw JSON value of [channels].
     *
     * Unlike [channels], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("channels") @ExcludeMissing fun _channels(): JsonField<List<String>> = channels

    /**
     * Returns the raw JSON value of [if_].
     *
     * Unlike [if_], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("if") @ExcludeMissing fun _if_(): JsonField<String> = if_

    /**
     * Returns the raw JSON value of [loop].
     *
     * Unlike [loop], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("loop") @ExcludeMissing fun _loop(): JsonField<String> = loop

    /**
     * Returns the raw JSON value of [ref].
     *
     * Unlike [ref], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ref") @ExcludeMissing fun _ref(): JsonField<String> = ref

    /**
     * Returns the raw JSON value of [elements].
     *
     * Unlike [elements], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("elements")
    @ExcludeMissing
    fun _elements(): JsonField<List<ElementalListItemNode>> = elements

    /**
     * Returns the raw JSON value of [listType].
     *
     * Unlike [listType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("list_type")
    @ExcludeMissing
    fun _listType(): JsonField<ElementalListNode.ListType> = listType

    /**
     * Returns the raw JSON value of [fontSize].
     *
     * Unlike [fontSize], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("font_size") @ExcludeMissing fun _fontSize(): JsonField<String> = fontSize

    /**
     * Returns the raw JSON value of [imgHref].
     *
     * Unlike [imgHref], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("imgHref") @ExcludeMissing fun _imgHref(): JsonField<String> = imgHref

    /**
     * Returns the raw JSON value of [imgSrc].
     *
     * Unlike [imgSrc], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("imgSrc") @ExcludeMissing fun _imgSrc(): JsonField<String> = imgSrc

    /**
     * Returns the raw JSON value of [lineHeight].
     *
     * Unlike [lineHeight], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("line_height") @ExcludeMissing fun _lineHeight(): JsonField<String> = lineHeight

    /**
     * Returns the raw JSON value of [locales].
     *
     * Unlike [locales], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("locales") @ExcludeMissing fun _locales(): JsonField<Locales> = locales

    /**
     * Returns the raw JSON value of [padding].
     *
     * Unlike [padding], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("padding") @ExcludeMissing fun _padding(): JsonField<String> = padding

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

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

        /**
         * Returns a mutable builder for constructing an instance of [ElementalListNodeWithType].
         *
         * The following fields are required:
         * ```java
         * .elements()
         * .listType()
         * .type()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ElementalListNodeWithType]. */
    class Builder internal constructor() {

        private var channels: JsonField<MutableList<String>>? = null
        private var if_: JsonField<String> = JsonMissing.of()
        private var loop: JsonField<String> = JsonMissing.of()
        private var ref: JsonField<String> = JsonMissing.of()
        private var elements: JsonField<MutableList<ElementalListItemNode>>? = null
        private var listType: JsonField<ElementalListNode.ListType>? = null
        private var fontSize: JsonField<String> = JsonMissing.of()
        private var imgHref: JsonField<String> = JsonMissing.of()
        private var imgSrc: JsonField<String> = JsonMissing.of()
        private var lineHeight: JsonField<String> = JsonMissing.of()
        private var locales: JsonField<Locales> = JsonMissing.of()
        private var padding: JsonField<String> = JsonMissing.of()
        private var type: JsonField<Type>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(elementalListNodeWithType: ElementalListNodeWithType) = apply {
            channels = elementalListNodeWithType.channels.map { it.toMutableList() }
            if_ = elementalListNodeWithType.if_
            loop = elementalListNodeWithType.loop
            ref = elementalListNodeWithType.ref
            elements = elementalListNodeWithType.elements.map { it.toMutableList() }
            listType = elementalListNodeWithType.listType
            fontSize = elementalListNodeWithType.fontSize
            imgHref = elementalListNodeWithType.imgHref
            imgSrc = elementalListNodeWithType.imgSrc
            lineHeight = elementalListNodeWithType.lineHeight
            locales = elementalListNodeWithType.locales
            padding = elementalListNodeWithType.padding
            type = elementalListNodeWithType.type
            additionalProperties = elementalListNodeWithType.additionalProperties.toMutableMap()
        }

        fun channels(channels: List<String>?) = channels(JsonField.ofNullable(channels))

        /** Alias for calling [Builder.channels] with `channels.orElse(null)`. */
        fun channels(channels: Optional<List<String>>) = channels(channels.getOrNull())

        /**
         * Sets [Builder.channels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.channels] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun channels(channels: JsonField<List<String>>) = apply {
            this.channels = channels.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [channels].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addChannel(channel: String) = apply {
            channels =
                (channels ?: JsonField.of(mutableListOf())).also {
                    checkKnown("channels", it).add(channel)
                }
        }

        fun if_(if_: String?) = if_(JsonField.ofNullable(if_))

        /** Alias for calling [Builder.if_] with `if_.orElse(null)`. */
        fun if_(if_: Optional<String>) = if_(if_.getOrNull())

        /**
         * Sets [Builder.if_] to an arbitrary JSON value.
         *
         * You should usually call [Builder.if_] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun if_(if_: JsonField<String>) = apply { this.if_ = if_ }

        fun loop(loop: String?) = loop(JsonField.ofNullable(loop))

        /** Alias for calling [Builder.loop] with `loop.orElse(null)`. */
        fun loop(loop: Optional<String>) = loop(loop.getOrNull())

        /**
         * Sets [Builder.loop] to an arbitrary JSON value.
         *
         * You should usually call [Builder.loop] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun loop(loop: JsonField<String>) = apply { this.loop = loop }

        fun ref(ref: String?) = ref(JsonField.ofNullable(ref))

        /** Alias for calling [Builder.ref] with `ref.orElse(null)`. */
        fun ref(ref: Optional<String>) = ref(ref.getOrNull())

        /**
         * Sets [Builder.ref] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ref] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ref(ref: JsonField<String>) = apply { this.ref = ref }

        /** The list's items. */
        fun elements(elements: List<ElementalListItemNode>) = elements(JsonField.of(elements))

        /**
         * Sets [Builder.elements] to an arbitrary JSON value.
         *
         * You should usually call [Builder.elements] with a well-typed
         * `List<ElementalListItemNode>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun elements(elements: JsonField<List<ElementalListItemNode>>) = apply {
            this.elements = elements.map { it.toMutableList() }
        }

        /**
         * Adds a single [ElementalListItemNode] to [elements].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addElement(element: ElementalListItemNode) = apply {
            elements =
                (elements ?: JsonField.of(mutableListOf())).also {
                    checkKnown("elements", it).add(element)
                }
        }

        /** Whether the list is numbered (`ordered`) or bulleted (`unordered`). */
        fun listType(listType: ElementalListNode.ListType) = listType(JsonField.of(listType))

        /**
         * Sets [Builder.listType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.listType] with a well-typed [ElementalListNode.ListType]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun listType(listType: JsonField<ElementalListNode.ListType>) = apply {
            this.listType = listType
        }

        /** CSS px font size for the whole list, e.g. `16px`. Email only. */
        fun fontSize(fontSize: String?) = fontSize(JsonField.ofNullable(fontSize))

        /** Alias for calling [Builder.fontSize] with `fontSize.orElse(null)`. */
        fun fontSize(fontSize: Optional<String>) = fontSize(fontSize.getOrNull())

        /**
         * Sets [Builder.fontSize] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fontSize] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fontSize(fontSize: JsonField<String>) = apply { this.fontSize = fontSize }

        /** A link URL for the bullet image. */
        fun imgHref(imgHref: String?) = imgHref(JsonField.ofNullable(imgHref))

        /** Alias for calling [Builder.imgHref] with `imgHref.orElse(null)`. */
        fun imgHref(imgHref: Optional<String>) = imgHref(imgHref.getOrNull())

        /**
         * Sets [Builder.imgHref] to an arbitrary JSON value.
         *
         * You should usually call [Builder.imgHref] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun imgHref(imgHref: JsonField<String>) = apply { this.imgHref = imgHref }

        /** The URL of an image to use as the bullet. */
        fun imgSrc(imgSrc: String?) = imgSrc(JsonField.ofNullable(imgSrc))

        /** Alias for calling [Builder.imgSrc] with `imgSrc.orElse(null)`. */
        fun imgSrc(imgSrc: Optional<String>) = imgSrc(imgSrc.getOrNull())

        /**
         * Sets [Builder.imgSrc] to an arbitrary JSON value.
         *
         * You should usually call [Builder.imgSrc] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun imgSrc(imgSrc: JsonField<String>) = apply { this.imgSrc = imgSrc }

        /**
         * CSS line height for the whole list, as a px value or a unitless multiplier, e.g. `24px`
         * or `1.5`. Email only.
         */
        fun lineHeight(lineHeight: String?) = lineHeight(JsonField.ofNullable(lineHeight))

        /** Alias for calling [Builder.lineHeight] with `lineHeight.orElse(null)`. */
        fun lineHeight(lineHeight: Optional<String>) = lineHeight(lineHeight.getOrNull())

        /**
         * Sets [Builder.lineHeight] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lineHeight] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun lineHeight(lineHeight: JsonField<String>) = apply { this.lineHeight = lineHeight }

        /**
         * Region specific content. See
         * [locales docs](https://www.courier.com/docs/platform/content/elemental/locales/) for more
         * details.
         */
        fun locales(locales: Locales?) = locales(JsonField.ofNullable(locales))

        /** Alias for calling [Builder.locales] with `locales.orElse(null)`. */
        fun locales(locales: Optional<Locales>) = locales(locales.getOrNull())

        /**
         * Sets [Builder.locales] to an arbitrary JSON value.
         *
         * You should usually call [Builder.locales] with a well-typed [Locales] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun locales(locales: JsonField<Locales>) = apply { this.locales = locales }

        /** CSS padding for the list. */
        fun padding(padding: String?) = padding(JsonField.ofNullable(padding))

        /** Alias for calling [Builder.padding] with `padding.orElse(null)`. */
        fun padding(padding: Optional<String>) = padding(padding.getOrNull())

        /**
         * Sets [Builder.padding] to an arbitrary JSON value.
         *
         * You should usually call [Builder.padding] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun padding(padding: JsonField<String>) = apply { this.padding = padding }

        fun type(type: Type) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { this.type = type }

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
         * Returns an immutable instance of [ElementalListNodeWithType].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .elements()
         * .listType()
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ElementalListNodeWithType =
            ElementalListNodeWithType(
                (channels ?: JsonMissing.of()).map { it.toImmutable() },
                if_,
                loop,
                ref,
                checkRequired("elements", elements).map { it.toImmutable() },
                checkRequired("listType", listType),
                fontSize,
                imgHref,
                imgSrc,
                lineHeight,
                locales,
                padding,
                checkRequired("type", type),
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
    fun validate(): ElementalListNodeWithType = apply {
        if (validated) {
            return@apply
        }

        channels()
        if_()
        loop()
        ref()
        elements().forEach { it.validate() }
        listType().validate()
        fontSize()
        imgHref()
        imgSrc()
        lineHeight()
        locales().ifPresent { it.validate() }
        padding()
        type().validate()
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
        (channels.asKnown().getOrNull()?.size ?: 0) +
            (if (if_.asKnown().isPresent) 1 else 0) +
            (if (loop.asKnown().isPresent) 1 else 0) +
            (if (ref.asKnown().isPresent) 1 else 0) +
            (elements.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (listType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (fontSize.asKnown().isPresent) 1 else 0) +
            (if (imgHref.asKnown().isPresent) 1 else 0) +
            (if (imgSrc.asKnown().isPresent) 1 else 0) +
            (if (lineHeight.asKnown().isPresent) 1 else 0) +
            (locales.asKnown().getOrNull()?.validity() ?: 0) +
            (if (padding.asKnown().isPresent) 1 else 0) +
            (type.asKnown().getOrNull()?.validity() ?: 0)

    class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val LIST = of("list")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            LIST
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            LIST,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                LIST -> Value.LIST
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws CourierInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                LIST -> Known.LIST
                else -> throw CourierInvalidDataException("Unknown Type: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws CourierInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { CourierInvalidDataException("Value is not a String") }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws CourierInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Type = apply {
            if (validated) {
                return@apply
            }

            known()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ElementalListNodeWithType &&
            channels == other.channels &&
            if_ == other.if_ &&
            loop == other.loop &&
            ref == other.ref &&
            elements == other.elements &&
            listType == other.listType &&
            fontSize == other.fontSize &&
            imgHref == other.imgHref &&
            imgSrc == other.imgSrc &&
            lineHeight == other.lineHeight &&
            locales == other.locales &&
            padding == other.padding &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            channels,
            if_,
            loop,
            ref,
            elements,
            listType,
            fontSize,
            imgHref,
            imgSrc,
            lineHeight,
            locales,
            padding,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ElementalListNodeWithType{channels=$channels, if_=$if_, loop=$loop, ref=$ref, elements=$elements, listType=$listType, fontSize=$fontSize, imgHref=$imgHref, imgSrc=$imgSrc, lineHeight=$lineHeight, locales=$locales, padding=$padding, type=$type, additionalProperties=$additionalProperties}"
}
