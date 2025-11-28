package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class br {

    @NonNull
    public final Object a;

    public br(@NonNull Object obj) {
        this.a = obj;
    }

    @Nullable
    public m0[] a() {
        Object obj = this.a;
        if (obj instanceof f1) {
            return ((f1) obj).b;
        }
        if (obj instanceof u1) {
            return ((u1) obj).c;
        }
        if (obj instanceof g1) {
            return ((g1) obj).d;
        }
        if (obj instanceof y0) {
            return null;
        }
        if (obj instanceof b1) {
            return ((b1) obj).d;
        }
        if (obj instanceof g2) {
            return ((g2) obj).d;
        }
        return null;
    }
}
