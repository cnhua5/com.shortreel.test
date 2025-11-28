package p084OOoO0OOoO0;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.common.collect.Oo00oOo00o;
import java.util.ArrayList;
import java.util.List;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6464oOOoooOOoo;

/* renamed from: OOoO0ɊOOoO0ͼɊ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O00ooO00oo implements InterfaceC4777O0OooO0Ooo {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final O00ooO00oo f2242O00ooO00oo = new O00ooO00oo(Oo00oOo00o.m10882O0oooO0ooo(), 0);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final String f2243O0O0oO0O0o = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final String f2244O0OOoO0OOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f2245O0Oo0O0Oo0 = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: OOoO0ɊOOoO0ͼɊ.O000oŠO000o͗Š
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return O00ooO00oo.m1745oOoOoOoO(bundle);
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f2246O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Oo00oOo00o f2247oOOoooOOoo;

    public O00ooO00oo(List list, long j) {
        this.f2247oOOoooOOoo = Oo00oOo00o.m10879O0oO0O0oO0(list);
        this.f2246O000oO000o = j;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final O00ooO00oo m1745oOoOoOoO(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f2243O0O0oO0O0o);
        return new O00ooO00oo(parcelableArrayList == null ? Oo00oOo00o.m10882O0oooO0ooo() : AbstractC6464oOOoooOOoo.m17688oOooooOooo(C1116oOooooOooo.f2308Oooo0Oooo0, parcelableArrayList), bundle.getLong(f2244O0OOoO0OOo));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Oo00oOo00o m1747oOooooOooo(List list) {
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
        for (int i = 0; i < list.size(); i++) {
            if (((C1116oOooooOooo) list.get(i)).f2311O0O0oO0O0o == null) {
                c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO((C1116oOooooOooo) list.get(i));
            }
        }
        return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f2243O0O0oO0O0o, AbstractC6464oOOoooOOoo.m17685oOOoooOOoo(m1747oOooooOooo(this.f2247oOOoooOOoo)));
        bundle.putLong(f2244O0OOoO0OOo, this.f2246O000oO000o);
        return bundle;
    }
}
