package p030O0o0O0o0;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.C5812oOooOoOooO;
import p006O00o0O00o0.oOOoooOOoo;
import p013O00oO00o.O000oO000o;
import p013O00oO00o.O00ooO00oo;
import p013O00oO00o.oOoOoOoO;

/* renamed from: O0o0ͬO0o0ࣗͬ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C0940oOooooOooo extends O000oO000o implements oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public p037O0oOO0oO.oOooOoOooO f624oOooOoOooO;

    /* renamed from: O0o0ͬO0o0ࣗͬ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f625oOooOoOooO;

        static {
            int[] iArr = new int[oOOoooOOoo.values().length];
            f625oOooOoOooO = iArr;
            try {
                iArr[oOOoooOOoo.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f625oOooOoOooO[oOOoooOOoo.REWARDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C0940oOooooOooo(p037O0oOO0oO.oOooOoOooO oooooooooo) {
        this.f624oOooOoOooO = oooooooooo;
    }

    @Override // p013O00oO00o.oOoOoOoO
    /* renamed from: O000oŠO000o͗Š */
    public void mo110O000oO000o(Context context, String str, oOOoooOOoo oooooooooo, C5812oOooOoOooO c5812oOooOoOooO, O00ooO00oo o00ooO00oo) {
        QueryInfo.generate(context, m524O0O0oO0O0o(oooooooooo), this.f624oOooOoOooO.m695oOooOoOooO(), new p030O0o0O0o0.oOooOoOooO(str, new p013O00oO00o.oOOoooOOoo(c5812oOooOoOooO, o00ooO00oo)));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public AdFormat m524O0O0oO0O0o(oOOoooOOoo oooooooooo) {
        int i = oOooOoOooO.f625oOooOoOooO[oooooooooo.ordinal()];
        return i != 1 ? i != 2 ? AdFormat.INTERSTITIAL : AdFormat.REWARDED : AdFormat.BANNER;
    }

    @Override // p013O00oO00o.oOoOoOoO
    /* renamed from: oOOooşoOOooವş */
    public void mo111oOOoooOOoo(Context context, oOOoooOOoo oooooooooo, C5812oOooOoOooO c5812oOooOoOooO, O00ooO00oo o00ooO00oo) {
        mo110O000oO000o(context, m101O00ooO00oo(oooooooooo), oooooooooo, c5812oOooOoOooO, o00ooO00oo);
    }
}
