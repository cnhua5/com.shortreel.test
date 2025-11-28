package p058OO0OOO0O;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.C5812oOooOoOooO;
import p006O00o0O00o0.oOOoooOOoo;
import p013O00oO00o.O000oO000o;
import p013O00oO00o.O00ooO00oo;
import p013O00oO00o.oOoOoOoO;

/* renamed from: OO0O͡OO0Oϓ͡.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C1040oOooooOooo extends O000oO000o implements oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public p009O00ooO00oo.oOooOoOooO f1457oOooOoOooO;

    /* renamed from: OO0O͡OO0Oϓ͡.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f1458oOooOoOooO;

        static {
            int[] iArr = new int[oOOoooOOoo.values().length];
            f1458oOooOoOooO = iArr;
            try {
                iArr[oOOoooOOoo.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1458oOooOoOooO[oOOoooOOoo.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1458oOooOoOooO[oOOoooOOoo.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C1040oOooooOooo(p009O00ooO00oo.oOooOoOooO oooooooooo) {
        this.f1457oOooOoOooO = oooooooooo;
    }

    @Override // p013O00oO00o.oOoOoOoO
    /* renamed from: O000oŠO000o͗Š */
    public void mo110O000oO000o(Context context, String str, oOOoooOOoo oooooooooo, C5812oOooOoOooO c5812oOooOoOooO, O00ooO00oo o00ooO00oo) {
        QueryInfo.generate(context, m1185O0O0oO0O0o(oooooooooo), this.f1457oOooOoOooO.m69oOooOoOooO(), new p058OO0OOO0O.oOooOoOooO(str, new p013O00oO00o.oOOoooOOoo(c5812oOooOoOooO, o00ooO00oo)));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public AdFormat m1185O0O0oO0O0o(oOOoooOOoo oooooooooo) {
        int i = oOooOoOooO.f1458oOooOoOooO[oooooooooo.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? AdFormat.UNKNOWN : AdFormat.REWARDED : AdFormat.INTERSTITIAL : AdFormat.BANNER;
    }

    @Override // p013O00oO00o.oOoOoOoO
    /* renamed from: oOOooşoOOooವş */
    public void mo111oOOoooOOoo(Context context, oOOoooOOoo oooooooooo, C5812oOooOoOooO c5812oOooOoOooO, O00ooO00oo o00ooO00oo) {
        mo110O000oO000o(context, m101O00ooO00oo(oooooooooo), oooooooooo, c5812oOooOoOooO, o00ooO00oo);
    }
}
