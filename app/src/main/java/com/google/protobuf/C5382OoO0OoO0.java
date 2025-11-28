package com.google.protobuf;

import com.google.protobuf.FieldSet;
import com.google.protobuf.LazyField;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.protobuf.OoO0ƊOoO0јƊ */
/* loaded from: classes4.dex */
public final class C5382OoO0OoO0 implements InterfaceC5393OoooOooo {
    private final MessageLite defaultInstance;
    private final AbstractC5368O0OooO0Ooo extensionSchema;
    private final boolean hasExtensions;
    private final AbstractC5403o000Oo000O unknownFieldSchema;

    private C5382OoO0OoO0(AbstractC5403o000Oo000O abstractC5403o000Oo000O, AbstractC5368O0OooO0Ooo abstractC5368O0OooO0Ooo, MessageLite messageLite) {
        this.unknownFieldSchema = abstractC5403o000Oo000O;
        this.hasExtensions = abstractC5368O0OooO0Ooo.hasExtensions(messageLite);
        this.extensionSchema = abstractC5368O0OooO0Ooo;
        this.defaultInstance = messageLite;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(AbstractC5403o000Oo000O abstractC5403o000Oo000O, Object obj) {
        return abstractC5403o000Oo000O.getSerializedSizeAsMessageSet(abstractC5403o000Oo000O.getFromMessage(obj));
    }

    private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(AbstractC5403o000Oo000O abstractC5403o000Oo000O, AbstractC5368O0OooO0Ooo abstractC5368O0OooO0Ooo, Object obj, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        AbstractC5403o000Oo000O abstractC5403o000Oo000O2;
        AbstractC5368O0OooO0Ooo abstractC5368O0OooO0Ooo2;
        InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo2;
        ExtensionRegistryLite extensionRegistryLite2;
        Object builderFromMessage = abstractC5403o000Oo000O.getBuilderFromMessage(obj);
        FieldSet mutableExtensions = abstractC5368O0OooO0Ooo.getMutableExtensions(obj);
        while (interfaceC5387OooOoOooOo.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                abstractC5403o000Oo000O2 = abstractC5403o000Oo000O;
                abstractC5368O0OooO0Ooo2 = abstractC5368O0OooO0Ooo;
                interfaceC5387OooOoOooOo2 = interfaceC5387OooOoOooOo;
                extensionRegistryLite2 = extensionRegistryLite;
            } catch (Throwable th) {
                th = th;
                abstractC5403o000Oo000O2 = abstractC5403o000Oo000O;
            }
            try {
                if (!parseMessageSetItemOrUnknownField(interfaceC5387OooOoOooOo2, extensionRegistryLite2, abstractC5368O0OooO0Ooo2, mutableExtensions, abstractC5403o000Oo000O2, builderFromMessage)) {
                    abstractC5403o000Oo000O2.setBuilderToMessage(obj, builderFromMessage);
                    return;
                }
                interfaceC5387OooOoOooOo = interfaceC5387OooOoOooOo2;
                extensionRegistryLite = extensionRegistryLite2;
                abstractC5368O0OooO0Ooo = abstractC5368O0OooO0Ooo2;
                abstractC5403o000Oo000O = abstractC5403o000Oo000O2;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                abstractC5403o000Oo000O2.setBuilderToMessage(obj, builderFromMessage);
                throw th3;
            }
        }
        abstractC5403o000Oo000O.setBuilderToMessage(obj, builderFromMessage);
    }

    public static <T> C5382OoO0OoO0 newSchema(AbstractC5403o000Oo000O abstractC5403o000Oo000O, AbstractC5368O0OooO0Ooo abstractC5368O0OooO0Ooo, MessageLite messageLite) {
        return new C5382OoO0OoO0(abstractC5403o000Oo000O, abstractC5368O0OooO0Ooo, messageLite);
    }

