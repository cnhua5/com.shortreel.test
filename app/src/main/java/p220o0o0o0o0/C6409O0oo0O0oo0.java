package p220o0o0o0o0;

import android.app.Activity;
import android.os.SystemClock;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.shortreel.base.util.utils.activityManager.PageManager;
import com.shortreel.base.util.utils.log.BaseLog;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.common.n.mo;
import com.thinkup.rewardvideo.api.TURewardVideoAd;
import com.thinkup.rewardvideo.api.TURewardVideoListener;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import p112Oo0OOo0O.O000oO000o;
import p112Oo0OOo0O.oOOoooOOoo;

/* renamed from: o0o0̻o0o0ޭ̻.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C6409O0oo0O0oo0 extends O0o00O0o00 {

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public TURewardVideoAd f17421O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public TUAdInfo f17422O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f17423O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public String f17424O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public long f17425O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public String f17426O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public String f17427O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public InterfaceC6406O0oO0O0oO0 f17428O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public String f17429OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public long f17430OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public boolean f17431OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public boolean f17432Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public InterfaceC6407O0oOOO0oOO f17433Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public int f17434Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public boolean f17435Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public long f17436Oo0oOOo0oO;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public C6404O0o0OO0o0O f17437OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public long f17438OoO0OoO0;

    /* renamed from: o0o0̻o0o0ޭ̻.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements TURewardVideoListener {
        public oOooOoOooO() {
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onReward(TUAdInfo tUAdInfo) {
            HashMap map = new HashMap();
            if (C6409O0oo0O0oo0.this.f17421O0o0OO0o0O != null) {
                C6409O0oo0O0oo0 c6409O0oo0O0oo0 = C6409O0oo0O0oo0.this;
                map.put("info", AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tUAdInfo, c6409O0oo0O0oo0.f17414O0O0oO0O0o, c6409O0oo0O0oo0.f17427O0oooO0ooo));
            }
            map.put("session", C6409O0oo0O0oo0.this.f17424O0oOOO0oOO);
            map.put("clock", "" + (SystemClock.elapsedRealtime() - C6409O0oo0O0oo0.this.f17430OOo0OOo0));
            C6409O0oo0O0oo0.this.report("show", "onRewardVerify", map);
            C6409O0oo0O0oo0.this.f17432Oo00oOo00o = true;
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdClosed(TUAdInfo tUAdInfo) {
            C6409O0oo0O0oo0.this.f17437OoO0oOoO0o.m17167oOoOoOoO(9);
            if (C6409O0oo0O0oo0.this.f17421O0o0OO0o0O == null || C6409O0oo0O0oo0.this.f17431OOoOOOoO) {
                return;
            }
            C6409O0oo0O0oo0.this.f17431OOoOOOoO = true;
            HashMap map = new HashMap();
            map.put("info", C6409O0oo0O0oo0.this.f17429OOOoOOOo);
            map.put("session", C6409O0oo0O0oo0.this.f17424O0oOOO0oOO);
            map.put("clock", "" + (SystemClock.elapsedRealtime() - C6409O0oo0O0oo0.this.f17430OOo0OOo0));
            C6409O0oo0O0oo0.this.report("show", "onRewardedVideoAdClosed", map);
            if (C6409O0oo0O0oo0.this.f17428O0ooO0oo != null) {
                if (C6409O0oo0O0oo0.this.f17432Oo00oOo00o) {
                    C6409O0oo0O0oo0.this.f17428O0ooO0oo.mo12714oOooooOooo(100);
                } else {
                    C6409O0oo0O0oo0.this.f17428O0ooO0oo.mo12714oOooooOooo(2);
                }
            }
            C6409O0oo0O0oo0.this.m17192OoOoOOoOoO();
            O000oO000o.m2524O0o00O0o00();
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdFailed(AdError adError) {
            C6409O0oo0O0oo0.this.m17160O00ooO00oo();
            C6409O0oo0O0oo0.this.f17437OoO0oOoO0o.m17167oOoOoOoO(3);
            BaseLog.m12271oOooooOooo("onRewardVideoAdLoad onError: = " + adError.toString());
            C6409O0oo0O0oo0 c6409O0oo0O0oo0 = C6409O0oo0O0oo0.this;
            String code = adError.getCode();
            String fullErrorInfo = adError.getFullErrorInfo();
            C6409O0oo0O0oo0 c6409O0oo0O0oo02 = C6409O0oo0O0oo0.this;
            c6409O0oo0O0oo0.report("show", "onError", AbstractC5188Oo0OoOo0Oo.m10907O0oOOO0oOO("info", AbstractC6413Oo0oOOo0oO.m17212oOoOoOoO(code, fullErrorInfo, c6409O0oo0O0oo02.f17414O0O0oO0O0o, c6409O0oo0O0oo02.f17427O0oooO0ooo), "session", C6409O0oo0O0oo0.this.f17424O0oOOO0oOO, "loadTime", (System.currentTimeMillis() - C6409O0oo0O0oo0.this.f17425O0oOoO0oOo) + "", "isLoadTimeOut", C6409O0oo0O0oo0.this.f17415O0OOoO0OOo + "", "isShowTimeOut", C6409O0oo0O0oo0.this.f17416O0Oo0O0Oo0 + ""));
            if (C6409O0oo0O0oo0.this.f17428O0ooO0oo != null) {
                C6409O0oo0O0oo0 c6409O0oo0O0oo03 = C6409O0oo0O0oo0.this;
                if (!c6409O0oo0O0oo03.f17416O0Oo0O0Oo0) {
                    InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0 = c6409O0oo0O0oo03.f17428O0ooO0oo;
                    C6409O0oo0O0oo0 c6409O0oo0O0oo04 = C6409O0oo0O0oo0.this;
                    interfaceC6406O0oO0O0oO0.mo17148oOoOoOoO(c6409O0oo0O0oo04, false, c6409O0oo0O0oo04.f17416O0Oo0O0Oo0);
                    C6409O0oo0O0oo0.this.f17428O0ooO0oo.mo12714oOooooOooo(1);
                }
            }
            if (C6409O0oo0O0oo0.this.f17433Oo0OOOo0OO != null) {
                C6409O0oo0O0oo0 c6409O0oo0O0oo05 = C6409O0oo0O0oo0.this;
                if (c6409O0oo0O0oo05.f17415O0OOoO0OOo) {
                    return;
                }
                InterfaceC6407O0oOOO0oOO interfaceC6407O0oOOO0oOO = c6409O0oo0O0oo05.f17433Oo0OOOo0OO;
                C6409O0oo0O0oo0 c6409O0oo0O0oo06 = C6409O0oo0O0oo0.this;
                interfaceC6407O0oOOO0oOO.mo17152oOooooOooo(c6409O0oo0O0oo06, false, c6409O0oo0O0oo06.f17415O0OOoO0OOo);
            }
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdLoaded() {
            C6409O0oo0O0oo0.this.m17160O00ooO00oo();
            C6409O0oo0O0oo0.this.f17437OoO0oOoO0o.m17167oOoOoOoO(2);
            BaseLog.m12271oOooooOooo("onRewardVideoAdLoad: time cost = " + (System.currentTimeMillis() - C6409O0oo0O0oo0.this.f17425O0oOoO0oOo));
            if (C6409O0oo0O0oo0.this.f17421O0o0OO0o0O != null && C6409O0oo0O0oo0.this.f17421O0o0OO0o0O.checkAdStatus() != null && C6409O0oo0O0oo0.this.f17421O0o0OO0o0O.checkAdStatus().getTUTopAdInfo() != null) {
                C6409O0oo0O0oo0 c6409O0oo0O0oo0 = C6409O0oo0O0oo0.this;
                c6409O0oo0O0oo0.f17422O0o0oO0o0o = c6409O0oo0O0oo0.f17421O0o0OO0o0O.checkAdStatus().getTUTopAdInfo();
            }
            C6409O0oo0O0oo0.this.f17438OoO0OoO0 = System.currentTimeMillis() - C6409O0oo0O0oo0.this.f17425O0oOoO0oOo;
            C6409O0oo0O0oo0 c6409O0oo0O0oo02 = C6409O0oo0O0oo0.this;
            c6409O0oo0O0oo02.report("show", "onRewardVideoAdLoad", AbstractC5188Oo0OoOo0Oo.m10907O0oOOO0oOO("info", AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(c6409O0oo0O0oo02.f17422O0o0oO0o0o, c6409O0oo0O0oo02.f17414O0O0oO0O0o, c6409O0oo0O0oo02.f17427O0oooO0ooo), "session", C6409O0oo0O0oo0.this.f17424O0oOOO0oOO, "loadTime", C6409O0oo0O0oo0.this.f17438OoO0OoO0 + "", "isLoadTimeOut", C6409O0oo0O0oo0.this.f17415O0OOoO0OOo + "", "isShowTimeOut", C6409O0oo0O0oo0.this.f17416O0Oo0O0Oo0 + ""));
            if (C6409O0oo0O0oo0.this.f17428O0ooO0oo != null) {
                InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0 = C6409O0oo0O0oo0.this.f17428O0ooO0oo;
                C6409O0oo0O0oo0 c6409O0oo0O0oo03 = C6409O0oo0O0oo0.this;
                interfaceC6406O0oO0O0oO0.mo17148oOoOoOoO(c6409O0oo0O0oo03, true, c6409O0oo0O0oo03.f17416O0Oo0O0Oo0);
            }
            if (C6409O0oo0O0oo0.this.f17433Oo0OOOo0OO != null) {
                InterfaceC6407O0oOOO0oOO interfaceC6407O0oOOO0oOO = C6409O0oo0O0oo0.this.f17433Oo0OOOo0OO;
                C6409O0oo0O0oo0 c6409O0oo0O0oo04 = C6409O0oo0O0oo0.this;
                interfaceC6407O0oOOO0oOO.mo17152oOooooOooo(c6409O0oo0O0oo04, true, c6409O0oo0O0oo04.f17415O0OOoO0OOo);
            }
            if (C6409O0oo0O0oo0.this.f17423O0oO0O0oO0) {
                C6409O0oo0O0oo0 c6409O0oo0O0oo05 = C6409O0oo0O0oo0.this;
                if (c6409O0oo0O0oo05.f17416O0Oo0O0Oo0) {
                    return;
                }
                c6409O0oo0O0oo05.m17190Ooo0OOoo0O(null, "onRewardVideoAdLoad");
            }
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdPlayClicked(TUAdInfo tUAdInfo) {
            C6409O0oo0O0oo0.this.f17437OoO0oOoO0o.m17167oOoOoOoO(8);
            p264oOOOoOOO.oOooOoOooO.m18079oOooOoOooO(p264oOOOoOOO.oOooOoOooO.f18155O0OOoO0OOo);
            HashMap map = new HashMap();
            if (C6409O0oo0O0oo0.this.f17421O0o0OO0o0O != null) {
                C6409O0oo0O0oo0 c6409O0oo0O0oo0 = C6409O0oo0O0oo0.this;
                map.put("info", AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tUAdInfo, c6409O0oo0O0oo0.f17414O0O0oO0O0o, c6409O0oo0O0oo0.f17427O0oooO0ooo));
            }
            map.put("session", C6409O0oo0O0oo0.this.f17424O0oOOO0oOO);
            map.put("clock", "" + (SystemClock.elapsedRealtime() - C6409O0oo0O0oo0.this.f17430OOo0OOo0));
            C6409O0oo0O0oo0.this.report("show", "onRewardedVideoAdPlayClicked", map);
            if (C6409O0oo0O0oo0.this.f17428O0ooO0oo != null) {
                C6409O0oo0O0oo0.this.f17428O0ooO0oo.onClick();
            }
            O000oO000o.m2524O0o00O0o00();
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdPlayEnd(TUAdInfo tUAdInfo) {
            C6409O0oo0O0oo0.this.f17437OoO0oOoO0o.m17167oOoOoOoO(7);
            HashMap map = new HashMap();
            if (C6409O0oo0O0oo0.this.f17421O0o0OO0o0O != null) {
                C6409O0oo0O0oo0 c6409O0oo0O0oo0 = C6409O0oo0O0oo0.this;
                map.put("info", AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tUAdInfo, c6409O0oo0O0oo0.f17414O0O0oO0O0o, c6409O0oo0O0oo0.f17427O0oooO0ooo));
            }
            map.put("session", C6409O0oo0O0oo0.this.f17424O0oOOO0oOO);
            map.put("clock", "" + (SystemClock.elapsedRealtime() - C6409O0oo0O0oo0.this.f17430OOo0OOo0));
            C6409O0oo0O0oo0.this.report("show", "onRewardedVideoAdPlayEnd", map);
            C6409O0oo0O0oo0.this.f17432Oo00oOo00o = true;
            O000oO000o.m2524O0o00O0o00();
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdPlayFailed(AdError adError, TUAdInfo tUAdInfo) {
            C6409O0oo0O0oo0.this.f17437OoO0oOoO0o.m17167oOoOoOoO(6);
            HashMap map = new HashMap();
            if (C6409O0oo0O0oo0.this.f17421O0o0OO0o0O != null) {
                C6409O0oo0O0oo0 c6409O0oo0O0oo0 = C6409O0oo0O0oo0.this;
                map.put("info", AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tUAdInfo, c6409O0oo0O0oo0.f17414O0O0oO0O0o, c6409O0oo0O0oo0.f17427O0oooO0ooo));
            }
            map.put("session", C6409O0oo0O0oo0.this.f17424O0oOOO0oOO);
            map.put("clock", "" + (SystemClock.elapsedRealtime() - C6409O0oo0O0oo0.this.f17430OOo0OOo0));
            C6409O0oo0O0oo0.this.report("show", "onVideoError", map);
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdPlayStart(TUAdInfo tUAdInfo) throws JSONException {
            C6409O0oo0O0oo0.this.m17162O0OOoO0OOo();
            C6409O0oo0O0oo0.this.f17437OoO0oOoO0o.m17167oOoOoOoO(5);
            long jCurrentTimeMillis = System.currentTimeMillis() - C6409O0oo0O0oo0.this.f17436Oo0oOOo0oO;
            C6409O0oo0O0oo0.this.f17434Oo0OoOo0Oo++;
            p264oOOOoOOO.oOooOoOooO.m18079oOooOoOooO(p264oOOOoOOO.oOooOoOooO.f18154O0O0oO0O0o);
            C6409O0oo0O0oo0 c6409O0oo0O0oo0 = C6409O0oo0O0oo0.this;
            c6409O0oo0O0oo0.f17422O0o0oO0o0o = tUAdInfo;
            c6409O0oo0O0oo0.f17429OOOoOOOo = AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tUAdInfo, c6409O0oo0O0oo0.f17414O0O0oO0O0o, c6409O0oo0O0oo0.f17427O0oooO0ooo);
            AbstractC6413Oo0oOOo0oO.m17210O000oO000o(tUAdInfo);
            C6409O0oo0O0oo0.this.f17430OOo0OOo0 = SystemClock.elapsedRealtime();
            HashMap map = new HashMap();
            if (C6409O0oo0O0oo0.this.f17421O0o0OO0o0O != null) {
                map.put("info", C6409O0oo0O0oo0.this.f17429OOOoOOOo);
                map.put("session", C6409O0oo0O0oo0.this.f17424O0oOOO0oOO);
                map.put("currentTimeMillis", System.currentTimeMillis() + "");
                map.put("loadTime", C6409O0oo0O0oo0.this.f17438OoO0OoO0 + "");
                map.put("showTime", jCurrentTimeMillis + "");
                map.put("callBackNum", C6409O0oo0O0oo0.this.f17434Oo0OoOo0Oo + "");
                map.put("isLoadTimeOut", C6409O0oo0O0oo0.this.f17415O0OOoO0OOo + "");
                map.put("isShowTimeOut", C6409O0oo0O0oo0.this.f17416O0Oo0O0Oo0 + "");
                C6409O0oo0O0oo0.this.report("show", "onRewardedVideoAdPlayStart", map);
                if (C6409O0oo0O0oo0.this.f17428O0ooO0oo != null) {
                    C6409O0oo0O0oo0.this.f17428O0ooO0oo.mo12713oOooOoOooO(tUAdInfo, C6409O0oo0O0oo0.this.f17424O0oOOO0oOO);
                }
                O000oO000o.m2524O0o00O0o00();
            }
        }
    }

    public C6409O0oo0O0oo0() {
        super(mo.nm.m);
        this.f17431OOoOOOoO = false;
        this.f17432Oo00oOo00o = false;
        this.f17434Oo0OoOo0Oo = 0;
        this.f17437OoO0oOoO0o = new C6404O0o0OO0o0O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public void m17190Ooo0OOoo0O(Activity activity, String str) {
        report("RewardVideoAd", "willShowAd", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("from", str + ""), new AbstractMap.SimpleEntry("hasShow", this.f17435Oo0o0Oo0o0 + ""), new AbstractMap.SimpleEntry("adState", this.f17437OoO0oOoO0o.m17168oOooOoOooO() + "")}));
        if (this.f17435Oo0o0Oo0o0 || this.f17437OoO0oOoO0o.m17169oOooooOooo()) {
            return;
        }
        if (activity == null) {
            activity = PageManager.INSTANCE.m12267oOooOoOooO().m12259O0O0oO0O0o();
        }
        if (activity == null) {
            return;
        }
        this.f17435Oo0o0Oo0o0 = true;
        TURewardVideoAd tURewardVideoAd = this.f17421O0o0OO0o0O;
        if (tURewardVideoAd == null || !tURewardVideoAd.isAdReady()) {
            return;
        }
        this.f17421O0o0OO0o0O.show(activity);
    }

    @Override // p220o0o0o0o0.O0o00O0o00
    /* renamed from: O000oŠO000o͗Š */
    public void mo12577O000oO000o() {
        InterfaceC6407O0oOOO0oOO interfaceC6407O0oOOO0oOO = this.f17433Oo0OOOo0OO;
        if (interfaceC6407O0oOOO0oOO != null) {
            interfaceC6407O0oOOO0oOO.mo17151oOooOoOooO(this);
        }
    }

    @Override // p220o0o0o0o0.O0o00O0o00
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo12578O0Oo0O0Oo0() {
        InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0 = this.f17428O0ooO0oo;
        if (interfaceC6406O0oO0O0oO0 != null) {
            interfaceC6406O0oO0O0oO0.mo17170oOOoooOOoo(this);
            this.f17428O0ooO0oo.mo12714oOooooOooo(4);
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public boolean m17191OoOO0OoOO0() {
        TURewardVideoAd tURewardVideoAd = this.f17421O0o0OO0o0O;
        return tURewardVideoAd != null && tURewardVideoAd.isAdReady();
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public void m17192OoOoOOoOoO() {
        if (this.f17421O0o0OO0o0O != null) {
            this.f17421O0o0OO0o0O = null;
        }
        m17160O00ooO00oo();
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public void m17193OoOooOoOoo(InterfaceC6407O0oOOO0oOO interfaceC6407O0oOOO0oOO) {
        this.f17433Oo0OOOo0OO = interfaceC6407O0oOOO0oOO;
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public void m17194OoOoOoOo(Activity activity, String str, String str2, boolean z, InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0, InterfaceC6407O0oOOO0oOO interfaceC6407O0oOOO0oOO) {
        this.f17428O0ooO0oo = interfaceC6406O0oO0O0oO0;
        this.f17426O0oo0O0oo0 = str2;
        this.f17423O0oO0O0oO0 = z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f17425O0oOoO0oOo = jCurrentTimeMillis;
        if (z) {
            this.f17436Oo0oOOo0oO = jCurrentTimeMillis;
            m17164O0o00O0o00();
        }
        this.f17424O0oOOO0oOO = p123Oo0oOo0o.oOooOoOooO.m2781O0o00O0o00();
        this.f17427O0oooO0ooo = str;
        this.f17433Oo0OOOo0OO = interfaceC6407O0oOOO0oOO;
        this.f17421O0o0OO0o0O = new TURewardVideoAd(activity, str);
        this.f17437OoO0oOoO0o.m17167oOoOoOoO(1);
        HashMap map = new HashMap();
        map.put(TUAdConst.KEY.AD_SOUND, Boolean.TRUE);
        this.f17421O0o0OO0o0O.setLocalExtra(map);
        report("show", "rewardedVideoAdStartLoad", new HashMap(oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", this.f17427O0oooO0ooo), new AbstractMap.SimpleEntry("session", this.f17424O0oOOO0oOO)})));
        this.f17421O0o0OO0o0O.setAdListener(new oOooOoOooO());
        this.f17421O0o0OO0o0O.setAdRevenueListener(new C6408O0oOoO0oOo());
        this.f17421O0o0OO0o0O.load();
        m17163O0OooO0Ooo();
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public void m17195Ooo00Ooo00(Activity activity, String str, InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0) {
        this.f17423O0oO0O0oO0 = true;
        this.f17426O0oo0O0oo0 = str;
        this.f17428O0ooO0oo = interfaceC6406O0oO0O0oO0;
        this.f17433Oo0OOOo0OO = null;
        this.f17436Oo0oOOo0oO = System.currentTimeMillis();
        TURewardVideoAd tURewardVideoAd = this.f17421O0o0OO0o0O;
        if (tURewardVideoAd != null && tURewardVideoAd.isAdReady()) {
            m17190Ooo0OOoo0O(activity, "show2");
        } else {
            m17164O0o00O0o00();
            report("RewardVideoAd", "waitAdLoad", null);
        }
    }
}
