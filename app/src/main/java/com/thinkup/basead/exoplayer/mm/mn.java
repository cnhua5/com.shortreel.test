package com.thinkup.basead.exoplayer.mm;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class mn {
    public static final int m = 2;
    public static final int o = 1;

    @Nullable
    public final String m0;
    public final int mo;
    public final Uri n;

    @Nullable
    public final byte[] o0;
    public final long om;
    public final long on;
    public final long oo;

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    public mn(Uri uri) {
        this(uri, 0);
    }

    public final boolean o(int i) {
        return (this.mo & i) == i;
    }

    public final String toString() {
        return "DataSpec[" + this.n + ", " + Arrays.toString(this.o0) + ", " + this.oo + ", " + this.om + ", " + this.on + ", " + this.m0 + ", " + this.mo + "]";
    }

    public mn(Uri uri, int i) {
        this(uri, 0L, -1L, null, i);
    }

    public final mn o(long j) {
        long j2 = this.on;
        long j3 = j2 != -1 ? j2 - j : -1L;
        return (j == 0 && j2 == j3) ? this : new mn(this.n, this.o0, this.oo + j, this.om + j, j3, this.m0, this.mo);
    }

    public mn(Uri uri, long j, @Nullable String str) {
        this(uri, j, j, -1L, str, 0);
    }

    public mn(Uri uri, long j, long j2, @Nullable String str, int i) {
        this(uri, j, j, j2, str, i);
    }

    private mn o(long j, long j2) {
        return (j == 0 && this.on == j2) ? this : new mn(this.n, this.o0, this.oo + j, this.om + j, j2, this.m0, this.mo);
    }

    public mn(Uri uri, long j, long j2, long j3, @Nullable String str, int i) {
        this(uri, null, j, j2, j3, str, i);
    }

    public mn(Uri uri, @Nullable byte[] bArr, long j, long j2, long j3, @Nullable String str, int i) {
        com.thinkup.basead.exoplayer.mn.o.o(j >= 0);
        com.thinkup.basead.exoplayer.mn.o.o(j2 >= 0);
        com.thinkup.basead.exoplayer.mn.o.o(j3 > 0 || j3 == -1);
        this.n = uri;
        this.o0 = bArr;
        this.oo = j;
        this.om = j2;
        this.on = j3;
        this.m0 = str;
        this.mo = i;
    }

    private mn o(Uri uri) {
        return new mn(uri, this.o0, this.oo, this.om, this.on, this.m0, this.mo);
    }
}
