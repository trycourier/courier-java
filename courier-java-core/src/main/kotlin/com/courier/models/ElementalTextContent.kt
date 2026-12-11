// File generated from our OpenAPI spec by Stainless.

package com.courier.models

import com.courier.core.Enum
import com.courier.core.ExcludeMissing
import com.courier.core.JsonField
import com.courier.core.JsonMissing
import com.courier.core.JsonValue
import com.courier.core.checkRequired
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
 * One inline run of a text element: a `string` with `content`, a `link` with `content` and `href`,
 * or an `img` with `src`. Style fields apply to the run.
 */
class ElementalTextContent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val type: JsonField<Type>,
    private val altText: JsonField<String>,
    private val backgroundColor: JsonField<String>,
    private val bold: JsonField<Boolean>,
    private val color: JsonField<String>,
    private val content: JsonField<String>,
    private val disableTracking: JsonField<Boolean>,
    private val fontSize: JsonField<String>,
    private val highlight: JsonField<String>,
    private val href: JsonField<String>,
    private val italic: JsonField<Boolean>,
    private val src: JsonField<String>,
    private val strikethrough: JsonField<Boolean>,
    private val underline: JsonField<Boolean>,
    private val width: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
        @JsonProperty("alt_text") @ExcludeMissing altText: JsonField<String> = JsonMissing.of(),
        @JsonProperty("background_color")
        @ExcludeMissing
        backgroundColor: JsonField<String> = JsonMissing.of(),
        @JsonProperty("bold") @ExcludeMissing bold: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("color") @ExcludeMissing color: JsonField<String> = JsonMissing.of(),
        @JsonProperty("content") @ExcludeMissing content: JsonField<String> = JsonMissing.of(),
        @JsonProperty("disable_tracking")
        @ExcludeMissing
        disableTracking: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("font_size") @ExcludeMissing fontSize: JsonField<String> = JsonMissing.of(),
        @JsonProperty("highlight") @ExcludeMissing highlight: JsonField<String> = JsonMissing.of(),
        @JsonProperty("href") @ExcludeMissing href: JsonField<String> = JsonMissing.of(),
        @JsonProperty("italic") @ExcludeMissing italic: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("src") @ExcludeMissing src: JsonField<String> = JsonMissing.of(),
        @JsonProperty("strikethrough")
        @ExcludeMissing
        strikethrough: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("underline") @ExcludeMissing underline: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("width") @ExcludeMissing width: JsonField<String> = JsonMissing.of(),
    ) : this(
        type,
        altText,
        backgroundColor,
        bold,
        color,
        content,
        disableTracking,
        fontSize,
        highlight,
        href,
        italic,
        src,
        strikethrough,
        underline,
        width,
        mutableMapOf(),
    )

    /**
     * @throws CourierInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): Type = type.getRequired("type")

    /**
     * Alternate text for an `img`.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun altText(): Optional<String> = altText.getOptional("alt_text")

    /**
     * CSS background color behind the run's text, such as `#FFF59D`. Use a hex, `rgb()`, `hsl()`,
     * or named color. Applies to email.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun backgroundColor(): Optional<String> = backgroundColor.getOptional("background_color")

    /**
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun bold(): Optional<Boolean> = bold.getOptional("bold")

    /**
     * CSS color of the run's text.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun color(): Optional<String> = color.getOptional("color")

    /**
     * The run's text. Required for `string` and `link`. Supports Handlebars. How a variable
     * resolves depends on the content's `scope`. Under `strict`, which every notification template
     * uses, write `{{data.name}}`, `{{profile.email}}`, `{{tenant.name}}`, or `{{$.item.name}}`
     * inside a `loop`, because a bare `{{name}}` renders as an empty string. Under `default`, which
     * inline `message.content` and tenant templates use when `scope` is left out, `{{name}}` reads
     * the send's `data` and `{{data.name}}` renders as an empty string. Block helpers such as
     * `{{#if ...}}` and partials work under both.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun content(): Optional<String> = content.getOptional("content")

    /**
     * Turns off click tracking for a `link` or `img`.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun disableTracking(): Optional<Boolean> = disableTracking.getOptional("disable_tracking")

    /**
     * CSS font size of the run's text, such as `16px`.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fontSize(): Optional<String> = fontSize.getOptional("font_size")

    /**
     * CSS background color behind the run's text.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun highlight(): Optional<String> = highlight.getOptional("highlight")

    /**
     * The URL a `link` (required) or an `img` opens. Supports Handlebars, resolved the same way as
     * `content`.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun href(): Optional<String> = href.getOptional("href")

    /**
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun italic(): Optional<Boolean> = italic.getOptional("italic")

    /**
     * The image URL. Required for `img`.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun src(): Optional<String> = src.getOptional("src")

    /**
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun strikethrough(): Optional<Boolean> = strikethrough.getOptional("strikethrough")

    /**
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun underline(): Optional<Boolean> = underline.getOptional("underline")

    /**
     * CSS width for an `img`, such as `50px`.
     *
     * @throws CourierInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun width(): Optional<String> = width.getOptional("width")

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

    /**
     * Returns the raw JSON value of [altText].
     *
     * Unlike [altText], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("alt_text") @ExcludeMissing fun _altText(): JsonField<String> = altText

    /**
     * Returns the raw JSON value of [backgroundColor].
     *
     * Unlike [backgroundColor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("background_color")
    @ExcludeMissing
    fun _backgroundColor(): JsonField<String> = backgroundColor

    /**
     * Returns the raw JSON value of [bold].
     *
     * Unlike [bold], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bold") @ExcludeMissing fun _bold(): JsonField<Boolean> = bold

    /**
     * Returns the raw JSON value of [color].
     *
     * Unlike [color], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("color") @ExcludeMissing fun _color(): JsonField<String> = color

    /**
     * Returns the raw JSON value of [content].
     *
     * Unlike [content], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content") @ExcludeMissing fun _content(): JsonField<String> = content

    /**
     * Returns the raw JSON value of [disableTracking].
     *
     * Unlike [disableTracking], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("disable_tracking")
    @ExcludeMissing
    fun _disableTracking(): JsonField<Boolean> = disableTracking

    /**
     * Returns the raw JSON value of [fontSize].
     *
     * Unlike [fontSize], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("font_size") @ExcludeMissing fun _fontSize(): JsonField<String> = fontSize

    /**
     * Returns the raw JSON value of [highlight].
     *
     * Unlike [highlight], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("highlight") @ExcludeMissing fun _highlight(): JsonField<String> = highlight

    /**
     * Returns the raw JSON value of [href].
     *
     * Unlike [href], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("href") @ExcludeMissing fun _href(): JsonField<String> = href

    /**
     * Returns the raw JSON value of [italic].
     *
     * Unlike [italic], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("italic") @ExcludeMissing fun _italic(): JsonField<Boolean> = italic

    /**
     * Returns the raw JSON value of [src].
     *
     * Unlike [src], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("src") @ExcludeMissing fun _src(): JsonField<String> = src

    /**
     * Returns the raw JSON value of [strikethrough].
     *
     * Unlike [strikethrough], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("strikethrough")
    @ExcludeMissing
    fun _strikethrough(): JsonField<Boolean> = strikethrough

    /**
     * Returns the raw JSON value of [underline].
     *
     * Unlike [underline], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("underline") @ExcludeMissing fun _underline(): JsonField<Boolean> = underline

    /**
     * Returns the raw JSON value of [width].
     *
     * Unlike [width], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("width") @ExcludeMissing fun _width(): JsonField<String> = width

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
         * Returns a mutable builder for constructing an instance of [ElementalTextContent].
         *
         * The following fields are required:
         * ```java
         * .type()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ElementalTextContent]. */
    class Builder internal constructor() {

        private var type: JsonField<Type>? = null
        private var altText: JsonField<String> = JsonMissing.of()
        private var backgroundColor: JsonField<String> = JsonMissing.of()
        private var bold: JsonField<Boolean> = JsonMissing.of()
        private var color: JsonField<String> = JsonMissing.of()
        private var content: JsonField<String> = JsonMissing.of()
        private var disableTracking: JsonField<Boolean> = JsonMissing.of()
        private var fontSize: JsonField<String> = JsonMissing.of()
        private var highlight: JsonField<String> = JsonMissing.of()
        private var href: JsonField<String> = JsonMissing.of()
        private var italic: JsonField<Boolean> = JsonMissing.of()
        private var src: JsonField<String> = JsonMissing.of()
        private var strikethrough: JsonField<Boolean> = JsonMissing.of()
        private var underline: JsonField<Boolean> = JsonMissing.of()
        private var width: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(elementalTextContent: ElementalTextContent) = apply {
            type = elementalTextContent.type
            altText = elementalTextContent.altText
            backgroundColor = elementalTextContent.backgroundColor
            bold = elementalTextContent.bold
            color = elementalTextContent.color
            content = elementalTextContent.content
            disableTracking = elementalTextContent.disableTracking
            fontSize = elementalTextContent.fontSize
            highlight = elementalTextContent.highlight
            href = elementalTextContent.href
            italic = elementalTextContent.italic
            src = elementalTextContent.src
            strikethrough = elementalTextContent.strikethrough
            underline = elementalTextContent.underline
            width = elementalTextContent.width
            additionalProperties = elementalTextContent.additionalProperties.toMutableMap()
        }

        fun type(type: Type) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { this.type = type }

        /** Alternate text for an `img`. */
        fun altText(altText: String) = altText(JsonField.of(altText))

        /**
         * Sets [Builder.altText] to an arbitrary JSON value.
         *
         * You should usually call [Builder.altText] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun altText(altText: JsonField<String>) = apply { this.altText = altText }

        /**
         * CSS background color behind the run's text, such as `#FFF59D`. Use a hex, `rgb()`,
         * `hsl()`, or named color. Applies to email.
         */
        fun backgroundColor(backgroundColor: String) =
            backgroundColor(JsonField.of(backgroundColor))

        /**
         * Sets [Builder.backgroundColor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.backgroundColor] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun backgroundColor(backgroundColor: JsonField<String>) = apply {
            this.backgroundColor = backgroundColor
        }

        fun bold(bold: Boolean) = bold(JsonField.of(bold))

        /**
         * Sets [Builder.bold] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bold] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bold(bold: JsonField<Boolean>) = apply { this.bold = bold }

        /** CSS color of the run's text. */
        fun color(color: String) = color(JsonField.of(color))

        /**
         * Sets [Builder.color] to an arbitrary JSON value.
         *
         * You should usually call [Builder.color] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun color(color: JsonField<String>) = apply { this.color = color }

        /**
         * The run's text. Required for `string` and `link`. Supports Handlebars. How a variable
         * resolves depends on the content's `scope`. Under `strict`, which every notification
         * template uses, write `{{data.name}}`, `{{profile.email}}`, `{{tenant.name}}`, or
         * `{{$.item.name}}` inside a `loop`, because a bare `{{name}}` renders as an empty string.
         * Under `default`, which inline `message.content` and tenant templates use when `scope` is
         * left out, `{{name}}` reads the send's `data` and `{{data.name}}` renders as an empty
         * string. Block helpers such as `{{#if ...}}` and partials work under both.
         */
        fun content(content: String) = content(JsonField.of(content))

        /**
         * Sets [Builder.content] to an arbitrary JSON value.
         *
         * You should usually call [Builder.content] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun content(content: JsonField<String>) = apply { this.content = content }

        /** Turns off click tracking for a `link` or `img`. */
        fun disableTracking(disableTracking: Boolean) =
            disableTracking(JsonField.of(disableTracking))

        /**
         * Sets [Builder.disableTracking] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disableTracking] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun disableTracking(disableTracking: JsonField<Boolean>) = apply {
            this.disableTracking = disableTracking
        }

        /** CSS font size of the run's text, such as `16px`. */
        fun fontSize(fontSize: String) = fontSize(JsonField.of(fontSize))

        /**
         * Sets [Builder.fontSize] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fontSize] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fontSize(fontSize: JsonField<String>) = apply { this.fontSize = fontSize }

        /** CSS background color behind the run's text. */
        fun highlight(highlight: String) = highlight(JsonField.of(highlight))

        /**
         * Sets [Builder.highlight] to an arbitrary JSON value.
         *
         * You should usually call [Builder.highlight] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun highlight(highlight: JsonField<String>) = apply { this.highlight = highlight }

        /**
         * The URL a `link` (required) or an `img` opens. Supports Handlebars, resolved the same way
         * as `content`.
         */
        fun href(href: String) = href(JsonField.of(href))

        /**
         * Sets [Builder.href] to an arbitrary JSON value.
         *
         * You should usually call [Builder.href] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun href(href: JsonField<String>) = apply { this.href = href }

        fun italic(italic: Boolean) = italic(JsonField.of(italic))

        /**
         * Sets [Builder.italic] to an arbitrary JSON value.
         *
         * You should usually call [Builder.italic] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun italic(italic: JsonField<Boolean>) = apply { this.italic = italic }

        /** The image URL. Required for `img`. */
        fun src(src: String) = src(JsonField.of(src))

        /**
         * Sets [Builder.src] to an arbitrary JSON value.
         *
         * You should usually call [Builder.src] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun src(src: JsonField<String>) = apply { this.src = src }

        fun strikethrough(strikethrough: Boolean) = strikethrough(JsonField.of(strikethrough))

        /**
         * Sets [Builder.strikethrough] to an arbitrary JSON value.
         *
         * You should usually call [Builder.strikethrough] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun strikethrough(strikethrough: JsonField<Boolean>) = apply {
            this.strikethrough = strikethrough
        }

        fun underline(underline: Boolean) = underline(JsonField.of(underline))

        /**
         * Sets [Builder.underline] to an arbitrary JSON value.
         *
         * You should usually call [Builder.underline] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun underline(underline: JsonField<Boolean>) = apply { this.underline = underline }

        /** CSS width for an `img`, such as `50px`. */
        fun width(width: String) = width(JsonField.of(width))

        /**
         * Sets [Builder.width] to an arbitrary JSON value.
         *
         * You should usually call [Builder.width] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun width(width: JsonField<String>) = apply { this.width = width }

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
         * Returns an immutable instance of [ElementalTextContent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ElementalTextContent =
            ElementalTextContent(
                checkRequired("type", type),
                altText,
                backgroundColor,
                bold,
                color,
                content,
                disableTracking,
                fontSize,
                highlight,
                href,
                italic,
                src,
                strikethrough,
                underline,
                width,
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
    fun validate(): ElementalTextContent = apply {
        if (validated) {
            return@apply
        }

        type().validate()
        altText()
        backgroundColor()
        bold()
        color()
        content()
        disableTracking()
        fontSize()
        highlight()
        href()
        italic()
        src()
        strikethrough()
        underline()
        width()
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
        (type.asKnown().getOrNull()?.validity() ?: 0) +
            (if (altText.asKnown().isPresent) 1 else 0) +
            (if (backgroundColor.asKnown().isPresent) 1 else 0) +
            (if (bold.asKnown().isPresent) 1 else 0) +
            (if (color.asKnown().isPresent) 1 else 0) +
            (if (content.asKnown().isPresent) 1 else 0) +
            (if (disableTracking.asKnown().isPresent) 1 else 0) +
            (if (fontSize.asKnown().isPresent) 1 else 0) +
            (if (highlight.asKnown().isPresent) 1 else 0) +
            (if (href.asKnown().isPresent) 1 else 0) +
            (if (italic.asKnown().isPresent) 1 else 0) +
            (if (src.asKnown().isPresent) 1 else 0) +
            (if (strikethrough.asKnown().isPresent) 1 else 0) +
            (if (underline.asKnown().isPresent) 1 else 0) +
            (if (width.asKnown().isPresent) 1 else 0)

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

            @JvmField val STRING = of("string")

            @JvmField val LINK = of("link")

            @JvmField val IMG = of("img")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            STRING,
            LINK,
            IMG,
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
            STRING,
            LINK,
            IMG,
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
                STRING -> Value.STRING
                LINK -> Value.LINK
                IMG -> Value.IMG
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
                STRING -> Known.STRING
                LINK -> Known.LINK
                IMG -> Known.IMG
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

        return other is ElementalTextContent &&
            type == other.type &&
            altText == other.altText &&
            backgroundColor == other.backgroundColor &&
            bold == other.bold &&
            color == other.color &&
            content == other.content &&
            disableTracking == other.disableTracking &&
            fontSize == other.fontSize &&
            highlight == other.highlight &&
            href == other.href &&
            italic == other.italic &&
            src == other.src &&
            strikethrough == other.strikethrough &&
            underline == other.underline &&
            width == other.width &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            type,
            altText,
            backgroundColor,
            bold,
            color,
            content,
            disableTracking,
            fontSize,
            highlight,
            href,
            italic,
            src,
            strikethrough,
            underline,
            width,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ElementalTextContent{type=$type, altText=$altText, backgroundColor=$backgroundColor, bold=$bold, color=$color, content=$content, disableTracking=$disableTracking, fontSize=$fontSize, highlight=$highlight, href=$href, italic=$italic, src=$src, strikethrough=$strikethrough, underline=$underline, width=$width, additionalProperties=$additionalProperties}"
}
