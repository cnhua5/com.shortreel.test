package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: com.google.android.exoplayer2.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4784O0oo0O0oo0 implements InterfaceC4777O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final C4784O0oo0O0oo0 f10024O0O0oO0O0o = new C4784O0oo0O0oo0(0, 0, 0);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final String f10025O0OOoO0OOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final String f10026O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final String f10027O0OooO0Ooo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(2);

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f10028O0o00O0o00 = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.O0oOoųO0oOoৈų
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return C4784O0oo0O0oo0.m8331oOooOoOooO(bundle);
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f10029O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f10030O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f10031oOOoooOOoo;

    public C4784O0oo0O0oo0(int i, int i2, int i3) {
        this.f10031oOOoooOOoo = i;
        this.f10029O000oO000o = i2;
        this.f10030O00ooO00oo = i3;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ C4784O0oo0O0oo0 m8331oOooOoOooO(Bundle bundle) {
        return new C4784O0oo0O0oo0(bundle.getInt(f10025O0OOoO0OOo, 0), bundle.getInt(f10026O0Oo0O0Oo0, 0), bundle.getInt(f10027O0OooO0Ooo, 0));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4784O0oo0O0oo0)) {
            return false;
        }
        C4784O0oo0O0oo0 c4784O0oo0O0oo0 = (C4784O0oo0O0oo0) obj;
        return this.f10031oOOoooOOoo == c4784O0oo0O0oo0.f10031oOOoooOOoo && this.f10029O000oO000o == c4784O0oo0O0oo0.f10029O000oO000o && this.f10030O00ooO00oo == c4784O0oo0O0oo0.f10030O00ooO00oo;
    }

    public int hashCode() {
        return ((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10031oOOoooOOoo) * 31) + this.f10029O000oO000o) * 31) + this.f10030O00ooO00oo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f10025O0OOoO0OOo, this.f10031oOOoooOOoo);
        bundle.putInt(f10026O0Oo0O0Oo0, this.f10029O000oO000o);
        bundle.putInt(f10027O0OooO0Ooo, this.f10030O00ooO00oo);
        return bundle;
    }
}
