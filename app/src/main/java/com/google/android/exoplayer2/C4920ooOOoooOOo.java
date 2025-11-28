package com.google.android.exoplayer2;

import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.ooOOoȂooOOoྔȂ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4920ooOOoooOOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final C4920ooOOoooOOo f11465O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final C4920ooOOoooOOo f11466O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final C4920ooOOoooOOo f11467O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final C4920ooOOoooOOo f11468oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final C4920ooOOoooOOo f11469oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f11470oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f11471oOooooOooo;

    static {
        C4920ooOOoooOOo c4920ooOOoooOOo = new C4920ooOOoooOOo(0L, 0L);
        f11469oOoOoOoO = c4920ooOOoooOOo;
        f11468oOOoooOOoo = new C4920ooOOoooOOo(Long.MAX_VALUE, Long.MAX_VALUE);
        f11465O000oO000o = new C4920ooOOoooOOo(Long.MAX_VALUE, 0L);
        f11466O00ooO00oo = new C4920ooOOoooOOo(0L, Long.MAX_VALUE);
        f11467O0O0oO0O0o = c4920ooOOoooOOo;
    }

    public C4920ooOOoooOOo(long j, long j2) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(j >= 0);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(j2 >= 0);
        this.f11470oOooOoOooO = j;
        this.f11471oOooooOooo = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4920ooOOoooOOo.class == obj.getClass()) {
            C4920ooOOoooOOo c4920ooOOoooOOo = (C4920ooOOoooOOo) obj;
            if (this.f11470oOooOoOooO == c4920ooOOoooOOo.f11470oOooOoOooO && this.f11471oOooooOooo == c4920ooOOoooOOo.f11471oOooooOooo) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f11470oOooOoOooO) * 31) + ((int) this.f11471oOooooOooo);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051 A[RETURN] */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long m9699oOooOoOooO(long r9, long r11, long r13) {
        /*
            r8 = this;
            long r2 = r8.f11470oOooOoOooO
            r0 = 0
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto Lf
            long r4 = r8.f11471oOooooOooo
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto Lf
            return r9
        Lf:
            r4 = -9223372036854775808
            r0 = r9
            long r9 = p232o0ooo0oo.AbstractC6462OooOoOooOo.m17664oOOO0oOOO0(r0, r2, r4)
            long r2 = r8.f11471oOooooOooo
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r2 = p232o0ooo0oo.AbstractC6462OooOoOooOo.m17676oOooooOooo(r0, r2, r4)
            int r4 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 > 0) goto L2d
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 > 0) goto L2d
            r4 = r6
            goto L2e
        L2d:
            r4 = r5
        L2e:
            int r7 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r7 > 0) goto L37
            int r2 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r2 > 0) goto L37
            r5 = r6
        L37:
            if (r4 == 0) goto L4c
            if (r5 == 0) goto L4c
            long r9 = r11 - r0
            long r9 = java.lang.Math.abs(r9)
            long r0 = r13 - r0
            long r0 = java.lang.Math.abs(r0)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 > 0) goto L51
            goto L4e
        L4c:
            if (r4 == 0) goto L4f
        L4e:
            return r11
        L4f:
            if (r5 == 0) goto L52
        L51:
            return r13
        L52:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C4920ooOOoooOOo.m9699oOooOoOooO(long, long, long):long");
    }
}
