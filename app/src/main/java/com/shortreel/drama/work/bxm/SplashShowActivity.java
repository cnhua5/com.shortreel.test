package com.shortreel.drama.work.bxm;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.animation.LinearInterpolator;
import androidx.camera.core.RetryPolicy;
import com.adjust.sdk.Adjust;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.common.base.OOo0OOo0;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.lxj.xpopup.core.BasePopupView;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.activityManager.PageManager;
import com.shortreel.base.util.utils.activityManager.PageUtil;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.R$string;
import com.shortreel.drama.databinding.ReelactPageSplashBinding;
import com.shortreel.drama.work.CoreApplication;
import com.shortreel.drama.work.bxm.SplashShowActivity;
import com.shortreel.drama.work.cg.ConfigsAppModel;
import com.shortreel.drama.work.mainP.MainPageActivityM;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.common.n.mo;
import com.thinkup.expressad.foundation.on.o.om;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketException;
import java.util.AbstractMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import p112Oo0OOo0O.oOOoooOOoo;
import p166OoooOooo.oOooOoOooO;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;
import p220o0o0o0o0.AbstractC6413Oo0oOOo0oO;
import p220o0o0o0o0.C6410O0oooO0ooo;
import p220o0o0o0o0.O0OOoO0OOo;
import p220o0o0o0o0.OOOoOOOo;
import p228o0oOo0oO.AbstractC6434oOooooOooo;
import p311ooOO0ooOO0.O00ooO00oo;
import p311ooOO0ooOO0.oOoOoOoO;

/* loaded from: classes6.dex */
public class SplashShowActivity extends MCommonActivity {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ReelactPageSplashBinding f14453O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ValueAnimator f14454O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Runnable f14455O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public C6410O0oooO0ooo f14456O0OooO0Ooo;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f14459O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public Handler f14460O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public long f14461O0oOOO0oOO;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f14457O0o00O0o00 = false;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f14458O0o0OO0o0O = false;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f14462O0oOoO0oOo = 0;

