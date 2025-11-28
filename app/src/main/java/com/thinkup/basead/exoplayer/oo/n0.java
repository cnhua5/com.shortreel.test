package com.thinkup.basead.exoplayer.oo;

import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public final class n0 {
    public static final n0 o = new n0(0, 0);
    public final long m;
    public final long n;

    public n0(long j, long j2) {
        this.m = j;
        this.n = j2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n0.class == obj.getClass()) {
            n0 n0Var = (n0) obj;
            if (this.m == n0Var.m && this.n == n0Var.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.m) * 31) + ((int) this.n);
    }

    public final String toString() {
        return "[timeUs=" + this.m + ", position=" + this.n + "]";
    }
}
