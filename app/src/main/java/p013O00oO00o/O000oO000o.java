package p013O00oO00o;

import android.content.Context;
import com.unity3d.scar.adapter.common.C5812oOooOoOooO;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p006O00o0O00o0.oOOoooOOoo;

/* renamed from: O00o͜O00oࣴ͜.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class O000oO000o implements oOoOoOoO {

    /* renamed from: O00o͜O00oࣴ͜.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f84oOooOoOooO;

        static {
            int[] iArr = new int[oOOoooOOoo.values().length];
            f84oOooOoOooO = iArr;
            try {
                iArr[oOOoooOOoo.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84oOooOoOooO[oOOoooOOoo.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84oOooOoOooO[oOOoooOOoo.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: O00o͜O00oࣴ͜.O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class RunnableC0855oOooooOooo implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public O00ooO00oo f85O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public InterfaceC0857oOooooOooo f87oOOoooOOoo;

        public RunnableC0855oOooooOooo(InterfaceC0857oOooooOooo interfaceC0857oOooooOooo, O00ooO00oo o00ooO00oo) {
            this.f87oOOoooOOoo = interfaceC0857oOooooOooo;
            this.f85O000oO000o = o00ooO00oo;
        }

        @Override // java.lang.Runnable
        public void run() {
            Map mapM106oOoOoOoO = this.f85O000oO000o.m106oOoOoOoO();
            if (mapM106oOoOoOoO.size() > 0) {
                this.f87oOOoooOOoo.onSignalsCollected(new JSONObject(mapM106oOoOoOoO).toString());
            } else if (this.f85O000oO000o.m108oOooooOooo() == null) {
                this.f87oOOoooOOoo.onSignalsCollected("");
            } else {
                this.f87oOOoooOOoo.onSignalsCollectionFailed(this.f85O000oO000o.m108oOooooOooo());
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public String m101O00ooO00oo(oOOoooOOoo oooooooooo) {
        int i = oOooOoOooO.f84oOooOoOooO[oooooooooo.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? "" : "gmaScarBiddingRewardedSignal" : "gmaScarBiddingInterstitialSignal" : "gmaScarBiddingBannerSignal";
    }

    @Override // p013O00oO00o.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo102oOoOoOoO(Context context, boolean z, InterfaceC0857oOooooOooo interfaceC0857oOooooOooo) {
        C5812oOooOoOooO c5812oOooOoOooO = new C5812oOooOoOooO();
        O00ooO00oo o00ooO00oo = new O00ooO00oo();
        c5812oOooOoOooO.m13372oOooOoOooO();
        mo111oOOoooOOoo(context, oOOoooOOoo.INTERSTITIAL, c5812oOooOoOooO, o00ooO00oo);
        c5812oOooOoOooO.m13372oOooOoOooO();
        mo111oOOoooOOoo(context, oOOoooOOoo.REWARDED, c5812oOooOoOooO, o00ooO00oo);
        if (z) {
            c5812oOooOoOooO.m13372oOooOoOooO();
            mo111oOOoooOOoo(context, oOOoooOOoo.BANNER, c5812oOooOoOooO, o00ooO00oo);
        }
        c5812oOooOoOooO.m13371oOoOoOoO(new RunnableC0855oOooooOooo(interfaceC0857oOooooOooo, o00ooO00oo));
    }

    @Override // p013O00oO00o.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo103oOooOoOooO(Context context, String str, oOOoooOOoo oooooooooo, InterfaceC0857oOooooOooo interfaceC0857oOooooOooo) {
        C5812oOooOoOooO c5812oOooOoOooO = new C5812oOooOoOooO();
        O00ooO00oo o00ooO00oo = new O00ooO00oo();
        c5812oOooOoOooO.m13372oOooOoOooO();
        mo110O000oO000o(context, str, oooooooooo, c5812oOooOoOooO, o00ooO00oo);
        c5812oOooOoOooO.m13371oOoOoOoO(new RunnableC0855oOooooOooo(interfaceC0857oOooooOooo, o00ooO00oo));
    }

    @Override // p013O00oO00o.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo104oOooooOooo(Context context, List list, InterfaceC0857oOooooOooo interfaceC0857oOooooOooo) {
        C5812oOooOoOooO c5812oOooOoOooO = new C5812oOooOoOooO();
        O00ooO00oo o00ooO00oo = new O00ooO00oo();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oOOoooOOoo oooooooooo = (oOOoooOOoo) it.next();
            c5812oOooOoOooO.m13372oOooOoOooO();
            mo111oOOoooOOoo(context, oooooooooo, c5812oOooOoOooO, o00ooO00oo);
        }
        c5812oOooOoOooO.m13371oOoOoOoO(new RunnableC0855oOooooOooo(interfaceC0857oOooooOooo, o00ooO00oo));
    }
}
