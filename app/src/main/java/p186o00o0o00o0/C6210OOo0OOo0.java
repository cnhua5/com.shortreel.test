package p186o00o0o00o0;

import android.accounts.Account;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.airbnb.lottie.O0ooO0oo;
import com.bytedance.applog.IActiveCustomParamsCallback;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.IEventJsonObserver;
import com.bytedance.applog.IEventObserver;
import com.bytedance.applog.IExtraParams;
import com.bytedance.applog.IHeaderCustomTimelyCallback;
import com.bytedance.applog.IOaidObserver;
import com.bytedance.applog.IPresetEventObserver;
import com.bytedance.applog.IPullAbTestConfigCallback;
import com.bytedance.applog.ISessionObserver;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.Level;
import com.bytedance.applog.R;
import com.bytedance.applog.UriConfig;
import com.bytedance.applog.alink.IALinkListener;
import com.bytedance.applog.alink.util.LinkUtils;
import com.bytedance.applog.collector.Collector;
import com.bytedance.applog.event.EventBuilder;
import com.bytedance.applog.event.IEventHandler;
import com.bytedance.applog.exception.AppCrashType;
import com.bytedance.applog.exposure.ViewExposureManager;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.ILogProcessor;
import com.bytedance.applog.log.LogProcessorHolder;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.network.INetworkClient;
import com.bytedance.applog.oneid.IDBindCallback;
import com.bytedance.applog.profile.UserProfileCallback;
import com.bytedance.applog.simulate.SimulateLaunchActivity;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import com.bytedance.bdtracker.C2763oOooooOooo;
import com.bytedance.bdtracker.j;
import com.bytedance.bdtracker.p;
import com.thinkup.expressad.videocommon.oo.m;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż */
/* loaded from: classes3.dex */
public final class C6210OOo0OOo0 implements IAppLogInstance {

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public static final List f16537Ooo0oOoo0o = new CopyOnWriteArrayList();

    /* renamed from: OooOoƛOooOo߰ƛ */
    public static final AtomicInteger f16538OooOoOooOo = new AtomicInteger(0);

    /* renamed from: O0OooūO0Oooېū */
    public final C6318oooO0oooO0 f16544O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final C6302oo0o0oo0o0 f16545O0o00O0o00;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public volatile C6322oooooooo f16549O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public volatile OO00OOO00O f16550O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public volatile C2763oOooooOooo f16551O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ */
    public volatile ViewExposureManager f16552O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ */
    public volatile OO0o0OO0o0 f16553O0ooO0oo;

    /* renamed from: OOOoźOOOoօź */
    public volatile INetworkClient f16554OOOoOOOo;

    /* renamed from: OOoOŽOOoOࣗŽ */
    public volatile IHeaderCustomTimelyCallback f16556OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ */
    public volatile AbstractC6224Oo0o0Oo0o0 f16557Oo00oOo00o;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public o00O0o00O0 f16559Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public IALinkListener f16560Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public IActiveCustomParamsCallback f16561Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public final IAppLogLogger f16562OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public IEventHandler f16563OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ */
    public volatile C6315ooOooooOoo f16564OoO0OoO0;

    /* renamed from: oOooOęoOooOၑę */
    public final ConcurrentHashMap f16573oOooOoOooO = new ConcurrentHashMap();

    /* renamed from: oOoooĚoOoooюĚ */
    public final C6248o0O0oo0O0o f16574oOooooOooo = new C6248o0O0oo0O0o();

    /* renamed from: oOoOŞoOoO๓Ş */
    public final C6245o00o0o00o0 f16572oOoOoOoO = new C6245o00o0o00o0();

    /* renamed from: oOOooşoOOooವş */
    public final C6204OO0OOO0O f16571oOOoooOOoo = new C6204OO0OOO0O();

    /* renamed from: O000oŠO000o͗Š */
    public final C6306ooO00ooO00 f16539O000oO000o = new C6306ooO00ooO00();

    /* renamed from: O00ooťO00ooӂť */
    public final Set f16540O00ooO00oo = new HashSet();

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final Set f16541O0O0oO0O0o = new HashSet();

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final Set f16542O0OOoO0OOo = new HashSet();

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final Map f16543O0Oo0O0Oo0 = new ConcurrentHashMap();

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public int f16546O0o0OO0o0O = 0;

    /* renamed from: O0o0oůO0o0oͻů */
    public String f16547O0o0oO0o0o = "";

    /* renamed from: O0oO0űO0oO0ƙű */
    public volatile Application f16548O0oO0O0oO0 = null;

    /* renamed from: OOo0ŻOOo0૭Ż */
    public volatile boolean f16555OOo0OOo0 = false;

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public volatile boolean f16558Oo0OOOo0OO = false;

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public volatile boolean f16565OoOO0OoOO0 = true;

    /* renamed from: OoOoƒOoOoतƒ */
    public long f16568OoOoOoOo = 0;

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public volatile boolean f16566OoOoOOoOoO = false;

    /* renamed from: OoOooƔOoOooғƔ */
    public final OOO0OOO0 f16567OoOooOoOoo = new OOO0OOO0();

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public final OOO0OOO0 f16569Ooo00Ooo00 = new OOO0OOO0();

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public final Object f16570Ooo0OOoo0O = new Object();

    /* renamed from: o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż$oOOooşoOOooವş */
    public class oOOoooOOoo implements EventBus.DataFetcher {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ boolean f16575oOooOoOooO;

