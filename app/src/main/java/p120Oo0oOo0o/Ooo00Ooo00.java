package p120Oo0oOo0o;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.common.collect.Oo00oOo00o;
import java.util.ArrayList;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6464oOOoooOOoo;

/* renamed from: Oo0oɈOo0oٰɈ.Ooo00ƕOoo00ชƕ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Ooo00Ooo00 implements InterfaceC4777O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final Ooo00Ooo00 f3317O0O0oO0O0o = new Ooo00Ooo00(new OoOoOOoOoO[0]);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final String f3318O0OOoO0OOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f3319O0Oo0O0Oo0 = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: Oo0oɈOo0oٰɈ.OoOooƔOoOooғƔ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return Ooo00Ooo00.m2673oOooOoOooO(bundle);
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Oo00oOo00o f3320O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f3321O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f3322oOOoooOOoo;

    public Ooo00Ooo00(OoOoOOoOoO... ooOoOOoOoOArr) {
        this.f3320O000oO000o = Oo00oOo00o.m10881O0oOoO0oOo(ooOoOOoOoOArr);
        this.f3322oOOoooOOoo = ooOoOOoOoOArr.length;
        m2672oOOoooOOoo();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    private void m2672oOOoooOOoo() {
        int i = 0;
        while (i < this.f3320O000oO000o.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f3320O000oO000o.size(); i3++) {
                if (((OoOoOOoOoO) this.f3320O000oO000o.get(i)).equals(this.f3320O000oO000o.get(i3))) {
                    AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ Ooo00Ooo00 m2673oOooOoOooO(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f3318O0OOoO0OOo);
        return parcelableArrayList == null ? new Ooo00Ooo00(new OoOoOOoOoO[0]) : new Ooo00Ooo00((OoOoOOoOoO[]) AbstractC6464oOOoooOOoo.m17688oOooooOooo(OoOoOOoOoO.f3311O0o00O0o00, parcelableArrayList).toArray(new OoOoOOoOoO[0]));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Ooo00Ooo00.class == obj.getClass()) {
            Ooo00Ooo00 ooo00Ooo00 = (Ooo00Ooo00) obj;
            if (this.f3322oOOoooOOoo == ooo00Ooo00.f3322oOOoooOOoo && this.f3320O000oO000o.equals(ooo00Ooo00.f3320O000oO000o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f3321O00ooO00oo == 0) {
            this.f3321O00ooO00oo = this.f3320O000oO000o.hashCode();
        }
        return this.f3321O00ooO00oo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m2674oOoOoOoO(OoOoOOoOoO ooOoOOoOoO) {
        int iIndexOf = this.f3320O000oO000o.indexOf(ooOoOOoOoO);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public OoOoOOoOoO m2675oOooooOooo(int i) {
        return (OoOoOOoOoO) this.f3320O000oO000o.get(i);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f3318O0OOoO0OOo, AbstractC6464oOOoooOOoo.m17685oOOoooOOoo(this.f3320O000oO000o));
        return bundle;
    }
}
