package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import kotlin.UByte;

/* renamed from: com.google.protobuf.oOoOŞoOoO๓Ş */
/* loaded from: classes4.dex */
public final class C5411oOoOoOoO {
    static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    /* renamed from: com.google.protobuf.oOoOŞoOoO๓Ş$oOooOęoOooOၑę */
    public static /* synthetic */ class oOooOoOooO {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    private C5411oOoOoOoO() {
    }

    private static void checkRecursionLimit(int i) throws InvalidProtocolBufferException {
        if (i >= recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    public static int decodeBoolList(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) {
        C5410oOOoooOOoo c5410oOOoooOOoo = (C5410oOOoooOOoo) protobufList;
        int iDecodeVarint64 = decodeVarint64(bArr, i2, c5412oOooooOooo);
        c5410oOOoooOOoo.addBoolean(c5412oOooooOooo.long1 != 0);
        while (iDecodeVarint64 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, c5412oOooooOooo);
            c5410oOOoooOOoo.addBoolean(c5412oOooooOooo.long1 != 0);
        }
        return iDecodeVarint64;
    }

    public static int decodeBytes(byte[] bArr, int i, C5412oOooooOooo c5412oOooooOooo) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i2 > bArr.length - iDecodeVarint32) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i2 == 0) {
            c5412oOooooOooo.object1 = ByteString.EMPTY;
            return iDecodeVarint32;
        }
        c5412oOooooOooo.object1 = ByteString.copyFrom(bArr, iDecodeVarint32, i2);
        return iDecodeVarint32 + i2;
    }

    public static int decodeBytesList(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i2, c5412oOooooOooo);
        int i4 = c5412oOooooOooo.int1;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i4 > bArr.length - iDecodeVarint32) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i4 == 0) {
            protobufList.add(ByteString.EMPTY);
        } else {
            protobufList.add(ByteString.copyFrom(bArr, iDecodeVarint32, i4));
            iDecodeVarint32 += i4;
        }
        while (iDecodeVarint32 < i3) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, c5412oOooooOooo);
            int i5 = c5412oOooooOooo.int1;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i5 > bArr.length - iDecodeVarint32) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i5 == 0) {
                protobufList.add(ByteString.EMPTY);
            } else {
                protobufList.add(ByteString.copyFrom(bArr, iDecodeVarint32, i5));
                iDecodeVarint32 += i5;
            }
        }
        return iDecodeVarint32;
    }

    public static double decodeDouble(byte[] bArr, int i) {
        return Double.longBitsToDouble(decodeFixed64(bArr, i));
    }

    public static int decodeDoubleList(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) {
        O0OOoO0OOo o0OOoO0OOo = (O0OOoO0OOo) protobufList;
        o0OOoO0OOo.addDouble(decodeDouble(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            o0OOoO0OOo.addDouble(decodeDouble(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 8;
        }
        return i4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int decodeExtension(int i, byte[] bArr, int i2, int i3, GeneratedMessageLite.ExtendableMessage<?, ?> extendableMessage, GeneratedMessageLite.GeneratedExtension<?, ?> generatedExtension, AbstractC5403o000Oo000O abstractC5403o000Oo000O, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        int i4;
        int i5;
        FieldSet fieldSet = extendableMessage.extensions;
        int i6 = i >>> 3;
        if (generatedExtension.descriptor.isRepeated() && generatedExtension.descriptor.isPacked()) {
            switch (oOooOoOooO.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    O0OOoO0OOo o0OOoO0OOo = new O0OOoO0OOo();
                    int iDecodePackedDoubleList = decodePackedDoubleList(bArr, i2, o0OOoO0OOo, c5412oOooooOooo);
                    fieldSet.setField(generatedExtension.descriptor, o0OOoO0OOo);
                    return iDecodePackedDoubleList;
                case 2:
                    C5370O0o0oO0o0o c5370O0o0oO0o0o = new C5370O0o0oO0o0o();
                    int iDecodePackedFloatList = decodePackedFloatList(bArr, i2, c5370O0o0oO0o0o, c5412oOooooOooo);
                    fieldSet.setField(generatedExtension.descriptor, c5370O0o0oO0o0o);
                    return iDecodePackedFloatList;
                case 3:
                case 4:
                    C5375O0oooO0ooo c5375O0oooO0ooo = new C5375O0oooO0ooo();
                    int iDecodePackedVarint64List = decodePackedVarint64List(bArr, i2, c5375O0oooO0ooo, c5412oOooooOooo);
                    fieldSet.setField(generatedExtension.descriptor, c5375O0oooO0ooo);
                    return iDecodePackedVarint64List;
                case 5:
                case 6:
                    C5372O0oOOO0oOO c5372O0oOOO0oOO = new C5372O0oOOO0oOO();
                    int iDecodePackedVarint32List = decodePackedVarint32List(bArr, i2, c5372O0oOOO0oOO, c5412oOooooOooo);
                    fieldSet.setField(generatedExtension.descriptor, c5372O0oOOO0oOO);
                    return iDecodePackedVarint32List;
                case 7:
                case 8:
                    C5375O0oooO0ooo c5375O0oooO0ooo2 = new C5375O0oooO0ooo();
                    int iDecodePackedFixed64List = decodePackedFixed64List(bArr, i2, c5375O0oooO0ooo2, c5412oOooooOooo);
                    fieldSet.setField(generatedExtension.descriptor, c5375O0oooO0ooo2);
                    return iDecodePackedFixed64List;
                case 9:
                case 10:
                    C5372O0oOOO0oOO c5372O0oOOO0oOO2 = new C5372O0oOOO0oOO();
                    int iDecodePackedFixed32List = decodePackedFixed32List(bArr, i2, c5372O0oOOO0oOO2, c5412oOooooOooo);
                    fieldSet.setField(generatedExtension.descriptor, c5372O0oOOO0oOO2);
                    return iDecodePackedFixed32List;
                case 11:
                    C5410oOOoooOOoo c5410oOOoooOOoo = new C5410oOOoooOOoo();
                    int iDecodePackedBoolList = decodePackedBoolList(bArr, i2, c5410oOOoooOOoo, c5412oOooooOooo);
                    fieldSet.setField(generatedExtension.descriptor, c5410oOOoooOOoo);
                    return iDecodePackedBoolList;
                case 12:
                    C5372O0oOOO0oOO c5372O0oOOO0oOO3 = new C5372O0oOOO0oOO();
                    int iDecodePackedSInt32List = decodePackedSInt32List(bArr, i2, c5372O0oOOO0oOO3, c5412oOooooOooo);
                    fieldSet.setField(generatedExtension.descriptor, c5372O0oOOO0oOO3);
                    return iDecodePackedSInt32List;
                case 13:
                    C5375O0oooO0ooo c5375O0oooO0ooo3 = new C5375O0oooO0ooo();
                    int iDecodePackedSInt64List = decodePackedSInt64List(bArr, i2, c5375O0oooO0ooo3, c5412oOooooOooo);
                    fieldSet.setField(generatedExtension.descriptor, c5375O0oooO0ooo3);
                    return iDecodePackedSInt64List;
                case 14:
                    C5372O0oOOO0oOO c5372O0oOOO0oOO4 = new C5372O0oOOO0oOO();
                    int iDecodePackedVarint32List2 = decodePackedVarint32List(bArr, i2, c5372O0oOOO0oOO4, c5412oOooooOooo);
                    C5391OoooOOoooO.filterUnknownEnumList(extendableMessage, i6, c5372O0oOOO0oOO4, generatedExtension.descriptor.getEnumType(), (Object) null, abstractC5403o000Oo000O);
                    fieldSet.setField(generatedExtension.descriptor, c5372O0oOOO0oOO4);
                    return iDecodePackedVarint32List2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + generatedExtension.descriptor.getLiteType());
            }
        }
        Object objValueOf = null;
        if (generatedExtension.getLiteType() == WireFormat.FieldType.ENUM) {
            i2 = decodeVarint32(bArr, i2, c5412oOooooOooo);
            if (generatedExtension.descriptor.getEnumType().findValueByNumber(c5412oOooooOooo.int1) == null) {
                C5391OoooOOoooO.storeUnknownEnum(extendableMessage, i6, c5412oOooooOooo.int1, null, abstractC5403o000Oo000O);
                return i2;
            }
            objValueOf = Integer.valueOf(c5412oOooooOooo.int1);
        } else {
            switch (oOooOoOooO.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    i4 = i2;
                    objValueOf = Double.valueOf(decodeDouble(bArr, i4));
                    i2 = i4 + 8;
                    break;
                case 2:
                    i5 = i2;
                    objValueOf = Float.valueOf(decodeFloat(bArr, i5));
                    i2 = i5 + 4;
                    break;
                case 3:
                case 4:
                    i2 = decodeVarint64(bArr, i2, c5412oOooooOooo);
                    objValueOf = Long.valueOf(c5412oOooooOooo.long1);
                    break;
                case 5:
                case 6:
                    i2 = decodeVarint32(bArr, i2, c5412oOooooOooo);
                    objValueOf = Integer.valueOf(c5412oOooooOooo.int1);
                    break;
                case 7:
                case 8:
                    i4 = i2;
                    objValueOf = Long.valueOf(decodeFixed64(bArr, i4));
                    i2 = i4 + 8;
                    break;
                case 9:
                case 10:
                    i5 = i2;
                    objValueOf = Integer.valueOf(decodeFixed32(bArr, i5));
                    i2 = i5 + 4;
                    break;
                case 11:
                    i2 = decodeVarint64(bArr, i2, c5412oOooooOooo);
                    objValueOf = Boolean.valueOf(c5412oOooooOooo.long1 != 0);
                    break;
                case 12:
                    i2 = decodeVarint32(bArr, i2, c5412oOooooOooo);
                    objValueOf = Integer.valueOf(CodedInputStream.decodeZigZag32(c5412oOooooOooo.int1));
                    break;
                case 13:
                    i2 = decodeVarint64(bArr, i2, c5412oOooooOooo);
                    objValueOf = Long.valueOf(CodedInputStream.decodeZigZag64(c5412oOooooOooo.long1));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i2 = decodeBytes(bArr, i2, c5412oOooooOooo);
                    objValueOf = c5412oOooooOooo.object1;
                    break;
                case 16:
                    i2 = decodeString(bArr, i2, c5412oOooooOooo);
                    objValueOf = c5412oOooooOooo.object1;
                    break;
                case 17:
                    int i7 = (i6 << 3) | 4;
                    InterfaceC5393OoooOooo interfaceC5393OoooOoooSchemaFor = Ooo00Ooo00.getInstance().schemaFor((Class) generatedExtension.getMessageDefaultInstance().getClass());
                    if (generatedExtension.isRepeated()) {
                        int iDecodeGroupField = decodeGroupField(interfaceC5393OoooOoooSchemaFor, bArr, i2, i3, i7, c5412oOooooOooo);
                        fieldSet.addRepeatedField(generatedExtension.descriptor, c5412oOooooOooo.object1);
                        return iDecodeGroupField;
                    }
                    Object field = fieldSet.getField(generatedExtension.descriptor);
                    if (field == null) {
                        field = interfaceC5393OoooOoooSchemaFor.newInstance();
                        fieldSet.setField(generatedExtension.descriptor, field);
                    }
                    return mergeGroupField(field, interfaceC5393OoooOoooSchemaFor, bArr, i2, i3, i7, c5412oOooooOooo);
                case 18:
                    InterfaceC5393OoooOooo interfaceC5393OoooOoooSchemaFor2 = Ooo00Ooo00.getInstance().schemaFor((Class) generatedExtension.getMessageDefaultInstance().getClass());
                    if (generatedExtension.isRepeated()) {
                        int iDecodeMessageField = decodeMessageField(interfaceC5393OoooOoooSchemaFor2, bArr, i2, i3, c5412oOooooOooo);
                        fieldSet.addRepeatedField(generatedExtension.descriptor, c5412oOooooOooo.object1);
                        return iDecodeMessageField;
                    }
                    Object field2 = fieldSet.getField(generatedExtension.descriptor);
                    if (field2 == null) {
                        field2 = interfaceC5393OoooOoooSchemaFor2.newInstance();
                        fieldSet.setField(generatedExtension.descriptor, field2);
                    }
                    return mergeMessageField(field2, interfaceC5393OoooOoooSchemaFor2, bArr, i2, i3, c5412oOooooOooo);
            }
        }
        if (generatedExtension.isRepeated()) {
            fieldSet.addRepeatedField(generatedExtension.descriptor, objValueOf);
            return i2;
        }
        fieldSet.setField(generatedExtension.descriptor, objValueOf);
        return i2;
    }

    public static int decodeExtensionOrUnknownField(int i, byte[] bArr, int i2, int i3, Object obj, MessageLite messageLite, AbstractC5403o000Oo000O abstractC5403o000Oo000O, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtensionFindLiteExtensionByNumber = c5412oOooooOooo.extensionRegistry.findLiteExtensionByNumber(messageLite, i >>> 3);
        if (generatedExtensionFindLiteExtensionByNumber == null) {
            return decodeUnknownField(i, bArr, i2, i3, C5380Oo0oOOo0oO.getMutableUnknownFields(obj), c5412oOooooOooo);
        }
        GeneratedMessageLite.ExtendableMessage extendableMessage = (GeneratedMessageLite.ExtendableMessage) obj;
        extendableMessage.ensureExtensionsAreMutable();
        return decodeExtension(i, bArr, i2, i3, extendableMessage, generatedExtensionFindLiteExtensionByNumber, abstractC5403o000Oo000O, c5412oOooooOooo);
    }

    public static int decodeFixed32(byte[] bArr, int i) {
        return ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16);
    }

    public static int decodeFixed32List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) {
        C5372O0oOOO0oOO c5372O0oOOO0oOO = (C5372O0oOOO0oOO) protobufList;
        c5372O0oOOO0oOO.addInt(decodeFixed32(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            c5372O0oOOO0oOO.addInt(decodeFixed32(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 4;
        }
        return i4;
    }

    public static long decodeFixed64(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public static int decodeFixed64List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) {
        C5375O0oooO0ooo c5375O0oooO0ooo = (C5375O0oooO0ooo) protobufList;
        c5375O0oooO0ooo.addLong(decodeFixed64(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            c5375O0oooO0ooo.addLong(decodeFixed64(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 8;
        }
        return i4;
    }

    public static float decodeFloat(byte[] bArr, int i) {
        return Float.intBitsToFloat(decodeFixed32(bArr, i));
    }

    public static int decodeFloatList(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) {
        C5370O0o0oO0o0o c5370O0o0oO0o0o = (C5370O0o0oO0o0o) protobufList;
        c5370O0o0oO0o0o.addFloat(decodeFloat(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            c5370O0o0oO0o0o.addFloat(decodeFloat(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 4;
        }
        return i4;
    }

    public static int decodeGroupField(InterfaceC5393OoooOooo interfaceC5393OoooOooo, byte[] bArr, int i, int i2, int i3, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        Object objNewInstance = interfaceC5393OoooOooo.newInstance();
        int iMergeGroupField = mergeGroupField(objNewInstance, interfaceC5393OoooOooo, bArr, i, i2, i3, c5412oOooooOooo);
        interfaceC5393OoooOooo.makeImmutable(objNewInstance);
        c5412oOooooOooo.object1 = objNewInstance;
        return iMergeGroupField;
    }

    public static int decodeGroupList(InterfaceC5393OoooOooo interfaceC5393OoooOooo, int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        int i4 = (i & (-8)) | 4;
        int iDecodeGroupField = decodeGroupField(interfaceC5393OoooOooo, bArr, i2, i3, i4, c5412oOooooOooo);
        protobufList.add(c5412oOooooOooo.object1);
        while (iDecodeGroupField < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeGroupField, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            iDecodeGroupField = decodeGroupField(interfaceC5393OoooOooo, bArr, iDecodeVarint32, i3, i4, c5412oOooooOooo);
            protobufList.add(c5412oOooooOooo.object1);
        }
        return iDecodeGroupField;
    }

    public static int decodeMessageField(InterfaceC5393OoooOooo interfaceC5393OoooOooo, byte[] bArr, int i, int i2, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        Object objNewInstance = interfaceC5393OoooOooo.newInstance();
        int iMergeMessageField = mergeMessageField(objNewInstance, interfaceC5393OoooOooo, bArr, i, i2, c5412oOooooOooo);
        interfaceC5393OoooOooo.makeImmutable(objNewInstance);
        c5412oOooooOooo.object1 = objNewInstance;
        return iMergeMessageField;
    }

    public static int decodeMessageList(InterfaceC5393OoooOooo interfaceC5393OoooOooo, int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        int iDecodeMessageField = decodeMessageField(interfaceC5393OoooOooo, bArr, i2, i3, c5412oOooooOooo);
        protobufList.add(c5412oOooooOooo.object1);
        while (iDecodeMessageField < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeMessageField, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            iDecodeMessageField = decodeMessageField(interfaceC5393OoooOooo, bArr, iDecodeVarint32, i3, c5412oOooooOooo);
            protobufList.add(c5412oOooooOooo.object1);
        }
        return iDecodeMessageField;
    }

    public static int decodePackedBoolList(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        C5410oOOoooOOoo c5410oOOoooOOoo = (C5410oOOoooOOoo) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, c5412oOooooOooo);
            c5410oOOoooOOoo.addBoolean(c5412oOooooOooo.long1 != 0);
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedDoubleList(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        O0OOoO0OOo o0OOoO0OOo = (O0OOoO0OOo) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            o0OOoO0OOo.addDouble(decodeDouble(bArr, iDecodeVarint32));
            iDecodeVarint32 += 8;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed32List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        C5372O0oOOO0oOO c5372O0oOOO0oOO = (C5372O0oOOO0oOO) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            c5372O0oOOO0oOO.addInt(decodeFixed32(bArr, iDecodeVarint32));
            iDecodeVarint32 += 4;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed64List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        C5375O0oooO0ooo c5375O0oooO0ooo = (C5375O0oooO0ooo) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            c5375O0oooO0ooo.addLong(decodeFixed64(bArr, iDecodeVarint32));
            iDecodeVarint32 += 8;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFloatList(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        C5370O0o0oO0o0o c5370O0o0oO0o0o = (C5370O0o0oO0o0o) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            c5370O0o0oO0o0o.addFloat(decodeFloat(bArr, iDecodeVarint32));
            iDecodeVarint32 += 4;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt32List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        C5372O0oOOO0oOO c5372O0oOOO0oOO = (C5372O0oOOO0oOO) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint32, c5412oOooooOooo);
            c5372O0oOOO0oOO.addInt(CodedInputStream.decodeZigZag32(c5412oOooooOooo.int1));
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt64List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        C5375O0oooO0ooo c5375O0oooO0ooo = (C5375O0oooO0ooo) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, c5412oOooooOooo);
            c5375O0oooO0ooo.addLong(CodedInputStream.decodeZigZag64(c5412oOooooOooo.long1));
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint32List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        C5372O0oOOO0oOO c5372O0oOOO0oOO = (C5372O0oOOO0oOO) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint32, c5412oOooooOooo);
            c5372O0oOOO0oOO.addInt(c5412oOooooOooo.int1);
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint64List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        C5375O0oooO0ooo c5375O0oooO0ooo = (C5375O0oooO0ooo) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, c5412oOooooOooo);
            c5375O0oooO0ooo.addLong(c5412oOooooOooo.long1);
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodeSInt32List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) {
        C5372O0oOOO0oOO c5372O0oOOO0oOO = (C5372O0oOOO0oOO) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i2, c5412oOooooOooo);
        c5372O0oOOO0oOO.addInt(CodedInputStream.decodeZigZag32(c5412oOooooOooo.int1));
        while (iDecodeVarint32 < i3) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, c5412oOooooOooo);
            c5372O0oOOO0oOO.addInt(CodedInputStream.decodeZigZag32(c5412oOooooOooo.int1));
        }
        return iDecodeVarint32;
    }

    public static int decodeSInt64List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) {
        C5375O0oooO0ooo c5375O0oooO0ooo = (C5375O0oooO0ooo) protobufList;
        int iDecodeVarint64 = decodeVarint64(bArr, i2, c5412oOooooOooo);
        c5375O0oooO0ooo.addLong(CodedInputStream.decodeZigZag64(c5412oOooooOooo.long1));
        while (iDecodeVarint64 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, c5412oOooooOooo);
            c5375O0oooO0ooo.addLong(CodedInputStream.decodeZigZag64(c5412oOooooOooo.long1));
        }
        return iDecodeVarint64;
    }

    public static int decodeString(byte[] bArr, int i, C5412oOooooOooo c5412oOooooOooo) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i2 == 0) {
            c5412oOooooOooo.object1 = "";
            return iDecodeVarint32;
        }
        c5412oOooooOooo.object1 = new String(bArr, iDecodeVarint32, i2, Internal.UTF_8);
        return iDecodeVarint32 + i2;
    }

    public static int decodeStringList(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i2, c5412oOooooOooo);
        int i4 = c5412oOooooOooo.int1;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i4 == 0) {
            protobufList.add("");
        } else {
            protobufList.add(new String(bArr, iDecodeVarint32, i4, Internal.UTF_8));
            iDecodeVarint32 += i4;
        }
        while (iDecodeVarint32 < i3) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, c5412oOooooOooo);
            int i5 = c5412oOooooOooo.int1;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i5 == 0) {
                protobufList.add("");
            } else {
                protobufList.add(new String(bArr, iDecodeVarint32, i5, Internal.UTF_8));
                iDecodeVarint32 += i5;
            }
        }
        return iDecodeVarint32;
    }

    public static int decodeStringListRequireUtf8(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i2, c5412oOooooOooo);
        int i4 = c5412oOooooOooo.int1;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i4 == 0) {
            protobufList.add("");
        } else {
            int i5 = iDecodeVarint32 + i4;
            if (!o00Oo00O.isValidUtf8(bArr, iDecodeVarint32, i5)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            protobufList.add(new String(bArr, iDecodeVarint32, i4, Internal.UTF_8));
            iDecodeVarint32 = i5;
        }
        while (iDecodeVarint32 < i3) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, c5412oOooooOooo);
            int i6 = c5412oOooooOooo.int1;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i6 == 0) {
                protobufList.add("");
            } else {
                int i7 = iDecodeVarint32 + i6;
                if (!o00Oo00O.isValidUtf8(bArr, iDecodeVarint32, i7)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                protobufList.add(new String(bArr, iDecodeVarint32, i6, Internal.UTF_8));
                iDecodeVarint32 = i7;
            }
        }
        return iDecodeVarint32;
    }

    public static int decodeStringRequireUtf8(byte[] bArr, int i, C5412oOooooOooo c5412oOooooOooo) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i, c5412oOooooOooo);
        int i2 = c5412oOooooOooo.int1;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i2 == 0) {
            c5412oOooooOooo.object1 = "";
            return iDecodeVarint32;
        }
        c5412oOooooOooo.object1 = o00Oo00O.decodeUtf8(bArr, iDecodeVarint32, i2);
        return iDecodeVarint32 + i2;
    }

    public static int decodeUnknownField(int i, byte[] bArr, int i2, int i3, UnknownFieldSetLite unknownFieldSetLite, C5412oOooooOooo c5412oOooooOooo) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i);
        if (tagWireType == 0) {
            int iDecodeVarint64 = decodeVarint64(bArr, i2, c5412oOooooOooo);
            unknownFieldSetLite.storeField(i, Long.valueOf(c5412oOooooOooo.long1));
            return iDecodeVarint64;
        }
        if (tagWireType == 1) {
            unknownFieldSetLite.storeField(i, Long.valueOf(decodeFixed64(bArr, i2)));
            return i2 + 8;
        }
        if (tagWireType == 2) {
            int iDecodeVarint32 = decodeVarint32(bArr, i2, c5412oOooooOooo);
            int i4 = c5412oOooooOooo.int1;
            if (i4 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i4 > bArr.length - iDecodeVarint32) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i4 == 0) {
                unknownFieldSetLite.storeField(i, ByteString.EMPTY);
            } else {
                unknownFieldSetLite.storeField(i, ByteString.copyFrom(bArr, iDecodeVarint32, i4));
            }
            return iDecodeVarint32 + i4;
        }
        if (tagWireType != 3) {
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            unknownFieldSetLite.storeField(i, Integer.valueOf(decodeFixed32(bArr, i2)));
            return i2 + 4;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        int i5 = (i & (-8)) | 4;
        int i6 = c5412oOooooOooo.recursionDepth + 1;
        c5412oOooooOooo.recursionDepth = i6;
        checkRecursionLimit(i6);
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iDecodeVarint322 = decodeVarint32(bArr, i2, c5412oOooooOooo);
            i7 = c5412oOooooOooo.int1;
            if (i7 == i5) {
                i2 = iDecodeVarint322;
                break;
            }
            i2 = decodeUnknownField(i7, bArr, iDecodeVarint322, i3, unknownFieldSetLiteNewInstance, c5412oOooooOooo);
        }
        c5412oOooooOooo.recursionDepth--;
        if (i2 > i3 || i7 != i5) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        unknownFieldSetLite.storeField(i, unknownFieldSetLiteNewInstance);
        return i2;
    }

    public static int decodeVarint32(byte[] bArr, int i, C5412oOooooOooo c5412oOooooOooo) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return decodeVarint32(b, bArr, i2, c5412oOooooOooo);
        }
        c5412oOooooOooo.int1 = b;
        return i2;
    }

    public static int decodeVarint32List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) {
        C5372O0oOOO0oOO c5372O0oOOO0oOO = (C5372O0oOOO0oOO) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i2, c5412oOooooOooo);
        c5372O0oOOO0oOO.addInt(c5412oOooooOooo.int1);
        while (iDecodeVarint32 < i3) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, c5412oOooooOooo);
            c5372O0oOOO0oOO.addInt(c5412oOooooOooo.int1);
        }
        return iDecodeVarint32;
    }

    public static int decodeVarint64(byte[] bArr, int i, C5412oOooooOooo c5412oOooooOooo) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j < 0) {
            return decodeVarint64(j, bArr, i2, c5412oOooooOooo);
        }
        c5412oOooooOooo.long1 = j;
        return i2;
    }

    public static int decodeVarint64List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, C5412oOooooOooo c5412oOooooOooo) {
        C5375O0oooO0ooo c5375O0oooO0ooo = (C5375O0oooO0ooo) protobufList;
        int iDecodeVarint64 = decodeVarint64(bArr, i2, c5412oOooooOooo);
        c5375O0oooO0ooo.addLong(c5412oOooooOooo.long1);
        while (iDecodeVarint64 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, c5412oOooooOooo);
            if (i != c5412oOooooOooo.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, c5412oOooooOooo);
            c5375O0oooO0ooo.addLong(c5412oOooooOooo.long1);
        }
        return iDecodeVarint64;
    }

    public static int mergeGroupField(Object obj, InterfaceC5393OoooOooo interfaceC5393OoooOooo, byte[] bArr, int i, int i2, int i3, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        int i4 = c5412oOooooOooo.recursionDepth + 1;
        c5412oOooooOooo.recursionDepth = i4;
        checkRecursionLimit(i4);
        int message = ((C5380Oo0oOOo0oO) interfaceC5393OoooOooo).parseMessage(obj, bArr, i, i2, i3, c5412oOooooOooo);
        c5412oOooooOooo.recursionDepth--;
        c5412oOooooOooo.object1 = obj;
        return message;
    }

    public static int mergeMessageField(Object obj, InterfaceC5393OoooOooo interfaceC5393OoooOooo, byte[] bArr, int i, int i2, C5412oOooooOooo c5412oOooooOooo) throws IOException {
        int iDecodeVarint32 = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iDecodeVarint32 = decodeVarint32(i3, bArr, iDecodeVarint32, c5412oOooooOooo);
            i3 = c5412oOooooOooo.int1;
        }
        int i4 = iDecodeVarint32;
        if (i3 < 0 || i3 > i2 - i4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i5 = c5412oOooooOooo.recursionDepth + 1;
        c5412oOooooOooo.recursionDepth = i5;
        checkRecursionLimit(i5);
        int i6 = i4 + i3;
        interfaceC5393OoooOooo.mergeFrom(obj, bArr, i4, i6, c5412oOooooOooo);
        c5412oOooooOooo.recursionDepth--;
        c5412oOooooOooo.object1 = obj;
        return i6;
    }

    public static void setRecursionLimit(int i) {
        recursionLimit = i;
    }

    public static int skipField(int i, byte[] bArr, int i2, int i3, C5412oOooooOooo c5412oOooooOooo) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i);
        if (tagWireType == 0) {
            return decodeVarint64(bArr, i2, c5412oOooooOooo);
        }
        if (tagWireType == 1) {
            return i2 + 8;
        }
        if (tagWireType == 2) {
            return decodeVarint32(bArr, i2, c5412oOooooOooo) + c5412oOooooOooo.int1;
        }
        if (tagWireType != 3) {
            if (tagWireType == 5) {
                return i2 + 4;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i4 = (i & (-8)) | 4;
        int i5 = 0;
        while (i2 < i3) {
            i2 = decodeVarint32(bArr, i2, c5412oOooooOooo);
            i5 = c5412oOooooOooo.int1;
            if (i5 == i4) {
                break;
            }
            i2 = skipField(i5, bArr, i2, i3, c5412oOooooOooo);
        }
        if (i2 > i3 || i5 != i4) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i2;
    }

    /* renamed from: com.google.protobuf.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ */
    public static final class C5412oOooooOooo {
        public final ExtensionRegistryLite extensionRegistry;
        public int int1;
        public long long1;
        public Object object1;
        public int recursionDepth;

        public C5412oOooooOooo() {
            this.extensionRegistry = ExtensionRegistryLite.getEmptyRegistry();
        }

        public C5412oOooooOooo(ExtensionRegistryLite extensionRegistryLite) {
            extensionRegistryLite.getClass();
            this.extensionRegistry = extensionRegistryLite;
        }
    }

    public static int decodeVarint32(int i, byte[] bArr, int i2, C5412oOooooOooo c5412oOooooOooo) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            c5412oOooooOooo.int1 = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            c5412oOooooOooo.int1 = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            c5412oOooooOooo.int1 = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            c5412oOooooOooo.int1 = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                c5412oOooooOooo.int1 = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int decodeVarint64(long j, byte[] bArr, int i, C5412oOooooOooo c5412oOooooOooo) {
        int i2 = i + 1;
        byte b = bArr[i];
        long j2 = (j & 127) | ((b & 127) << 7);
        int i3 = 7;
        while (b < 0) {
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            i3 += 7;
            j2 |= (b2 & 127) << i3;
            i2 = i4;
            b = b2;
        }
        c5412oOooooOooo.long1 = j2;
        return i2;
    }
}
