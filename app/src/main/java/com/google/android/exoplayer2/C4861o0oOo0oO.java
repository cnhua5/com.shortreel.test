package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.common.base.O0o00O0o00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.o0oOǂo0oOЪǂ */
/* loaded from: classes4.dex */
public final class C4861o0oOo0oO extends AbstractC4917ooO0OooO0O {

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final String f10976O0OOoO0OOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final String f10977O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(2);

    /* renamed from: O0OooūO0Oooېū */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f10978O0OooO0Ooo = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o0oO0ǁo0oO0Ҋǁ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return C4861o0oOo0oO.m9276oOOoooOOoo(bundle);
        }
    };

    /* renamed from: O00ooťO00ooӂť */
    public final boolean f10979O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean f10980O0O0oO0O0o;

    public C4861o0oOo0oO() {
        this.f10979O00ooO00oo = false;
        this.f10980O0O0oO0O0o = false;
    }

    /* renamed from: oOOooşoOOooವş */
    public static C4861o0oOo0oO m9276oOOoooOOoo(Bundle bundle) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(bundle.getInt(AbstractC4917ooO0OooO0O.f11464oOOoooOOoo, -1) == 0);
        return bundle.getBoolean(f10976O0OOoO0OOo, false) ? new C4861o0oOo0oO(bundle.getBoolean(f10977O0Oo0O0Oo0, false)) : new C4861o0oOo0oO();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4861o0oOo0oO)) {
            return false;
        }
        C4861o0oOo0oO c4861o0oOo0oO = (C4861o0oOo0oO) obj;
        return this.f10980O0O0oO0O0o == c4861o0oOo0oO.f10980O0O0oO0O0o && this.f10979O00ooO00oo == c4861o0oOo0oO.f10979O00ooO00oo;
    }

    public int hashCode() {
        return O0o00O0o00.m10675oOooooOooo(Boolean.valueOf(this.f10979O00ooO00oo), Boolean.valueOf(this.f10980O0O0oO0O0o));
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC4917ooO0OooO0O.f11464oOOoooOOoo, 0);
        bundle.putBoolean(f10976O0OOoO0OOo, this.f10979O00ooO00oo);
        bundle.putBoolean(f10977O0Oo0O0Oo0, this.f10980O0O0oO0O0o);
        return bundle;
    }

    public C4861o0oOo0oO(boolean z) {
        this.f10979O00ooO00oo = true;
        this.f10980O0O0oO0O0o = z;
    }
}
