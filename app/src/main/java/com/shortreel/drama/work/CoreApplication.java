package com.shortreel.drama.work;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.multidex.MultiDexApplication;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.LogLevel;
import com.adjust.sdk.OnAdidReadListener;
import com.adjust.sdk.OnAttributionChangedListener;
import com.adjust.sdk.OnAttributionReadListener;
import com.google.common.base.OOo0OOo0;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import com.shortreel.base.util.utils.activityManager.MyPageLifecycle;
import com.shortreel.base.util.utils.activityManager.PageManager;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.work.CoreApplication;
import com.shortreel.drama.work.cg.YingyongStateEvent;
import com.thinkup.core.api.TUSDK;
import com.thinkup.expressad.foundation.on.o.om;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p112Oo0OOo0O.O000oO000o;
import p212o0Ooo0Oo.oOoOoOoO;
import p219o0o0o0o0.O0O0oO0O0o;
import p220o0o0o0o0.O0OOoO0OOo;
import p228o0oOo0oO.AbstractC6434oOooooOooo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;
import p253oOO00oOO00.AbstractC6509O0oOoO0oOo;

/* loaded from: classes6.dex */
public class CoreApplication extends MultiDexApplication implements LifecycleObserver {

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static CoreApplication f14431O0Oo0O0Oo0;

    /* renamed from: O000oŠO000o͗Š */
    public long f14432O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public boolean f14433O00ooO00oo = true;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long f14434O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public long f14435O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş */
    public boolean f14436oOOoooOOoo;

