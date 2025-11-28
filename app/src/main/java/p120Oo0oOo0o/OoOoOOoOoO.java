package p120Oo0oOo0o;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.common.collect.Oo00oOo00o;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6464oOOoooOOoo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: Oo0oɈOo0oٰɈ.OoOoOƓOoOoOಢƓ */
/* loaded from: classes4.dex */
public final class OoOoOOoOoO implements InterfaceC4777O0OooO0Ooo {

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final String f3309O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O0OooūO0Oooېū */
    public static final String f3310O0OooO0Ooo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f3311O0o00O0o00 = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: Oo0oɈOo0oٰɈ.OoOoƒOoOoतƒ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return OoOoOOoOoO.m2667oOooOoOooO(bundle);
        }
    };

    /* renamed from: O000oŠO000o͗Š */
    public final String f3312O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final int f3313O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final C4857o0o0o0o0[] f3314O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public int f3315O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş */
    public final int f3316oOOoooOOoo;

    public OoOoOOoOoO(C4857o0o0o0o0... c4857o0o0o0o0Arr) {
        this("", c4857o0o0o0o0Arr);
    }

    /* renamed from: O000oŠO000o͗Š */
    public static void m2664O000oO000o(String str, String str2, String str3, int i) {
        AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i + ")"));
    }

    /* renamed from: O00ooťO00ooӂť */
    public static String m2665O00ooO00oo(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static int m2666O0O0oO0O0o(int i) {
        return i | 16384;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ OoOoOOoOoO m2667oOooOoOooO(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f3309O0Oo0O0Oo0);
        return new OoOoOOoOoO(bundle.getString(f3310O0OooO0Ooo, ""), (C4857o0o0o0o0[]) (parcelableArrayList == null ? Oo00oOo00o.m10882O0oooO0ooo() : AbstractC6464oOOoooOOoo.m17688oOooooOooo(C4857o0o0o0o0.f10908o0ooo0oo, parcelableArrayList)).toArray(new C4857o0o0o0o0[0]));
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final void m2668O0OOoO0OOo() {
        String strM2665O00ooO00oo = m2665O00ooO00oo(this.f3314O0O0oO0O0o[0].f10911O00ooO00oo);
        int iM2666O0O0oO0O0o = m2666O0O0oO0O0o(this.f3314O0O0oO0O0o[0].f10913O0OOoO0OOo);
        int i = 1;
        while (true) {
            C4857o0o0o0o0[] c4857o0o0o0o0Arr = this.f3314O0O0oO0O0o;
            if (i >= c4857o0o0o0o0Arr.length) {
                return;
            }
            if (!strM2665O00ooO00oo.equals(m2665O00ooO00oo(c4857o0o0o0o0Arr[i].f10911O00ooO00oo))) {
                C4857o0o0o0o0[] c4857o0o0o0o0Arr2 = this.f3314O0O0oO0O0o;
                m2664O000oO000o("languages", c4857o0o0o0o0Arr2[0].f10911O00ooO00oo, c4857o0o0o0o0Arr2[i].f10911O00ooO00oo, i);
                return;
            } else {
                if (iM2666O0O0oO0O0o != m2666O0O0oO0O0o(this.f3314O0O0oO0O0o[i].f10913O0OOoO0OOo)) {
                    m2664O000oO000o("role flags", Integer.toBinaryString(this.f3314O0O0oO0O0o[0].f10913O0OOoO0OOo), Integer.toBinaryString(this.f3314O0O0oO0O0o[i].f10913O0OOoO0OOo), i);
                    return;
                }
                i++;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && OoOoOOoOoO.class == obj.getClass()) {
            OoOoOOoOoO ooOoOOoOoO = (OoOoOOoOoO) obj;
            if (this.f3312O000oO000o.equals(ooOoOOoOoO.f3312O000oO000o) && Arrays.equals(this.f3314O0O0oO0O0o, ooOoOOoOoO.f3314O0O0oO0O0o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f3315O0OOoO0OOo == 0) {
            this.f3315O0OOoO0OOo = ((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f3312O000oO000o.hashCode()) * 31) + Arrays.hashCode(this.f3314O0O0oO0O0o);
        }
        return this.f3315O0OOoO0OOo;
    }

    /* renamed from: oOOooşoOOooವş */
    public int m2669oOOoooOOoo(C4857o0o0o0o0 c4857o0o0o0o0) {
        int i = 0;
        while (true) {
            C4857o0o0o0o0[] c4857o0o0o0o0Arr = this.f3314O0O0oO0O0o;
            if (i >= c4857o0o0o0o0Arr.length) {
                return -1;
            }
            if (c4857o0o0o0o0 == c4857o0o0o0o0Arr[i]) {
                return i;
            }
            i++;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public C4857o0o0o0o0 m2670oOoOoOoO(int i) {
        return this.f3314O0O0oO0O0o[i];
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public OoOoOOoOoO m2671oOooooOooo(String str) {
        return new OoOoOOoOoO(str, this.f3314O0O0oO0O0o);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f3314O0O0oO0O0o.length);
        for (C4857o0o0o0o0 c4857o0o0o0o0 : this.f3314O0O0oO0O0o) {
            arrayList.add(c4857o0o0o0o0.m9207O0Oo0O0Oo0(true));
        }
        bundle.putParcelableArrayList(f3309O0Oo0O0Oo0, arrayList);
        bundle.putString(f3310O0OooO0Ooo, this.f3312O000oO000o);
        return bundle;
    }

    public OoOoOOoOoO(String str, C4857o0o0o0o0... c4857o0o0o0o0Arr) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(c4857o0o0o0o0Arr.length > 0);
        this.f3312O000oO000o = str;
        this.f3314O0O0oO0O0o = c4857o0o0o0o0Arr;
        this.f3316oOOoooOOoo = c4857o0o0o0o0Arr.length;
        int iM17426O00ooO00oo = OOo0OOo0.m17426O00ooO00oo(c4857o0o0o0o0Arr[0].f10920O0oOOO0oOO);
        this.f3313O00ooO00oo = iM17426O00ooO00oo == -1 ? OOo0OOo0.m17426O00ooO00oo(c4857o0o0o0o0Arr[0].f10919O0oO0O0oO0) : iM17426O00ooO00oo;
        m2668O0OOoO0OOo();
    }
}
