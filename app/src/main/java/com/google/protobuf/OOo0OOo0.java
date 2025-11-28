package com.google.protobuf;

import com.google.protobuf.MapEntryLite;
import java.util.Map;

/* renamed from: com.google.protobuf.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes4.dex */
public interface OOo0OOo0 {
    Map<?, ?> forMapData(Object obj);

    MapEntryLite.C5366oOooooOooo forMapMetadata(Object obj);

    Map<?, ?> forMutableMapData(Object obj);

    int getSerializedSize(int i, Object obj, Object obj2);

    boolean isImmutable(Object obj);

    Object mergeFrom(Object obj, Object obj2);

    Object newMapField(Object obj);

    Object toImmutable(Object obj);
}
