package com.thinkup.basead.exoplayer;

import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public final class omn {
    public static final omn o = new omn(0);
    public final int m;

    public omn(int i) {
        this.m = i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && omn.class == obj.getClass() && this.m == ((omn) obj).m;
    }

    public final int hashCode() {
        return this.m;
    }
}
