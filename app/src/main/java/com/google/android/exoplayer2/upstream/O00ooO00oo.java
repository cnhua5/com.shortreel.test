package com.google.android.exoplayer2.upstream;

import java.io.IOException;
import p120Oo0oOo0o.C1201O0oO0O0oO0;
import p120Oo0oOo0o.C1202O0oOOO0oOO;

/* renamed from: com.google.android.exoplayer2.upstream.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public interface O00ooO00oo {

    /* renamed from: com.google.android.exoplayer2.upstream.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f11880oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final IOException f11881oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C1201O0oO0O0oO0 f11882oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final C1202O0oOOO0oOO f11883oOooooOooo;

        public oOooOoOooO(C1201O0oO0O0oO0 c1201O0oO0O0oO0, C1202O0oOOO0oOO c1202O0oOOO0oOO, IOException iOException, int i) {
            this.f11882oOooOoOooO = c1201O0oO0O0oO0;
            this.f11883oOooooOooo = c1202O0oOOO0oOO;
            this.f11881oOoOoOoO = iOException;
            this.f11880oOOoooOOoo = i;
        }
    }

    int getMinimumLoadableRetryCount(int i);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    long mo10055oOooOoOooO(oOooOoOooO oooooooooo);

    default void onLoadTaskConcluded(long j) {
    }
}
