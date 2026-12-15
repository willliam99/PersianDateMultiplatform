package io.github.faridsolgi.persiandatetime.domain

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

object PersianDateTimeSerializer : KSerializer<PersianDateTime> {

    override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor(
        serialName = "PersianDateTime",
        kind = PrimitiveKind.STRING
    )

    override fun serialize(
        encoder: Encoder,
        value: PersianDateTime
    ) {
        fun Int.pad(length: Int = 2) = toString().padStart(length = length, padChar = '0')

        with(value) {
            encoder.encodeString(
                "${year.pad(4)}-${month.pad()}-${day.pad()}T${hour.pad()}:${minute.pad()}:${second.pad()}"
            )
        }
    }

    override fun deserialize(
        decoder: Decoder
    ): PersianDateTime = PersianDateTime.parse(input = decoder.decodeString())
}