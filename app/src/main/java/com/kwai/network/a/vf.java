package com.kwai.network.a;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes6.dex */
public class vf {
    public static final vf b = new vf();
    public final LruCache<String, ud> a = new LruCache<>(10485760);

    @VisibleForTesting
    public vf() {
    }

    public void a(@Nullable String str, ud udVar) {
        if (str == null) {
            return;
        }
        this.a.put(str, udVar);
    }
}
