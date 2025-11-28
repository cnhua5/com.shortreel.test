package com.chartboost.heliumsdk.network.model;

import com.chartboost.heliumsdk.domain.MetricsError;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/chartboost/heliumsdk/network/model/MetricsRequestBody.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/chartboost/heliumsdk/network/model/MetricsRequestBody;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class MetricsRequestBody$$serializer implements GeneratedSerializer<MetricsRequestBody> {

    @NotNull
    public static final MetricsRequestBody$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        MetricsRequestBody$$serializer metricsRequestBody$$serializer = new MetricsRequestBody$$serializer();
        INSTANCE = metricsRequestBody$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.chartboost.heliumsdk.network.model.MetricsRequestBody", metricsRequestBody$$serializer, 11);
        pluginGeneratedSerialDescriptor.addElement("auction_id", true);
        pluginGeneratedSerialDescriptor.addElement("queue_id", true);
        pluginGeneratedSerialDescriptor.addElement("placement_type", true);
        pluginGeneratedSerialDescriptor.addElement("size", true);
        pluginGeneratedSerialDescriptor.addElement("start", true);
        pluginGeneratedSerialDescriptor.addElement("end", true);
        pluginGeneratedSerialDescriptor.addElement("duration", true);
        pluginGeneratedSerialDescriptor.addElement("background_duration", true);
        pluginGeneratedSerialDescriptor.addElement("result", true);
        pluginGeneratedSerialDescriptor.addElement("metrics", false);
        pluginGeneratedSerialDescriptor.addElement("error", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private MetricsRequestBody$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    @NotNull
    public KSerializer<?>[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        KSerializer<?> nullable = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable2 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable3 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable4 = BuiltinSerializersKt.getNullable(BannerAdDimensions$$serializer.INSTANCE);
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        return new KSerializer[]{nullable, nullable2, nullable3, nullable4, BuiltinSerializersKt.getNullable(longSerializer), BuiltinSerializersKt.getNullable(longSerializer), BuiltinSerializersKt.getNullable(longSerializer), BuiltinSerializersKt.getNullable(longSerializer), BuiltinSerializersKt.getNullable(new ContextualSerializer(Reflection.getOrCreateKotlinClass(String.class), BuiltinSerializersKt.getNullable(stringSerializer), new KSerializer[0])), new LinkedHashSetSerializer(MetricsData$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(new ContextualSerializer(Reflection.getOrCreateKotlinClass(MetricsError.class), BuiltinSerializersKt.getNullable(MetricsError.INSTANCE.serializer()), new KSerializer[0]))};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    @NotNull
    public MetricsRequestBody deserialize(@NotNull Decoder decoder) {
        Object objDecodeNullableSerializableElement;
        Object objDecodeNullableSerializableElement2;
        Object objDecodeNullableSerializableElement3;
        Object objDecodeNullableSerializableElement4;
        Object objDecodeNullableSerializableElement5;
        Object objDecodeNullableSerializableElement6;
        Object obj;
        Object objDecodeNullableSerializableElement7;
        Object objDecodeSerializableElement;
        Object objDecodeNullableSerializableElement8;
        int i;
        Object objDecodeNullableSerializableElement9;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Class<String> cls;
        Class<String> cls2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Class<String> cls3 = String.class;
        Object objDecodeNullableSerializableElement10 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            objDecodeNullableSerializableElement9 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, stringSerializer, null);
            Object objDecodeNullableSerializableElement11 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, stringSerializer, null);
            objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, stringSerializer, null);
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, BannerAdDimensions$$serializer.INSTANCE, null);
            LongSerializer longSerializer = LongSerializer.INSTANCE;
            Object objDecodeNullableSerializableElement12 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, longSerializer, null);
            objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, longSerializer, null);
            objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, longSerializer, null);
            Object objDecodeNullableSerializableElement13 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, longSerializer, null);
            objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, new ContextualSerializer(Reflection.getOrCreateKotlinClass(cls3), BuiltinSerializersKt.getNullable(stringSerializer), new KSerializer[0]), null);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 9, new LinkedHashSetSerializer(MetricsData$$serializer.INSTANCE), null);
            objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 10, new ContextualSerializer(Reflection.getOrCreateKotlinClass(MetricsError.class), BuiltinSerializersKt.getNullable(MetricsError.INSTANCE.serializer()), new KSerializer[0]), null);
            i = 2047;
            obj = objDecodeNullableSerializableElement11;
            objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement12;
            objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement13;
        } else {
            Object objDecodeNullableSerializableElement14 = null;
            Object objDecodeNullableSerializableElement15 = null;
            objDecodeNullableSerializableElement = null;
            Object objDecodeNullableSerializableElement16 = null;
            Object objDecodeSerializableElement2 = null;
            Object objDecodeNullableSerializableElement17 = null;
            Object objDecodeNullableSerializableElement18 = null;
            objDecodeNullableSerializableElement2 = null;
            Object objDecodeNullableSerializableElement19 = null;
            boolean z = true;
            int i2 = 0;
            objDecodeNullableSerializableElement3 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                switch (iDecodeElementIndex) {
                    case -1:
                        cls2 = cls3;
                        objDecodeNullableSerializableElement14 = objDecodeNullableSerializableElement14;
                        z = false;
                        objDecodeNullableSerializableElement10 = objDecodeNullableSerializableElement10;
                        cls3 = cls2;
                    case 0:
                        Object obj6 = objDecodeNullableSerializableElement10;
                        cls2 = cls3;
                        Object obj7 = objDecodeNullableSerializableElement14;
                        i2 |= 1;
                        objDecodeNullableSerializableElement15 = objDecodeNullableSerializableElement15;
                        objDecodeNullableSerializableElement14 = obj7;
                        objDecodeNullableSerializableElement10 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, StringSerializer.INSTANCE, obj6);
                        cls3 = cls2;
                    case 1:
                        Object obj8 = objDecodeNullableSerializableElement14;
                        obj2 = objDecodeNullableSerializableElement10;
                        i2 |= 2;
                        objDecodeNullableSerializableElement15 = objDecodeNullableSerializableElement15;
                        objDecodeNullableSerializableElement14 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, StringSerializer.INSTANCE, obj8);
                        cls3 = cls3;
                        objDecodeNullableSerializableElement10 = obj2;
                    case 2:
                        obj2 = objDecodeNullableSerializableElement10;
                        objDecodeNullableSerializableElement15 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, StringSerializer.INSTANCE, objDecodeNullableSerializableElement15);
                        i2 |= 4;
                        cls3 = cls3;
                        objDecodeNullableSerializableElement14 = objDecodeNullableSerializableElement14;
                        objDecodeNullableSerializableElement10 = obj2;
                    case 3:
                        obj3 = objDecodeNullableSerializableElement14;
                        obj4 = objDecodeNullableSerializableElement15;
                        obj5 = objDecodeNullableSerializableElement10;
                        cls = cls3;
                        objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, BannerAdDimensions$$serializer.INSTANCE, objDecodeNullableSerializableElement);
                        i2 |= 8;
                        cls3 = cls;
                        objDecodeNullableSerializableElement14 = obj3;
                        objDecodeNullableSerializableElement10 = obj5;
                        objDecodeNullableSerializableElement15 = obj4;
                    case 4:
                        obj3 = objDecodeNullableSerializableElement14;
                        obj4 = objDecodeNullableSerializableElement15;
                        obj5 = objDecodeNullableSerializableElement10;
                        cls = cls3;
                        objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, LongSerializer.INSTANCE, objDecodeNullableSerializableElement3);
                        i2 |= 16;
                        cls3 = cls;
                        objDecodeNullableSerializableElement14 = obj3;
                        objDecodeNullableSerializableElement10 = obj5;
                        objDecodeNullableSerializableElement15 = obj4;
                    case 5:
                        obj3 = objDecodeNullableSerializableElement14;
                        obj4 = objDecodeNullableSerializableElement15;
                        obj5 = objDecodeNullableSerializableElement10;
                        cls = cls3;
                        objDecodeNullableSerializableElement19 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, LongSerializer.INSTANCE, objDecodeNullableSerializableElement19);
                        i2 |= 32;
                        cls3 = cls;
                        objDecodeNullableSerializableElement14 = obj3;
                        objDecodeNullableSerializableElement10 = obj5;
                        objDecodeNullableSerializableElement15 = obj4;
                    case 6:
                        obj3 = objDecodeNullableSerializableElement14;
                        obj4 = objDecodeNullableSerializableElement15;
                        obj5 = objDecodeNullableSerializableElement10;
                        cls = cls3;
                        objDecodeNullableSerializableElement18 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, LongSerializer.INSTANCE, objDecodeNullableSerializableElement18);
                        i2 |= 64;
                        cls3 = cls;
                        objDecodeNullableSerializableElement14 = obj3;
                        objDecodeNullableSerializableElement10 = obj5;
                        objDecodeNullableSerializableElement15 = obj4;
                    case 7:
                        obj3 = objDecodeNullableSerializableElement14;
                        obj4 = objDecodeNullableSerializableElement15;
                        obj5 = objDecodeNullableSerializableElement10;
                        objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, LongSerializer.INSTANCE, objDecodeNullableSerializableElement2);
                        i2 |= 128;
                        objDecodeNullableSerializableElement14 = obj3;
                        objDecodeNullableSerializableElement10 = obj5;
                        objDecodeNullableSerializableElement15 = obj4;
                    case 8:
                        obj3 = objDecodeNullableSerializableElement14;
                        obj4 = objDecodeNullableSerializableElement15;
                        obj5 = objDecodeNullableSerializableElement10;
                        cls = cls3;
                        objDecodeNullableSerializableElement17 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, new ContextualSerializer(Reflection.getOrCreateKotlinClass(cls), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), new KSerializer[0]), objDecodeNullableSerializableElement17);
                        i2 |= 256;
                        cls3 = cls;
                        objDecodeNullableSerializableElement14 = obj3;
                        objDecodeNullableSerializableElement10 = obj5;
                        objDecodeNullableSerializableElement15 = obj4;
                    case 9:
                        obj3 = objDecodeNullableSerializableElement14;
                        obj4 = objDecodeNullableSerializableElement15;
                        obj5 = objDecodeNullableSerializableElement10;
                        cls = cls3;
                        objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 9, new LinkedHashSetSerializer(MetricsData$$serializer.INSTANCE), objDecodeSerializableElement2);
                        i2 |= 512;
                        cls3 = cls;
                        objDecodeNullableSerializableElement14 = obj3;
                        objDecodeNullableSerializableElement10 = obj5;
                        objDecodeNullableSerializableElement15 = obj4;
                    case 10:
                        cls = cls3;
                        obj5 = objDecodeNullableSerializableElement10;
                        obj3 = objDecodeNullableSerializableElement14;
                        obj4 = objDecodeNullableSerializableElement15;
                        objDecodeNullableSerializableElement16 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 10, new ContextualSerializer(Reflection.getOrCreateKotlinClass(MetricsError.class), BuiltinSerializersKt.getNullable(MetricsError.INSTANCE.serializer()), new KSerializer[0]), objDecodeNullableSerializableElement16);
                        i2 |= 1024;
                        cls3 = cls;
                        objDecodeNullableSerializableElement14 = obj3;
                        objDecodeNullableSerializableElement10 = obj5;
                        objDecodeNullableSerializableElement15 = obj4;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Object obj9 = objDecodeNullableSerializableElement10;
            Object obj10 = objDecodeNullableSerializableElement14;
            Object obj11 = objDecodeNullableSerializableElement15;
            Object obj12 = objDecodeNullableSerializableElement19;
            objDecodeNullableSerializableElement4 = obj11;
            objDecodeNullableSerializableElement5 = objDecodeNullableSerializableElement17;
            objDecodeNullableSerializableElement6 = obj12;
            obj = obj10;
            objDecodeNullableSerializableElement7 = objDecodeNullableSerializableElement16;
            objDecodeSerializableElement = objDecodeSerializableElement2;
            objDecodeNullableSerializableElement8 = objDecodeNullableSerializableElement18;
            i = i2;
            objDecodeNullableSerializableElement9 = obj9;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new MetricsRequestBody(i, (String) objDecodeNullableSerializableElement9, (String) obj, (String) objDecodeNullableSerializableElement4, (BannerAdDimensions) objDecodeNullableSerializableElement, (Long) objDecodeNullableSerializableElement3, (Long) objDecodeNullableSerializableElement6, (Long) objDecodeNullableSerializableElement8, (Long) objDecodeNullableSerializableElement2, (String) objDecodeNullableSerializableElement5, (Set) objDecodeSerializableElement, (MetricsError) objDecodeNullableSerializableElement7, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(@NotNull Encoder encoder, @NotNull MetricsRequestBody value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        MetricsRequestBody.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
