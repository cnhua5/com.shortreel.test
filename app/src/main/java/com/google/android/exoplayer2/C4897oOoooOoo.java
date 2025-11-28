package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.common.base.O0o00O0o00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.oOooǭoOooୢǭ */
/* loaded from: classes4.dex */
public final class C4897oOoooOoo extends AbstractC4917ooO0OooO0O {

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final String f11282O0O0oO0O0o = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f11283O0OOoO0OOo = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.oOoo0ǬoOoo0ŒǬ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return C4897oOoooOoo.m9510oOOoooOOoo(bundle);
        }
    };

    /* renamed from: O00ooťO00ooӂť */
    public final float f11284O00ooO00oo;

    public C4897oOoooOoo() {
        this.f11284O00ooO00oo = -1.0f;
    }

    /* renamed from: oOOooşoOOooವş */
    public static C4897oOoooOoo m9510oOOoooOOoo(Bundle bundle) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(bundle.getInt(AbstractC4917ooO0OooO0O.f11464oOOoooOOoo, -1) == 1);
        float f = bundle.getFloat(f11282O0O0oO0O0o, -1.0f);
        return f == -1.0f ? new C4897oOoooOoo() : new C4897oOoooOoo(f);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C4897oOoooOoo) && this.f11284O00ooO00oo == ((C4897oOoooOoo) obj).f11284O00ooO00oo;
    }

    public int hashCode() {
        return O0o00O0o00.m10675oOooooOooo(Float.valueOf(this.f11284O00ooO00oo));
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC4917ooO0OooO0O.f11464oOOoooOOoo, 1);
        bundle.putFloat(f11282O0O0oO0O0o, this.f11284O00ooO00oo);
        return bundle;
    }

    public C4897oOoooOoo(float f) {
        AbstractC6466oOooOoOooO.m17702oOooooOooo(f >= 0.0f && f <= 100.0f, "percent must be in the range of [0, 100]");
        this.f11284O00ooO00oo = f;
    }
}
