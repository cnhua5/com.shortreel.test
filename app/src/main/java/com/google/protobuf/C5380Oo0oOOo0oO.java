package com.google.protobuf;

import androidx.camera.video.AudioStats;
import com.google.protobuf.ByteString;
import com.google.protobuf.C5411oOoOoOoO;
import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* renamed from: com.google.protobuf.Oo0oOƆOo0oOࡂƆ */
/* loaded from: classes4.dex */
public final class C5380Oo0oOOo0oO implements InterfaceC5393OoooOooo {
    private static final int CHECK_INITIALIZED_BIT = 1024;
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int HAS_HAS_BIT = 4096;
    private static final int INTS_PER_FIELD = 3;
    private static final int LEGACY_ENUM_IS_CLOSED_BIT = 2048;
    private static final int LEGACY_ENUM_IS_CLOSED_MASK = Integer.MIN_VALUE;
    private static final int NO_PRESENCE_SENTINEL = 1048575;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_BIT = 256;
    private static final int REQUIRED_MASK = 268435456;
    private static final int UTF8_CHECK_BIT = 512;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final AbstractC5368O0OooO0Ooo extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final O0ooO0oo listFieldSchema;
    private final boolean lite;
    private final OOo0OOo0 mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final InterfaceC5381OoO0oOoO0o newInstanceSchema;
    private final Object[] objects;
    private final int repeatedFieldOffsetStart;
    private final ProtoSyntax syntax;
    private final AbstractC5403o000Oo000O unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = o00O0o00O0.getUnsafe();

    /* renamed from: com.google.protobuf.Oo0oOƆOo0oOࡂƆ$oOooOęoOooOၑę */
    public static /* synthetic */ class oOooOoOooO {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C5380Oo0oOOo0oO(int[] iArr, Object[] objArr, int i, int i2, MessageLite messageLite, ProtoSyntax protoSyntax, boolean z, int[] iArr2, int i3, int i4, InterfaceC5381OoO0oOoO0o interfaceC5381OoO0oOoO0o, O0ooO0oo o0ooO0oo, AbstractC5403o000Oo000O abstractC5403o000Oo000O, AbstractC5368O0OooO0Ooo abstractC5368O0OooO0Ooo, OOo0OOo0 oOo0OOo0) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i;
        this.maxFieldNumber = i2;
        this.lite = messageLite instanceof GeneratedMessageLite;
        this.syntax = protoSyntax;
        this.hasExtensions = abstractC5368O0OooO0Ooo != null && abstractC5368O0OooO0Ooo.hasExtensions(messageLite);
        this.useCachedSizeField = z;
        this.intArray = iArr2;
        this.checkInitializedCount = i3;
        this.repeatedFieldOffsetStart = i4;
        this.newInstanceSchema = interfaceC5381OoO0oOoO0o;
        this.listFieldSchema = o0ooO0oo;
        this.unknownFieldSchema = abstractC5403o000Oo000O;
        this.extensionSchema = abstractC5368O0OooO0Ooo;
        this.defaultInstance = messageLite;
        this.mapFieldSchema = oOo0OOo0;
    }

    private boolean arePresentForEquals(Object obj, Object obj2, int i) {
        return isFieldPresent(obj, i) == isFieldPresent(obj2, i);
    }

    private static <T> boolean booleanAt(T t, long j) {
        return o00O0o00O0.getBoolean(t, j);
    }

