package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.oO0OoǓoO0Oo̯Ǔ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4874oO0OooO0Oo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f11190O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final boolean f11191O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f11192O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final boolean f11193O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final boolean f11194O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f11195oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f11196oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0Oo0O0Oo0.C4936oOooooOooo f11197oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f11198oOooooOooo;

    public C4874oO0OooO0Oo(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!z4 || z2);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(z5);
        this.f11197oOooOoOooO = c4936oOooooOooo;
        this.f11198oOooooOooo = j;
        this.f11196oOoOoOoO = j2;
        this.f11195oOOoooOOoo = j3;
        this.f11190O000oO000o = j4;
        this.f11191O00ooO00oo = z;
        this.f11192O0O0oO0O0o = z2;
        this.f11193O0OOoO0OOo = z3;
        this.f11194O0Oo0O0Oo0 = z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4874oO0OooO0Oo.class == obj.getClass()) {
            C4874oO0OooO0Oo c4874oO0OooO0Oo = (C4874oO0OooO0Oo) obj;
            if (this.f11198oOooooOooo == c4874oO0OooO0Oo.f11198oOooooOooo && this.f11196oOoOoOoO == c4874oO0OooO0Oo.f11196oOoOoOoO && this.f11195oOOoooOOoo == c4874oO0OooO0Oo.f11195oOOoooOOoo && this.f11190O000oO000o == c4874oO0OooO0Oo.f11190O000oO000o && this.f11191O00ooO00oo == c4874oO0OooO0Oo.f11191O00ooO00oo && this.f11192O0O0oO0O0o == c4874oO0OooO0Oo.f11192O0O0oO0O0o && this.f11193O0OOoO0OOo == c4874oO0OooO0Oo.f11193O0OOoO0OOo && this.f11194O0Oo0O0Oo0 == c4874oO0OooO0Oo.f11194O0Oo0O0Oo0 && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f11197oOooOoOooO, c4874oO0OooO0Oo.f11197oOooOoOooO)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f11197oOooOoOooO.hashCode()) * 31) + ((int) this.f11198oOooooOooo)) * 31) + ((int) this.f11196oOoOoOoO)) * 31) + ((int) this.f11195oOOoooOOoo)) * 31) + ((int) this.f11190O000oO000o)) * 31) + (this.f11191O00ooO00oo ? 1 : 0)) * 31) + (this.f11192O0O0oO0O0o ? 1 : 0)) * 31) + (this.f11193O0OOoO0OOo ? 1 : 0)) * 31) + (this.f11194O0Oo0O0Oo0 ? 1 : 0);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public C4874oO0OooO0Oo m9417oOooOoOooO(long j) {
        return j == this.f11196oOoOoOoO ? this : new C4874oO0OooO0Oo(this.f11197oOooOoOooO, this.f11198oOooooOooo, j, this.f11195oOOoooOOoo, this.f11190O000oO000o, this.f11191O00ooO00oo, this.f11192O0O0oO0O0o, this.f11193O0OOoO0OOo, this.f11194O0Oo0O0Oo0);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public C4874oO0OooO0Oo m9418oOooooOooo(long j) {
        return j == this.f11198oOooooOooo ? this : new C4874oO0OooO0Oo(this.f11197oOooOoOooO, j, this.f11196oOoOoOoO, this.f11195oOOoooOOoo, this.f11190O000oO000o, this.f11191O00ooO00oo, this.f11192O0O0oO0O0o, this.f11193O0OOoO0OOo, this.f11194O0Oo0O0Oo0);
    }
}