    /* renamed from: com.shortreel.drama.work.CoreApplication$oOooOęoOooOၑę */
    public class oOooOoOooO implements DefaultLifecycleObserver {
        public oOooOoOooO() {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onCreate(LifecycleOwner lifecycleOwner) {
            super.onCreate(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onPause(LifecycleOwner lifecycleOwner) {
            super.onPause(lifecycleOwner);
            CoreApplication.this.m12564O0o00O0o00();
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onResume(LifecycleOwner lifecycleOwner) {
            super.onResume(lifecycleOwner);
            CoreApplication.this.m12565O0o0OO0o0O();
        }
    }

    public static CoreApplication get() {
        return f14431O0Oo0O0Oo0;
    }

    public static String getCurrentProcessName() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            return (String) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null).invoke(null, null);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m12557oOooOoOooO(AdjustAttribution adjustAttribution) {
        if (adjustAttribution == null || adjustAttribution.toMap() == null) {
            return;
        }
        Map<String, String> map = adjustAttribution.toMap();
        AbstractC6434oOooooOooo.m17327O0oOOO0oOO(map);
        BaseLog.m12271oOooooOooo("onAttributionChanged = " + map);
        O000oO000o.m2522O0Oo0O0Oo0("Application", "", 0L, (long) ProcessTimeUtils.m12250oOooOoOooO(), "attribution", "change", map);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static /* synthetic */ void m12558oOooooOooo(String str) {
        BaseLog.m12271oOooooOooo("adjustId = " + str);
        if (TextUtils.isEmpty(p123Oo0oOo0o.oOooOoOooO.m2797oOOoooOOoo())) {
            Adjust.addGlobalCallbackParameter("_tk_adjustId", str);
        }
        p123Oo0oOo0o.oOooOoOooO.m2794Oo0OOOo0OO(str);
    }

    /* renamed from: O00ooťO00ooӂť */
    public final AdjustConfig m12559O00ooO00oo(String str, String str2) {
        AdjustConfig adjustConfig = new AdjustConfig(this, str, str2, true);
        adjustConfig.setLogLevel(LogLevel.WARN);
        adjustConfig.enableCostDataInAttribution();
        adjustConfig.enableSendingInBackground();
        adjustConfig.setOnAttributionChangedListener(new OnAttributionChangedListener() { // from class: Oooo̲Oooo߇̲.oOOooşoOOooವş
            @Override // com.adjust.sdk.OnAttributionChangedListener
            public final void onAttributionChanged(AdjustAttribution adjustAttribution) {
                CoreApplication.m12557oOooOoOooO(adjustAttribution);
            }
        });
        return adjustConfig;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final void m12560O0O0oO0O0o() {
        if (TextUtils.isEmpty("zux0xblazri8")) {
            return;
        }
        this.f14435O0OOoO0OOo = System.currentTimeMillis();
        AdjustConfig adjustConfigM12559O00ooO00oo = m12559O00ooO00oo("zux0xblazri8", AdjustConfig.ENVIRONMENT_PRODUCTION);
        HashMap mapM2780O0OooO0Ooo = p123Oo0oOo0o.oOooOoOooO.m2780O0OooO0Ooo(this);
        if (mapM2780O0OooO0Ooo != null && mapM2780O0OooO0Ooo.size() > 0) {
            for (Map.Entry entry : mapM2780O0OooO0Ooo.entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    Adjust.addGlobalCallbackParameter("_tk_" + ((String) entry.getKey()), (String) entry.getValue());
                }
            }
        }
        Adjust.initSdk(adjustConfigM12559O00ooO00oo);
        Adjust.getAttribution(new OnAttributionReadListener() { // from class: Oooo̲Oooo߇̲.oOoooĚoOoooюĚ
            @Override // com.adjust.sdk.OnAttributionReadListener
            public final void onAttributionRead(AdjustAttribution adjustAttribution) {
                this.f4787oOooOoOooO.m12563O0OooO0Ooo(adjustAttribution);
            }
        });
        Adjust.getAdid(new OnAdidReadListener() { // from class: Oooo̲Oooo߇̲.oOoOŞoOoO๓Ş
            @Override // com.adjust.sdk.OnAdidReadListener
            public final void onAdidRead(String str) {
                CoreApplication.m12558oOooooOooo(str);
            }
        });
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final void m12561O0OOoO0OOo() {
        ProcessLifecycleOwner.get().getLifecycle().addObserver(new oOooOoOooO());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final void m12562O0Oo0O0Oo0() {
        if (this.f14436oOOoooOOoo) {
            return;
        }
        this.f14436oOOoooOOoo = true;
        HashMap map = new HashMap();
        map.put("channel", "google");
        TUSDK.initCustomMap(map);
        TUSDK.setNetworkLogDebug(false);
        TUSDK.init(this, "h68469567379a7", "a4fc4ad041ae620f7021f8d6247d76bcf");
        TUSDK.start();
    }

    /* renamed from: O0OooūO0Oooېū */
    public final /* synthetic */ void m12563O0OooO0Ooo(AdjustAttribution adjustAttribution) {
        if (adjustAttribution == null || adjustAttribution.toMap() == null) {
            return;
        }
        Map<String, String> map = adjustAttribution.toMap();
        map.put("adjustCostTime", (System.currentTimeMillis() - this.f14435O0OOoO0OOo) + "");
        BaseLog.m12271oOooooOooo("getAttribution = " + map);
        AbstractC6434oOooooOooo.m17327O0oOOO0oOO(map);
        O000oO000o.m2522O0Oo0O0Oo0("Application", "", 0L, (long) ProcessTimeUtils.m12250oOooOoOooO(), "attribution", "current", map);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final void m12564O0o00O0o00() {
        String str = AbstractC6434oOooooOooo.m17322O0OooO0Ooo().hotSplashAd;
        PageManager.Companion companion = PageManager.INSTANCE;
        Activity activityM12259O0O0oO0O0o = companion.m12267oOooOoOooO().m12259O0O0oO0O0o();
        if (!TextUtils.isEmpty(str) && activityM12259O0O0oO0O0o != null && TextUtils.isEmpty(O0OOoO0OOo.m17119O0oOoO0oOo().f17387O00ooO00oo) && MmKvManager.m12201oOooooOooo("hasEnterDetail")) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17139OoO0oOoO0o(activityM12259O0O0oO0O0o, str);
        }
        this.f14434O0O0oO0O0o = System.currentTimeMillis();
        String strM12260O0OOoO0OOo = companion.m12267oOooOoOooO().m12260O0OOoO0OOo();
        oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new YingyongStateEvent(true));
        O000oO000o.m2521O0OOoO0OOo("Application", strM12260O0OOoO0OOo, 0L, ProcessTimeUtils.m12250oOooOoOooO(), "onBackground", "", SystemClock.elapsedRealtime() - this.f14432O000oO000o, null);
        O000oO000o.m2525O0o0OO0o0O("onBackground");
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final void m12565O0o0OO0o0O() {
        this.f14432O000oO000o = SystemClock.elapsedRealtime();
        oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new YingyongStateEvent(false));
        if (this.f14433O00ooO00oo) {
            this.f14433O00ooO00oo = false;
            return;
        }
        if (!TextUtils.isEmpty(O0OOoO0OOo.m17119O0oOoO0oOo().f17387O00ooO00oo)) {
            BaseLog.m12271oOooooOooo("ad is showing = " + O0OOoO0OOo.m17119O0oOoO0oOo().f17387O00ooO00oo);
            return;
        }
        long j = AbstractC6434oOooooOooo.m17322O0OooO0Ooo().splashIntervalTime * 1000;
        if (j <= 0) {
            j = 60000;
        }
        if (!TextUtils.isEmpty(AbstractC6434oOooooOooo.m17322O0OooO0Ooo().hotSplashAd) && System.currentTimeMillis() - this.f14434O0O0oO0O0o > j) {
            AbstractC6497oOooooOooo.m17938oOoOoOoO(PageManager.INSTANCE.m12267oOooOoOooO().m12259O0O0oO0O0o(), om.om, new Object[0]);
        }
        O000oO000o.m2522O0Oo0O0Oo0("Application", PageManager.INSTANCE.m12267oOooOoOooO().m12260O0OOoO0OOo(), 0L, ProcessTimeUtils.m12250oOooOoOooO(), "onForeground", "", null);
    }

    @Override // androidx.multidex.MultiDexApplication, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(O0O0oO0O0o.m17090oOooOoOooO(context));
    }

    public boolean isMainProcess() {
        String currentProcessName = getCurrentProcessName();
        if (OOo0OOo0.m10724oOooooOooo(currentProcessName)) {
            return true;
        }
        return getApplicationInfo().packageName.equals(currentProcessName);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f14431O0Oo0O0Oo0 = this;
        O0O0oO0O0o.m17081O0O0oO0O0o(this);
        String language = O0O0oO0O0o.m17088oOOoooOOoo(this).getLanguage();
        if (!language.equals("pt") && !language.equals(ScarConstants.IN_SIGNAL_KEY) && !language.equals("id")) {
            O0O0oO0O0o.m17085O0o00O0o00(Locale.ENGLISH);
        }
        MmKvManager.m12191O0OooO0Ooo(this);
        RetrofitManager.m12221oOOoooOOoo(this);
        ProcessTimeUtils.m12251oOooooOooo();
        if (isMainProcess()) {
            m12560O0O0oO0O0o();
            registerActivityLifecycleCallbacks(new MyPageLifecycle(this));
            m12561O0OOoO0OOo();
            if (MmKvManager.m12201oOooooOooo("key_read_aaid")) {
                AbstractC6434oOooooOooo.m17326O0oO0O0oO0();
            }
            m12562O0Oo0O0Oo0();
            AbstractC6509O0oOoO0oOo.m17994oOooooOooo(this);
        }
        O000oO000o.m2522O0Oo0O0Oo0("Application", "", 0L, ProcessTimeUtils.m12250oOooOoOooO(), "create", "", null);
    }
}
