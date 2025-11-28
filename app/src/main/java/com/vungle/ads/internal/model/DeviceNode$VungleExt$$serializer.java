package com.vungle.ads.internal.model;

import com.vungle.ads.internal.model.DeviceNode;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/vungle/ads/internal/model/DeviceNode.VungleExt.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/vungle/ads/internal/model/DeviceNode$VungleExt;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes8.dex */
public final class DeviceNode$VungleExt$$serializer implements GeneratedSerializer<DeviceNode.VungleExt> {

    @NotNull
    public static final DeviceNode$VungleExt$$serializer INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        DeviceNode$VungleExt$$serializer deviceNode$VungleExt$$serializer = new DeviceNode$VungleExt$$serializer();
        INSTANCE = deviceNode$VungleExt$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode.VungleExt", deviceNode$VungleExt$$serializer, 21);
        pluginGeneratedSerialDescriptor.addElement("is_google_play_services_available", true);
        pluginGeneratedSerialDescriptor.addElement("app_set_id", true);
        pluginGeneratedSerialDescriptor.addElement("app_set_id_scope", true);
        pluginGeneratedSerialDescriptor.addElement("battery_level", true);
        pluginGeneratedSerialDescriptor.addElement("battery_state", true);
        pluginGeneratedSerialDescriptor.addElement("battery_saver_enabled", true);
        pluginGeneratedSerialDescriptor.addElement("connection_type", true);
        pluginGeneratedSerialDescriptor.addElement("connection_type_detail", true);
        pluginGeneratedSerialDescriptor.addElement("locale", true);
        pluginGeneratedSerialDescriptor.addElement("language", true);
        pluginGeneratedSerialDescriptor.addElement("time_zone", true);
        pluginGeneratedSerialDescriptor.addElement("volume_level", true);
        pluginGeneratedSerialDescriptor.addElement("sound_enabled", true);
        pluginGeneratedSerialDescriptor.addElement("is_tv", true);
        pluginGeneratedSerialDescriptor.addElement("sd_card_available", true);
        pluginGeneratedSerialDescriptor.addElement("is_sideload_enabled", true);
        pluginGeneratedSerialDescriptor.addElement("gaid", true);
        pluginGeneratedSerialDescriptor.addElement("amazon_advertising_id", true);
        pluginGeneratedSerialDescriptor.addElement("oit", true);
        pluginGeneratedSerialDescriptor.addElement("ort", true);
        pluginGeneratedSerialDescriptor.addElement("obt", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private DeviceNode$VungleExt$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    @NotNull
    public KSerializer<?>[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        KSerializer<?> nullable = BuiltinSerializersKt.getNullable(stringSerializer);
        IntSerializer intSerializer = IntSerializer.INSTANCE;
        KSerializer<?> nullable2 = BuiltinSerializersKt.getNullable(intSerializer);
        KSerializer<?> nullable3 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable4 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable5 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable6 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable7 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable8 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable9 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable10 = BuiltinSerializersKt.getNullable(stringSerializer);
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        KSerializer<?> nullable11 = BuiltinSerializersKt.getNullable(longSerializer);
        KSerializer<?> nullable12 = BuiltinSerializersKt.getNullable(longSerializer);
        KSerializer<?> nullable13 = BuiltinSerializersKt.getNullable(longSerializer);
        BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        return new KSerializer[]{booleanSerializer, nullable, nullable2, floatSerializer, nullable3, intSerializer, nullable4, nullable5, nullable6, nullable7, nullable8, floatSerializer, intSerializer, booleanSerializer, intSerializer, booleanSerializer, nullable9, nullable10, nullable11, nullable12, nullable13};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    @NotNull
    public DeviceNode.VungleExt deserialize(@NotNull Decoder decoder) {
        Object objDecodeNullableSerializableElement;
        Object objDecodeNullableSerializableElement2;
        Object obj;
        Object obj2;
        Object objDecodeNullableSerializableElement3;
        int i;
        Object objDecodeNullableSerializableElement4;
        Object objDecodeNullableSerializableElement5;
        Object obj3;
        Object objDecodeNullableSerializableElement6;
        Object objDecodeNullableSerializableElement7;
        Object objDecodeNullableSerializableElement8;
        boolean z;
        float f;
        Object objDecodeNullableSerializableElement9;
        Object objDecodeNullableSerializableElement10;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        float f2;
        int i4;
        Object obj4;
        int i5;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i6 = 0;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 0);
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            Object objDecodeNullableSerializableElement11 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, stringSerializer, null);
            objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, IntSerializer.INSTANCE, null);
            float fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 3);
            objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, stringSerializer, null);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
            objDecodeNullableSerializableElement10 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, stringSerializer, null);
            objDecodeNullableSerializableElement9 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, stringSerializer, null);
            objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, stringSerializer, null);
            objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 9, stringSerializer, null);
            objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 10, stringSerializer, null);
            float fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 11);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 12);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 13);
            int iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 14);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 15);
            obj = objDecodeNullableSerializableElement11;
            Object objDecodeNullableSerializableElement12 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 16, stringSerializer, null);
            Object objDecodeNullableSerializableElement13 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 17, stringSerializer, null);
            LongSerializer longSerializer = LongSerializer.INSTANCE;
            obj3 = objDecodeNullableSerializableElement13;
            objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 18, longSerializer, null);
            f = fDecodeFloatElement;
            i = 2097151;
            i2 = iDecodeIntElement2;
            i3 = iDecodeIntElement;
            f2 = fDecodeFloatElement2;
            z = zDecodeBooleanElement3;
            i4 = iDecodeIntElement3;
            z3 = zDecodeBooleanElement2;
            z2 = zDecodeBooleanElement;
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 19, longSerializer, null);
            objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 20, longSerializer, null);
            obj2 = objDecodeNullableSerializableElement12;
        } else {
            objDecodeNullableSerializableElement = null;
            boolean z4 = true;
            Object objDecodeNullableSerializableElement14 = null;
            Object objDecodeNullableSerializableElement15 = null;
            Object objDecodeNullableSerializableElement16 = null;
            Object objDecodeNullableSerializableElement17 = null;
            Object objDecodeNullableSerializableElement18 = null;
            Object objDecodeNullableSerializableElement19 = null;
            Object objDecodeNullableSerializableElement20 = null;
            Object objDecodeNullableSerializableElement21 = null;
            Object objDecodeNullableSerializableElement22 = null;
            Object objDecodeNullableSerializableElement23 = null;
            Object objDecodeNullableSerializableElement24 = null;
            int iDecodeIntElement4 = 0;
            boolean zDecodeBooleanElement4 = false;
            int iDecodeIntElement5 = 0;
            boolean zDecodeBooleanElement5 = false;
            boolean zDecodeBooleanElement6 = false;
            int iDecodeIntElement6 = 0;
            float fDecodeFloatElement3 = 0.0f;
            float fDecodeFloatElement4 = 0.0f;
            objDecodeNullableSerializableElement2 = null;
            while (z4) {
                int i7 = iDecodeIntElement4;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                switch (iDecodeElementIndex) {
                    case -1:
                        obj5 = objDecodeNullableSerializableElement15;
                        obj6 = objDecodeNullableSerializableElement24;
                        z4 = false;
                        objDecodeNullableSerializableElement14 = objDecodeNullableSerializableElement14;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement24 = obj6;
                        objDecodeNullableSerializableElement15 = obj5;
                    case 0:
                        obj5 = objDecodeNullableSerializableElement15;
                        obj6 = objDecodeNullableSerializableElement24;
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 0);
                        i6 |= 1;
                        objDecodeNullableSerializableElement14 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement16 = objDecodeNullableSerializableElement16;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement24 = obj6;
                        objDecodeNullableSerializableElement15 = obj5;
                    case 1:
                        Object obj7 = objDecodeNullableSerializableElement14;
                        i6 |= 2;
                        objDecodeNullableSerializableElement16 = objDecodeNullableSerializableElement16;
                        objDecodeNullableSerializableElement15 = objDecodeNullableSerializableElement15;
                        objDecodeNullableSerializableElement24 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, StringSerializer.INSTANCE, objDecodeNullableSerializableElement24);
                        objDecodeNullableSerializableElement14 = obj7;
                        iDecodeIntElement4 = i7;
                    case 2:
                        objDecodeNullableSerializableElement14 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, IntSerializer.INSTANCE, objDecodeNullableSerializableElement14);
                        i6 |= 4;
                        objDecodeNullableSerializableElement15 = objDecodeNullableSerializableElement15;
                        iDecodeIntElement4 = i7;
                    case 3:
                        obj4 = objDecodeNullableSerializableElement14;
                        fDecodeFloatElement3 = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 3);
                        i6 |= 8;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 4:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement18 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, StringSerializer.INSTANCE, objDecodeNullableSerializableElement18);
                        i6 |= 16;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 5:
                        obj4 = objDecodeNullableSerializableElement14;
                        iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
                        i6 |= 32;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 6:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement15 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, StringSerializer.INSTANCE, objDecodeNullableSerializableElement15);
                        i6 |= 64;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 7:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement16 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, StringSerializer.INSTANCE, objDecodeNullableSerializableElement16);
                        i6 |= 128;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 8:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement23 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, StringSerializer.INSTANCE, objDecodeNullableSerializableElement23);
                        i6 |= 256;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 9:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement22 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 9, StringSerializer.INSTANCE, objDecodeNullableSerializableElement22);
                        i6 |= 512;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 10:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement21 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 10, StringSerializer.INSTANCE, objDecodeNullableSerializableElement21);
                        i6 |= 1024;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 11:
                        obj4 = objDecodeNullableSerializableElement14;
                        fDecodeFloatElement4 = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 11);
                        i6 |= 2048;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 12:
                        obj4 = objDecodeNullableSerializableElement14;
                        iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 12);
                        i6 |= 4096;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 13:
                        obj4 = objDecodeNullableSerializableElement14;
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 13);
                        i6 |= 8192;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 14:
                        obj4 = objDecodeNullableSerializableElement14;
                        i6 |= 16384;
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 14);
                        objDecodeNullableSerializableElement14 = obj4;
                    case 15:
                        obj4 = objDecodeNullableSerializableElement14;
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 15);
                        i6 |= 32768;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 16:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement17 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 16, StringSerializer.INSTANCE, objDecodeNullableSerializableElement17);
                        i5 = 65536;
                        i6 |= i5;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 17:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement20 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 17, StringSerializer.INSTANCE, objDecodeNullableSerializableElement20);
                        i5 = 131072;
                        i6 |= i5;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 18:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement19 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 18, LongSerializer.INSTANCE, objDecodeNullableSerializableElement19);
                        i5 = 262144;
                        i6 |= i5;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 19:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 19, LongSerializer.INSTANCE, objDecodeNullableSerializableElement);
                        i5 = 524288;
                        i6 |= i5;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    case 20:
                        obj4 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 20, LongSerializer.INSTANCE, objDecodeNullableSerializableElement2);
                        i5 = 1048576;
                        i6 |= i5;
                        iDecodeIntElement4 = i7;
                        objDecodeNullableSerializableElement14 = obj4;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Object obj8 = objDecodeNullableSerializableElement15;
            int i8 = iDecodeIntElement4;
            Object obj9 = objDecodeNullableSerializableElement24;
            Object obj10 = objDecodeNullableSerializableElement14;
            Object obj11 = objDecodeNullableSerializableElement16;
            obj = obj9;
            obj2 = objDecodeNullableSerializableElement17;
            objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement18;
            i = i6;
            objDecodeNullableSerializableElement4 = obj10;
            objDecodeNullableSerializableElement5 = objDecodeNullableSerializableElement19;
            obj3 = objDecodeNullableSerializableElement20;
            objDecodeNullableSerializableElement6 = objDecodeNullableSerializableElement21;
            objDecodeNullableSerializableElement7 = objDecodeNullableSerializableElement22;
            objDecodeNullableSerializableElement8 = objDecodeNullableSerializableElement23;
            z = zDecodeBooleanElement4;
            f = fDecodeFloatElement3;
            objDecodeNullableSerializableElement9 = obj11;
            objDecodeNullableSerializableElement10 = obj8;
            i2 = iDecodeIntElement5;
            z2 = zDecodeBooleanElement5;
            z3 = zDecodeBooleanElement6;
            i3 = iDecodeIntElement6;
            f2 = fDecodeFloatElement4;
            i4 = i8;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new DeviceNode.VungleExt(i, z2, (String) obj, (Integer) objDecodeNullableSerializableElement4, f, (String) objDecodeNullableSerializableElement3, i3, (String) objDecodeNullableSerializableElement10, (String) objDecodeNullableSerializableElement9, (String) objDecodeNullableSerializableElement8, (String) objDecodeNullableSerializableElement7, (String) objDecodeNullableSerializableElement6, f2, i2, z3, i4, z, (String) obj2, (String) obj3, (Long) objDecodeNullableSerializableElement5, (Long) objDecodeNullableSerializableElement, (Long) objDecodeNullableSerializableElement2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(@NotNull Encoder encoder, @NotNull DeviceNode.VungleExt value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        DeviceNode.VungleExt.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
