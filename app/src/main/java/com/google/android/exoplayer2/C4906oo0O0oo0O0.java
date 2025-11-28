package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.oo0O0ǲoo0O0෯ǲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4906oo0O0oo0O0 implements InterfaceC4777O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final C4906oo0O0oo0O0 f11395O0O0oO0O0o = new C4906oo0O0oo0O0(1.0f);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final String f11396O0OOoO0OOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final String f11397O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f11398O0OooO0Ooo = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.oo00oǰoo00o݂ǰ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return C4906oo0O0oo0O0.m9641oOooOoOooO(bundle);
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final float f11399O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f11400O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final float f11401oOOoooOOoo;

    public C4906oo0O0oo0O0(float f) {
        this(f, 1.0f);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ C4906oo0O0oo0O0 m9641oOooOoOooO(Bundle bundle) {
        return new C4906oo0O0oo0O0(bundle.getFloat(f11396O0OOoO0OOo, 1.0f), bundle.getFloat(f11397O0Oo0O0Oo0, 1.0f));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4906oo0O0oo0O0.class == obj.getClass()) {
            C4906oo0O0oo0O0 c4906oo0O0oo0O0 = (C4906oo0O0oo0O0) obj;
            if (this.f11401oOOoooOOoo == c4906oo0O0oo0O0.f11401oOOoooOOoo && this.f11399O000oO000o == c4906oo0O0oo0O0.f11399O000oO000o) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + Float.floatToRawIntBits(this.f11401oOOoooOOoo)) * 31) + Float.floatToRawIntBits(this.f11399O000oO000o);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public C4906oo0O0oo0O0 m9642oOoOoOoO(float f) {
        return new C4906oo0O0oo0O0(f, this.f11399O000oO000o);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m9643oOooooOooo(long j) {
        return j * this.f11400O00ooO00oo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(f11396O0OOoO0OOo, this.f11401oOOoooOOoo);
        bundle.putFloat(f11397O0Oo0O0Oo0, this.f11399O000oO000o);
        return bundle;
    }

    public String toString() {
        return AbstractC6462OooOoOooOo.m17605Oo0o0Oo0o0("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f11401oOOoooOOoo), Float.valueOf(this.f11399O000oO000o));
    }

    public C4906oo0O0oo0O0(float f, float f2) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(f > 0.0f);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(f2 > 0.0f);
        this.f11401oOOoooOOoo = f;
        this.f11399O000oO000o = f2;
        this.f11400O00ooO00oo = Math.round(f * 1000.0f);
    }
}
