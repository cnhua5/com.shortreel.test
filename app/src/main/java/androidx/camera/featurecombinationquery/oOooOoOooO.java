package androidx.camera.featurecombinationquery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* renamed from: androidx.camera.featurecombinationquery.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes.dex */
public abstract /* synthetic */ class oOooOoOooO {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ List m4614oOooOoOooO(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }
}
