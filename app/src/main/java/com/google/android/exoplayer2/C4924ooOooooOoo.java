package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.common.base.O0o00O0o00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.ooOooȅooOooǻȅ */
/* loaded from: classes4.dex */
public final class C4924ooOooooOoo extends AbstractC4917ooO0OooO0O {

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final String f11474O0OOoO0OOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final String f11475O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(2);

    /* renamed from: O0OooūO0Oooېū */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f11476O0OooO0Ooo = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.ooOoOȄooOoOͿȄ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return C4924ooOooooOoo.m9700oOOoooOOoo(bundle);
        }
    };

    /* renamed from: O00ooťO00ooӂť */
    public final int f11477O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final float f11478O0O0oO0O0o;

    public C4924ooOooooOoo(int i) {
        AbstractC6466oOooOoOooO.m17702oOooooOooo(i > 0, "maxStars must be a positive integer");
        this.f11477O00ooO00oo = i;
        this.f11478O0O0oO0O0o = -1.0f;
    }

    /* renamed from: oOOooşoOOooವş */
    public static C4924ooOooooOoo m9700oOOoooOOoo(Bundle bundle) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(bundle.getInt(AbstractC4917ooO0OooO0O.f11464oOOoooOOoo, -1) == 2);
        int i = bundle.getInt(f11474O0OOoO0OOo, 5);
        float f = bundle.getFloat(f11475O0Oo0O0Oo0, -1.0f);
        return f == -1.0f ? new C4924ooOooooOoo(i) : new C4924ooOooooOoo(i, f);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4924ooOooooOoo)) {
            return false;
        }
        C4924ooOooooOoo c4924ooOooooOoo = (C4924ooOooooOoo) obj;
        return this.f11477O00ooO00oo == c4924ooOooooOoo.f11477O00ooO00oo && this.f11478O0O0oO0O0o == c4924ooOooooOoo.f11478O0O0oO0O0o;
    }

    public int hashCode() {
        return O0o00O0o00.m10675oOooooOooo(Integer.valueOf(this.f11477O00ooO00oo), Float.valueOf(this.f11478O0O0oO0O0o));
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC4917ooO0OooO0O.f11464oOOoooOOoo, 2);
        bundle.putInt(f11474O0OOoO0OOo, this.f11477O00ooO00oo);
        bundle.putFloat(f11475O0Oo0O0Oo0, this.f11478O0O0oO0O0o);
        return bundle;
    }

    public C4924ooOooooOoo(int i, float f) {
        boolean z = false;
        AbstractC6466oOooOoOooO.m17702oOooooOooo(i > 0, "maxStars must be a positive integer");
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        AbstractC6466oOooOoOooO.m17702oOooooOooo(z, "starRating is out of range [0, maxStars]");
        this.f11477O00ooO00oo = i;
        this.f11478O0O0oO0O0o = f;
    }
}
