package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.common.base.O0o00O0o00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.oooOOȌoooOOšȌ */
/* loaded from: classes4.dex */
public final class C4929oooOOoooOO extends AbstractC4917ooO0OooO0O {

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final String f11489O0OOoO0OOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final String f11490O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(2);

    /* renamed from: O0OooūO0Oooېū */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f11491O0OooO0Ooo = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.oooO0ȊoooO0ຼȊ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return C4929oooOOoooOO.m9712oOOoooOOoo(bundle);
        }
    };

    /* renamed from: O00ooťO00ooӂť */
    public final boolean f11492O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean f11493O0O0oO0O0o;

    public C4929oooOOoooOO() {
        this.f11492O00ooO00oo = false;
        this.f11493O0O0oO0O0o = false;
    }

    /* renamed from: oOOooşoOOooವş */
    public static C4929oooOOoooOO m9712oOOoooOOoo(Bundle bundle) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(bundle.getInt(AbstractC4917ooO0OooO0O.f11464oOOoooOOoo, -1) == 3);
        return bundle.getBoolean(f11489O0OOoO0OOo, false) ? new C4929oooOOoooOO(bundle.getBoolean(f11490O0Oo0O0Oo0, false)) : new C4929oooOOoooOO();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4929oooOOoooOO)) {
            return false;
        }
        C4929oooOOoooOO c4929oooOOoooOO = (C4929oooOOoooOO) obj;
        return this.f11493O0O0oO0O0o == c4929oooOOoooOO.f11493O0O0oO0O0o && this.f11492O00ooO00oo == c4929oooOOoooOO.f11492O00ooO00oo;
    }

    public int hashCode() {
        return O0o00O0o00.m10675oOooooOooo(Boolean.valueOf(this.f11492O00ooO00oo), Boolean.valueOf(this.f11493O0O0oO0O0o));
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC4917ooO0OooO0O.f11464oOOoooOOoo, 3);
        bundle.putBoolean(f11489O0OOoO0OOo, this.f11492O00ooO00oo);
        bundle.putBoolean(f11490O0Oo0O0Oo0, this.f11493O0O0oO0O0o);
        return bundle;
    }

    public C4929oooOOoooOO(boolean z) {
        this.f11492O00ooO00oo = true;
        this.f11493O0O0oO0O0o = z;
    }
}