    /* renamed from: com.shortreel.drama.work.bxm.SplashShowActivity$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends O00ooO00oo {
        public oOooOoOooO() {
        }

        @Override // p311ooOO0ooOO0.O00ooO00oo, p311ooOO0ooOO0.O0O0oO0O0o
        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public void mo12616O00ooO00oo(BasePopupView basePopupView) {
            super.mo12616O00ooO00oo(basePopupView);
            SplashShowActivity.this.report("vpnDialog", "show", null);
        }
    }

    /* renamed from: com.shortreel.drama.work.bxm.SplashShowActivity$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5491oOooooOooo implements OOOoOOOo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ String f14464oOooOoOooO;

        public C5491oOooooOooo(String str) {
            this.f14464oOooOoOooO = str;
        }

        @Override // p220o0o0o0o0.OOOoOOOo
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void mo12617O000oO000o(String str, String str2) {
            SplashShowActivity.this.report("onNoAdError", "");
            SplashShowActivity.this.m12607Oo0o0Oo0o0();
        }

        @Override // p220o0o0o0o0.OOOoOOOo
        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public void mo12618O00ooO00oo(C6410O0oooO0ooo c6410O0oooO0ooo, String str, String str2) {
            boolean zM12268oOooOoOooO = PageUtil.m12268oOooOoOooO(SplashShowActivity.this);
            BaseLog.m12271oOooooOooo("splash onAdLoaded pageExist = " + zM12268oOooOoOooO);
            SplashShowActivity.this.report(om.om, "onAdLoaded", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("pageExist", zM12268oOooOoOooO + "")}));
            if (!zM12268oOooOoOooO) {
                O0OOoO0OOo.m17119O0oOoO0oOo().m17124O0o0oO0o0o(c6410O0oooO0ooo, str);
                return;
            }
            com.shortreel.drama.work.dramaU.oOOoooOOoo.m12735O0oo0O0oo0(CoreApplication.get());
            SplashShowActivity.this.m12612OoOO0OoOO0();
            SplashShowActivity.this.f14456O0OooO0Ooo = c6410O0oooO0ooo;
            if (SplashShowActivity.this.f14457O0o00O0o00) {
                SplashShowActivity.this.f14459O0o0oO0o0o = 1;
            } else {
                SplashShowActivity.this.m12615OoOoOoOo(c6410O0oooO0ooo);
            }
        }

        @Override // p220o0o0o0o0.OOOoOOOo
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void mo12619oOOoooOOoo(String str, String str2) {
            SplashShowActivity.this.report("onAdLoadTimeout", "");
            SplashShowActivity.this.m12607Oo0o0Oo0o0();
        }

        @Override // p220o0o0o0o0.OOOoOOOo
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void mo12620oOoOoOoO(TUAdInfo tUAdInfo, String str, String str2, long j, long j2) throws JSONException {
            p264oOOOoOOO.oOooOoOooO.m18079oOooOoOooO(p264oOOOoOOO.oOooOoOooO.f18152O000oO000o);
            long jCurrentTimeMillis = System.currentTimeMillis() - SplashShowActivity.this.f14461O0oOOO0oOO;
            BaseLog.m12271oOooooOooo("splash onAdShow loadTime = " + j);
            SplashShowActivity.this.m12614OoOooOoOoo();
            AbstractC6413Oo0oOOo0oO.m17210O000oO000o(tUAdInfo);
            String strM17213oOooOoOooO = AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tUAdInfo, mo.nm.oo, this.f14464oOooOoOooO);
            ReelactPageSplashBinding unused = SplashShowActivity.this.f14453O0O0oO0O0o;
            SplashShowActivity.this.report("onAdShow", "ToponSplashAd", AbstractC5188Oo0OoOo0Oo.m10908O0oOoO0oOo("info", OOo0OOo0.m10720O000oO000o(strM17213oOooOoOooO), "session", str2, "allTime", jCurrentTimeMillis + "", "showTime", j2 + "", "loadTime", j + "", "fromMain", SplashShowActivity.this.f14458O0o0OO0o0O + ""));
        }

        @Override // p220o0o0o0o0.OOOoOOOo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo12621oOooOoOooO(TUAdInfo tUAdInfo, String str, String str2) {
            BaseLog.m12271oOooooOooo("out onAdDismiss");
            if (SplashShowActivity.this.f14457O0o00O0o00) {
                SplashShowActivity.this.f14459O0o0oO0o0o = 10;
            } else {
                SplashShowActivity.this.m12607Oo0o0Oo0o0();
            }
        }

        @Override // p220o0o0o0o0.OOOoOOOo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void mo12622oOooooOooo(TUAdInfo tUAdInfo, String str, String str2) {
            SplashShowActivity.this.f14459O0o0oO0o0o = 10;
            p264oOOOoOOO.oOooOoOooO.m18079oOooOoOooO(p264oOOOoOOO.oOooOoOooO.f18153O00ooO00oo);
            String strM17213oOooOoOooO = AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tUAdInfo, mo.nm.oo, str);
            SplashShowActivity.this.report("onAdClick", "ToponSplashAd", AbstractC5188Oo0OoOo0Oo.m10905O0o0oO0o0o("info", strM17213oOooOoOooO, "session", str2, "fromMain", SplashShowActivity.this.f14458O0o0OO0o0O + ""));
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static /* synthetic */ void m12591O0OooO0Ooo() {
        AdvertisingIdClient.Info advertisingIdInfo;
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(CoreApplication.get());
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException unused) {
            advertisingIdInfo = null;
        }
        String id = advertisingIdInfo != null ? advertisingIdInfo.getId() : null;
        BaseLog.m12271oOooooOooo(": aaid = " + id);
        if (!TextUtils.isEmpty(id)) {
            if (TextUtils.isEmpty(p123Oo0oOo0o.oOooOoOooO.m2800oOooooOooo())) {
                Adjust.addGlobalCallbackParameter("_tk_aaid", id);
            }
            p123Oo0oOo0o.oOooOoOooO.m2793Oo00oOo00o(CoreApplication.get(), OOo0OOo0.m10720O000oO000o(id));
        }
        if (!MmKvManager.m12201oOooooOooo("key_read_aaid")) {
            BaseLog.m12271oOooooOooo("aaid and  getConfig");
            AbstractC6434oOooooOooo.m17326O0oO0O0oO0();
        }
        MmKvManager.m12192O0o00O0o00("key_read_aaid", true);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final void m12606Oo0OoOo0Oo() {
        BaseLog.m12271oOooooOooo("aaid =  " + p123Oo0oOo0o.oOooOoOooO.m2800oOooooOooo());
        p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo().m2537oOooOoOooO(new Runnable() { // from class: o0o0̻o0o0ޭ̻.Oo0o0ƄOo0o0కƄ
            @Override // java.lang.Runnable
            public final void run() {
                SplashShowActivity.m12591O0OooO0Ooo();
            }
        });
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m12607Oo0o0Oo0o0() {
        com.shortreel.drama.work.dramaU.oOOoooOOoo.m12735O0oo0O0oo0(CoreApplication.get());
        m12612OoOO0OoOO0();
        if (this.f14458O0o0OO0o0O || isDestroyed() || isFinishing()) {
            finish();
        } else {
            startActivity(new Intent(this, (Class<?>) MainPageActivityM.class));
            finish();
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final /* synthetic */ void m12608Oo0oOOo0oO() {
        report("maxTimeFinish", "");
        m12607Oo0o0Oo0o0();
        BaseLog.m12271oOooooOooo(" closePageTask do");
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final void m12609OoO0OOoO0O() {
        Runnable runnable = new Runnable() { // from class: o0o0̻o0o0ޭ̻.OOoOŽOOoOࣗŽ
            @Override // java.lang.Runnable
            public final void run() {
                this.f17455oOOoooOOoo.m12608Oo0oOOo0oO();
            }
        };
        this.f14455O0Oo0O0Oo0 = runnable;
        this.f14460O0oO0O0oO0.postDelayed(runnable, 20000L);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final void m12610OoO0oOoO0o() throws SocketException {
        boolean zM12199oOoOoOoO = MmKvManager.m12199oOoOoOoO("key_first_open_app", true);
        ConfigsAppModel configsAppModelM17322O0OooO0Ooo = AbstractC6434oOooooOooo.m17322O0OooO0Ooo();
        if (zM12199oOoOoOoO) {
            MmKvManager.m12192O0o00O0o00("key_first_open_app", false);
            if (!configsAppModelM17322O0OooO0Ooo.firstOpenSplash) {
                BaseLog.m12271oOooooOooo("firstNoSplash");
                report("firstNoSplash", "");
                m12607Oo0o0Oo0o0();
                return;
            }
        }
        boolean zM2799oOooOoOooO = p123Oo0oOo0o.oOooOoOooO.m2799oOooOoOooO(this);
        report("vpn", "check", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("isVpnOn", zM2799oOooOoOooO + ""));
        if (configsAppModelM17322O0OooO0Ooo.checkVpn && zM2799oOooOoOooO) {
            m12614OoOooOoOoo();
            m12612OoOO0OoOO0();
            oOooOoOooO.C0068oOooOoOooO c0068oOooOoOooOM4188O0OOoO0OOo = new oOooOoOooO.C0068oOooOoOooO(this).m4188O0OOoO0OOo(new oOooOoOooO());
            Boolean bool = Boolean.FALSE;
            c0068oOooOoOooOM4188O0OOoO0OOo.m4185O000oO000o(bool).m4190oOOoooOOoo(bool).m4192oOooOoOooO(getString(R$string.reelact_warning), getString(R$string.reelact_vpn_warning), "", getString(R$string.reelact_ok), new oOoOoOoO() { // from class: o0o0̻o0o0ޭ̻.Oo0OOƂOo0OOஐƂ
                @Override // p311ooOO0ooOO0.oOoOoOoO
                public final void onConfirm() {
                    PageManager.INSTANCE.m12267oOooOoOooO().m12257O000oO000o();
                }
            }, null, true).m11988Ooo0oOoo0o();
            return;
        }
        String str = configsAppModelM17322O0OooO0Ooo.coldSplashAd;
        BaseLog.m12271oOooooOooo("loadSplashAd: code = " + str);
        if (TextUtils.isEmpty(str)) {
            report("splashCodeNull", "");
            m12607Oo0o0Oo0o0();
        } else {
            this.f14461O0oOOO0oOO = System.currentTimeMillis();
            O0OOoO0OOo.m17119O0oOoO0oOo().m17132OOoOOOoO(this, str, new C5491oOooooOooo(str));
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final /* synthetic */ void m12611OoO0OoO0(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f14454O0OOoO0OOo;
        if ((valueAnimator2 == null || valueAnimator2 == valueAnimator) && this.f14453O0O0oO0O0o != null && (valueAnimator.getAnimatedValue() instanceof Integer)) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            this.f14462O0oOoO0oOo = iIntValue;
            this.f14453O0O0oO0O0o.f14377oOooooOooo.setProgress(iIntValue);
            if (this.f14462O0oOoO0oOo < 590 || this.f14453O0O0oO0O0o.f14377oOooooOooo.getVisibility() != 0) {
                return;
            }
            ValueAnimator valueAnimator3 = this.f14454O0OOoO0OOo;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.f14454O0OOoO0OOo.removeAllUpdateListeners();
            }
            m12613OoOoOOoOoO();
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final void m12612OoOO0OoOO0() {
        Runnable runnable = this.f14455O0Oo0O0Oo0;
        if (runnable != null) {
            this.f14460O0oO0O0oO0.removeCallbacks(runnable);
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final void m12613OoOoOOoOoO() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 600);
        this.f14454O0OOoO0OOo = valueAnimatorOfInt;
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        this.f14454O0OOoO0OOo.setDuration(RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS);
        this.f14454O0OOoO0OOo.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o0o0̻o0o0ޭ̻.Oo00oƀOo00oરƀ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f17456oOOoooOOoo.m12611OoO0OoO0(valueAnimator);
            }
        });
        this.f14454O0OOoO0OOo.start();
        this.f14453O0O0oO0O0o.f14377oOooooOooo.setVisibility(0);
        this.f14453O0O0oO0O0o.f14374oOOoooOOoo.setVisibility(0);
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final void m12614OoOooOoOoo() {
        if (this.f14453O0O0oO0O0o == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f14454O0OOoO0OOo;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f14454O0OOoO0OOo.cancel();
            this.f14454O0OOoO0OOo.removeAllUpdateListeners();
            this.f14454O0OOoO0OOo = null;
        }
        this.f14453O0O0oO0O0o.f14377oOooooOooo.setVisibility(8);
        this.f14453O0O0oO0O0o.f14374oOOoooOOoo.setVisibility(8);
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final void m12615OoOoOoOo(C6410O0oooO0ooo c6410O0oooO0ooo) {
        if (c6410O0oooO0ooo == null || this.f14453O0O0oO0O0o == null) {
            runOnUiThread(new Runnable() { // from class: o0o0̻o0o0ޭ̻.Oo0OoƃOo0Oo෦ƃ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17457oOOoooOOoo.m12607Oo0o0Oo0o0();
                }
            });
        } else {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17146Ooo0OOoo0O(this, this.f14453O0O0oO0O0o.f14375oOoOoOoO, c6410O0oooO0ooo);
        }
    }

    @InterfaceC6379O0o0OO0o0O(sticky = true, threadMode = ThreadMode.MAIN)
    public void onConfigEvent(p228o0oOo0oO.oOoOoOoO oooooooo) throws SocketException {
        BaseLog.m12271oOooooOooo(" config back ");
        p212o0Ooo0Oo.oOoOoOoO.m16989oOoOoOoO().m17004O0ooO0oo(p228o0oOo0oO.oOoOoOoO.class);
        if (oooooooo.f17546oOooOoOooO) {
            m12610OoO0oOoO0o();
        } else {
            m12607Oo0o0Oo0o0();
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, SocketException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        BaseLog.m12271oOooooOooo("splash =  onCreate");
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
        ReelactPageSplashBinding reelactPageSplashBindingM12531oOoOoOoO = ReelactPageSplashBinding.m12531oOoOoOoO(getLayoutInflater());
        this.f14453O0O0oO0O0o = reelactPageSplashBindingM12531oOoOoOoO;
        setContentView(reelactPageSplashBindingM12531oOoOoOoO.getRoot());
        this.f14458O0o0OO0o0O = getIntent().getBooleanExtra("from_main", false);
        this.f14460O0oO0O0oO0 = new Handler(Looper.getMainLooper());
        m12613OoOoOOoOoO();
        m12606Oo0OoOo0Oo();
        m12609OoO0OOoO0O();
        if (AbstractC6434oOooooOooo.m17322O0OooO0Ooo().configHasComplete) {
            m12610OoO0oOoO0o();
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m12612OoOO0OoOO0();
        this.f14453O0O0oO0O0o = null;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f14457O0o00O0o00 = true;
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f14457O0o00O0o00 = false;
        int i = this.f14459O0o0oO0o0o;
        if (i != 1) {
            if (i != 10) {
                return;
            }
            m12607Oo0o0Oo0o0();
        } else {
            C6410O0oooO0ooo c6410O0oooO0ooo = this.f14456O0OooO0Ooo;
            if (c6410O0oooO0ooo == null) {
                m12607Oo0o0Oo0o0();
            } else {
                m12615OoOoOoOo(c6410O0oooO0ooo);
            }
        }
    }
}
