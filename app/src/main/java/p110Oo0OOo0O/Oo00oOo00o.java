package p110Oo0OOo0O;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.common.primitives.O00ooO00oo;
import java.util.Collections;
import java.util.List;
import p120Oo0oOo0o.OoOoOOoOoO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0OɗOo0Oકɗ.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo00oOo00o implements InterfaceC4777O0OooO0Ooo {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final String f2989O00ooO00oo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final String f2990O0O0oO0O0o = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f2991O0OOoO0OOo = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: Oo0OɗOo0Oકɗ.OOoOŽOOoOࣗŽ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return Oo00oOo00o.m2444oOooOoOooO(bundle);
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final com.google.common.collect.Oo00oOo00o f2992O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final OoOoOOoOoO f2993oOOoooOOoo;

    public Oo00oOo00o(OoOoOOoOoO ooOoOOoOoO, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= ooOoOOoOoO.f3316oOOoooOOoo)) {
            throw new IndexOutOfBoundsException();
        }
        this.f2993oOOoooOOoo = ooOoOOoOoO;
        this.f2992O000oO000o = com.google.common.collect.Oo00oOo00o.m10879O0oO0O0oO0(list);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ Oo00oOo00o m2444oOooOoOooO(Bundle bundle) {
        return new Oo00oOo00o((OoOoOOoOoO) OoOoOOoOoO.f3311O0o00O0o00.fromBundle((Bundle) AbstractC6466oOooOoOooO.m17693O000oO000o(bundle.getBundle(f2989O00ooO00oo))), O00ooO00oo.m11181oOoOoOoO((int[]) AbstractC6466oOooOoOooO.m17693O000oO000o(bundle.getIntArray(f2990O0O0oO0O0o))));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Oo00oOo00o.class == obj.getClass()) {
            Oo00oOo00o oo00oOo00o = (Oo00oOo00o) obj;
            if (this.f2993oOOoooOOoo.equals(oo00oOo00o.f2993oOOoooOOoo) && this.f2992O000oO000o.equals(oo00oOo00o.f2992O000oO000o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f2993oOOoooOOoo.hashCode() + (this.f2992O000oO000o.hashCode() * 31);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m2445oOooooOooo() {
        return this.f2993oOOoooOOoo.f3313O00ooO00oo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f2989O00ooO00oo, this.f2993oOOoooOOoo.toBundle());
        bundle.putIntArray(f2990O0O0oO0O0o, O00ooO00oo.m11176O0o0oO0o0o(this.f2992O000oO000o));
        return bundle;
    }
}
