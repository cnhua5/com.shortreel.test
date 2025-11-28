package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLite;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.protobuf.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0o00O0o00 extends AbstractC5368O0OooO0Ooo {

    /* renamed from: com.google.protobuf.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name */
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
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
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

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public int extensionNumber(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.C5361oOooooOooo) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public Object findExtensionByNumber(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i) {
        return extensionRegistryLite.findLiteExtensionByNumber(messageLite, i);
    }

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public FieldSet getExtensions(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public FieldSet getMutableExtensions(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
    }

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public boolean hasExtensions(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public void makeImmutable(Object obj) {
        getExtensions(obj).makeImmutable();
    }

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public <UT, UB> UB parseExtension(Object obj, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet, UB ub, AbstractC5403o000Oo000O abstractC5403o000Oo000O) throws IOException {
        Object objValueOf;
        Object field;
        ArrayList arrayList;
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj2;
        int number = generatedExtension.getNumber();
        if (generatedExtension.descriptor.isRepeated() && generatedExtension.descriptor.isPacked()) {
            switch (oOooOoOooO.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    interfaceC5387OooOoOooOo.readEnumList(arrayList);
                    ub = (UB) C5391OoooOOoooO.filterUnknownEnumList(obj, number, arrayList, generatedExtension.descriptor.getEnumType(), ub, abstractC5403o000Oo000O);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + generatedExtension.descriptor.getLiteType());
            }
            fieldSet.setField(generatedExtension.descriptor, arrayList);
            return ub;
        }
        if (generatedExtension.getLiteType() != WireFormat.FieldType.ENUM) {
            switch (oOooOoOooO.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(interfaceC5387OooOoOooOo.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(interfaceC5387OooOoOooOo.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(interfaceC5387OooOoOooOo.readInt64());
                    break;
                case 4:
                    objValueOf = Long.valueOf(interfaceC5387OooOoOooOo.readUInt64());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(interfaceC5387OooOoOooOo.readInt32());
                    break;
                case 6:
                    objValueOf = Long.valueOf(interfaceC5387OooOoOooOo.readFixed64());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(interfaceC5387OooOoOooOo.readFixed32());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(interfaceC5387OooOoOooOo.readBool());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(interfaceC5387OooOoOooOo.readUInt32());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(interfaceC5387OooOoOooOo.readSFixed32());
                    break;
                case 11:
                    objValueOf = Long.valueOf(interfaceC5387OooOoOooOo.readSFixed64());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(interfaceC5387OooOoOooOo.readSInt32());
                    break;
                case 13:
                    objValueOf = Long.valueOf(interfaceC5387OooOoOooOo.readSInt64());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = interfaceC5387OooOoOooOo.readBytes();
                    break;
                case 16:
                    objValueOf = interfaceC5387OooOoOooOo.readString();
                    break;
                case 17:
                    if (!generatedExtension.isRepeated()) {
                        Object field2 = fieldSet.getField(generatedExtension.descriptor);
                        if (field2 instanceof GeneratedMessageLite) {
                            InterfaceC5393OoooOooo interfaceC5393OoooOoooSchemaFor = Ooo00Ooo00.getInstance().schemaFor((Ooo00Ooo00) field2);
                            if (!((GeneratedMessageLite) field2).isMutable()) {
                                Object objNewInstance = interfaceC5393OoooOoooSchemaFor.newInstance();
                                interfaceC5393OoooOoooSchemaFor.mergeFrom(objNewInstance, field2);
                                fieldSet.setField(generatedExtension.descriptor, objNewInstance);
                                field2 = objNewInstance;
                            }
                            interfaceC5387OooOoOooOo.mergeGroupField(field2, interfaceC5393OoooOoooSchemaFor, extensionRegistryLite);
                            return ub;
                        }
                    }
                    objValueOf = interfaceC5387OooOoOooOo.readGroup(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                    break;
                case 18:
                    if (!generatedExtension.isRepeated()) {
                        Object field3 = fieldSet.getField(generatedExtension.descriptor);
                        if (field3 instanceof GeneratedMessageLite) {
                            InterfaceC5393OoooOooo interfaceC5393OoooOoooSchemaFor2 = Ooo00Ooo00.getInstance().schemaFor((Ooo00Ooo00) field3);
                            if (!((GeneratedMessageLite) field3).isMutable()) {
                                Object objNewInstance2 = interfaceC5393OoooOoooSchemaFor2.newInstance();
                                interfaceC5393OoooOoooSchemaFor2.mergeFrom(objNewInstance2, field3);
                                fieldSet.setField(generatedExtension.descriptor, objNewInstance2);
                                field3 = objNewInstance2;
                            }
                            interfaceC5387OooOoOooOo.mergeMessageField(field3, interfaceC5393OoooOoooSchemaFor2, extensionRegistryLite);
                            return ub;
                        }
                    }
                    objValueOf = interfaceC5387OooOoOooOo.readMessage(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int int32 = interfaceC5387OooOoOooOo.readInt32();
            if (generatedExtension.descriptor.getEnumType().findValueByNumber(int32) == null) {
                return (UB) C5391OoooOOoooO.storeUnknownEnum(obj, number, int32, ub, abstractC5403o000Oo000O);
            }
            objValueOf = Integer.valueOf(int32);
        }
        if (generatedExtension.isRepeated()) {
            fieldSet.addRepeatedField(generatedExtension.descriptor, objValueOf);
            return ub;
        }
        int i = oOooOoOooO.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()];
        if ((i == 17 || i == 18) && (field = fieldSet.getField(generatedExtension.descriptor)) != null) {
            objValueOf = Internal.mergeMessage(field, objValueOf);
        }
        fieldSet.setField(generatedExtension.descriptor, objValueOf);
        return ub;
    }

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public void parseLengthPrefixedMessageSetItem(InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        fieldSet.setField(generatedExtension.descriptor, interfaceC5387OooOoOooOo.readMessage(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite));
    }

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public void parseMessageSetItem(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        MessageLite.Builder builderNewBuilderForType = generatedExtension.getMessageDefaultInstance().newBuilderForType();
        CodedInputStream codedInputStreamNewCodedInput = byteString.newCodedInput();
        builderNewBuilderForType.mergeFrom(codedInputStreamNewCodedInput, extensionRegistryLite);
        fieldSet.setField(generatedExtension.descriptor, builderNewBuilderForType.buildPartial());
        codedInputStreamNewCodedInput.checkLastTagWas(0);
    }

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public void serializeExtension(Writer writer, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.C5361oOooooOooo c5361oOooooOooo = (GeneratedMessageLite.C5361oOooooOooo) entry.getKey();
        if (!c5361oOooooOooo.isRepeated()) {
            switch (oOooOoOooO.$SwitchMap$com$google$protobuf$WireFormat$FieldType[c5361oOooooOooo.getLiteType().ordinal()]) {
                case 1:
                    writer.writeDouble(c5361oOooooOooo.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.writeFloat(c5361oOooooOooo.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.writeInt64(c5361oOooooOooo.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.writeUInt64(c5361oOooooOooo.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.writeInt32(c5361oOooooOooo.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.writeFixed64(c5361oOooooOooo.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.writeFixed32(c5361oOooooOooo.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.writeBool(c5361oOooooOooo.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.writeUInt32(c5361oOooooOooo.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.writeSFixed32(c5361oOooooOooo.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.writeSFixed64(c5361oOooooOooo.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.writeSInt32(c5361oOooooOooo.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.writeSInt64(c5361oOooooOooo.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.writeInt32(c5361oOooooOooo.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.writeBytes(c5361oOooooOooo.getNumber(), (ByteString) entry.getValue());
                    break;
                case 16:
                    writer.writeString(c5361oOooooOooo.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.writeGroup(c5361oOooooOooo.getNumber(), entry.getValue(), Ooo00Ooo00.getInstance().schemaFor((Class) entry.getValue().getClass()));
                    break;
                case 18:
                    writer.writeMessage(c5361oOooooOooo.getNumber(), entry.getValue(), Ooo00Ooo00.getInstance().schemaFor((Class) entry.getValue().getClass()));
                    break;
            }
        }
        switch (oOooOoOooO.$SwitchMap$com$google$protobuf$WireFormat$FieldType[c5361oOooooOooo.getLiteType().ordinal()]) {
            case 1:
                C5391OoooOOoooO.writeDoubleList(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 2:
                C5391OoooOOoooO.writeFloatList(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 3:
                C5391OoooOOoooO.writeInt64List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 4:
                C5391OoooOOoooO.writeUInt64List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 5:
                C5391OoooOOoooO.writeInt32List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 6:
                C5391OoooOOoooO.writeFixed64List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 7:
                C5391OoooOOoooO.writeFixed32List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 8:
                C5391OoooOOoooO.writeBoolList(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 9:
                C5391OoooOOoooO.writeUInt32List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 10:
                C5391OoooOOoooO.writeSFixed32List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 11:
                C5391OoooOOoooO.writeSFixed64List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 12:
                C5391OoooOOoooO.writeSInt32List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 13:
                C5391OoooOOoooO.writeSInt64List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 14:
                C5391OoooOOoooO.writeInt32List(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, c5361oOooooOooo.isPacked());
                break;
            case 15:
                C5391OoooOOoooO.writeBytesList(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                C5391OoooOOoooO.writeStringList(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    C5391OoooOOoooO.writeGroupList(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, Ooo00Ooo00.getInstance().schemaFor((Class) list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    C5391OoooOOoooO.writeMessageList(c5361oOooooOooo.getNumber(), (List) entry.getValue(), writer, Ooo00Ooo00.getInstance().schemaFor((Class) list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }

    @Override // com.google.protobuf.AbstractC5368O0OooO0Ooo
    public void setExtensions(Object obj, FieldSet fieldSet) {
        ((GeneratedMessageLite.ExtendableMessage) obj).extensions = fieldSet;
    }
}