    private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> boolean parseMessageSetItemOrUnknownField(InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, ExtensionRegistryLite extensionRegistryLite, AbstractC5368O0OooO0Ooo abstractC5368O0OooO0Ooo, FieldSet fieldSet, AbstractC5403o000Oo000O abstractC5403o000Oo000O, UB ub) throws IOException {
        int tag = interfaceC5387OooOoOooOo.getTag();
        int uInt32 = 0;
        if (tag != WireFormat.MESSAGE_SET_ITEM_TAG) {
            if (WireFormat.getTagWireType(tag) != 2) {
                return interfaceC5387OooOoOooOo.skipField();
            }
            Object objFindExtensionByNumber = abstractC5368O0OooO0Ooo.findExtensionByNumber(extensionRegistryLite, this.defaultInstance, WireFormat.getTagFieldNumber(tag));
            if (objFindExtensionByNumber == null) {
                return abstractC5403o000Oo000O.mergeOneFieldFrom(ub, interfaceC5387OooOoOooOo, 0);
            }
            abstractC5368O0OooO0Ooo.parseLengthPrefixedMessageSetItem(interfaceC5387OooOoOooOo, objFindExtensionByNumber, extensionRegistryLite, fieldSet);
            return true;
        }
        Object objFindExtensionByNumber2 = null;
        ByteString bytes = null;
        while (interfaceC5387OooOoOooOo.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = interfaceC5387OooOoOooOo.getTag();
            if (tag2 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                uInt32 = interfaceC5387OooOoOooOo.readUInt32();
                objFindExtensionByNumber2 = abstractC5368O0OooO0Ooo.findExtensionByNumber(extensionRegistryLite, this.defaultInstance, uInt32);
            } else if (tag2 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                if (objFindExtensionByNumber2 != null) {
                    abstractC5368O0OooO0Ooo.parseLengthPrefixedMessageSetItem(interfaceC5387OooOoOooOo, objFindExtensionByNumber2, extensionRegistryLite, fieldSet);
                } else {
                    bytes = interfaceC5387OooOoOooOo.readBytes();
                }
            } else if (!interfaceC5387OooOoOooOo.skipField()) {
                break;
            }
        }
        if (interfaceC5387OooOoOooOo.getTag() != WireFormat.MESSAGE_SET_ITEM_END_TAG) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        if (bytes != null) {
            if (objFindExtensionByNumber2 != null) {
                abstractC5368O0OooO0Ooo.parseMessageSetItem(bytes, objFindExtensionByNumber2, extensionRegistryLite, fieldSet);
            } else {
                abstractC5403o000Oo000O.addLengthDelimited(ub, uInt32, bytes);
            }
        }
        return true;
    }

    private <UT, UB> void writeUnknownFieldsHelper(AbstractC5403o000Oo000O abstractC5403o000Oo000O, Object obj, Writer writer) throws IOException {
        abstractC5403o000Oo000O.writeAsMessageSetTo(abstractC5403o000Oo000O.getFromMessage(obj), writer);
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public boolean equals(Object obj, Object obj2) {
        if (!this.unknownFieldSchema.getFromMessage(obj).equals(this.unknownFieldSchema.getFromMessage(obj2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(obj).equals(this.extensionSchema.getExtensions(obj2));
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public int getSerializedSize(Object obj) {
        int unknownFieldsSerializedSize = getUnknownFieldsSerializedSize(this.unknownFieldSchema, obj);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(obj).getMessageSetSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public int hashCode(Object obj) {
        int iHashCode = this.unknownFieldSchema.getFromMessage(obj).hashCode();
        return this.hasExtensions ? (iHashCode * 53) + this.extensionSchema.getExtensions(obj).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public final boolean isInitialized(Object obj) {
        return this.extensionSchema.getExtensions(obj).isInitialized();
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public void makeImmutable(Object obj) {
        this.unknownFieldSchema.makeImmutable(obj);
        this.extensionSchema.makeImmutable(obj);
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public void mergeFrom(Object obj, Object obj2) {
        C5391OoooOOoooO.mergeUnknownFields(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            C5391OoooOOoooO.mergeExtensions(this.extensionSchema, obj, obj2);
        }
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public Object newInstance() {
        MessageLite messageLite = this.defaultInstance;
        return messageLite instanceof GeneratedMessageLite ? ((GeneratedMessageLite) messageLite).newMutableInstance() : messageLite.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public void writeTo(Object obj, Writer writer) throws IOException {
        Iterator<Map.Entry<FieldSet.FieldDescriptorLite<Object>, Object>> it = this.extensionSchema.getExtensions(obj).iterator();
        while (it.hasNext()) {
            Map.Entry<FieldSet.FieldDescriptorLite<Object>, Object> next = it.next();
            FieldSet.FieldDescriptorLite<Object> key = next.getKey();
            if (key.getLiteJavaType() != WireFormat.JavaType.MESSAGE || key.isRepeated() || key.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (next instanceof LazyField.C5364oOooooOooo) {
                writer.writeMessageSetItem(key.getNumber(), ((LazyField.C5364oOooooOooo) next).getField().toByteString());
            } else {
                writer.writeMessageSetItem(key.getNumber(), next.getValue());
            }
        }
        writeUnknownFieldsHelper(this.unknownFieldSchema, obj, writer);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00cf A[EDGE_INSN: B:131:0x00cf->B:104:0x00cf BREAK  A[LOOP:1: B:87:0x006f->B:135:0x006f], SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mergeFrom(java.lang.Object r11, byte[] r12, int r13, int r14, com.google.protobuf.C5411oOoOoOoO.C5412oOooooOooo r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5382OoO0OoO0.mergeFrom(java.lang.Object, byte[], int, int, com.google.protobuf.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ):void");
    }

    @Override // com.google.protobuf.InterfaceC5393OoooOooo
    public void mergeFrom(Object obj, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, obj, interfaceC5387OooOoOooOo, extensionRegistryLite);
    }
}
