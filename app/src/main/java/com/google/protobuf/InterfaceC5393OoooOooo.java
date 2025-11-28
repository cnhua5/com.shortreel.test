package com.google.protobuf;

import com.google.protobuf.C5411oOoOoOoO;
import java.io.IOException;

/* renamed from: com.google.protobuf.OoooƝOoooैƝ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC5393OoooOooo {
    boolean equals(Object obj, Object obj2);

    int getSerializedSize(Object obj);

    int hashCode(Object obj);

    boolean isInitialized(Object obj);

    void makeImmutable(Object obj);

    void mergeFrom(Object obj, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    void mergeFrom(Object obj, Object obj2);

    void mergeFrom(Object obj, byte[] bArr, int i, int i2, C5411oOoOoOoO.C5412oOooooOooo c5412oOooooOooo) throws IOException;

    Object newInstance();

    void writeTo(Object obj, Writer writer) throws IOException;
}
