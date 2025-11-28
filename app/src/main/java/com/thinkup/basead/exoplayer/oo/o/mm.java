package com.thinkup.basead.exoplayer.oo.o;

import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes7.dex */
public final class mm {
    public static final int m = 1;
    public static final int o = 0;
    public final com.thinkup.basead.exoplayer.no m0;

    @Nullable
    public final long[] mm;

    @Nullable
    public final long[] mn;
    public final int mo;
    public final int n;
    public final int n0;

    @Nullable
    private final mn[] no;
    public final int o0;
    public final long om;
    public final long on;
    public final long oo;

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    public mm(int i, int i2, long j, long j2, long j3, com.thinkup.basead.exoplayer.no noVar, int i3, @Nullable mn[] mnVarArr, int i4, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.n = i;
        this.o0 = i2;
        this.oo = j;
        this.om = j2;
        this.on = j3;
        this.m0 = noVar;
        this.mo = i3;
        this.no = mnVarArr;
        this.n0 = i4;
        this.mm = jArr;
        this.mn = jArr2;
    }

    public final mn o(int i) {
        mn[] mnVarArr = this.no;
        if (mnVarArr == null) {
            return null;
        }
        return mnVarArr[i];
    }
}
