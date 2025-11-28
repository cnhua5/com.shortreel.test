package kotlinx.serialization.builtins;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.ExperimentalTime;
import kotlin.time.Instant;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.builtins.InstantComponentSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.LongSerializer;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lkotlinx/serialization/builtins/InstantComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlin/time/Instant;", "<init>", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "kotlinx-serialization-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstantComponentSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstantComponentSerializer.kt\nkotlinx/serialization/builtins/InstantComponentSerializer\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n+ 3 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 4 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorsKt\n*L\n1#1,62:1\n571#2,4:63\n476#3,4:67\n347#4,8:71\n347#4,8:79\n*S KotlinDebug\n*F\n+ 1 InstantComponentSerializer.kt\nkotlinx/serialization/builtins/InstantComponentSerializer\n*L\n29#1:63,4\n53#1:67,4\n23#1:71,8\n24#1:79,8\n*E\n"})
@ExperimentalTime
/* loaded from: classes8.dex */
public final class InstantComponentSerializer implements KSerializer<Instant> {

    @NotNull
    public static final InstantComponentSerializer INSTANCE = new InstantComponentSerializer();

    @NotNull
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.buildClassSerialDescriptor("kotlinx.serialization.InstantComponentSerializer", new SerialDescriptor[0], new Function1() { // from class: Ooo0ΘOoo0֩Θ.oOooOęoOooOၑę
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return InstantComponentSerializer.descriptor$lambda$0((ClassSerialDescriptorBuilder) obj);
        }
    });

    private InstantComponentSerializer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit descriptor$lambda$0(ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        List<? extends Annotation> listEmptyList = CollectionsKt.emptyList();
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        buildClassSerialDescriptor.element("epochSeconds", longSerializer.getDescriptor(), listEmptyList, false);
        buildClassSerialDescriptor.element("nanosecondsOfSecond", longSerializer.getDescriptor(), CollectionsKt.emptyList(), true);
        return Unit.INSTANCE;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    @NotNull
    public Instant deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        long jDecodeLongElement = 0;
        boolean z = true;
        int iDecodeIntElement = 0;
        while (true) {
            InstantComponentSerializer instantComponentSerializer = INSTANCE;
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(instantComponentSerializer.getDescriptor());
            if (iDecodeElementIndex == -1) {
                if (z) {
                    throw new MissingFieldException("epochSeconds", instantComponentSerializer.getDescriptor().getSerialName());
                }
                Instant instantFromEpochSeconds = Instant.INSTANCE.fromEpochSeconds(jDecodeLongElement, iDecodeIntElement);
                compositeDecoderBeginStructure.endStructure(descriptor2);
                return instantFromEpochSeconds;
            }
            if (iDecodeElementIndex == 0) {
                jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(instantComponentSerializer.getDescriptor(), 0);
                z = false;
            } else {
                if (iDecodeElementIndex != 1) {
                    throw new SerializationException("Unexpected index: " + iDecodeElementIndex);
                }
                iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(instantComponentSerializer.getDescriptor(), 1);
            }
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(@NotNull Encoder encoder, @NotNull Instant value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        InstantComponentSerializer instantComponentSerializer = INSTANCE;
        compositeEncoderBeginStructure.encodeLongElement(instantComponentSerializer.getDescriptor(), 0, value.getEpochSeconds());
        if (value.getNanosecondsOfSecond() != 0 || compositeEncoderBeginStructure.shouldEncodeElementDefault(instantComponentSerializer.getDescriptor(), 1)) {
            compositeEncoderBeginStructure.encodeIntElement(instantComponentSerializer.getDescriptor(), 1, value.getNanosecondsOfSecond());
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }
}