    private static void checkMutable(Object obj) {
        if (isMutable(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] bArr, int i, int i2, MapEntryLite.C5366oOooooOooo c5366oOooooOooo, Map<K, V> map, C5411oOoOoOoO.C5412oOooooOooo c5412oOooooOooo) throws IOException {
        int iDecodeVarint32 = C5411oOoOoOoO.decodeVarint32(bArr, i, c5412oOooooOooo);
        int i3 = c5412oOooooOooo.int1;
        if (i3 < 0 || i3 > i2 - iDecodeVarint32) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i4 = iDecodeVarint32 + i3;
        Object obj = c5366oOooooOooo.defaultKey;
        Object obj2 = c5366oOooooOooo.defaultValue;
        while (iDecodeVarint32 < i4) {
            int iDecodeVarint322 = iDecodeVarint32 + 1;
            int i5 = bArr[iDecodeVarint32];
            if (i5 < 0) {
                iDecodeVarint322 = C5411oOoOoOoO.decodeVarint32(i5, bArr, iDecodeVarint322, c5412oOooooOooo);
                i5 = c5412oOooooOooo.int1;
            }
            int i6 = iDecodeVarint322;
            int i7 = i5 >>> 3;
            int i8 = i5 & 7;
            if (i7 != 1) {
                if (i7 == 2 && i8 == c5366oOooooOooo.valueType.getWireType()) {
                    iDecodeVarint32 = decodeMapEntryValue(bArr, i6, i2, c5366oOooooOooo.valueType, c5366oOooooOooo.defaultValue.getClass(), c5412oOooooOooo);
                    obj2 = c5412oOooooOooo.object1;
                } else {
                    iDecodeVarint32 = C5411oOoOoOoO.skipField(i5, bArr, i6, i2, c5412oOooooOooo);
                }
            } else if (i8 == c5366oOooooOooo.keyType.getWireType()) {
                iDecodeVarint32 = decodeMapEntryValue(bArr, i6, i2, c5366oOooooOooo.keyType, null, c5412oOooooOooo);
                obj = c5412oOooooOooo.object1;
            } else {
                iDecodeVarint32 = C5411oOoOoOoO.skipField(i5, bArr, i6, i2, c5412oOooooOooo);
            }
        }
        if (iDecodeVarint32 != i4) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i4;
    }

    private int decodeMapEntryValue(byte[] bArr, int i, int i2, WireFormat.FieldType fieldType, Class<?> cls, C5411oOoOoOoO.C5412oOooooOooo c5412oOooooOooo) throws IOException {
        switch (oOooOoOooO.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int iDecodeVarint64 = C5411oOoOoOoO.decodeVarint64(bArr, i, c5412oOooooOooo);
                c5412oOooooOooo.object1 = Boolean.valueOf(c5412oOooooOooo.long1 != 0);
                return iDecodeVarint64;
            case 2:
                return C5411oOoOoOoO.decodeBytes(bArr, i, c5412oOooooOooo);
            case 3:
                c5412oOooooOooo.object1 = Double.valueOf(C5411oOoOoOoO.decodeDouble(bArr, i));
                return i + 8;
            case 4:
            case 5:
                c5412oOooooOooo.object1 = Integer.valueOf(C5411oOoOoOoO.decodeFixed32(bArr, i));
                return i + 4;
            case 6:
            case 7:
                c5412oOooooOooo.object1 = Long.valueOf(C5411oOoOoOoO.decodeFixed64(bArr, i));
                return i + 8;
            case 8:
                c5412oOooooOooo.object1 = Float.valueOf(C5411oOoOoOoO.decodeFloat(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iDecodeVarint32 = C5411oOoOoOoO.decodeVarint32(bArr, i, c5412oOooooOooo);
                c5412oOooooOooo.object1 = Integer.valueOf(c5412oOooooOooo.int1);
                return iDecodeVarint32;
            case 12:
            case 13:
                int iDecodeVarint642 = C5411oOoOoOoO.decodeVarint64(bArr, i, c5412oOooooOooo);
                c5412oOooooOooo.object1 = Long.valueOf(c5412oOooooOooo.long1);
                return iDecodeVarint642;
            case 14:
                return C5411oOoOoOoO.decodeMessageField(Ooo00Ooo00.getInstance().schemaFor((Class) cls), bArr, i, i2, c5412oOooooOooo);
            case 15:
                int iDecodeVarint322 = C5411oOoOoOoO.decodeVarint32(bArr, i, c5412oOooooOooo);
                c5412oOooooOooo.object1 = Integer.valueOf(CodedInputStream.decodeZigZag32(c5412oOooooOooo.int1));
                return iDecodeVarint322;
            case 16:
                int iDecodeVarint643 = C5411oOoOoOoO.decodeVarint64(bArr, i, c5412oOooooOooo);
                c5412oOooooOooo.object1 = Long.valueOf(CodedInputStream.decodeZigZag64(c5412oOooooOooo.long1));
                return iDecodeVarint643;
            case 17:
                return C5411oOoOoOoO.decodeStringRequireUtf8(bArr, i, c5412oOooooOooo);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static <T> double doubleAt(T t, long j) {
        return o00O0o00O0.getDouble(t, j);
    }

    private <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i, UB ub, AbstractC5403o000Oo000O abstractC5403o000Oo000O, Object obj2) {
        Internal.EnumVerifier enumFieldVerifier;
        int iNumberAt = numberAt(i);
        Object object = o00O0o00O0.getObject(obj, offset(typeAndOffsetAt(i)));
        return (object == null || (enumFieldVerifier = getEnumFieldVerifier(i)) == null) ? ub : (UB) filterUnknownEnumMap(i, iNumberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub, abstractC5403o000Oo000O, obj2);
    }

    private <K, V, UT, UB> UB filterUnknownEnumMap(int i, int i2, Map<K, V> map, Internal.EnumVerifier enumVerifier, UB ub, AbstractC5403o000Oo000O abstractC5403o000Oo000O, Object obj) {
        MapEntryLite.C5366oOooooOooo c5366oOooooOoooForMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = (UB) abstractC5403o000Oo000O.getBuilderFromMessage(obj);
                }
                ByteString.O0O0oO0O0o o0O0oO0O0oNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(c5366oOooooOoooForMapMetadata, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.writeTo(o0O0oO0O0oNewCodedBuilder.getCodedOutput(), c5366oOooooOoooForMapMetadata, next.getKey(), next.getValue());
                    abstractC5403o000Oo000O.addLengthDelimited(ub, i2, o0O0oO0O0oNewCodedBuilder.build());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private static <T> float floatAt(T t, long j) {
        return o00O0o00O0.getFloat(t, j);
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int i) {
        return (Internal.EnumVerifier) this.objects[((i / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int i) {
        return this.objects[(i / 3) * 2];
    }

    private InterfaceC5393OoooOooo getMessageFieldSchema(int i) {
        int i2 = (i / 3) * 2;
        InterfaceC5393OoooOooo interfaceC5393OoooOooo = (InterfaceC5393OoooOooo) this.objects[i2];
        if (interfaceC5393OoooOooo != null) {
            return interfaceC5393OoooOooo;
        }
        InterfaceC5393OoooOooo interfaceC5393OoooOoooSchemaFor = Ooo00Ooo00.getInstance().schemaFor((Class) this.objects[i2 + 1]);
        this.objects[i2] = interfaceC5393OoooOoooSchemaFor;
        return interfaceC5393OoooOoooSchemaFor;
    }

    public static UnknownFieldSetLite getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(AbstractC5403o000Oo000O abstractC5403o000Oo000O, Object obj) {
        return abstractC5403o000Oo000O.getSerializedSize(abstractC5403o000Oo000O.getFromMessage(obj));
    }

    private static <T> int intAt(T t, long j) {
        return o00O0o00O0.getInt(t, j);
    }

    private static boolean isEnforceUtf8(int i) {
        return (i & 536870912) != 0;
    }

    private boolean isFieldPresent(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? isFieldPresent(obj, i) : (i3 & i4) != 0;
    }

    private static boolean isLegacyEnumIsClosed(int i) {
        return (i & Integer.MIN_VALUE) != 0;
    }

    private <N> boolean isListInitialized(Object obj, int i, int i2) {
        List list = (List) o00O0o00O0.getObject(obj, offset(i));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC5393OoooOooo messageFieldSchema = getMessageFieldSchema(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!messageFieldSchema.isInitialized(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    private boolean isMapInitialized(Object obj, int i, int i2) {
        Map<?, ?> mapForMapData = this.mapFieldSchema.forMapData(o00O0o00O0.getObject(obj, offset(i)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        InterfaceC5393OoooOooo interfaceC5393OoooOoooSchemaFor = null;
        for (Object obj2 : mapForMapData.values()) {
            if (interfaceC5393OoooOoooSchemaFor == null) {
                interfaceC5393OoooOoooSchemaFor = Ooo00Ooo00.getInstance().schemaFor((Class) obj2.getClass());
            }
            if (!interfaceC5393OoooOoooSchemaFor.isInitialized(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMutable(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    private boolean isOneofCaseEqual(Object obj, Object obj2, int i) {
        long jPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i) & 1048575;
        return o00O0o00O0.getInt(obj, jPresenceMaskAndOffsetAt) == o00O0o00O0.getInt(obj2, jPresenceMaskAndOffsetAt);
    }

    private boolean isOneofPresent(Object obj, int i, int i2) {
        return o00O0o00O0.getInt(obj, (long) (presenceMaskAndOffsetAt(i2) & 1048575)) == i;
    }

    private static boolean isRequired(int i) {
        return (i & 268435456) != 0;
    }

    private static <T> long longAt(T t, long j) {
        return o00O0o00O0.getLong(t, j);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private <UT, UB, ET extends com.google.protobuf.FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(com.google.protobuf.AbstractC5403o000Oo000O r18, com.google.protobuf.AbstractC5368O0OooO0Ooo r19, java.lang.Object r20, com.google.protobuf.InterfaceC5387OooOoOooOo r21, com.google.protobuf.ExtensionRegistryLite r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2040
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5380Oo0oOOo0oO.mergeFromHelper(com.google.protobuf.o000OƢo000OཱƢ, com.google.protobuf.O0OooūO0Oooېū, java.lang.Object, com.google.protobuf.OooOoƛOooOo߰ƛ, com.google.protobuf.ExtensionRegistryLite):void");
    }

    private final <K, V> void mergeMap(Object obj, int i, Object obj2, ExtensionRegistryLite extensionRegistryLite, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo) throws IOException {
        long jOffset = offset(typeAndOffsetAt(i));
        Object object = o00O0o00O0.getObject(obj, jOffset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(obj2);
            o00O0o00O0.putObject(obj, jOffset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(obj2);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            o00O0o00O0.putObject(obj, jOffset, objNewMapField);
            object = objNewMapField;
        }
        interfaceC5387OooOoOooOo.readMap(this.mapFieldSchema.forMutableMapData(object), this.mapFieldSchema.forMapMetadata(obj2), extensionRegistryLite);
    }

    private void mergeMessage(Object obj, Object obj2, int i) {
        if (isFieldPresent(obj2, i)) {
            long jOffset = offset(typeAndOffsetAt(i));
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, jOffset);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + numberAt(i) + " is present but null: " + obj2);
            }
            InterfaceC5393OoooOooo messageFieldSchema = getMessageFieldSchema(i);
            if (!isFieldPresent(obj, i)) {
                if (isMutable(object)) {
                    Object objNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(objNewInstance, object);
                    unsafe.putObject(obj, jOffset, objNewInstance);
                } else {
                    unsafe.putObject(obj, jOffset, object);
                }
                setFieldPresent(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jOffset);
            if (!isMutable(object2)) {
                Object objNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(obj, jOffset, objNewInstance2);
                object2 = objNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    private void mergeOneofMessage(Object obj, Object obj2, int i) {
        int iNumberAt = numberAt(i);
        if (isOneofPresent(obj2, iNumberAt, i)) {
            long jOffset = offset(typeAndOffsetAt(i));
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, jOffset);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + numberAt(i) + " is present but null: " + obj2);
            }
            InterfaceC5393OoooOooo messageFieldSchema = getMessageFieldSchema(i);
            if (!isOneofPresent(obj, iNumberAt, i)) {
                if (isMutable(object)) {
                    Object objNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(objNewInstance, object);
                    unsafe.putObject(obj, jOffset, objNewInstance);
                } else {
                    unsafe.putObject(obj, jOffset, object);
                }
                setOneofPresent(obj, iNumberAt, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jOffset);
            if (!isMutable(object2)) {
                Object objNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(obj, jOffset, objNewInstance2);
                object2 = objNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    private void mergeSingleField(Object obj, Object obj2, int i) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i);
        long jOffset = offset(iTypeAndOffsetAt);
        int iNumberAt = numberAt(i);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putDouble(obj, jOffset, o00O0o00O0.getDouble(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 1:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putFloat(obj, jOffset, o00O0o00O0.getFloat(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 2:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putLong(obj, jOffset, o00O0o00O0.getLong(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 3:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putLong(obj, jOffset, o00O0o00O0.getLong(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 4:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putInt(obj, jOffset, o00O0o00O0.getInt(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 5:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putLong(obj, jOffset, o00O0o00O0.getLong(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 6:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putInt(obj, jOffset, o00O0o00O0.getInt(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 7:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putBoolean(obj, jOffset, o00O0o00O0.getBoolean(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 8:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putObject(obj, jOffset, o00O0o00O0.getObject(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 9:
                mergeMessage(obj, obj2, i);
                break;
            case 10:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putObject(obj, jOffset, o00O0o00O0.getObject(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 11:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putInt(obj, jOffset, o00O0o00O0.getInt(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 12:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putInt(obj, jOffset, o00O0o00O0.getInt(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 13:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putInt(obj, jOffset, o00O0o00O0.getInt(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 14:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putLong(obj, jOffset, o00O0o00O0.getLong(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 15:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putInt(obj, jOffset, o00O0o00O0.getInt(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 16:
                if (isFieldPresent(obj2, i)) {
                    o00O0o00O0.putLong(obj, jOffset, o00O0o00O0.getLong(obj2, jOffset));
                    setFieldPresent(obj, i);
                    break;
                }
                break;
            case 17:
                mergeMessage(obj, obj2, i);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(obj, obj2, jOffset);
                break;
            case 50:
                C5391OoooOOoooO.mergeMap(this.mapFieldSchema, obj, obj2, jOffset);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(obj2, iNumberAt, i)) {
                    o00O0o00O0.putObject(obj, jOffset, o00O0o00O0.getObject(obj2, jOffset));
                    setOneofPresent(obj, iNumberAt, i);
                    break;
                }
                break;
            case 60:
                mergeOneofMessage(obj, obj2, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(obj2, iNumberAt, i)) {
                    o00O0o00O0.putObject(obj, jOffset, o00O0o00O0.getObject(obj2, jOffset));
                    setOneofPresent(obj, iNumberAt, i);
                    break;
                }
                break;
            case 68:
                mergeOneofMessage(obj, obj2, i);
                break;
        }
    }

    private Object mutableMessageFieldForMerge(Object obj, int i) {
        InterfaceC5393OoooOooo messageFieldSchema = getMessageFieldSchema(i);
        long jOffset = offset(typeAndOffsetAt(i));
        if (!isFieldPresent(obj, i)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, jOffset);
        if (isMutable(object)) {
            return object;
        }
        Object objNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    private Object mutableOneofMessageFieldForMerge(Object obj, int i, int i2) {
        InterfaceC5393OoooOooo messageFieldSchema = getMessageFieldSchema(i2);
        if (!isOneofPresent(obj, i, i2)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, offset(typeAndOffsetAt(i2)));
        if (isMutable(object)) {
            return object;
        }
        Object objNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    public static <T> C5380Oo0oOOo0oO newSchema(Class<T> cls, Oo0OOOo0OO oo0OOOo0OO, InterfaceC5381OoO0oOoO0o interfaceC5381OoO0oOoO0o, O0ooO0oo o0ooO0oo, AbstractC5403o000Oo000O abstractC5403o000Oo000O, AbstractC5368O0OooO0Ooo abstractC5368O0OooO0Ooo, OOo0OOo0 oOo0OOo0) {
        return oo0OOOo0OO instanceof C5386Ooo0oOoo0o ? newSchemaForRawMessageInfo((C5386Ooo0oOoo0o) oo0OOOo0OO, interfaceC5381OoO0oOoO0o, o0ooO0oo, abstractC5403o000Oo000O, abstractC5368O0OooO0Ooo, oOo0OOo0) : newSchemaForMessageInfo((StructuralMessageInfo) oo0OOOo0OO, interfaceC5381OoO0oOoO0o, o0ooO0oo, abstractC5403o000Oo000O, abstractC5368O0OooO0Ooo, oOo0OOo0);
    }

    public static <T> C5380Oo0oOOo0oO newSchemaForMessageInfo(StructuralMessageInfo structuralMessageInfo, InterfaceC5381OoO0oOoO0o interfaceC5381OoO0oOoO0o, O0ooO0oo o0ooO0oo, AbstractC5403o000Oo000O abstractC5403o000Oo000O, AbstractC5368O0OooO0Ooo abstractC5368O0OooO0Ooo, OOo0OOo0 oOo0OOo0) {
        int fieldNumber;
        int fieldNumber2;
        int i;
        FieldInfo[] fields = structuralMessageInfo.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i2 = 0;
        int i3 = 0;
        for (FieldInfo fieldInfo : fields) {
            if (fieldInfo.getType() == FieldType.MAP) {
                i2++;
            } else if (fieldInfo.getType().id() >= 18 && fieldInfo.getType().id() <= 49) {
                i3++;
            }
        }
        int[] iArr2 = i2 > 0 ? new int[i2] : null;
        int[] iArr3 = i3 > 0 ? new int[i3] : null;
        int[] checkInitialized = structuralMessageInfo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i4 < fields.length) {
            FieldInfo fieldInfo2 = fields[i4];
            int fieldNumber3 = fieldInfo2.getFieldNumber();
            storeFieldData(fieldInfo2, iArr, i5, objArr);
            if (i6 < checkInitialized.length && checkInitialized[i6] == fieldNumber3) {
                checkInitialized[i6] = i5;
                i6++;
            }
            if (fieldInfo2.getType() == FieldType.MAP) {
                iArr2[i7] = i5;
                i7++;
            } else {
                if (fieldInfo2.getType().id() >= 18 && fieldInfo2.getType().id() <= 49) {
                    i = i5;
                    iArr3[i8] = (int) o00O0o00O0.objectFieldOffset(fieldInfo2.getField());
                    i8++;
                }
                i4++;
                i5 = i + 3;
            }
            i = i5;
            i4++;
            i5 = i + 3;
        }
        if (iArr2 == null) {
            iArr2 = EMPTY_INT_ARRAY;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr2.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr2, 0, iArr4, checkInitialized.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr2.length, iArr3.length);
        return new C5380Oo0oOOo0oO(iArr, objArr, fieldNumber, fieldNumber2, structuralMessageInfo.getDefaultInstance(), structuralMessageInfo.getSyntax(), true, iArr4, checkInitialized.length, checkInitialized.length + iArr2.length, interfaceC5381OoO0oOoO0o, o0ooO0oo, abstractC5403o000Oo000O, abstractC5368O0OooO0Ooo, oOo0OOo0);
    }

    /* JADX WARN: Removed duplicated region for block: B:340:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0375  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> com.google.protobuf.C5380Oo0oOOo0oO newSchemaForRawMessageInfo(com.google.protobuf.C5386Ooo0oOoo0o r33, com.google.protobuf.InterfaceC5381OoO0oOoO0o r34, com.google.protobuf.O0ooO0oo r35, com.google.protobuf.AbstractC5403o000Oo000O r36, com.google.protobuf.AbstractC5368O0OooO0Ooo r37, com.google.protobuf.OOo0OOo0 r38) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5380Oo0oOOo0oO.newSchemaForRawMessageInfo(com.google.protobuf.Ooo0oƘOoo0oฑƘ, com.google.protobuf.OoO0oƋOoO0oǯƋ, com.google.protobuf.O0ooŵO0ooॷŵ, com.google.protobuf.o000OƢo000OཱƢ, com.google.protobuf.O0OooūO0Oooېū, com.google.protobuf.OOo0ŻOOo0૭Ż):com.google.protobuf.Oo0oOƆOo0oOࡂƆ");
    }

    private int numberAt(int i) {
        return this.buffer[i];
    }

    private static long offset(int i) {
        return i & 1048575;
    }

    private static <T> boolean oneofBooleanAt(T t, long j) {
        return ((Boolean) o00O0o00O0.getObject(t, j)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t, long j) {
        return ((Double) o00O0o00O0.getObject(t, j)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t, long j) {
        return ((Float) o00O0o00O0.getObject(t, j)).floatValue();
    }

    private static <T> int oneofIntAt(T t, long j) {
        return ((Integer) o00O0o00O0.getObject(t, j)).intValue();
    }

    private static <T> long oneofLongAt(T t, long j) {
        return ((Long) o00O0o00O0.getObject(t, j)).longValue();
    }

    private <K, V> int parseMapField(Object obj, byte[] bArr, int i, int i2, int i3, long j, C5411oOoOoOoO.C5412oOooooOooo c5412oOooooOooo) throws IOException {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i3);
        Object object = unsafe.getObject(obj, j);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            unsafe.putObject(obj, j, objNewMapField);
            object = objNewMapField;
        }
        return decodeMapEntry(bArr, i, i2, this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry), this.mapFieldSchema.forMutableMapData(object), c5412oOooooOooo);
    }

    private int parseOneofField(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, C5411oOoOoOoO.C5412oOooooOooo c5412oOooooOooo) throws IOException {
        Unsafe unsafe = UNSAFE;
        long j2 = this.buffer[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(C5411oOoOoOoO.decodeDouble(bArr, i)));
                int i9 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(C5411oOoOoOoO.decodeFloat(bArr, i)));
                int i10 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint64 = C5411oOoOoOoO.decodeVarint64(bArr, i, c5412oOooooOooo);
                unsafe.putObject(obj, j, Long.valueOf(c5412oOooooOooo.long1));
                unsafe.putInt(obj, j2, i4);
                return iDecodeVarint64;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint32 = C5411oOoOoOoO.decodeVarint32(bArr, i, c5412oOooooOooo);
                unsafe.putObject(obj, j, Integer.valueOf(c5412oOooooOooo.int1));
                unsafe.putInt(obj, j2, i4);
                return iDecodeVarint32;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(C5411oOoOoOoO.decodeFixed64(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(C5411oOoOoOoO.decodeFixed32(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint642 = C5411oOoOoOoO.decodeVarint64(bArr, i, c5412oOooooOooo);
                unsafe.putObject(obj, j, Boolean.valueOf(c5412oOooooOooo.long1 != 0));
                unsafe.putInt(obj, j2, i4);
                return iDecodeVarint642;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iDecodeVarint322 = C5411oOoOoOoO.decodeVarint32(bArr, i, c5412oOooooOooo);
                int i13 = c5412oOooooOooo.int1;
                if (i13 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !o00Oo00O.isValidUtf8(bArr, iDecodeVarint322, iDecodeVarint322 + i13)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iDecodeVarint322, i13, Internal.UTF_8));
                    iDecodeVarint322 += i13;
                }
                unsafe.putInt(obj, j2, i4);
                return iDecodeVarint322;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objMutableOneofMessageFieldForMerge = mutableOneofMessageFieldForMerge(obj, i4, i8);
                int iMergeMessageField = C5411oOoOoOoO.mergeMessageField(objMutableOneofMessageFieldForMerge, getMessageFieldSchema(i8), bArr, i, i2, c5412oOooooOooo);
                storeOneofMessageField(obj, i4, i8, objMutableOneofMessageFieldForMerge);
                return iMergeMessageField;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iDecodeBytes = C5411oOoOoOoO.decodeBytes(bArr, i, c5412oOooooOooo);
                unsafe.putObject(obj, j, c5412oOooooOooo.object1);
                unsafe.putInt(obj, j2, i4);
                return iDecodeBytes;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint323 = C5411oOoOoOoO.decodeVarint32(bArr, i, c5412oOooooOooo);
                int i14 = c5412oOooooOooo.int1;
                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(i8);
                if (enumFieldVerifier != null && !enumFieldVerifier.isInRange(i14)) {
                    getMutableUnknownFields(obj).storeField(i3, Long.valueOf(i14));
                    return iDecodeVarint323;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i14));
                unsafe.putInt(obj, j2, i4);
                return iDecodeVarint323;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint324 = C5411oOoOoOoO.decodeVarint32(bArr, i, c5412oOooooOooo);
                unsafe.putObject(obj, j, Integer.valueOf(CodedInputStream.decodeZigZag32(c5412oOooooOooo.int1)));
                unsafe.putInt(obj, j2, i4);
                return iDecodeVarint324;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint643 = C5411oOoOoOoO.decodeVarint64(bArr, i, c5412oOooooOooo);
                unsafe.putObject(obj, j, Long.valueOf(CodedInputStream.decodeZigZag64(c5412oOooooOooo.long1)));
                unsafe.putInt(obj, j2, i4);
                return iDecodeVarint643;
            case 68:
                if (i5 == 3) {
                    Object objMutableOneofMessageFieldForMerge2 = mutableOneofMessageFieldForMerge(obj, i4, i8);
                    int iMergeGroupField = C5411oOoOoOoO.mergeGroupField(objMutableOneofMessageFieldForMerge2, getMessageFieldSchema(i8), bArr, i, i2, (i3 & (-8)) | 4, c5412oOooooOooo);
                    storeOneofMessageField(obj, i4, i8, objMutableOneofMessageFieldForMerge2);
                    return iMergeGroupField;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int parseRepeatedField(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, C5411oOoOoOoO.C5412oOooooOooo c5412oOooooOooo) throws IOException {
        int iDecodeVarint32List;
        Unsafe unsafe = UNSAFE;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(obj, j2);
        if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
            int size = protobufListMutableCopyWithCapacity2.size();
            protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, protobufListMutableCopyWithCapacity2);
        }
        Internal.ProtobufList protobufList = protobufListMutableCopyWithCapacity2;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodePackedDoubleList(bArr, i, protobufList, c5412oOooooOooo);
                }
                if (i5 == 1) {
                    return C5411oOoOoOoO.decodeDoubleList(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodePackedFloatList(bArr, i, protobufList, c5412oOooooOooo);
                }
                if (i5 == 5) {
                    return C5411oOoOoOoO.decodeFloatList(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodePackedVarint64List(bArr, i, protobufList, c5412oOooooOooo);
                }
                if (i5 == 0) {
                    return C5411oOoOoOoO.decodeVarint64List(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodePackedVarint32List(bArr, i, protobufList, c5412oOooooOooo);
                }
                if (i5 == 0) {
                    return C5411oOoOoOoO.decodeVarint32List(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodePackedFixed64List(bArr, i, protobufList, c5412oOooooOooo);
                }
                if (i5 == 1) {
                    return C5411oOoOoOoO.decodeFixed64List(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodePackedFixed32List(bArr, i, protobufList, c5412oOooooOooo);
                }
                if (i5 == 5) {
                    return C5411oOoOoOoO.decodeFixed32List(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodePackedBoolList(bArr, i, protobufList, c5412oOooooOooo);
                }
                if (i5 == 0) {
                    return C5411oOoOoOoO.decodeBoolList(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 26:
                if (i5 == 2) {
                    return (j & 536870912) == 0 ? C5411oOoOoOoO.decodeStringList(i3, bArr, i, i2, protobufList, c5412oOooooOooo) : C5411oOoOoOoO.decodeStringListRequireUtf8(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodeMessageList(getMessageFieldSchema(i6), i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodeBytesList(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iDecodeVarint32List = C5411oOoOoOoO.decodeVarint32List(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                    }
                    return i;
                }
                iDecodeVarint32List = C5411oOoOoOoO.decodePackedVarint32List(bArr, i, protobufList, c5412oOooooOooo);
                C5391OoooOOoooO.filterUnknownEnumList(obj, i4, protobufList, getEnumFieldVerifier(i6), (Object) null, this.unknownFieldSchema);
                return iDecodeVarint32List;
            case 33:
            case 47:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodePackedSInt32List(bArr, i, protobufList, c5412oOooooOooo);
                }
                if (i5 == 0) {
                    return C5411oOoOoOoO.decodeSInt32List(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    return C5411oOoOoOoO.decodePackedSInt64List(bArr, i, protobufList, c5412oOooooOooo);
                }
                if (i5 == 0) {
                    return C5411oOoOoOoO.decodeSInt64List(i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            case 49:
                if (i5 == 3) {
                    return C5411oOoOoOoO.decodeGroupList(getMessageFieldSchema(i6), i3, bArr, i, i2, protobufList, c5412oOooooOooo);
                }
                return i;
            default:
                return i;
        }
    }

    private int positionForFieldNumber(int i) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i, 0);
    }

    private int presenceMaskAndOffsetAt(int i) {
        return this.buffer[i + 2];
    }

    private <E> void readGroupList(Object obj, long j, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, InterfaceC5393OoooOooo interfaceC5393OoooOooo, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        interfaceC5387OooOoOooOo.readGroupList(this.listFieldSchema.mutableListAt(obj, j), interfaceC5393OoooOooo, extensionRegistryLite);
    }

    private <E> void readMessageList(Object obj, int i, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, InterfaceC5393OoooOooo interfaceC5393OoooOooo, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        interfaceC5387OooOoOooOo.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i)), interfaceC5393OoooOooo, extensionRegistryLite);
    }

    private void readString(Object obj, int i, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo) throws IOException {
        if (isEnforceUtf8(i)) {
            o00O0o00O0.putObject(obj, offset(i), interfaceC5387OooOoOooOo.readStringRequireUtf8());
        } else if (this.lite) {
            o00O0o00O0.putObject(obj, offset(i), interfaceC5387OooOoOooOo.readString());
        } else {
            o00O0o00O0.putObject(obj, offset(i), interfaceC5387OooOoOooOo.readBytes());
        }
    }

    private void readStringList(Object obj, int i, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo) throws IOException {
        if (isEnforceUtf8(i)) {
            interfaceC5387OooOoOooOo.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i)));
        } else {
            interfaceC5387OooOoOooOo.readStringList(this.listFieldSchema.mutableListAt(obj, offset(i)));
        }
    }

    private static java.lang.reflect.Field reflectField(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void setFieldPresent(Object obj, int i) {
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i);
        long j = 1048575 & iPresenceMaskAndOffsetAt;
        if (j == 1048575) {
            return;
        }
        o00O0o00O0.putInt(obj, j, (1 << (iPresenceMaskAndOffsetAt >>> 20)) | o00O0o00O0.getInt(obj, j));
    }

    private void setOneofPresent(Object obj, int i, int i2) {
        o00O0o00O0.putInt(obj, presenceMaskAndOffsetAt(i2) & 1048575, i);
    }

    private int slowPositionForFieldNumber(int i, int i2) {
        int length = (this.buffer.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iNumberAt = numberAt(i4);
            if (i == iNumberAt) {
                return i4;
            }
            if (i < iNumberAt) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void storeFieldData(com.google.protobuf.FieldInfo r8, int[] r9, int r10, java.lang.Object[] r11) {
        /*
            com.google.protobuf.OoOoOƓOoOoOಢƓ r0 = r8.getOneof()
            r1 = 0
            if (r0 == 0) goto L25
            com.google.protobuf.FieldType r2 = r8.getType()
            int r2 = r2.id()
            int r2 = r2 + 51
            java.lang.reflect.Field r3 = r0.getValueField()
            long r3 = com.google.protobuf.o00O0o00O0.objectFieldOffset(r3)
            int r3 = (int) r3
            java.lang.reflect.Field r0 = r0.getCaseField()
            long r4 = com.google.protobuf.o00O0o00O0.objectFieldOffset(r0)
        L22:
            int r0 = (int) r4
            r4 = r1
            goto L6c
        L25:
            com.google.protobuf.FieldType r0 = r8.getType()
            java.lang.reflect.Field r2 = r8.getField()
            long r2 = com.google.protobuf.o00O0o00O0.objectFieldOffset(r2)
            int r3 = (int) r2
            int r2 = r0.id()
            boolean r4 = r0.isList()
            if (r4 != 0) goto L5a
            boolean r0 = r0.isMap()
            if (r0 != 0) goto L5a
            java.lang.reflect.Field r0 = r8.getPresenceField()
            if (r0 != 0) goto L4c
            r0 = 1048575(0xfffff, float:1.469367E-39)
            goto L51
        L4c:
            long r4 = com.google.protobuf.o00O0o00O0.objectFieldOffset(r0)
            int r0 = (int) r4
        L51:
            int r4 = r8.getPresenceMask()
            int r4 = java.lang.Integer.numberOfTrailingZeros(r4)
            goto L6c
        L5a:
            java.lang.reflect.Field r0 = r8.getCachedSizeField()
            if (r0 != 0) goto L63
            r0 = r1
            r4 = r0
            goto L6c
        L63:
            java.lang.reflect.Field r0 = r8.getCachedSizeField()
            long r4 = com.google.protobuf.o00O0o00O0.objectFieldOffset(r0)
            goto L22
        L6c:
            int r5 = r8.getFieldNumber()
            r9[r10] = r5
            int r5 = r10 + 1
            boolean r6 = r8.isEnforceUtf8()
            if (r6 == 0) goto L7d
            r6 = 536870912(0x20000000, float:1.0842022E-19)
            goto L7e
        L7d:
            r6 = r1
        L7e:
            boolean r7 = r8.isRequired()
            if (r7 == 0) goto L86
            r1 = 268435456(0x10000000, float:2.524355E-29)
        L86:
            r1 = r1 | r6
            int r2 = r2 << 20
            r1 = r1 | r2
            r1 = r1 | r3
            r9[r5] = r1
            int r1 = r10 + 2
            int r2 = r4 << 20
            r0 = r0 | r2
            r9[r1] = r0
            java.lang.Class r9 = r8.getMessageFieldClass()
            java.lang.Object r0 = r8.getMapDefaultEntry()
            if (r0 == 0) goto Lbe
            int r10 = r10 / 3
            int r10 = r10 * 2
            java.lang.Object r0 = r8.getMapDefaultEntry()
            r11[r10] = r0
            if (r9 == 0) goto Laf
            int r10 = r10 + 1
            r11[r10] = r9
            return
        Laf:
            com.google.protobuf.Internal$EnumVerifier r9 = r8.getEnumVerifier()
            if (r9 == 0) goto Ldb
            int r10 = r10 + 1
            com.google.protobuf.Internal$EnumVerifier r8 = r8.getEnumVerifier()
            r11[r10] = r8
            return
        Lbe:
            if (r9 == 0) goto Lc9
            int r10 = r10 / 3
            int r10 = r10 * 2
            int r10 = r10 + 1
            r11[r10] = r9
            return
        Lc9:
            com.google.protobuf.Internal$EnumVerifier r9 = r8.getEnumVerifier()
            if (r9 == 0) goto Ldb
            int r10 = r10 / 3
            int r10 = r10 * 2
            int r10 = r10 + 1
            com.google.protobuf.Internal$EnumVerifier r8 = r8.getEnumVerifier()
            r11[r10] = r8
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5380Oo0oOOo0oO.storeFieldData(com.google.protobuf.FieldInfo, int[], int, java.lang.Object[]):void");
    }

    private void storeMessageField(Object obj, int i, Object obj2) {
        UNSAFE.putObject(obj, offset(typeAndOffsetAt(i)), obj2);
        setFieldPresent(obj, i);
    }

    private void storeOneofMessageField(Object obj, int i, int i2, Object obj2) {
        UNSAFE.putObject(obj, offset(typeAndOffsetAt(i2)), obj2);
        setOneofPresent(obj, i, i2);
    }

    private static int type(int i) {
        return (i & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int i) {
        return this.buffer[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void writeFieldsInAscendingOrder(java.lang.Object r19, com.google.protobuf.Writer r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5380Oo0oOOo0oO.writeFieldsInAscendingOrder(java.lang.Object, com.google.protobuf.Writer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:296:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void writeFieldsInDescendingOrder(java.lang.Object r11, com.google.protobuf.Writer r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5380Oo0oOOo0oO.writeFieldsInDescendingOrder(java.lang.Object, com.google.protobuf.Writer):void");
    }

    private <K, V> void writeMapHelper(Writer writer, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            writer.writeMap(i, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2)), this.mapFieldSchema.forMapData(obj));
        }
    }

    private void writeString(int i, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.writeString(i, (String) obj);
        } else {
            writer.writeBytes(i, (ByteString) obj);
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(AbstractC5403o000Oo000O abstractC5403o000Oo000O, Object obj, Writer writer) throws IOException {
        abstractC5403o000Oo000O.writeTo(abstractC5403o000Oo000O.getFromMessage(obj), writer);
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public boolean equals(Object obj, Object obj2) {
        int length = this.buffer.length;
        for (int i = 0; i < length; i += 3) {
            if (!equals(obj, obj2, i)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(obj).equals(this.unknownFieldSchema.getFromMessage(obj2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(obj).equals(this.extensionSchema.getExtensions(obj2));
        }
        return true;
    }

    public int getSchemaSize() {
        return this.buffer.length * 3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public int getSerializedSize(Object obj) {
        int i;
        int iComputeDoubleSize;
        int iComputeFloatSize;
        int iComputeInt64Size;
        int iComputeSizeFixed64ListNoTag;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        C5380Oo0oOOo0oO c5380Oo0oOOo0oO = this;
        Object obj2 = obj;
        Unsafe unsafe = UNSAFE;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i3 < c5380Oo0oOOo0oO.buffer.length) {
            int iTypeAndOffsetAt = c5380Oo0oOOo0oO.typeAndOffsetAt(i3);
            int iType = type(iTypeAndOffsetAt);
            int iNumberAt = c5380Oo0oOOo0oO.numberAt(i3);
            int i7 = c5380Oo0oOOo0oO.buffer[i3 + 2];
            int i8 = i7 & i2;
            if (iType <= 17) {
                if (i8 != i6) {
                    i4 = i8 == i2 ? 0 : unsafe.getInt(obj2, i8);
                    i6 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            int i9 = i5;
            long jOffset = offset(iTypeAndOffsetAt);
            if (iType < FieldType.DOUBLE_LIST_PACKED.id() || iType > FieldType.SINT64_LIST_PACKED.id()) {
                i8 = 0;
            }
            switch (iType) {
                case 0:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, AudioStats.AUDIO_AMPLITUDE_NONE);
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 1:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeFloatSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i5 = i9 + iComputeFloatSize;
                        c5380Oo0oOOo0oO = this;
                        obj2 = obj;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 2:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeInt64Size = CodedOutputStream.computeInt64Size(iNumberAt, unsafe.getLong(obj2, jOffset));
                        i5 = i9 + iComputeInt64Size;
                        c5380Oo0oOOo0oO = this;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    i5 = i9;
                    break;
                case 3:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeInt64Size = CodedOutputStream.computeUInt64Size(iNumberAt, unsafe.getLong(obj2, jOffset));
                        i5 = i9 + iComputeInt64Size;
                        c5380Oo0oOOo0oO = this;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    i5 = i9;
                    break;
                case 4:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeInt64Size = CodedOutputStream.computeInt32Size(iNumberAt, unsafe.getInt(obj2, jOffset));
                        i5 = i9 + iComputeInt64Size;
                        c5380Oo0oOOo0oO = this;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    i5 = i9;
                    break;
                case 5:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeFloatSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i5 = i9 + iComputeFloatSize;
                        c5380Oo0oOOo0oO = this;
                        obj2 = obj;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 6:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeFloatSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i5 = i9 + iComputeFloatSize;
                        c5380Oo0oOOo0oO = this;
                        obj2 = obj;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 7:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeFloatSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i5 = i9 + iComputeFloatSize;
                        c5380Oo0oOOo0oO = this;
                        obj2 = obj;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 8:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        Object object = unsafe.getObject(obj2, jOffset);
                        iComputeInt64Size = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        i5 = i9 + iComputeInt64Size;
                        c5380Oo0oOOo0oO = this;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    i5 = i9;
                    break;
                case 9:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeDoubleSize = C5391OoooOOoooO.computeSizeMessage(iNumberAt, unsafe.getObject(obj2, jOffset), c5380Oo0oOOo0oO.getMessageFieldSchema(i3));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 10:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeInt64Size = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(obj2, jOffset));
                        i5 = i9 + iComputeInt64Size;
                        c5380Oo0oOOo0oO = this;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    i5 = i9;
                    break;
                case 11:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeInt64Size = CodedOutputStream.computeUInt32Size(iNumberAt, unsafe.getInt(obj2, jOffset));
                        i5 = i9 + iComputeInt64Size;
                        c5380Oo0oOOo0oO = this;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    i5 = i9;
                    break;
                case 12:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeInt64Size = CodedOutputStream.computeEnumSize(iNumberAt, unsafe.getInt(obj2, jOffset));
                        i5 = i9 + iComputeInt64Size;
                        c5380Oo0oOOo0oO = this;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    i5 = i9;
                    break;
                case 13:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeFloatSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i5 = i9 + iComputeFloatSize;
                        c5380Oo0oOOo0oO = this;
                        obj2 = obj;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 14:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeFloatSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i5 = i9 + iComputeFloatSize;
                        c5380Oo0oOOo0oO = this;
                        obj2 = obj;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 15:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeInt64Size = CodedOutputStream.computeSInt32Size(iNumberAt, unsafe.getInt(obj2, jOffset));
                        i5 = i9 + iComputeInt64Size;
                        c5380Oo0oOOo0oO = this;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    i5 = i9;
                    break;
                case 16:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeInt64Size = CodedOutputStream.computeSInt64Size(iNumberAt, unsafe.getLong(obj2, jOffset));
                        i5 = i9 + iComputeInt64Size;
                        c5380Oo0oOOo0oO = this;
                        break;
                    }
                    c5380Oo0oOOo0oO = this;
                    i5 = i9;
                    break;
                case 17:
                    if (c5380Oo0oOOo0oO.isFieldPresent(obj2, i3, i6, i4, i)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(obj2, jOffset), c5380Oo0oOOo0oO.getMessageFieldSchema(i3));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 18:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 19:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 20:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeInt64List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 21:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeUInt64List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 22:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeInt32List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 23:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 24:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 25:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeBoolList(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 26:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeStringList(iNumberAt, (List) unsafe.getObject(obj2, jOffset));
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 27:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeMessageList(iNumberAt, (List) unsafe.getObject(obj2, jOffset), c5380Oo0oOOo0oO.getMessageFieldSchema(i3));
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 28:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeByteStringList(iNumberAt, (List) unsafe.getObject(obj2, jOffset));
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 29:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeUInt32List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 30:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeEnumList(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 31:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 32:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 33:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeSInt32List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 34:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeSInt64List(iNumberAt, (List) unsafe.getObject(obj2, jOffset), false);
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 35:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 36:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 37:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeInt64ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 38:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeUInt64ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 39:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeInt32ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 40:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 41:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 42:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeBoolListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 43:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeUInt32ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 44:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeEnumListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 45:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 46:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 47:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeSInt32ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 48:
                    iComputeSizeFixed64ListNoTag = C5391OoooOOoooO.computeSizeSInt64ListNoTag((List) unsafe.getObject(obj2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (c5380Oo0oOOo0oO.useCachedSizeField) {
                            unsafe.putInt(obj2, i8, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i5 = i9 + iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        break;
                    }
                    i5 = i9;
                    break;
                case 49:
                    iComputeDoubleSize = C5391OoooOOoooO.computeSizeGroupList(iNumberAt, (List) unsafe.getObject(obj2, jOffset), c5380Oo0oOOo0oO.getMessageFieldSchema(i3));
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 50:
                    iComputeDoubleSize = c5380Oo0oOOo0oO.mapFieldSchema.getSerializedSize(iNumberAt, unsafe.getObject(obj2, jOffset), c5380Oo0oOOo0oO.getMapFieldDefaultEntry(i3));
                    i5 = i9 + iComputeDoubleSize;
                    break;
                case 51:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, AudioStats.AUDIO_AMPLITUDE_NONE);
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 52:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 53:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(obj2, jOffset));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 54:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(obj2, jOffset));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 55:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(obj2, jOffset));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 56:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 57:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 58:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 59:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        Object object2 = unsafe.getObject(obj2, jOffset);
                        iComputeDoubleSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 60:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = C5391OoooOOoooO.computeSizeMessage(iNumberAt, unsafe.getObject(obj2, jOffset), c5380Oo0oOOo0oO.getMessageFieldSchema(i3));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 61:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(obj2, jOffset));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 62:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(obj2, jOffset));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 63:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(obj2, jOffset));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 64:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 65:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 66:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(obj2, jOffset));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 67:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(obj2, jOffset));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                case 68:
                    if (c5380Oo0oOOo0oO.isOneofPresent(obj2, iNumberAt, i3)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(obj2, jOffset), c5380Oo0oOOo0oO.getMessageFieldSchema(i3));
                        i5 = i9 + iComputeDoubleSize;
                        break;
                    }
                    i5 = i9;
                    break;
                default:
                    i5 = i9;
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        int unknownFieldsSerializedSize = i5 + c5380Oo0oOOo0oO.getUnknownFieldsSerializedSize(c5380Oo0oOOo0oO.unknownFieldSchema, obj2);
        return c5380Oo0oOOo0oO.hasExtensions ? unknownFieldsSerializedSize + c5380Oo0oOOo0oO.extensionSchema.getExtensions(obj2).getSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public int hashCode(Object obj) {
        int i;
        int iHashLong;
        int length = this.buffer.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i3);
            int iNumberAt = numberAt(i3);
            long jOffset = offset(iTypeAndOffsetAt);
            int iHashCode = 37;
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(o00O0o00O0.getDouble(obj, jOffset)));
                    i2 = i + iHashLong;
                    break;
                case 1:
                    i = i2 * 53;
                    iHashLong = Float.floatToIntBits(o00O0o00O0.getFloat(obj, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 2:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(o00O0o00O0.getLong(obj, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 3:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(o00O0o00O0.getLong(obj, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 4:
                    i = i2 * 53;
                    iHashLong = o00O0o00O0.getInt(obj, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 5:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(o00O0o00O0.getLong(obj, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 6:
                    i = i2 * 53;
                    iHashLong = o00O0o00O0.getInt(obj, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 7:
                    i = i2 * 53;
                    iHashLong = Internal.hashBoolean(o00O0o00O0.getBoolean(obj, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 8:
                    i = i2 * 53;
                    iHashLong = ((String) o00O0o00O0.getObject(obj, jOffset)).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 9:
                    Object object = o00O0o00O0.getObject(obj, jOffset);
                    if (object != null) {
                        iHashCode = object.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iHashLong = o00O0o00O0.getObject(obj, jOffset).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 11:
                    i = i2 * 53;
                    iHashLong = o00O0o00O0.getInt(obj, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 12:
                    i = i2 * 53;
                    iHashLong = o00O0o00O0.getInt(obj, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 13:
                    i = i2 * 53;
                    iHashLong = o00O0o00O0.getInt(obj, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 14:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(o00O0o00O0.getLong(obj, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 15:
                    i = i2 * 53;
                    iHashLong = o00O0o00O0.getInt(obj, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 16:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(o00O0o00O0.getLong(obj, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 17:
                    Object object2 = o00O0o00O0.getObject(obj, jOffset);
                    if (object2 != null) {
                        iHashCode = object2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iHashLong = o00O0o00O0.getObject(obj, jOffset).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 50:
                    i = i2 * 53;
                    iHashLong = o00O0o00O0.getObject(obj, jOffset).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 51:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(obj, jOffset)));
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Float.floatToIntBits(oneofFloatAt(obj, jOffset));
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(obj, jOffset));
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(obj, jOffset));
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(obj, jOffset);
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(obj, jOffset));
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(obj, jOffset);
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashBoolean(oneofBooleanAt(obj, jOffset));
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = ((String) o00O0o00O0.getObject(obj, jOffset)).hashCode();
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = o00O0o00O0.getObject(obj, jOffset).hashCode();
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = o00O0o00O0.getObject(obj, jOffset).hashCode();
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(obj, jOffset);
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(obj, jOffset);
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(obj, jOffset);
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(obj, jOffset));
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(obj, jOffset);
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(obj, jOffset));
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(obj, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = o00O0o00O0.getObject(obj, jOffset).hashCode();
                        i2 = i + iHashLong;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i2 * 53) + this.unknownFieldSchema.getFromMessage(obj).hashCode();
        return this.hasExtensions ? (iHashCode2 * 53) + this.extensionSchema.getExtensions(obj).hashCode() : iHashCode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x007c  */
    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isInitialized(java.lang.Object r15) {
        /*
            r14 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r3 = r0
            r2 = r1
            r4 = r2
        L7:
            int r5 = r14.checkInitializedCount
            r6 = 1
            if (r2 >= r5) goto L9b
            int[] r5 = r14.intArray
            r9 = r5[r2]
            int r5 = r14.numberAt(r9)
            int r13 = r14.typeAndOffsetAt(r9)
            int[] r7 = r14.buffer
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L32
            if (r8 == r0) goto L2f
            sun.misc.Unsafe r3 = com.google.protobuf.C5380Oo0oOOo0oO.UNSAFE
            long r6 = (long) r8
            int r4 = r3.getInt(r15, r6)
        L2f:
            r11 = r4
            r10 = r8
            goto L34
        L32:
            r10 = r3
            r11 = r4
        L34:
            boolean r3 = isRequired(r13)
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L43
            boolean r15 = r7.isFieldPresent(r8, r9, r10, r11, r12)
            if (r15 != 0) goto L43
            return r1
        L43:
            int r15 = type(r13)
            r3 = 9
            if (r15 == r3) goto L83
            r3 = 17
            if (r15 == r3) goto L83
            r3 = 27
            if (r15 == r3) goto L7c
            r3 = 60
            if (r15 == r3) goto L6b
            r3 = 68
            if (r15 == r3) goto L6b
            r3 = 49
            if (r15 == r3) goto L7c
            r3 = 50
            if (r15 == r3) goto L64
            goto L94
        L64:
            boolean r15 = r14.isMapInitialized(r8, r13, r9)
            if (r15 != 0) goto L94
            return r1
        L6b:
            boolean r15 = r14.isOneofPresent(r8, r5, r9)
            if (r15 == 0) goto L94
            com.google.protobuf.OoooƝOoooैƝ r15 = r14.getMessageFieldSchema(r9)
            boolean r15 = isInitialized(r8, r13, r15)
            if (r15 != 0) goto L94
            return r1
        L7c:
            boolean r15 = r14.isListInitialized(r8, r13, r9)
            if (r15 != 0) goto L94
            return r1
        L83:
            boolean r15 = r7.isFieldPresent(r8, r9, r10, r11, r12)
            if (r15 == 0) goto L94
            com.google.protobuf.OoooƝOoooैƝ r15 = r14.getMessageFieldSchema(r9)
            boolean r15 = isInitialized(r8, r13, r15)
            if (r15 != 0) goto L94
            return r1
        L94:
            int r2 = r2 + 1
            r15 = r8
            r3 = r10
            r4 = r11
            goto L7
        L9b:
            r7 = r14
            r8 = r15
            boolean r15 = r7.hasExtensions
            if (r15 == 0) goto Lae
            com.google.protobuf.O0OooūO0Oooېū r15 = r7.extensionSchema
            com.google.protobuf.FieldSet r15 = r15.getExtensions(r8)
            boolean r15 = r15.isInitialized()
            if (r15 != 0) goto Lae
            return r1
        Lae:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5380Oo0oOOo0oO.isInitialized(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x006a  */
    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void makeImmutable(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = isMutable(r8)
            if (r0 != 0) goto L8
            goto L8e
        L8:
            boolean r0 = r8 instanceof com.google.protobuf.GeneratedMessageLite
            if (r0 == 0) goto L18
            r0 = r8
            com.google.protobuf.GeneratedMessageLite r0 = (com.google.protobuf.GeneratedMessageLite) r0
            r0.clearMemoizedSerializedSize()
            r0.clearMemoizedHashCode()
            r0.markImmutable()
        L18:
            int[] r0 = r7.buffer
            int r0 = r0.length
            r1 = 0
        L1c:
            if (r1 >= r0) goto L80
            int r2 = r7.typeAndOffsetAt(r1)
            long r3 = offset(r2)
            int r2 = type(r2)
            r5 = 9
            if (r2 == r5) goto L6a
            r5 = 60
            if (r2 == r5) goto L52
            r5 = 68
            if (r2 == r5) goto L52
            switch(r2) {
                case 17: goto L6a;
                case 18: goto L4c;
                case 19: goto L4c;
                case 20: goto L4c;
                case 21: goto L4c;
                case 22: goto L4c;
                case 23: goto L4c;
                case 24: goto L4c;
                case 25: goto L4c;
                case 26: goto L4c;
                case 27: goto L4c;
                case 28: goto L4c;
                case 29: goto L4c;
                case 30: goto L4c;
                case 31: goto L4c;
                case 32: goto L4c;
                case 33: goto L4c;
                case 34: goto L4c;
                case 35: goto L4c;
                case 36: goto L4c;
                case 37: goto L4c;
                case 38: goto L4c;
                case 39: goto L4c;
                case 40: goto L4c;
                case 41: goto L4c;
                case 42: goto L4c;
                case 43: goto L4c;
                case 44: goto L4c;
                case 45: goto L4c;
                case 46: goto L4c;
                case 47: goto L4c;
                case 48: goto L4c;
                case 49: goto L4c;
                case 50: goto L3a;
                default: goto L39;
            }
        L39:
            goto L7d
        L3a:
            sun.misc.Unsafe r2 = com.google.protobuf.C5380Oo0oOOo0oO.UNSAFE
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L7d
            com.google.protobuf.OOo0ŻOOo0૭Ż r6 = r7.mapFieldSchema
            java.lang.Object r5 = r6.toImmutable(r5)
            r2.putObject(r8, r3, r5)
            goto L7d
        L4c:
            com.google.protobuf.O0ooŵO0ooॷŵ r2 = r7.listFieldSchema
            r2.makeImmutableListAt(r8, r3)
            goto L7d
        L52:
            int r2 = r7.numberAt(r1)
            boolean r2 = r7.isOneofPresent(r8, r2, r1)
            if (r2 == 0) goto L7d
            com.google.protobuf.OoooƝOoooैƝ r2 = r7.getMessageFieldSchema(r1)
            sun.misc.Unsafe r5 = com.google.protobuf.C5380Oo0oOOo0oO.UNSAFE
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.makeImmutable(r3)
            goto L7d
        L6a:
            boolean r2 = r7.isFieldPresent(r8, r1)
            if (r2 == 0) goto L7d
            com.google.protobuf.OoooƝOoooैƝ r2 = r7.getMessageFieldSchema(r1)
            sun.misc.Unsafe r5 = com.google.protobuf.C5380Oo0oOOo0oO.UNSAFE
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.makeImmutable(r3)
        L7d:
            int r1 = r1 + 3
            goto L1c
        L80:
            com.google.protobuf.o000OƢo000OཱƢ r0 = r7.unknownFieldSchema
            r0.makeImmutable(r8)
            boolean r0 = r7.hasExtensions
            if (r0 == 0) goto L8e
            com.google.protobuf.O0OooūO0Oooېū r0 = r7.extensionSchema
            r0.makeImmutable(r8)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5380Oo0oOOo0oO.makeImmutable(java.lang.Object):void");
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public void mergeFrom(Object obj, Object obj2) {
        checkMutable(obj);
        obj2.getClass();
        for (int i = 0; i < this.buffer.length; i += 3) {
            mergeSingleField(obj, obj2, i);
        }
        C5391OoooOOoooO.mergeUnknownFields(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            C5391OoooOOoooO.mergeExtensions(this.extensionSchema, obj, obj2);
        }
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public Object newInstance() {
        return this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:265:0x009d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0410 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x043e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int parseMessage(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, com.google.protobuf.C5411oOoOoOoO.C5412oOooooOooo r32) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5380Oo0oOOo0oO.parseMessage(java.lang.Object, byte[], int, int, int, com.google.protobuf.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ):int");
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public void writeTo(Object obj, Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(obj, writer);
        } else {
            writeFieldsInAscendingOrder(obj, writer);
        }
    }

    private boolean isFieldPresent(Object obj, int i) {
        boolean zEquals;
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i);
        long j = 1048575 & iPresenceMaskAndOffsetAt;
        if (j != 1048575) {
            return (o00O0o00O0.getInt(obj, j) & (1 << (iPresenceMaskAndOffsetAt >>> 20))) != 0;
        }
        int iTypeAndOffsetAt = typeAndOffsetAt(i);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return Double.doubleToRawLongBits(o00O0o00O0.getDouble(obj, jOffset)) != 0;
            case 1:
                return Float.floatToRawIntBits(o00O0o00O0.getFloat(obj, jOffset)) != 0;
            case 2:
                return o00O0o00O0.getLong(obj, jOffset) != 0;
            case 3:
                return o00O0o00O0.getLong(obj, jOffset) != 0;
            case 4:
                return o00O0o00O0.getInt(obj, jOffset) != 0;
            case 5:
                return o00O0o00O0.getLong(obj, jOffset) != 0;
            case 6:
                return o00O0o00O0.getInt(obj, jOffset) != 0;
            case 7:
                return o00O0o00O0.getBoolean(obj, jOffset);
            case 8:
                Object object = o00O0o00O0.getObject(obj, jOffset);
                if (object instanceof String) {
                    zEquals = ((String) object).isEmpty();
                    break;
                } else {
                    if (!(object instanceof ByteString)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = ByteString.EMPTY.equals(object);
                    break;
                }
            case 9:
                return o00O0o00O0.getObject(obj, jOffset) != null;
            case 10:
                zEquals = ByteString.EMPTY.equals(o00O0o00O0.getObject(obj, jOffset));
                break;
            case 11:
                return o00O0o00O0.getInt(obj, jOffset) != 0;
            case 12:
                return o00O0o00O0.getInt(obj, jOffset) != 0;
            case 13:
                return o00O0o00O0.getInt(obj, jOffset) != 0;
            case 14:
                return o00O0o00O0.getLong(obj, jOffset) != 0;
            case 15:
                return o00O0o00O0.getInt(obj, jOffset) != 0;
            case 16:
                return o00O0o00O0.getLong(obj, jOffset) != 0;
            case 17:
                return o00O0o00O0.getObject(obj, jOffset) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private int positionForFieldNumber(int i, int i2) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i, i2);
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public void mergeFrom(Object obj, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        extensionRegistryLite.getClass();
        checkMutable(obj);
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, obj, interfaceC5387OooOoOooOo, extensionRegistryLite);
    }

    private boolean equals(Object obj, Object obj2, int i) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (!arePresentForEquals(obj, obj2, i) || Double.doubleToLongBits(o00O0o00O0.getDouble(obj, jOffset)) != Double.doubleToLongBits(o00O0o00O0.getDouble(obj2, jOffset))) {
                }
                break;
            case 1:
                if (!arePresentForEquals(obj, obj2, i) || Float.floatToIntBits(o00O0o00O0.getFloat(obj, jOffset)) != Float.floatToIntBits(o00O0o00O0.getFloat(obj2, jOffset))) {
                }
                break;
            case 2:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getLong(obj, jOffset) != o00O0o00O0.getLong(obj2, jOffset)) {
                }
                break;
            case 3:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getLong(obj, jOffset) != o00O0o00O0.getLong(obj2, jOffset)) {
                }
                break;
            case 4:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getInt(obj, jOffset) != o00O0o00O0.getInt(obj2, jOffset)) {
                }
                break;
            case 5:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getLong(obj, jOffset) != o00O0o00O0.getLong(obj2, jOffset)) {
                }
                break;
            case 6:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getInt(obj, jOffset) != o00O0o00O0.getInt(obj2, jOffset)) {
                }
                break;
            case 7:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getBoolean(obj, jOffset) != o00O0o00O0.getBoolean(obj2, jOffset)) {
                }
                break;
            case 8:
                if (!arePresentForEquals(obj, obj2, i) || !C5391OoooOOoooO.safeEquals(o00O0o00O0.getObject(obj, jOffset), o00O0o00O0.getObject(obj2, jOffset))) {
                }
                break;
            case 9:
                if (!arePresentForEquals(obj, obj2, i) || !C5391OoooOOoooO.safeEquals(o00O0o00O0.getObject(obj, jOffset), o00O0o00O0.getObject(obj2, jOffset))) {
                }
                break;
            case 10:
                if (!arePresentForEquals(obj, obj2, i) || !C5391OoooOOoooO.safeEquals(o00O0o00O0.getObject(obj, jOffset), o00O0o00O0.getObject(obj2, jOffset))) {
                }
                break;
            case 11:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getInt(obj, jOffset) != o00O0o00O0.getInt(obj2, jOffset)) {
                }
                break;
            case 12:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getInt(obj, jOffset) != o00O0o00O0.getInt(obj2, jOffset)) {
                }
                break;
            case 13:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getInt(obj, jOffset) != o00O0o00O0.getInt(obj2, jOffset)) {
                }
                break;
            case 14:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getLong(obj, jOffset) != o00O0o00O0.getLong(obj2, jOffset)) {
                }
                break;
            case 15:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getInt(obj, jOffset) != o00O0o00O0.getInt(obj2, jOffset)) {
                }
                break;
            case 16:
                if (!arePresentForEquals(obj, obj2, i) || o00O0o00O0.getLong(obj, jOffset) != o00O0o00O0.getLong(obj2, jOffset)) {
                }
                break;
            case 17:
                if (!arePresentForEquals(obj, obj2, i) || !C5391OoooOOoooO.safeEquals(o00O0o00O0.getObject(obj, jOffset), o00O0o00O0.getObject(obj2, jOffset))) {
                }
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                if (!isOneofCaseEqual(obj, obj2, i) || !C5391OoooOOoooO.safeEquals(o00O0o00O0.getObject(obj, jOffset), o00O0o00O0.getObject(obj2, jOffset))) {
                }
                break;
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public void mergeFrom(Object obj, byte[] bArr, int i, int i2, C5411oOoOoOoO.C5412oOooooOooo c5412oOooooOooo) throws IOException {
        parseMessage(obj, bArr, i, i2, 0, c5412oOooooOooo);
    }

    private static boolean isInitialized(Object obj, int i, InterfaceC5393OoooOooo interfaceC5393OoooOooo) {
        return interfaceC5393OoooOooo.isInitialized(o00O0o00O0.getObject(obj, offset(i)));
    }
}
