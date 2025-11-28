package p220o0o0o0o0;

import android.app.Activity;
import android.view.ViewGroup;
import com.google.common.base.OOo0OOo0;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.common.n.mo;
import com.thinkup.expressad.foundation.on.o.om;
import com.thinkup.splashad.api.TUSplashAd;
import com.thinkup.splashad.api.TUSplashAdExtraInfo;
import com.thinkup.splashad.api.TUSplashAdListener;
import java.util.HashMap;
import java.util.Map;
import p112Oo0OOo0O.O000oO000o;

/* renamed from: o0o0̻o0o0ޭ̻.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C6410O0oooO0ooo {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public InterfaceC6407O0oOOO0oOO f17441O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f17442O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f17443O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f17444O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public long f17445O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String f17447oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public OOOoOOOo f17448oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public TUSplashAd f17449oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String f17450oOooooOooo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f17440O000oO000o = om.om;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public C6404O0o0OO0o0O f17446O0o00O0o00 = new C6404O0o0OO0o0O();

    /* renamed from: o0o0̻o0o0ޭ̻.O0oooŷO0oooـŷ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements TUSplashAdListener {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ boolean f17451oOooOoOooO;

        public oOooOoOooO(boolean z) {
            this.f17451oOooOoOooO = z;
        }

        @Override // com.thinkup.splashad.api.TUSplashAdListener
        public void onAdClick(TUAdInfo tUAdInfo) {
            C6410O0oooO0ooo.this.f17446O0o00O0o00.m17167oOoOoOoO(8);
            BaseLog.m12271oOooooOooo("onAdClick");
            if (C6410O0oooO0ooo.this.f17448oOoOoOoO != null) {
                OOOoOOOo oOOoOOOo = C6410O0oooO0ooo.this.f17448oOoOoOoO;
                C6410O0oooO0ooo c6410O0oooO0ooo = C6410O0oooO0ooo.this;
                oOOoOOOo.mo12622oOooooOooo(tUAdInfo, c6410O0oooO0ooo.f17447oOOoooOOoo, c6410O0oooO0ooo.f17450oOooooOooo);
            }
            O000oO000o.m2524O0o00O0o00();
        }

        @Override // com.thinkup.splashad.api.TUSplashAdListener
        public void onAdDismiss(TUAdInfo tUAdInfo, TUSplashAdExtraInfo tUSplashAdExtraInfo) {
            C6410O0oooO0ooo.this.f17446O0o00O0o00.m17167oOoOoOoO(9);
            BaseLog.m12271oOooooOooo("Splash onAdDismiss: ");
            C6410O0oooO0ooo c6410O0oooO0ooo = C6410O0oooO0ooo.this;
            c6410O0oooO0ooo.m17207O0o0OO0o0O("onAdDismiss", "ToponSplashAd", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("info", AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tUAdInfo, mo.nm.oo, c6410O0oooO0ooo.f17447oOOoooOOoo), "session", C6410O0oooO0ooo.this.f17450oOooooOooo));
            if (C6410O0oooO0ooo.this.f17448oOoOoOoO != null) {
                OOOoOOOo oOOoOOOo = C6410O0oooO0ooo.this.f17448oOoOoOoO;
                C6410O0oooO0ooo c6410O0oooO0ooo2 = C6410O0oooO0ooo.this;
                oOOoOOOo.mo12621oOooOoOooO(tUAdInfo, c6410O0oooO0ooo2.f17447oOOoooOOoo, c6410O0oooO0ooo2.f17450oOooooOooo);
            }
            C6410O0oooO0ooo.this.m17206O0o00O0o00();
            O000oO000o.m2524O0o00O0o00();
        }

        @Override // com.thinkup.splashad.api.TUSplashAdListener
        public void onAdLoadTimeout() {
            C6410O0oooO0ooo.this.f17446O0o00O0o00.m17167oOoOoOoO(3);
            BaseLog.m12271oOooooOooo("Splash onAdLoadTimeout: ");
            C6410O0oooO0ooo c6410O0oooO0ooo = C6410O0oooO0ooo.this;
            c6410O0oooO0ooo.m17207O0o0OO0o0O("onAdLoadTimeout", "SplashAd", AbstractC5188Oo0OoOo0Oo.m10905O0o0oO0o0o("info", AbstractC6413Oo0oOOo0oO.m17212oOoOoOoO("0", "onAdLoadTimeout", mo.nm.oo, c6410O0oooO0ooo.f17447oOOoooOOoo), "session", C6410O0oooO0ooo.this.f17450oOooooOooo, "loadTime", (System.currentTimeMillis() - C6410O0oooO0ooo.this.f17442O0O0oO0O0o) + ""));
            if (C6410O0oooO0ooo.this.f17448oOoOoOoO != null) {
                OOOoOOOo oOOoOOOo = C6410O0oooO0ooo.this.f17448oOoOoOoO;
                C6410O0oooO0ooo c6410O0oooO0ooo2 = C6410O0oooO0ooo.this;
                oOOoOOOo.mo12619oOOoooOOoo(c6410O0oooO0ooo2.f17447oOOoooOOoo, c6410O0oooO0ooo2.f17450oOooooOooo);
            }
            if (C6410O0oooO0ooo.this.f17441O00ooO00oo != null) {
                C6410O0oooO0ooo.this.f17441O00ooO00oo.mo17152oOooooOooo(C6410O0oooO0ooo.this, false, true);
            }
            C6410O0oooO0ooo.this.m17206O0o00O0o00();
        }

        @Override // com.thinkup.splashad.api.TUSplashAdListener
        public void onAdLoaded(boolean z) {
            C6410O0oooO0ooo.this.f17446O0o00O0o00.m17167oOoOoOoO(2);
            C6410O0oooO0ooo.this.f17444O0Oo0O0Oo0 = System.currentTimeMillis() - C6410O0oooO0ooo.this.f17442O0O0oO0O0o;
            BaseLog.m12271oOooooOooo("splash onAdLoaded isTimeout = " + z + ", adCode = " + C6410O0oooO0ooo.this.f17447oOOoooOOoo + " preload = " + this.f17451oOooOoOooO + " loadTime = " + C6410O0oooO0ooo.this.f17444O0Oo0O0Oo0);
            C6410O0oooO0ooo c6410O0oooO0ooo = C6410O0oooO0ooo.this;
            String strM17214oOooooOooo = AbstractC6413Oo0oOOo0oO.m17214oOooooOooo(mo.nm.oo, c6410O0oooO0ooo.f17447oOOoooOOoo, z, true);
            String str = C6410O0oooO0ooo.this.f17450oOooooOooo;
            StringBuilder sb = new StringBuilder();
            sb.append(this.f17451oOooOoOooO);
            sb.append("");
            c6410O0oooO0ooo.m17207O0o0OO0o0O("onSplashLoadSuccess", "SplashAd", AbstractC5188Oo0OoOo0Oo.m10906O0oO0O0oO0("info", strM17214oOooooOooo, "session", str, "preload", sb.toString(), "loadTime", C6410O0oooO0ooo.this.f17444O0Oo0O0Oo0 + ""));
            if (C6410O0oooO0ooo.this.f17448oOoOoOoO != null) {
                OOOoOOOo oOOoOOOo = C6410O0oooO0ooo.this.f17448oOoOoOoO;
                C6410O0oooO0ooo c6410O0oooO0ooo2 = C6410O0oooO0ooo.this;
                oOOoOOOo.mo12618O00ooO00oo(c6410O0oooO0ooo2, c6410O0oooO0ooo2.f17447oOOoooOOoo, c6410O0oooO0ooo2.f17450oOooooOooo);
            }
            if (C6410O0oooO0ooo.this.f17441O00ooO00oo != null) {
                C6410O0oooO0ooo.this.f17441O00ooO00oo.mo17152oOooooOooo(C6410O0oooO0ooo.this, true, z);
            }
        }

        @Override // com.thinkup.splashad.api.TUSplashAdListener
        public void onAdShow(TUAdInfo tUAdInfo) {
            C6410O0oooO0ooo.this.f17446O0o00O0o00.m17167oOoOoOoO(5);
            long jCurrentTimeMillis = System.currentTimeMillis() - C6410O0oooO0ooo.this.f17445O0OooO0Ooo;
            BaseLog.m12271oOooooOooo("Splash onAdShow: " + tUAdInfo.toString());
            if (C6410O0oooO0ooo.this.f17448oOoOoOoO != null) {
                OOOoOOOo oOOoOOOo = C6410O0oooO0ooo.this.f17448oOoOoOoO;
                C6410O0oooO0ooo c6410O0oooO0ooo = C6410O0oooO0ooo.this;
                oOOoOOOo.mo12620oOoOoOoO(tUAdInfo, c6410O0oooO0ooo.f17447oOOoooOOoo, c6410O0oooO0ooo.f17450oOooooOooo, C6410O0oooO0ooo.this.f17444O0Oo0O0Oo0, jCurrentTimeMillis);
            }
            O000oO000o.m2524O0o00O0o00();
        }

        @Override // com.thinkup.splashad.api.TUSplashAdListener
        public void onNoAdError(AdError adError) {
            C6410O0oooO0ooo.this.f17446O0o00O0o00.m17167oOoOoOoO(3);
            BaseLog.m12271oOooooOooo("Splash onNoAdError: " + adError.toString());
            C6410O0oooO0ooo.this.m17207O0o0OO0o0O("onSplashAdLoadFail", "SplashAd", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("info", AbstractC6413Oo0oOOo0oO.m17212oOoOoOoO(adError.getCode() + "", OOo0OOo0.m10720O000oO000o(adError.getDesc()), mo.nm.oo, C6410O0oooO0ooo.this.f17447oOOoooOOoo), "session", C6410O0oooO0ooo.this.f17450oOooooOooo));
            if (C6410O0oooO0ooo.this.f17448oOoOoOoO != null) {
                OOOoOOOo oOOoOOOo = C6410O0oooO0ooo.this.f17448oOoOoOoO;
                C6410O0oooO0ooo c6410O0oooO0ooo = C6410O0oooO0ooo.this;
                oOOoOOOo.mo12617O000oO000o(c6410O0oooO0ooo.f17447oOOoooOOoo, c6410O0oooO0ooo.f17450oOooooOooo);
            }
            if (C6410O0oooO0ooo.this.f17441O00ooO00oo != null) {
                C6410O0oooO0ooo.this.f17441O00ooO00oo.mo17152oOooooOooo(C6410O0oooO0ooo.this, false, false);
            }
            C6410O0oooO0ooo.this.m17206O0o00O0o00();
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final boolean m17204O0Oo0O0Oo0() {
        TUSplashAd tUSplashAd = this.f17449oOooOoOooO;
        return tUSplashAd != null && tUSplashAd.isAdReady();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m17205O0OooO0Ooo(Activity activity, String str, OOOoOOOo oOOoOOOo, InterfaceC6407O0oOOO0oOO interfaceC6407O0oOOO0oOO) {
        this.f17448oOoOoOoO = oOOoOOOo;
        this.f17450oOooooOooo = p123Oo0oOo0o.oOooOoOooO.m2781O0o00O0o00();
        this.f17441O00ooO00oo = interfaceC6407O0oOOO0oOO;
        this.f17447oOOoooOOoo = str;
        boolean z = interfaceC6407O0oOOO0oOO != null;
        this.f17450oOooooOooo = p123Oo0oOo0o.oOooOoOooO.m2781O0o00O0o00();
        this.f17442O0O0oO0O0o = System.currentTimeMillis();
        BaseLog.m12271oOooooOooo("startLoadAd guid = " + this.f17450oOooooOooo + ", adCode = " + this.f17447oOOoooOOoo + " preload = " + z);
        m17207O0o0OO0o0O("startLoadAd", "SplashAd", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("adCode", this.f17447oOOoooOOoo, "session", this.f17450oOooooOooo));
        this.f17446O0o00O0o00.m17167oOoOoOoO(1);
        oOooOoOooO oooooooooo = new oOooOoOooO(z);
        HashMap map = new HashMap();
        map.put(TUAdConst.KEY.AD_WIDTH, Integer.valueOf(PhoneUtils.m12276O0OOoO0OOo(activity)));
        map.put(TUAdConst.KEY.AD_HEIGHT, Integer.valueOf(PhoneUtils.m12275O0O0oO0O0o(activity)));
        map.put(TUAdConst.KEY.AD_SOUND, Boolean.TRUE);
        TUSplashAd tUSplashAd = new TUSplashAd(activity, this.f17447oOOoooOOoo, oooooooooo, 10000);
        this.f17449oOooOoOooO = tUSplashAd;
        tUSplashAd.setLocalExtra(map);
        this.f17449oOooOoOooO.setAdRevenueListener(new C6408O0oOoO0oOo());
        this.f17449oOooOoOooO.loadAd();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m17206O0o00O0o00() {
        if (this.f17449oOooOoOooO != null) {
            this.f17449oOooOoOooO = null;
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m17207O0o0OO0o0O(String str, String str2, Map map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        O000oO000o.m2522O0Oo0O0Oo0("SplashAd", "", 0L, 0L, str, str2, map2);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m17208O0o0oO0o0o(OOOoOOOo oOOoOOOo) {
        this.f17441O00ooO00oo = null;
        this.f17448oOoOoOoO = oOOoOOOo;
        if (!m17204O0Oo0O0Oo0() || oOOoOOOo == null) {
            return;
        }
        BaseLog.m12271oOooooOooo("setListener has isAdReady");
        oOOoOOOo.mo12618O00ooO00oo(this, this.f17447oOOoooOOoo, this.f17450oOooooOooo);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void m17209O0oO0O0oO0(Activity activity, ViewGroup viewGroup) {
        this.f17445O0OooO0Ooo = System.currentTimeMillis();
        BaseLog.m12269oOoOoOoO("tpn_thinkup_network", "start showSplashAd");
        m17207O0o0OO0o0O("showSplashAd", "willShow", AbstractC5188Oo0OoOo0Oo.m10905O0o0oO0o0o("session", this.f17450oOooooOooo, "hasShow", this.f17443O0OOoO0OOo + "", "adState", this.f17446O0o00O0o00.m17168oOooOoOooO() + ""));
        if (this.f17443O0OOoO0OOo || this.f17446O0o00O0o00.m17169oOooooOooo()) {
            return;
        }
        this.f17443O0OOoO0OOo = true;
        TUSplashAd tUSplashAd = this.f17449oOooOoOooO;
        if (tUSplashAd == null || !tUSplashAd.isAdReady()) {
            return;
        }
        m17207O0o0OO0o0O("show", "SplashAd", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("session", this.f17450oOooooOooo));
        viewGroup.removeAllViews();
        this.f17449oOooOoOooO.show(activity, viewGroup);
    }
}