        public oOOoooOOoo(boolean z) {
            this.f16575oOooOoOooO = z;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put(m.ooo, C6210OOo0OOo0.this.f16547O0o0oO0o0o);
                jSONObject2.put("隐私模式开关", this.f16575oOooOoOooO);
                jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.nno, jSONObject2);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements EventBus.DataFetcher {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ boolean f16577oOooOoOooO;

        public oOoOoOoO(boolean z) {
            this.f16577oOooOoOooO = z;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put(m.ooo, C6210OOo0OOo0.this.f16547O0o0oO0o0o);
                jSONObject2.put("剪切板开关", this.f16577oOooOoOooO);
                jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.nno, jSONObject2);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż$oOooOęoOooOၑę */
    public class C6211oOooOoOooO implements EventBus.DataFetcher {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ boolean f16579oOooOoOooO;

        public C6211oOooOoOooO(boolean z) {
            this.f16579oOooOoOooO = z;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put(m.ooo, C6210OOo0OOo0.this.f16547O0o0oO0o0o);
                jSONObject2.put("接口加密开关", this.f16579oOooOoOooO);
                jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.nno, jSONObject2);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż$oOoooĚoOoooюĚ */
    public class C6212oOooooOooo implements EventBus.DataFetcher {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ boolean f16581oOooOoOooO;

        public C6212oOooooOooo(boolean z) {
            this.f16581oOooOoOooO = z;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put(m.ooo, C6210OOo0OOo0.this.f16547O0o0oO0o0o);
                jSONObject2.put("禁止采集详细信息开关", this.f16581oOooOoOooO);
                jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.nno, jSONObject2);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public C6210OOo0OOo0() {
        f16538OooOoOooOo.incrementAndGet();
        this.f16562OoO0OOoO0O = new LoggerImpl();
        this.f16544O0OooO0Ooo = new C6318oooO0oooO0(this);
        this.f16545O0o00O0o00 = new C6302oo0o0oo0o0(this);
        f16537Ooo0oOoo0o.add(this);
    }

    /* renamed from: O000oŠO000o͗Š */
    public boolean m16468O000oO000o() {
        return this.f16566OoOoOOoOoO;
    }

    /* renamed from: O00ooťO00ooӂť */
    public final boolean m16469O00ooO00oo(String str) {
        return AbstractC6307ooO0OooO0O.m16651O0oOOO0oOO(this.f16551O0oo0O0oo0, "Call " + str + " before please initialize first");
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final void m16470O0O0oO0O0o() {
        OOO0OOO0 ooo0ooo0 = this.f16567OoOooOoOoo;
        if (ooo0ooo0.f16530oOooooOooo && !AbstractC6307ooO0OooO0O.m16655O0ooO0oo((String) ooo0ooo0.f16529oOooOoOooO, this.f16549O0oOOO0oOO.m16697O0o00O0o00())) {
            this.f16550O0oOoO0oOo.m16432OoO0OOoO0O((String) this.f16567OoOooOoOoo.f16529oOooOoOooO);
            IAppLogLogger iAppLogLogger = this.f16562OoO0OOoO0O;
            StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("postSetUuidAfterDm uuid -> ");
            sbM16348oOooooOooo.append((String) this.f16567OoOooOoOoo.f16529oOooOoOooO);
            iAppLogLogger.debug(sbM16348oOooooOooo.toString(), new Object[0]);
            this.f16550O0oOoO0oOo.m16434OoO0OoO0("");
        }
        OOO0OOO0 ooo0ooo02 = this.f16569Ooo00Ooo00;
        if (!ooo0ooo02.f16530oOooooOooo || AbstractC6307ooO0OooO0O.m16655O0ooO0oo((String) ooo0ooo02.f16529oOooOoOooO, this.f16549O0oOOO0oOO.m16698O0o0OO0o0O())) {
            return;
        }
        this.f16550O0oOoO0oOo.m16438OoOoOoOo((String) this.f16569Ooo00Ooo00.f16529oOooOoOooO);
        IAppLogLogger iAppLogLogger2 = this.f16562OoO0OOoO0O;
        StringBuilder sbM16348oOooooOooo2 = O0O0oO0O0o.m16348oOooooOooo("postSetUuidAfterDm uuid -> ");
        sbM16348oOooooOooo2.append((String) this.f16569Ooo00Ooo00.f16529oOooOoOooO);
        iAppLogLogger2.debug(sbM16348oOooooOooo2.toString(), new Object[0]);
        this.f16550O0oOoO0oOo.m16434OoO0OoO0("");
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final void m16471O0OOoO0OOo(String str) {
        InitConfig initConfig = getInitConfig();
        if (initConfig == null || initConfig.getProcess() != 2) {
            this.f16562OoO0OOoO0O.warn("call removeHeaderInfo process unknown.", new Object[0]);
            return;
        }
        Intent intent = new Intent(this.f16548O0oO0O0oO0, (Class<?>) Collector.class);
        intent.putExtra("K_APP_ID", this.f16547O0o0oO0o0o);
        intent.putExtra("K_CUSTOM_HEADER_KEY", str);
        intent.putExtra("K_REMOVE_CUSTOM_HEADER", true);
        this.f16548O0oO0O0oO0.sendBroadcast(intent);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void activateALink(Uri uri) {
        if (m16469O00ooO00oo("activateALink")) {
            return;
        }
        j jVar = this.f16551O0oo0O0oo0.f8316OoOO0OoOO0;
        jVar.m6928oOoOoOoO();
        if (uri != null) {
            jVar.f8211O0o00O0o00 = uri.toString();
        }
        jVar.m6930oOooooOooo().debug(3, "Activate deep link with url: {}...", jVar.f8211O0o00O0o00);
        jVar.m6929oOooOoOooO();
        O0ooO0oo.m6003oOooOoOooO(p.f8329oOooOoOooO.m6977oOooOoOooO(LinkUtils.INSTANCE.getParamFromLink(uri), AbstractC6266o0ooo0oo.class));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public synchronized void addDataObserver(IDataObserver iDataObserver) {
        try {
            if (this.f16559Oo0OoOo0Oo == null) {
                this.f16559Oo0OoOo0Oo = new o00O0o00O0();
            }
            this.f16559Oo0OoOo0Oo.m16515oOooOoOooO(iDataObserver);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void addEventJsonObserver(IEventJsonObserver iEventJsonObserver) {
        this.f16572oOoOoOoO.m16528oOooOoOooO(iEventJsonObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void addEventObserver(IEventObserver iEventObserver) {
        this.f16572oOoOoOoO.m16529oOooooOooo(iEventObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String addNetCommonParams(Context context, String str, boolean z, Level level) {
        return this.f16544O0OooO0Ooo.m16683oOooooOooo(this.f16550O0oOoO0oOo != null ? this.f16550O0oOoO0oOo.m16427Oo00oOo00o() : null, str, z, level);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void addSessionHook(ISessionObserver iSessionObserver) {
        this.f16574oOooooOooo.m16538oOooOoOooO(iSessionObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void bind(Map map, IDBindCallback iDBindCallback) {
        if (m16469O00ooO00oo("bind")) {
            return;
        }
        C2763oOooooOooo c2763oOooooOooo = this.f16551O0oo0O0oo0;
        if (map == null) {
            c2763oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.warn("BindID identities is null", new Object[0]);
        } else {
            c2763oOooooOooo.f8321Ooo0OOoo0O.m6931oOooOoOooO(map, iDBindCallback);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void clearAbTestConfigsCache() {
        if (this.f16550O0oOoO0oOo != null) {
            this.f16550O0oOoO0oOo.m16446oOoOoOoO();
        } else {
            new C6259o0o0o0o0().initCause(new AssertionError("Please initialize first")).printStackTrace();
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void clearDb() {
        if (this.f16551O0oo0O0oo0 == null) {
            new C6259o0o0o0o0().initCause(new AssertionError("clearDb before init")).printStackTrace();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f16562OoO0OOoO0O.debug("Start to clear db data...", new Object[0]);
        this.f16551O0oo0O0oo0.m6961O0oOOO0oOO().m16383O0OOoO0OOo();
        this.f16562OoO0OOoO0O.debug("Db data cleared", new Object[0]);
        AbstractC6279oOO0oOO0.m16586oOooooOooo(getMonitor(), "api_usage", "clearDb", jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void flush() {
        if (m16469O00ooO00oo("flush")) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f16551O0oo0O0oo0.m6954O0OOoO0OOo(null, true);
        AbstractC6279oOO0oOO0.m16586oOooooOooo(getMonitor(), "api_usage", "flush", jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public IALinkListener getALinkListener() {
        return this.f16560Oo0o0Oo0o0;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public Object getAbConfig(String str, Object obj) {
        if (m16472oOOoooOOoo("getAbConfig")) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        OO00OOO00O oo00ooo00o = this.f16550O0oOoO0oOo;
        JSONObject jSONObjectOptJSONObject = oo00ooo00o.f16466oOoOoOoO.m16708oOooooOooo().optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("vid");
            Object objOpt = jSONObjectOptJSONObject.opt("val");
            oo00ooo00o.m16445oOOoooOOoo(strOptString);
            InitConfig initConfig = oo00ooo00o.f16460O0Oo0O0Oo0.getInitConfig();
            if (initConfig != null) {
                if (initConfig.isAbTestExposureEventRepeatEnabled()) {
                    oo00ooo00o.m16426OOo0OOo0(strOptString);
                } else if (!oo00ooo00o.f16464O0o0oO0o0o.contains(strOptString)) {
                    oo00ooo00o.f16464O0o0oO0o0o.add(strOptString);
                    oo00ooo00o.m16426OOo0OOo0(strOptString);
                }
            }
            Object obj2 = objOpt != null ? objOpt : null;
            if (obj2 != null) {
                obj = obj2;
            }
        }
        AbstractC6279oOO0oOO0.m16586oOooooOooo(getMonitor(), "api_usage", "getAbConfig", jElapsedRealtime);
        return obj;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getAbSdkVersion() {
        return m16472oOOoooOOoo("getAbSdkVersion") ? "" : this.f16550O0oOoO0oOo.m16416O0o00O0o00();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public IActiveCustomParamsCallback getActiveCustomParams() {
        return this.f16561Oo0oOOo0oO;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getAid() {
        return this.f16547O0o0oO0o0o;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public JSONObject getAllAbTestConfigs() {
        return this.f16551O0oo0O0oo0 == null ? new JSONObject() : this.f16551O0oo0O0oo0.f8293O0OOoO0OOo.m16708oOooooOooo();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public InterfaceC6235OooOoOooOo getAppContext() {
        return null;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getAppId() {
        return this.f16547O0o0oO0o0o;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getClientUdid() {
        return m16472oOOoooOOoo("getClientUdid") ? "" : this.f16550O0oOoO0oOo.f16465oOOoooOOoo.optString("clientudid", "");
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public Context getContext() {
        return this.f16548O0oO0O0oO0;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getDeepLinkUrl() {
        if (this.f16551O0oo0O0oo0 != null) {
            return this.f16551O0oo0O0oo0.f8316OoOO0OoOO0.f8211O0o00O0o00;
        }
        return null;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getDid() {
        if (m16472oOOoooOOoo("getDid")) {
            return "";
        }
        String strM16422O0oo0O0oo0 = this.f16550O0oOoO0oOo.m16422O0oo0O0oo0();
        return !TextUtils.isEmpty(strM16422O0oo0O0oo0) ? strM16422O0oo0O0oo0 : this.f16550O0oOoO0oOo.f16465oOOoooOOoo.optString("device_id", "");
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean getEncryptAndCompress() {
        return this.f16565OoOO0OoOO0;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public AbstractC6224Oo0o0Oo0o0 getEventFilterByClient() {
        return this.f16557Oo00oOo00o;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public IEventHandler getEventHandler() {
        return this.f16563OoO0oOoO0o;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getExternalAbVersion() {
        if (m16472oOOoooOOoo("setExternalAbVersion")) {
            return null;
        }
        return this.f16549O0oOOO0oOO.m16694O0OOoO0OOo();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public JSONObject getHeader() {
        if (m16472oOOoooOOoo("getHeader")) {
            return null;
        }
        return this.f16550O0oOoO0oOo.m16427Oo00oOo00o();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public IHeaderCustomTimelyCallback getHeaderCustomCallback() {
        return this.f16556OOoOOOoO;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public Object getHeaderValue(String str, Object obj, Class cls) {
        if (m16472oOOoooOOoo("getHeaderValue")) {
            return null;
        }
        return this.f16550O0oOoO0oOo.m16447oOooOoOooO(str, obj, cls);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getIid() {
        return m16472oOOoooOOoo("getIid") ? "" : this.f16550O0oOoO0oOo.m16429Oo0OoOo0Oo();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public InitConfig getInitConfig() {
        if (this.f16549O0oOOO0oOO != null) {
            return this.f16549O0oOOO0oOO.f16918oOoOoOoO;
        }
        return null;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public int getLaunchFrom() {
        return this.f16546O0o0OO0o0O;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public InterfaceC6260o0oO0o0oO0 getMonitor() {
        if (m16469O00ooO00oo("getMonitor")) {
            return null;
        }
        return this.f16551O0oo0O0oo0.f8305OOOoOOOo;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public INetworkClient getNetClient() {
        if (this.f16554OOOoOOOo != null) {
            return this.f16554OOOoOOOo;
        }
        if (getInitConfig() != null && getInitConfig().getNetworkClient() != null) {
            return getInitConfig().getNetworkClient();
        }
        synchronized (this) {
            try {
                if (this.f16554OOOoOOOo == null) {
                    this.f16554OOOoOOOo = new C6237OoooOOoooO(this.f16545O0o00O0o00);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f16554OOOoOOOo;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getOpenUdid() {
        return m16472oOOoooOOoo("getOpenUdid") ? "" : this.f16550O0oOoO0oOo.m16431Oo0oOOo0oO();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public Map getRequestHeader() {
        if (this.f16549O0oOOO0oOO == null) {
            return Collections.EMPTY_MAP;
        }
        String string = this.f16549O0oOOO0oOO.f16903O00ooO00oo.getString("device_token", "");
        HashMap map = new HashMap();
        map.put("x-tt-dt", string != null ? string : "");
        return map;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getSdkVersion() {
        return "6.17.4";
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getSessionId() {
        return this.f16551O0oo0O0oo0 != null ? this.f16551O0oo0O0oo0.m6963O0oo0O0oo0() : "";
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getSsid() {
        return m16472oOOoooOOoo("getSsid") ? "" : this.f16550O0oOoO0oOo.m16435OoOO0OoOO0();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void getSsidGroup(Map map) {
        String did = getDid();
        if (!TextUtils.isEmpty(did)) {
            map.put("device_id", did);
        }
        String iid = getIid();
        if (!TextUtils.isEmpty(iid)) {
            map.put("install_id", iid);
        }
        String openUdid = getOpenUdid();
        if (!TextUtils.isEmpty(openUdid)) {
            map.put("openudid", openUdid);
        }
        String clientUdid = getClientUdid();
        if (TextUtils.isEmpty(clientUdid)) {
            return;
        }
        map.put("clientudid", clientUdid);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getUdid() {
        return m16472oOOoooOOoo("getUdid") ? "" : this.f16550O0oOoO0oOo.m16436OoOoOOoOoO();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public UriConfig getUriRuntime() {
        if (m16469O00ooO00oo("getUriRuntime")) {
            return null;
        }
        return this.f16551O0oo0O0oo0.m6964O0oooO0ooo();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getUserID() {
        if (m16469O00ooO00oo("getUserID")) {
            return null;
        }
        return String.valueOf(this.f16551O0oo0O0oo0.f8302O0oo0O0oo0.f8279oOooOoOooO);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getUserUniqueID() {
        return m16472oOOoooOOoo("getUserUniqueID") ? "" : this.f16550O0oOoO0oOo.m16437OoOooOoOoo();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public ViewExposureManager getViewExposureManager() {
        return this.f16552O0oooO0ooo;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public JSONObject getViewProperties(View view) {
        if (view != null) {
            return (JSONObject) this.f16573oOooOoOooO.get(AbstractC6307ooO0OooO0O.m16661Oo0OoOo0Oo(view));
        }
        return null;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean hasStarted() {
        return this.f16555OOo0OOo0;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void ignoreAutoTrackClick(View view) {
        if (view == null) {
            return;
        }
        this.f16541O0O0oO0O0o.add(AbstractC6307ooO0OooO0O.m16661Oo0OoOo0Oo(view));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void ignoreAutoTrackClickByViewType(Class... clsArr) {
        if (clsArr == null) {
            return;
        }
        this.f16542O0OOoO0OOo.addAll(Arrays.asList(clsArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.applog.IAppLogInstance
    public void ignoreAutoTrackPage(Class... clsArr) {
        if (clsArr == null) {
            return;
        }
        for (Class cls : clsArr) {
            if (cls != null) {
                Iterator it = O00ooO00oo.f16402oOoOoOoO.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Class) it.next()).isAssignableFrom(cls)) {
                            break;
                        }
                    } else {
                        Iterator it2 = O00ooO00oo.f16401oOOoooOOoo.iterator();
                        while (it2.hasNext()) {
                            if (((Class) it2.next()).isAssignableFrom(cls)) {
                            }
                        }
                        this.f16562OoO0OOoO0O.warn("{} is not a page class", cls);
                    }
                }
                String canonicalName = cls.getCanonicalName();
                if (!TextUtils.isEmpty(canonicalName)) {
                    this.f16540O00ooO00oo.add(Integer.valueOf(canonicalName.hashCode()));
                }
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void init(Context context, InitConfig initConfig) {
        String str;
        ILogProcessor c6253o0Oo0o0Oo0;
        String str2;
        String str3;
        synchronized (C6210OOo0OOo0.class) {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String aid = initConfig.getAid();
                if (AbstractC6307ooO0OooO0O.m16670OoOoOoOo(aid)) {
                    Log.e("AppLog", "Init failed. App id must not be empty!");
                    return;
                }
                if (AbstractC6307ooO0OooO0O.m16670OoOoOoOo(initConfig.getChannel())) {
                    str2 = "AppLog";
                    str3 = "Channel must not be empty!";
                } else {
                    if (!O0OOoO0OOo.m16355O0OOoO0OOo(aid)) {
                        this.f16562OoO0OOoO0O.setAppId(aid);
                        this.f16547O0o0oO0o0o = aid;
                        this.f16548O0oO0O0oO0 = (Application) context.getApplicationContext();
                        if (initConfig.isLogEnable()) {
                            if (initConfig.getLogger() != null) {
                                str = this.f16547O0o0oO0o0o;
                                c6253o0Oo0o0Oo0 = new C6258o0o0Oo0o0O(initConfig.getLogger());
                            } else {
                                str = this.f16547O0o0oO0o0o;
                                c6253o0Oo0o0Oo0 = new C6253o0Oo0o0Oo0(this);
                            }
                            LogProcessorHolder.setProcessor(str, c6253o0Oo0o0Oo0);
                        }
                        this.f16562OoO0OOoO0O.info("AppLog init begin...", new Object[0]);
                        if (!initConfig.isMonitorEnabled() && !C6272oO0OooO0Oo.m16573oOooOoOooO(initConfig)) {
                            initConfig.getUriConfig();
                        }
                        initMetaSec(context);
                        if (TextUtils.isEmpty(initConfig.getSpName())) {
                            initConfig.setSpName(O0OOoO0OOo.m16358oOooOoOooO(this, "applog_stats"));
                        }
                        synchronized (this.f16570Ooo0OOoo0O) {
                            this.f16549O0oOOO0oOO = new C6322oooooooo(this, this.f16548O0oO0O0oO0, initConfig);
                            this.f16550O0oOoO0oOo = new OO00OOO00O(this, this.f16548O0oO0O0oO0, this.f16549O0oOOO0oOO);
                            m16470O0O0oO0O0o();
                            this.f16551O0oo0O0oo0 = new C2763oOooooOooo(this, this.f16549O0oOOO0oOO, this.f16550O0oOoO0oOo, this.f16539O000oO000o);
                        }
                        if (!LogUtils.isDisabled()) {
                            LogUtils.sendJsonFetcher("init_begin", new OoOO0OoOO0(this, initConfig));
                        }
                        this.f16553O0ooO0oo = OO0o0OO0o0.m16462oOOoooOOoo(this.f16548O0oO0O0oO0);
                        this.f16552O0oooO0ooo = new ViewExposureManager(this);
                        if (AppCrashType.hasJavaCrashType(initConfig.getTrackCrashType()) || initConfig.isMonitorEnabled()) {
                            C6264o0ooOo0ooO.m16557oOooOoOooO();
                        }
                        this.f16546O0o0OO0o0O = 1;
                        this.f16555OOo0OOo0 = initConfig.autoStart();
                        LogUtils.sendString("init_end", this.f16547O0o0oO0o0o);
                        this.f16562OoO0OOoO0O.info("AppLog init end", new Object[0]);
                        if (AbstractC6307ooO0OooO0O.m16655O0ooO0oo(SimulateLaunchActivity.entryAppId, this.f16547O0o0oO0o0o)) {
                            O00oO00o.m16346oOooOoOooO(this);
                        }
                        this.f16549O0oOOO0oOO.m16704O0ooO0oo();
                        AbstractC6279oOO0oOO0.m16586oOooooOooo(getMonitor(), "sdk_init", null, jElapsedRealtime);
                        this.f16551O0oo0O0oo0.m6970Oo0OOOo0OO();
                        return;
                    }
                    str2 = "AppLog";
                    str3 = "The app id: " + aid + " has initialized already";
                }
                Log.e(str2, str3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void initH5Bridge(View view, String str) {
        Class clsM16659Oo00oOo00o = AbstractC6307ooO0OooO0O.m16659Oo00oOo00o("com.bytedance.applog.tracker.WebViewUtil");
        if (clsM16659Oo00oOo00o == null) {
            this.f16562OoO0OOoO0O.warn("No WebViewUtil class, and will not initialize h5 bridge", new Object[0]);
            return;
        }
        try {
            Method declaredMethod = clsM16659Oo00oOo00o.getDeclaredMethod("injectWebViewBridges", View.class, String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, view, str);
        } catch (Throwable th) {
            this.f16562OoO0OOoO0O.error("Initialize h5 bridge failed", th, new Object[0]);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void initMetaSec(Context context) {
        if (getInitConfig() == null || getInitConfig().isMetaSecEnabled()) {
            Class clsM16659Oo00oOo00o = AbstractC6307ooO0OooO0O.m16659Oo00oOo00o("com.bytedance.applog.metasec.AppLogSecHelper");
            if (clsM16659Oo00oOo00o == null) {
                this.f16562OoO0OOoO0O.debug("No AppLogSecHelper class, and will not init", new Object[0]);
                return;
            }
            try {
                Method declaredMethod = clsM16659Oo00oOo00o.getDeclaredMethod("init", IAppLogInstance.class, Context.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, this, context);
            } catch (Throwable th) {
                this.f16562OoO0OOoO0O.error("Initialize AppLogSecHelper failed", th, new Object[0]);
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void initWebViewBridge(View view, String str) {
        Class clsM16659Oo00oOo00o = AbstractC6307ooO0OooO0O.m16659Oo00oOo00o("com.bytedance.applog.tracker.WebViewUtil");
        if (clsM16659Oo00oOo00o != null) {
            try {
                clsM16659Oo00oOo00o.getMethod("injectWebViewBridges", View.class, String.class).invoke(null, view, str);
            } catch (Throwable th) {
                this.f16562OoO0OOoO0O.error("Init webview bridge failed", th, new Object[0]);
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isAutoTrackClickIgnored(View view) {
        if (view == null) {
            return false;
        }
        if (this.f16541O0O0oO0O0o.contains(AbstractC6307ooO0OooO0O.m16661Oo0OoOo0Oo(view))) {
            return true;
        }
        Iterator it = this.f16542O0OOoO0OOo.iterator();
        while (it.hasNext()) {
            if (((Class) it.next()).isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isAutoTrackPageIgnored(Class cls) {
        if (cls == null) {
            return false;
        }
        String canonicalName = cls.getCanonicalName();
        if (TextUtils.isEmpty(canonicalName)) {
            return false;
        }
        return this.f16540O00ooO00oo.contains(Integer.valueOf(canonicalName.hashCode()));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isBavEnabled() {
        return this.f16551O0oo0O0oo0 != null && this.f16551O0oo0O0oo0.m6969Oo00oOo00o();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isH5BridgeEnable() {
        return getInitConfig() != null && getInitConfig().isH5BridgeEnable();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isH5CollectEnable() {
        return getInitConfig() != null && getInitConfig().isH5CollectEnable();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isNewUser() {
        if (m16472oOOoooOOoo("isNewUser")) {
            return false;
        }
        return this.f16550O0oOoO0oOo.f16456O000oO000o;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isPrivacyMode() {
        return this.f16558Oo0OOOo0OO;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean manualActivate() {
        if (m16469O00ooO00oo("manualActivate")) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zM6956O0OooO0Ooo = this.f16551O0oo0O0oo0.m6956O0OooO0Ooo(false);
        AbstractC6279oOO0oOO0.m16586oOooooOooo(getMonitor(), "api_usage", "manualActivate", jElapsedRealtime);
        return zM6956O0OooO0Ooo;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public EventBuilder newEvent(String str) {
        return new EventBuilder(this).setEvent(str);
    }

    /* renamed from: oOOooşoOOooವş */
    public final boolean m16472oOOoooOOoo(String str) {
        return AbstractC6307ooO0OooO0O.m16651O0oOOO0oOO(this.f16550O0oOoO0oOo, "Call " + str + " before please initialize first");
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final void m16473oOoOoOoO(String str, Object obj) {
        InitConfig initConfig = getInitConfig();
        if (initConfig == null || initConfig.getProcess() != 2) {
            this.f16562OoO0OOoO0O.warn("call setHeaderInfo process unknown.", new Object[0]);
            return;
        }
        if (!(obj instanceof String)) {
            this.f16562OoO0OOoO0O.warn("call setHeaderInfo in other process, not support value type, key: {}, value: {}.", str, obj);
            return;
        }
        Intent intent = new Intent(this.f16548O0oO0O0oO0, (Class<?>) Collector.class);
        intent.putExtra("K_APP_ID", this.f16547O0o0oO0o0o);
        intent.putExtra("K_CUSTOM_HEADER_KEY", str);
        intent.putExtra("K_CUSTOM_HEADER_VALUE", (String) obj);
        intent.putExtra("K_ADD_CUSTOM_HEADER", true);
        this.f16548O0oO0O0oO0.sendBroadcast(intent);
    }

    /* renamed from: oOooOęoOooOၑę */
    public C6204OO0OOO0O m16474oOooOoOooO() {
        return this.f16571oOOoooOOoo;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final void m16475oOooooOooo(Object obj, JSONObject jSONObject) {
        boolean z;
        if (this.f16553O0ooO0oo == null || obj == null) {
            return;
        }
        C2762oOooOoOooO c2762oOooOoOooO = new C2762oOooOoOooO("bav2b_page", true);
        JSONObject jSONObject2 = new JSONObject();
        String name = obj.getClass().getName();
        Iterator it = O00ooO00oo.f16401oOOoooOOoo.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((Class) it.next()).isInstance(obj)) {
                Activity activity = null;
                try {
                    activity = (Activity) obj.getClass().getMethod("getActivity", null).invoke(obj, null);
                } catch (Throwable unused) {
                }
                if (activity != null) {
                    name = activity.getClass().getName() + ":" + name;
                }
                z = true;
            }
        }
        try {
            jSONObject2.put("page_key", name);
            jSONObject2.put("is_fragment", z);
            jSONObject2.put("duration", 1000L);
            jSONObject2.put("page_title", O00ooO00oo.m16345oOooooOooo(obj));
            jSONObject2.put("page_path", O00ooO00oo.m16344oOooOoOooO(obj));
            jSONObject2.put("is_custom", true);
            AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(jSONObject, jSONObject2);
        } catch (Throwable unused2) {
        }
        c2762oOooOoOooO.f16489O0ooO0oo = jSONObject2;
        receive(c2762oOooOoOooO);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onActivityPause() {
        if (this.f16553O0ooO0oo != null) {
            this.f16553O0ooO0oo.onActivityPaused(null);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onActivityResumed(Activity activity, int i) {
        if (this.f16553O0ooO0oo != null) {
            this.f16553O0ooO0oo.m16466O000oO000o(activity, i);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onEventV3(String str, Bundle bundle) {
        onEventV3(str, bundle, 0);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onMiscEvent(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.length() <= 0) {
            this.f16562OoO0OOoO0O.warn("call onMiscEvent with invalid params", new Object[0]);
            return;
        }
        this.f16562OoO0OOoO0O.debug(Arrays.asList("customEvent", "miscEvent"), "logType:{} params:{} ", str, jSONObject.toString());
        try {
            jSONObject.put("log_type", str);
            receive(new C6209OOOoOOOo("log_data", jSONObject));
        } catch (Throwable th) {
            this.f16562OoO0OOoO0O.error("call onMiscEvent error", th, new Object[0]);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onPause(Context context) {
        if (context instanceof Activity) {
            onActivityPause();
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onResume(Context context) {
        if (context instanceof Activity) {
            onActivityResumed((Activity) context, context.hashCode());
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void pauseDurationEvent(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (AbstractC6307ooO0OooO0O.m16657OOo0OOo0(TextUtils.isEmpty(str), "Event name must not empty!")) {
            return;
        }
        C6251o0OOoo0OOo c6251o0OOoo0OOo = (C6251o0OOoo0OOo) this.f16543O0Oo0O0Oo0.get(str);
        if (AbstractC6307ooO0OooO0O.m16651O0oOOO0oOO(c6251o0OOoo0OOo, "No duration event with name: " + str)) {
            return;
        }
        c6251o0OOoo0OOo.m16543oOooOoOooO(jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void profileAppend(JSONObject jSONObject) {
        if (m16469O00ooO00oo("profileAppend") || jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject jSONObjectM16642O00ooO00oo = AbstractC6307ooO0OooO0O.m16642O00ooO00oo(jSONObject);
        try {
            if (!AbstractC6307ooO0OooO0O.m16656OOOoOOOo(jSONObjectM16642O00ooO00oo, new Class[]{String.class, Integer.class}, new Class[]{String.class})) {
                this.f16562OoO0OOoO0O.warn("only support String、Int、String Array！", new Object[0]);
                return;
            }
        } catch (Throwable th) {
            this.f16562OoO0OOoO0O.error("JSON handle failed", th, new Object[0]);
        }
        AbstractC6242o00OOo00OO.m16517oOoOoOoO(this.f16562OoO0OOoO0O, jSONObjectM16642O00ooO00oo);
        this.f16551O0oo0O0oo0.m6960O0oO0O0oO0(jSONObjectM16642O00ooO00oo);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void profileIncrement(JSONObject jSONObject) {
        if (m16469O00ooO00oo("profileIncrement") || jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject jSONObjectM16642O00ooO00oo = AbstractC6307ooO0OooO0O.m16642O00ooO00oo(jSONObject);
        try {
            if (!AbstractC6307ooO0OooO0O.m16656OOOoOOOo(jSONObjectM16642O00ooO00oo, new Class[]{Integer.class}, null)) {
                this.f16562OoO0OOoO0O.warn("only support Int param", new Object[0]);
                return;
            }
        } catch (Throwable th) {
            this.f16562OoO0OOoO0O.error("JSON handle failed", th, new Object[0]);
        }
        AbstractC6242o00OOo00OO.m16517oOoOoOoO(this.f16562OoO0OOoO0O, jSONObjectM16642O00ooO00oo);
        this.f16551O0oo0O0oo0.m6962O0oOoO0oOo(jSONObjectM16642O00ooO00oo);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void profileSet(JSONObject jSONObject) {
        if (m16469O00ooO00oo("profileSet") || jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject jSONObjectM16642O00ooO00oo = AbstractC6307ooO0OooO0O.m16642O00ooO00oo(jSONObject);
        AbstractC6242o00OOo00OO.m16517oOoOoOoO(this.f16562OoO0OOoO0O, jSONObjectM16642O00ooO00oo);
        this.f16551O0oo0O0oo0.m6965O0ooO0oo(jSONObjectM16642O00ooO00oo);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void profileSetOnce(JSONObject jSONObject) {
        if (m16469O00ooO00oo("profileSetOnce") || jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject jSONObjectM16642O00ooO00oo = AbstractC6307ooO0OooO0O.m16642O00ooO00oo(jSONObject);
        AbstractC6242o00OOo00OO.m16517oOoOoOoO(this.f16562OoO0OOoO0O, jSONObjectM16642O00ooO00oo);
        this.f16551O0oo0O0oo0.m6966OOOoOOOo(jSONObjectM16642O00ooO00oo);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void profileUnset(String str) {
        if (m16469O00ooO00oo("profileUnset")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, "");
        } catch (Throwable th) {
            this.f16562OoO0OOoO0O.error("JSON handle failed", th, new Object[0]);
        }
        AbstractC6242o00OOo00OO.m16517oOoOoOoO(this.f16562OoO0OOoO0O, jSONObject);
        this.f16551O0oo0O0oo0.m6967OOo0OOo0(jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void pullAbTestConfigs() {
        pullAbTestConfigs(-1, null);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void putCommonParams(Context context, Map map, boolean z, Level level) {
        this.f16544O0OooO0Ooo.m16681oOoOoOoO(this.f16550O0oOoO0oOo != null ? this.f16550O0oOoO0oOo.m16427Oo00oOo00o() : null, z, map, level);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void receive(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (String str : strArr) {
        }
        if (this.f16551O0oo0O0oo0 == null) {
            this.f16539O000oO000o.m16638oOoOoOoO(strArr);
            return;
        }
        C2763oOooooOooo c2763oOooooOooo = this.f16551O0oo0O0oo0;
        c2763oOooooOooo.f8303O0oooO0ooo.removeMessages(4);
        c2763oOooooOooo.f8303O0oooO0ooo.obtainMessage(4, strArr).sendToTarget();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void registerHeaderCustomCallback(IHeaderCustomTimelyCallback iHeaderCustomTimelyCallback) {
        this.f16556OOoOOOoO = iHeaderCustomTimelyCallback;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeAllDataObserver() {
        o00O0o00O0 o00o0o00o0 = this.f16559Oo0OoOo0Oo;
        if (o00o0o00o0 != null) {
            o00o0o00o0.f16678oOOoooOOoo.clear();
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeDataObserver(IDataObserver iDataObserver) {
        o00O0o00O0 o00o0o00o0 = this.f16559Oo0OoOo0Oo;
        if (o00o0o00o0 != null) {
            o00o0o00o0.m16516oOooooOooo(iDataObserver);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeEventObserver(IEventObserver iEventObserver, IPresetEventObserver iPresetEventObserver) {
        this.f16572oOoOoOoO.m16523O00ooO00oo(iEventObserver);
        this.f16572oOoOoOoO.m16524O0O0oO0O0o(iPresetEventObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeHeaderInfo(String str) {
        if (m16472oOOoooOOoo("removeHeaderInfo")) {
            return;
        }
        this.f16562OoO0OOoO0O.debug("call removeHeaderInfo isMainProcess: {}, key: {}", Boolean.valueOf(this.f16549O0oOOO0oOO.m16700O0oO0O0oO0()), str);
        if (this.f16549O0oOOO0oOO.m16700O0oO0O0oO0()) {
            this.f16550O0oOoO0oOo.m16424O0ooO0oo(str);
            return;
        }
        try {
            m16471O0OOoO0OOo(str);
        } catch (Throwable th) {
            this.f16562OoO0OOoO0O.debug("call removeHeaderInfo Post Main Process failed.", th);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeJsonEventObserver(IEventJsonObserver iEventJsonObserver) {
        this.f16572oOoOoOoO.m16522O000oO000o(iEventJsonObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeOaidObserver(IOaidObserver iOaidObserver) {
        AbstractC6271oO0OOoO0OO.m16568O0O0oO0O0o(iOaidObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeSessionHook(ISessionObserver iSessionObserver) {
        this.f16574oOooooOooo.m16539oOooooOooo(iSessionObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean reportPhoneDetailInfo() {
        return (this.f16550O0oOoO0oOo == null || this.f16550O0oOoO0oOo.f16463O0o0OO0o0O) ? false : true;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void resumeDurationEvent(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (AbstractC6307ooO0OooO0O.m16657OOo0OOo0(TextUtils.isEmpty(str), "Event name must not empty!")) {
            return;
        }
        C6251o0OOoo0OOo c6251o0OOoo0OOo = (C6251o0OOoo0OOo) this.f16543O0Oo0O0Oo0.get(str);
        if (AbstractC6307ooO0OooO0O.m16651O0oOOO0oOO(c6251o0OOoo0OOo, "No duration event with name: " + str)) {
            return;
        }
        c6251o0OOoo0OOo.m16544oOooooOooo(jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setALinkListener(IALinkListener iALinkListener) {
        this.f16560Oo0o0Oo0o0 = iALinkListener;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setAccount(Account account) {
        if (m16472oOOoooOOoo("setAccount")) {
            return;
        }
        C6204OO0OOO0O c6204oo0ooo0oM16474oOooOoOooO = this.f16550O0oOoO0oOo.f16460O0Oo0O0Oo0.m16474oOooOoOooO();
        if (c6204oo0ooo0oM16474oOooOoOooO.f16492oOooOoOooO == null) {
            c6204oo0ooo0oM16474oOooOoOooO.f16493oOooooOooo = account;
            return;
        }
        C6197O0ooOO0ooO c6197O0ooOO0ooO = c6204oo0ooo0oM16474oOooOoOooO.f16492oOooOoOooO.f16892oOoOoOoO;
        if (c6197O0ooOO0ooO != null) {
            c6197O0ooOO0ooO.m16377O0Oo0O0Oo0(account);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setActiveCustomParams(IActiveCustomParamsCallback iActiveCustomParamsCallback) {
        this.f16561Oo0oOOo0oO = iActiveCustomParamsCallback;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setAppLanguageAndRegion(String str, String str2) {
        boolean z;
        if (m16469O00ooO00oo("setAppLanguageAndRegion")) {
            return;
        }
        C2763oOooooOooo c2763oOooooOooo = this.f16551O0oo0O0oo0;
        OO00OOO00O oo00ooo00o = c2763oOooooOooo.f8297O0o0OO0o0O;
        boolean z2 = false;
        if (oo00ooo00o.m16414O0Oo0O0Oo0("app_language", str)) {
            oo00ooo00o.f16466oOoOoOoO.f16903O00ooO00oo.putString("app_language", str);
            z = true;
        } else {
            z = false;
        }
        OO00OOO00O oo00ooo00o2 = c2763oOooooOooo.f8297O0o0OO0o0O;
        if (oo00ooo00o2.m16414O0Oo0O0Oo0("app_region", str2)) {
            oo00ooo00o2.f16466oOoOoOoO.f16903O00ooO00oo.putString("app_region", str2);
            z2 = true;
        }
        if (z || z2) {
            c2763oOooooOooo.m6952O00ooO00oo(c2763oOooooOooo.f8299O0oO0O0oO0);
            c2763oOooooOooo.m6952O00ooO00oo(c2763oOooooOooo.f8294O0Oo0O0Oo0);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setAppTrack(JSONObject jSONObject) {
        if (jSONObject == null || m16472oOOoooOOoo("setAppTrack")) {
            return;
        }
        OO00OOO00O oo00ooo00o = this.f16550O0oOoO0oOo;
        if (oo00ooo00o.m16414O0Oo0O0Oo0("app_track", jSONObject)) {
            C6322oooooooo c6322oooooooo = oo00ooo00o.f16466oOoOoOoO;
            c6322oooooooo.f16917oOOoooOOoo.putString("app_track", jSONObject.toString());
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setClipboardEnabled(boolean z) {
        if (m16469O00ooO00oo("setClipboardEnabled")) {
            return;
        }
        this.f16551O0oo0O0oo0.f8316OoOO0OoOO0.f8214oOOoooOOoo = z;
        if (LogUtils.isDisabled()) {
            return;
        }
        LogUtils.sendJsonFetcher("update_config", new oOoOoOoO(z));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setEncryptAndCompress(boolean z) {
        this.f16565OoOO0OoOO0 = z;
        if (!AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16547O0o0oO0o0o) || LogUtils.isDisabled()) {
            return;
        }
        LogUtils.sendJsonFetcher("update_config", new C6211oOooOoOooO(z));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setEventFilterByClient(List list, boolean z) {
        AbstractC6224Oo0o0Oo0o0 c6239OoooOooo = null;
        if (list != null && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                c6239OoooOooo = z ? new C6239OoooOooo(hashSet, null) : new C6229OoOoOOoOoO(hashSet, null);
            }
        }
        this.f16557Oo00oOo00o = c6239OoooOooo;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setEventHandler(IEventHandler iEventHandler) {
        this.f16563OoO0oOoO0o = iEventHandler;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setExternalAbVersion(String str) {
        if (m16472oOOoooOOoo("setExternalAbVersion")) {
            return;
        }
        this.f16550O0oOoO0oOo.m16430Oo0o0Oo0o0(str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setExtraParams(IExtraParams iExtraParams) {
        this.f16544O0OooO0Ooo.f16880oOooOoOooO = iExtraParams;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setForbidReportPhoneDetailInfo(boolean z) {
        if (m16472oOOoooOOoo("setForbidReportPhoneDetailInfo")) {
            return;
        }
        OO00OOO00O oo00ooo00o = this.f16550O0oOoO0oOo;
        oo00ooo00o.f16463O0o0OO0o0O = z;
        if (!oo00ooo00o.m16444OoooOooo()) {
            oo00ooo00o.m16414O0Oo0O0Oo0("sim_serial_number", null);
        }
        if (LogUtils.isDisabled()) {
            return;
        }
        LogUtils.sendJsonFetcher("update_config", new C6212oOooooOooo(z));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setGPSLocation(float f, float f2, String str) {
        if (this.f16550O0oOoO0oOo == null) {
            this.f16562OoO0OOoO0O.warn("Please initialize first", new Object[0]);
        } else {
            this.f16564OoO0OoO0 = new C6315ooOooooOoo(f, f2, str);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setGoogleAid(String str) {
        if (m16472oOOoooOOoo("setGoogleAid")) {
            return;
        }
        OO00OOO00O oo00ooo00o = this.f16550O0oOoO0oOo;
        if (oo00ooo00o.m16414O0Oo0O0Oo0("google_aid", str)) {
            oo00ooo00o.f16466oOoOoOoO.f16903O00ooO00oo.putString("google_aid", str);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setHeaderInfo(String str, Object obj) {
        if (m16472oOOoooOOoo("setHeaderInfo")) {
            return;
        }
        this.f16562OoO0OOoO0O.debug("call setHeaderInfo isMainProcess: {}, key: {}, value: {}", Boolean.valueOf(this.f16549O0oOOO0oOO.m16700O0oO0O0oO0()), str, obj);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f16549O0oOOO0oOO.m16700O0oO0O0oO0()) {
            HashMap map = new HashMap();
            map.put(str, obj);
            AbstractC6242o00OOo00OO.m16519oOooooOooo(this.f16562OoO0OOoO0O, map);
            this.f16550O0oOoO0oOo.m16412O00ooO00oo(map);
            return;
        }
        try {
            m16473oOoOoOoO(str, obj);
        } catch (Throwable th) {
            this.f16562OoO0OOoO0O.debug("call setHeaderInfo Post Main Process failed.", th);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setLaunchFrom(int i) {
        this.f16546O0o0OO0o0O = i;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setOaidObserver(IOaidObserver iOaidObserver) {
        AbstractC6271oO0OOoO0OO.m16569oOOoooOOoo(iOaidObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setPrivacyMode(boolean z) {
        this.f16558Oo0OOOo0OO = z;
        if (!AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16547O0o0oO0o0o) || LogUtils.isDisabled()) {
            return;
        }
        LogUtils.sendJsonFetcher("update_config", new oOOoooOOoo(z));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setPullAbTestConfigsThrottleMills(Long l) {
        if (this.f16551O0oo0O0oo0 != null) {
            this.f16551O0oo0O0oo0.m6975oOooooOooo(l);
        } else {
            new C6259o0o0o0o0().initCause(new AssertionError("Please initialize first")).printStackTrace();
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setRangersEventVerifyEnable(boolean z, String str) {
        if (m16469O00ooO00oo("setRangersEventVerifyEnable")) {
            return;
        }
        C2763oOooooOooo c2763oOooooOooo = this.f16551O0oo0O0oo0;
        c2763oOooooOooo.f8298O0o0oO0o0o.removeMessages(15);
        c2763oOooooOooo.f8298O0o0oO0o0o.obtainMessage(15, new Object[]{Boolean.valueOf(z), str}).sendToTarget();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setTouchPoint(String str) {
        setHeaderInfo("touch_point", str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setTracerData(JSONObject jSONObject) {
        if (m16472oOOoooOOoo("setTracerData")) {
            return;
        }
        this.f16550O0oOoO0oOo.m16414O0Oo0O0Oo0("tracer_data", jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setUriRuntime(UriConfig uriConfig) {
        if (m16469O00ooO00oo("setUriRuntime")) {
            return;
        }
        C2763oOooooOooo c2763oOooooOooo = this.f16551O0oo0O0oo0;
        c2763oOooooOooo.f8304O0ooO0oo = uriConfig;
        c2763oOooooOooo.m6952O00ooO00oo(c2763oOooooOooo.f8299O0oO0O0oO0);
        if (c2763oOooooOooo.f8293O0OOoO0OOo.f16918oOoOoOoO.isAutoActive()) {
            c2763oOooooOooo.m6956O0OooO0Ooo(true);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setUserAgent(String str) {
        if (m16472oOOoooOOoo("setUserAgent")) {
            return;
        }
        OO00OOO00O oo00ooo00o = this.f16550O0oOoO0oOo;
        if (oo00ooo00o.m16414O0Oo0O0Oo0("user_agent", str)) {
            oo00ooo00o.f16466oOoOoOoO.f16903O00ooO00oo.putString("user_agent", str);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setUserID(long j) {
        if (m16469O00ooO00oo("setUserID")) {
            return;
        }
        this.f16551O0oo0O0oo0.f8302O0oo0O0oo0.f8279oOooOoOooO = j;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setUserUniqueID(String str) {
        if (this.f16550O0oOoO0oOo != null) {
            setUserUniqueID(str, this.f16550O0oOoO0oOo.m16439Ooo00Ooo00());
            return;
        }
        OOO0OOO0 ooo0ooo0 = this.f16567OoOooOoOoo;
        ooo0ooo0.f16529oOooOoOooO = str;
        ooo0ooo0.f16530oOooooOooo = true;
        this.f16562OoO0OOoO0O.debug(O0O0oO0O0o.m16347oOooOoOooO("cache uuid before init id -> ", str), new Object[0]);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setViewId(Dialog dialog, String str) {
        if (dialog == null || dialog.getWindow() == null) {
            return;
        }
        dialog.getWindow().getDecorView().setTag(R.id.applog_tag_view_id, str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setViewProperties(View view, JSONObject jSONObject) {
        if (view == null || jSONObject == null) {
            return;
        }
        this.f16573oOooOoOooO.put(AbstractC6307ooO0OooO0O.m16661Oo0OoOo0Oo(view), jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void start() {
        if (m16469O00ooO00oo("start") || this.f16555OOo0OOo0) {
            return;
        }
        this.f16555OOo0OOo0 = true;
        C2763oOooooOooo c2763oOooooOooo = this.f16551O0oo0O0oo0;
        if (c2763oOooooOooo.f8306OOo0OOo0) {
            return;
        }
        c2763oOooooOooo.m6971Oo0OoOo0Oo();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void startDurationEvent(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (AbstractC6307ooO0OooO0O.m16657OOo0OOo0(TextUtils.isEmpty(str), "Event name must not empty!")) {
            return;
        }
        C6251o0OOoo0OOo c6251o0OOoo0OOo = (C6251o0OOoo0OOo) this.f16543O0Oo0O0Oo0.get(str);
        if (c6251o0OOoo0OOo == null) {
            c6251o0OOoo0OOo = new C6251o0OOoo0OOo(this.f16562OoO0OOoO0O, str);
            this.f16543O0Oo0O0Oo0.put(str, c6251o0OOoo0OOo);
        }
        c6251o0OOoo0OOo.m16542oOoOoOoO(jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void startSimulator(String str) {
        if (m16469O00ooO00oo("startSimulator")) {
            return;
        }
        C2763oOooooOooo c2763oOooooOooo = this.f16551O0oo0O0oo0;
        AbstractC6194O0oOOO0oOO abstractC6194O0oOOO0oOO = c2763oOooooOooo.f8307OOoOOOoO;
        if (abstractC6194O0oOOO0oOO != null) {
            abstractC6194O0oOOO0oOO.f16429oOOoooOOoo = true;
        }
        Class clsM16659Oo00oOo00o = AbstractC6307ooO0OooO0O.m16659Oo00oOo00o("com.bytedance.applog.picker.DomSender");
        if (clsM16659Oo00oOo00o != null) {
            try {
                c2763oOooooOooo.f8307OOoOOOoO = (AbstractC6194O0oOOO0oOO) clsM16659Oo00oOo00o.getConstructor(C2763oOooooOooo.class, String.class).newInstance(c2763oOooooOooo, str);
                c2763oOooooOooo.f8298O0o0oO0o0o.sendMessage(c2763oOooooOooo.f8298O0o0oO0o0o.obtainMessage(9, c2763oOooooOooo.f8307OOoOOOoO));
            } catch (Throwable th) {
                c2763oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error("Start simulator failed.", th, new Object[0]);
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void stopDurationEvent(String str, JSONObject jSONObject) {
        stopDurationEvent(str, jSONObject, str);
    }

    public String toString() {
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("AppLogInstance{id:");
        sbM16348oOooooOooo.append(f16538OooOoOooOo.get());
        sbM16348oOooooOooo.append(";appId:");
        sbM16348oOooooOooo.append(this.f16547O0o0oO0o0o);
        sbM16348oOooooOooo.append("}@");
        sbM16348oOooooOooo.append(hashCode());
        return sbM16348oOooooOooo.toString();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackClick(View view) {
        trackClick(view, null);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackPage(Activity activity) {
        trackPage(activity, (JSONObject) null);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void userProfileSetOnce(JSONObject jSONObject, UserProfileCallback userProfileCallback) {
        if (m16469O00ooO00oo("userProfileSetOnce")) {
            return;
        }
        C2763oOooooOooo c2763oOooooOooo = this.f16551O0oo0O0oo0;
        if (c2763oOooooOooo.f8298O0o0oO0o0o != null) {
            AbstractC6273oO0o0oO0o0.m16575oOooOoOooO(c2763oOooooOooo, 0, jSONObject, userProfileCallback, c2763oOooooOooo.f8298O0o0oO0o0o, false);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void userProfileSync(JSONObject jSONObject, UserProfileCallback userProfileCallback) {
        if (m16469O00ooO00oo("userProfileSync")) {
            return;
        }
        C2763oOooooOooo c2763oOooooOooo = this.f16551O0oo0O0oo0;
        if (c2763oOooooOooo.f8298O0o0oO0o0o != null) {
            AbstractC6273oO0o0oO0o0.m16575oOooOoOooO(c2763oOooooOooo, 1, jSONObject, userProfileCallback, c2763oOooooOooo.f8298O0o0oO0o0o, false);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void addEventObserver(IEventObserver iEventObserver, IPresetEventObserver iPresetEventObserver) {
        this.f16572oOoOoOoO.m16529oOooooOooo(iEventObserver);
        this.f16572oOoOoOoO.m16527oOoOoOoO(iPresetEventObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onEventV3(String str, JSONObject jSONObject) {
        onEventV3(str, jSONObject, 0);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void pullAbTestConfigs(int i, IPullAbTestConfigCallback iPullAbTestConfigCallback) {
        if (this.f16551O0oo0O0oo0 == null) {
            new C6259o0o0o0o0().initCause(new AssertionError("Please initialize first")).printStackTrace();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAbs = this.f16551O0oo0O0oo0.f8322oOOoooOOoo - Math.abs(jCurrentTimeMillis - this.f16568OoOoOoOo);
        if (jAbs < 0) {
            this.f16568OoOoOoOo = jCurrentTimeMillis;
            Handler handler = this.f16551O0oo0O0oo0.f8303O0oooO0ooo;
            handler.sendMessage(handler.obtainMessage(18, i, -1, iPullAbTestConfigCallback));
        } else if (iPullAbTestConfigCallback != null) {
            iPullAbTestConfigCallback.onThrottle(jAbs);
        } else {
            this.f16562OoO0OOoO0O.warn("Pull ABTest config too frequently", new Object[0]);
        }
        AbstractC6279oOO0oOO0.m16586oOooooOooo(getMonitor(), "api_usage", "pullAbTestConfigs", jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeJsonEventObserver(IEventObserver iEventObserver) {
        this.f16572oOoOoOoO.m16523O00ooO00oo(iEventObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setViewId(View view, String str) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.applog_tag_view_id, str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void stopDurationEvent(String str, JSONObject jSONObject, String str2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (AbstractC6307ooO0OooO0O.m16657OOo0OOo0(TextUtils.isEmpty(str), "Event name must not empty!")) {
            return;
        }
        C6251o0OOoo0OOo c6251o0OOoo0OOo = (C6251o0OOoo0OOo) this.f16543O0Oo0O0Oo0.get(str);
        if (AbstractC6307ooO0OooO0O.m16651O0oOOO0oOO(c6251o0OOoo0OOo, "No duration event with name: " + str)) {
            return;
        }
        long j = 0;
        if (jElapsedRealtime <= 0) {
            IAppLogLogger iAppLogLogger = c6251o0OOoo0OOo.f16706oOooOoOooO;
            if (iAppLogLogger != null) {
                iAppLogLogger.warn(4, "End at illegal time: " + jElapsedRealtime, new Object[0]);
            }
        } else {
            c6251o0OOoo0OOo.m16543oOooOoOooO(jElapsedRealtime);
            IAppLogLogger iAppLogLogger2 = c6251o0OOoo0OOo.f16706oOooOoOooO;
            if (iAppLogLogger2 != null) {
                iAppLogLogger2.debug(4, "[DurationEvent:{}] End[ at:{} and duration is {}ms", c6251o0OOoo0OOo.f16707oOooooOooo, Long.valueOf(jElapsedRealtime), Long.valueOf(c6251o0OOoo0OOo.f16704oOOoooOOoo));
            }
            j = c6251o0OOoo0OOo.f16704oOOoooOOoo;
        }
        JSONObject jSONObject2 = new JSONObject();
        AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(jSONObject, jSONObject2);
        try {
            jSONObject2.put("$event_duration", j);
        } catch (Throwable th) {
            this.f16562OoO0OOoO0O.error("JSON handle failed", th, new Object[0]);
        }
        if (TextUtils.isEmpty(str2)) {
            this.f16562OoO0OOoO0O.info(O0O0oO0O0o.m16347oOooOoOooO("CustomEventName is empty, use eventName, finalEventName: {}", str), new Object[0]);
            str2 = str;
        }
        receive(new C2762oOooOoOooO(str2, jSONObject2));
        this.f16543O0Oo0O0Oo0.remove(str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackClick(View view, JSONObject jSONObject) {
        C6206OO0oOO0o c6206OO0oOO0oM16641O000oO000o = AbstractC6307ooO0OooO0O.m16641O000oO000o(view, false);
        if (c6206OO0oOO0oM16641O000oO000o != null && jSONObject != null) {
            c6206OO0oOO0oM16641O000oO000o.f16489O0ooO0oo = jSONObject;
        }
        receive(c6206OO0oOO0oM16641O000oO000o);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackPage(Activity activity, JSONObject jSONObject) {
        m16475oOooooOooo(activity, jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onEventV3(String str) {
        onEventV3(str, (JSONObject) null, 0);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void receive(OO0OOO0O oo0ooo0o) {
        if (oo0ooo0o == null) {
            return;
        }
        oo0ooo0o.f16486O0oOoO0oOo = this.f16547O0o0oO0o0o;
        if (this.f16551O0oo0O0oo0 == null) {
            this.f16539O000oO000o.m16640oOooooOooo(oo0ooo0o);
        } else {
            this.f16551O0oo0O0oo0.m6953O0O0oO0O0o(oo0ooo0o);
        }
        LogUtils.sendObject("event_receive", oo0ooo0o);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setViewId(Object obj, String str) {
        if (obj == null) {
            return;
        }
        if (!AbstractC6307ooO0OooO0O.m16652O0oOoO0oOo(obj, "android.support.v7.app.AlertDialog", "androidx.appcompat.app.AlertDialog")) {
            this.f16562OoO0OOoO0O.warn("Only support AlertDialog view", new Object[0]);
            return;
        }
        try {
            Window window = (Window) obj.getClass().getMethod("getWindow", null).invoke(obj, null);
            if (window != null) {
                window.getDecorView().setTag(R.id.applog_tag_view_id, str);
            }
        } catch (NoSuchMethodException e) {
            this.f16562OoO0OOoO0O.error("Not found getWindow method in alertDialog", e, new Object[0]);
        } catch (Throwable th) {
            this.f16562OoO0OOoO0O.error("Cannot set viewId for alertDialog", th, new Object[0]);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackPage(Object obj) {
        trackPage(obj, (JSONObject) null);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onEventV3(String str, Bundle bundle, int i) {
        JSONObject jSONObject = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        for (String str2 : bundle.keySet()) {
                            jSONObject2.put(str2, bundle.get(str2));
                        }
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        th = th;
                        jSONObject = jSONObject2;
                        this.f16562OoO0OOoO0O.error("Parse event params failed", th, new Object[0]);
                        onEventV3(str, jSONObject, i);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        onEventV3(str, jSONObject, i);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setUserUniqueID(String str, String str2) {
        synchronized (this.f16570Ooo0OOoo0O) {
            try {
                if (this.f16550O0oOoO0oOo == null) {
                    OOO0OOO0 ooo0ooo0 = this.f16567OoOooOoOoo;
                    ooo0ooo0.f16529oOooOoOooO = str;
                    ooo0ooo0.f16530oOooooOooo = true;
                    this.f16562OoO0OOoO0O.debug("cache uuid before init id -> " + str, new Object[0]);
                    OOO0OOO0 ooo0ooo02 = this.f16569Ooo00Ooo00;
                    ooo0ooo02.f16529oOooOoOooO = str2;
                    ooo0ooo02.f16530oOooooOooo = true;
                    this.f16562OoO0OOoO0O.debug("cache uuid before init type -> " + str2, new Object[0]);
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    this.f16551O0oo0O0oo0.m6972oOOoooOOoo(str, str2);
                    AbstractC6279oOO0oOO0.m16586oOooooOooo(getMonitor(), "api_usage", "setUserUniqueID", jElapsedRealtime);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackPage(Object obj, JSONObject jSONObject) {
        m16475oOooooOooo(obj, jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onEventV3(String str, JSONObject jSONObject, int i) {
        if (TextUtils.isEmpty(str)) {
            this.f16562OoO0OOoO0O.error("event name is empty", new Object[0]);
            return;
        }
        JSONObject jSONObjectM16642O00ooO00oo = AbstractC6307ooO0OooO0O.m16642O00ooO00oo(jSONObject);
        this.f16562OoO0OOoO0O.debug(Arrays.asList("customEvent", "eventV3"), "[event_process] event:{} type:{} params:{} ", str, Integer.valueOf(i), jSONObjectM16642O00ooO00oo != null ? jSONObjectM16642O00ooO00oo.toString() : null);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AbstractC6242o00OOo00OO.m16518oOooOoOooO(this.f16562OoO0OOoO0O, str, jSONObjectM16642O00ooO00oo);
        receive(new C2762oOooOoOooO(this.f16547O0o0oO0o0o, str, false, jSONObjectM16642O00ooO00oo != null ? jSONObjectM16642O00ooO00oo.toString() : null, i));
        InterfaceC6260o0oO0o0oO0 monitor = getMonitor();
        String sessionId = getSessionId();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        C6213OOo0OOo0 c6213OOo0OOo0 = new C6213OOo0OOo0();
        c6213OOo0OOo0.f16584oOooOoOooO = "onEventV3";
        c6213OOo0OOo0.f16585oOooooOooo = jElapsedRealtime2 - jElapsedRealtime;
        if (monitor != null) {
            ((C6294oOoooOoo) monitor).m16608oOooooOooo(c6213OOo0OOo0);
        }
        if (monitor != null) {
            if (sessionId == null) {
                sessionId = "";
            }
            ((C6294oOoooOoo) monitor).m16608oOooooOooo(new C6219OOooOOoo(0L, sessionId, 1L));
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setHeaderInfo(HashMap map) {
        if (m16472oOOoooOOoo("setHeaderInfo")) {
            return;
        }
        AbstractC6242o00OOo00OO.m16519oOooooOooo(this.f16562OoO0OOoO0O, map);
        this.f16550O0oOoO0oOo.m16412O00ooO00oo(map);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void init(Context context, InitConfig initConfig, Activity activity) {
        init(context, initConfig);
        if (this.f16553O0ooO0oo == null || activity == null) {
            return;
        }
        this.f16553O0ooO0oo.onActivityCreated(activity, null);
        this.f16553O0ooO0oo.onActivityStarted(activity);
        this.f16553O0ooO0oo.onActivityResumed(activity);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setAppContext(InterfaceC6235OooOoOooOo interfaceC6235OooOoOooOo) {
    }
}
