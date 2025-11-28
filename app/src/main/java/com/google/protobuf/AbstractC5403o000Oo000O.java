package com.google.protobuf;

import java.io.IOException;

/* renamed from: com.google.protobuf.o000OƢo000OཱƢ */
/* loaded from: classes4.dex */
public abstract class AbstractC5403o000Oo000O {
    static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    private final void mergeFrom(Object obj, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, int i) throws IOException {
        while (interfaceC5387OooOoOooOo.getFieldNumber() != Integer.MAX_VALUE && mergeOneFieldFrom(obj, interfaceC5387OooOoOooOo, i)) {
        }
    }

    public abstract void addFixed32(Object obj, int i, int i2);

    public abstract void addFixed64(Object obj, int i, long j);

    public abstract void addGroup(Object obj, int i, Object obj2);

    public abstract void addLengthDelimited(Object obj, int i, ByteString byteString);

    public abstract void addVarint(Object obj, int i, long j);

    public abstract Object getBuilderFromMessage(Object obj);

    public abstract Object getFromMessage(Object obj);

    public abstract int getSerializedSize(Object obj);

    public abstract int getSerializedSizeAsMessageSet(Object obj);

    public abstract void makeImmutable(Object obj);

    public abstract Object merge(Object obj, Object obj2);

    public final boolean mergeOneFieldFrom(Object obj, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, int i) throws IOException {
        int tag = interfaceC5387OooOoOooOo.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            addVarint(obj, tagFieldNumber, interfaceC5387OooOoOooOo.readInt64());
            return true;
        }
        if (tagWireType == 1) {
            addFixed64(obj, tagFieldNumber, interfaceC5387OooOoOooOo.readFixed64());
            return true;
        }
        if (tagWireType == 2) {
            addLengthDelimited(obj, tagFieldNumber, interfaceC5387OooOoOooOo.readBytes());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            addFixed32(obj, tagFieldNumber, interfaceC5387OooOoOooOo.readFixed32());
            return true;
        }
        Object objNewBuilder = newBuilder();
        int iMakeTag = WireFormat.makeTag(tagFieldNumber, 4);
        int i2 = i + 1;
        if (i2 >= recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        mergeFrom(objNewBuilder, interfaceC5387OooOoOooOo, i2);
        if (iMakeTag != interfaceC5387OooOoOooOo.getTag()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        addGroup(obj, tagFieldNumber, toImmutable(objNewBuilder));
        return true;
    }

    public abstract Object newBuilder();

    public abstract void setBuilderToMessage(Object obj, Object obj2);

    public void setRecursionLimit(int i) {
        recursionLimit = i;
    }

    public abstract void setToMessage(Object obj, Object obj2);

    public abstract boolean shouldDiscardUnknownFields(InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo);

    public abstract Object toImmutable(Object obj);

    public abstract void writeAsMessageSetTo(Object obj, Writer writer) throws IOException;

    public abstract void writeTo(Object obj, Writer writer) throws IOException;
}
