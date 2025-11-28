package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.alex.AlexMaxConst;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.MonitorCrash;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.encryptor.EncryptorUtil;
import com.bytedance.sdk.shortplay.a.b;
import com.bytedance.sdk.shortplay.a.d;
import com.bytedance.sdk.shortplay.a.f;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.a.s;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.pandora.common.applog.AppLogWrapper;
import com.pandora.ttlicense2.LicenseManager;
import com.pandora.ttlicense2.utils.IOUtils;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngine;
import com.thinkup.core.api.TUAdConst;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import p270oOOooOOo.oOooOoOooO;
import p276oOo0oOo0.oOoOoOoO;
import p276oOo0oOo0.oOooOoOooO;

/* loaded from: classes4.dex */
public final class l {
    public static boolean b;
    private static PSSDK.Config e;
    private static Context f;
    public static final List<String> a = new CopyOnWriteArrayList();
    private static final CopyOnWriteArrayList<PSSDK.PSSDKInitListener> c = new CopyOnWriteArrayList<>();
    private static final AtomicInteger d = new AtomicInteger(0);

    /* renamed from: com.bytedance.sdk.shortplay.a.l$1 */
    public static class AnonymousClass1 extends n.a {
        final /* synthetic */ long a;
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, long j, Context context) {
            super(str);
            j = j;
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                Context context = l.f;
                b.a = l.b().appId;
                String[] strArr = {"com.bytedance.sdk.shortplay", "com.ss.ttm", "com.ss.ttvideoengine", "com.ss.mediakit", "com.ss.texturerender", "com.pandora"};
                try {
                    String strA = g.a();
                    MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(context, "10000003", 1700L, "1.7.0.0", strArr);
                    b.d = monitorCrashInitSDK;
                    monitorCrashInitSDK.setCustomDataCallback(new AttachUserData() { // from class: com.bytedance.sdk.shortplay.a.b.1
                        @Override // com.apm.insight.AttachUserData
                        @Nullable
                        public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                            HashMap map = new HashMap();
                            map.put("vod_sdk_ver", s.a());
                            return map;
                        }
                    });
                    b.d.config().setDeviceId(strA);
                    b.d.setReportUrl("pangolin16.sgsnssdk.com");
                    b.d.addTags("host_appid", b.a);
                    b.d.addTags("sdk_version", "1.7.0.0");
                    b.d.config().setChannel("release");
                    b.b = new b.InterfaceC0232b() { // from class: com.bytedance.sdk.shortplay.a.b.2
                        @Override // com.bytedance.sdk.shortplay.a.b.InterfaceC0232b
                        public final void a(String str, String str2, Throwable th) {
                            b.d.reportCustomErr(str, str2, th);
                        }
                    };
                    if (!TextUtils.isEmpty(strA)) {
                        n.a(new n.a("reportApmPV") { // from class: com.bytedance.sdk.shortplay.a.b.3
                            final /* synthetic */ String a;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass3(String str, String strA2) {
                                super(str);
                                str = strA2;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                b.a(str);
                            }
                        });
                    }
                    b.a aVar = b.c;
                    b.c = null;
                    if (aVar != null) {
                        b.b.a(aVar.a, aVar.b, aVar.c);
                    }
                } catch (Throwable th) {
                    e.a("init Apm fail or not include Apm module, " + th.getMessage());
                }
                Context context2 = l.f;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                d.a = AppLog.newInstance();
                InitConfig initConfig = new InitConfig("567658", "pssdk");
                initConfig.setUriConfig(1);
                initConfig.setMacEnable(false);
                initConfig.setImeiEnable(false);
                initConfig.setAutoStart(true);
                initConfig.setAutoTrackEnabled(false);
                d.a.init(context2, initConfig);
                d.a.addDataObserver(new IDataObserver() { // from class: com.bytedance.sdk.shortplay.a.d.1
                    @Override // com.bytedance.applog.IDataObserver
                    public final void onAbVidsChange(String str, String str2) {
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public final void onIdLoaded(String str, String str2, String str3) {
                        g.a(str);
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public final void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public final void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public final void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
                        g.a(str2);
                    }
                });
                d.b = UUID.randomUUID().toString();
                e.a(String.valueOf(EncryptorUtil.class));
                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                Context context3 = l.f;
                long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                TTVideoEngine.setIntValue(1164, 1);
                TTVideoEngine.setIntValue(DataLoaderHelper.DATALOADER_KEY_ENABLE_HLS_PROXY, 1);
                File fileL = g.l();
                if (fileL == null) {
                    fileL = context3.getCacheDir();
                }
                File file = new File(fileL, "pssdk_video_cache");
                if (!file.exists()) {
                    file.mkdirs();
                }
                oOoOoOoO.C6532oOooooOooo c6532oOooooOoooM18161O00ooO00oo = new oOoOoOoO.C6532oOooooOooo(context3).m18160O000oO000o(file.getAbsolutePath()).m18161O00ooO00oo(1073741824);
                PSSDK.Config configB = l.b();
                if (configB.autoInitVideoPlayer) {
                    oOooOoOooO.m18100O0OooO0Ooo(new oOooOoOooO.oOooooOooo().m18193O0oooO0ooo(context3).m18192O0oo0O0oo0(configB.vodAppId).m18194O0ooO0oo("pangleshortplay").m18191O0oOoO0oOo("googleplay").m18196OOo0OOo0("assets:///" + configB.licenseAssertPath).m18195OOOoOOOo(new LicenseManager.Callback() { // from class: com.bytedance.sdk.shortplay.a.s.1
                        @Override // com.pandora.ttlicense2.LicenseManager.Callback
                        public final void onLicenseLoadError(String str, Exception exc, boolean z) {
                            e.a("license load error, " + str + ", " + z, exc);
                        }

                        @Override // com.pandora.ttlicense2.LicenseManager.Callback
                        public final void onLicenseLoadRetry(String str) {
                            e.a("license load retry, ", str);
                        }

                        @Override // com.pandora.ttlicense2.LicenseManager.Callback
                        public final void onLicenseLoadSuccess(String str, String str2) {
                            e.a("license load success, id is ", str2);
                        }

                        @Override // com.pandora.ttlicense2.LicenseManager.Callback
                        public final void onLicenseUpdateError(String str, Exception exc, boolean z) {
                            e.a("license update error, " + str + ", " + z, exc);
                        }

                        @Override // com.pandora.ttlicense2.LicenseManager.Callback
                        public final void onLicenseUpdateRetry(String str) {
                            e.a("license update retry, ", str);
                        }

                        @Override // com.pandora.ttlicense2.LicenseManager.Callback
                        public final void onLicenseUpdateSuccess(String str, String str2) {
                            e.a("license update success, ", str, ", ", str2);
                        }
                    }).m18197OOoOOOoO(c6532oOooooOoooM18161O00ooO00oo.m18162oOOoooOOoo()).m18190O0oOOO0oOO());
                }
                String str = configB.userId;
                if (!TextUtils.isEmpty(str)) {
                    AppLogWrapper.getAppLogInstance().setUserUniqueID(str);
                }
                long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime4;
                long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                o.a();
                com.bytedance.sdk.shortplay.a.e.a.a(l.f);
                l.b(PSSDK.ErrorInfo.SUCCESS);
                l.a(j, jElapsedRealtime, jElapsedRealtime3, jElapsedRealtime5, SystemClock.elapsedRealtime() - jElapsedRealtime6);
                c.a(l.f);
                g.d();
                com.bytedance.sdk.shortplay.a.d.a.a(context);
            } catch (Throwable th2) {
                e.a("init fail", th2);
                l.b(new PSSDK.ErrorInfo(-1, th2.getMessage()));
            }
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.l$2 */
    public static class AnonymousClass2 extends n.a {
        public AnonymousClass2(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public final void run() {
            TTVideoEngine.clearAllCaches();
            File fileL = g.l();
            if (fileL != null) {
                g.a(fileL);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.l$3 */
    public static class AnonymousClass3 implements f.b<i> {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.shortplay.a.f.b
        public final void onFail(PSSDK.ErrorInfo errorInfo) {
            PSSDK.ServiceAvailableResult serviceAvailableResult = errorInfo.code == 10011 ? PSSDK.ServiceAvailableResult.NOT_SUPPORT : PSSDK.ServiceAvailableResult.NETWORK_ERROR;
            e.a("checkPlayStatus: result is ", serviceAvailableResult);
            serviceCheckResultListener.onCheckResult(serviceAvailableResult);
        }

        @Override // com.bytedance.sdk.shortplay.a.f.b
        public final void onSuccess(PSSDK.FeedListLoadResult<i> feedListLoadResult) {
            PSSDK.ServiceAvailableResult serviceAvailableResult = PSSDK.ServiceAvailableResult.SUPPORT;
            e.a("checkPlayStatus: result is ", serviceAvailableResult);
            serviceCheckResultListener.onCheckResult(serviceAvailableResult);
        }
    }

    public static Context a() {
        return f;
    }

    public static PSSDK.Config b() {
        return e;
    }

    public static List<String> c() {
        return a;
    }

    public static int d() {
        return d.get();
    }

    public static void e() {
        n.a(new n.a("clearCache") { // from class: com.bytedance.sdk.shortplay.a.l.2
            public AnonymousClass2(String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public final void run() {
                TTVideoEngine.clearAllCaches();
                File fileL = g.l();
                if (fileL != null) {
                    g.a(fileL);
                }
            }
        });
    }

    @Nullable
    public static ShortPlayFragment a(ShortPlay shortPlay, PSSDK.DetailPageConfig detailPageConfig, PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener) {
        if (shortPlay == null) {
            e.a("create detail page fail, shortPlay is null");
            return null;
        }
        if (shortPlay.total <= 0) {
            e.a("create detail page fail, shortPlay.total is " + shortPlay.total);
            return null;
        }
        if (shortPlay.id == 0) {
            e.a("create detail page fail, shortPlay.id is " + shortPlay.id);
            return null;
        }
        if (d.get() != 2) {
            e.a("create detail page fail, sdk is not init finished");
            return null;
        }
        if (b) {
            m mVar = new m();
            mVar.a(shortPlay, detailPageConfig, shortPlayDetailPageListener);
            return mVar;
        }
        e.a("create detail page fail, " + PSSDK.ErrorInfo.SDK_NOT_AVAILABLE_BY_AGE_LOWER_THAN_18.msg);
        return null;
    }

    public static void b(int i, int i2, PSSDK.FeedListResultListener feedListResultListener) {
        f.a(null, null, null, i, i2, 2, feedListResultListener);
    }

    public static void c(int i, int i2, PSSDK.FeedListResultListener feedListResultListener) {
        f.a(i, i2, feedListResultListener);
    }

    public static void a(int i, int i2, PSSDK.FeedListResultListener feedListResultListener) {
        f.a(null, null, null, i, i2, 1, feedListResultListener);
    }

    public static void b(PSSDK.ErrorInfo errorInfo) {
        CopyOnWriteArrayList<PSSDK.PSSDKInitListener> copyOnWriteArrayList = c;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        if (PSSDK.ErrorInfo.SUCCESS == errorInfo) {
            d.set(2);
            Iterator<PSSDK.PSSDKInitListener> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().onInitFinished(true, PSSDK.ErrorInfo.SUCCESS);
            }
        } else {
            d.set(0);
            Iterator<PSSDK.PSSDKInitListener> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                it2.next().onInitFinished(false, errorInfo);
            }
        }
        c.clear();
    }

    public static void a(long j, int i, int i2, PSSDK.FeedListResultListener feedListResultListener) {
        if (j <= 0) {
            if (feedListResultListener != null) {
                feedListResultListener.onFail(new PSSDK.ErrorInfo(-1, "tagId should be greater than 0"));
            }
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(j));
            f.a(null, null, arrayList, i, i2, 3, feedListResultListener);
        }
    }

    public static /* synthetic */ void a(long j, long j2, long j3, long j4, long j5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
            jSONObject.put("task_wait_time", j2 - j);
            jSONObject.put("logger_used_time", j3);
            jSONObject.put("player_used_time", j4);
            jSONObject.put("others_used_time", j5);
            try {
                s.a aVarA = s.a.a(new JSONObject(new String(Base64.decode(new JSONObject(IOUtils.inputStream2String(f.getAssets().open(e.licenseAssertPath))).optString("Content"), 0))));
                s.a = aVarA;
                e.a("lic: ", aVarA);
            } catch (Exception e2) {
                e.a("parse lic fail", e2);
            }
            s.a aVar = s.a;
            if (aVar != null) {
                jSONObject.put("lic_id", aVar.a);
                jSONObject.put("lic_type", aVar.b);
                jSONObject.put("lic_edition", aVar.c);
                jSONObject.put("lic_start_time", aVar.d);
                jSONObject.put("lic_expire_time", aVar.e);
            }
        } catch (Exception e3) {
            e.a("", e3);
        }
        d.a("sdk_init", jSONObject);
    }

    public static void a(long j, long j2, boolean z, PSSDK.ActionResultListener actionResultListener) {
        f.a(j, j2, z, actionResultListener);
    }

    public static void a(long j, boolean z, PSSDK.ActionResultListener actionResultListener) {
        f.a(j, z, actionResultListener);
    }

    public static void a(Context context, PSSDK.Config config, PSSDK.PSSDKInitListener pSSDKInitListener) {
        AtomicInteger atomicInteger = d;
        if (!atomicInteger.compareAndSet(0, 1)) {
            if (pSSDKInitListener != null && atomicInteger.get() == 2) {
                pSSDKInitListener.onInitFinished(true, PSSDK.ErrorInfo.SUCCESS);
                return;
            }
            return;
        }
        if (context == null) {
            b(new PSSDK.ErrorInfo(-1, com.thinkup.expressad.foundation.on.m.m.o));
            return;
        }
        f = context;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            f = applicationContext;
        }
        if (config == null) {
            b(new PSSDK.ErrorInfo(-1, "config is null"));
            return;
        }
        if (pSSDKInitListener != null) {
            c.add(pSSDKInitListener);
        }
        if (TextUtils.isEmpty(config.appId)) {
            b(new PSSDK.ErrorInfo(-1, "appId is invalid"));
            return;
        }
        if (TextUtils.isEmpty(config.vodAppId)) {
            b(new PSSDK.ErrorInfo(-1, "vodAppId is invalid"));
            return;
        }
        if (TextUtils.isEmpty(config.securityKey)) {
            b(new PSSDK.ErrorInfo(-1, "securityKey is invalid"));
            return;
        }
        if (TextUtils.isEmpty(config.licenseAssertPath)) {
            b(new PSSDK.ErrorInfo(-1, "licenseAssertPath is empty"));
            return;
        }
        e = config;
        e.a("package=", context.getPackageName());
        e.a("appId=", config.appId);
        e.a("vodAppId=", config.vodAppId);
        e.a("securityKey=", config.securityKey);
        e.a("licenseAssertPath=", config.licenseAssertPath);
        e.a("version=", PSSDK.getVersion());
        e.a("autoInitVideoPlayer=", Boolean.valueOf(config.autoInitVideoPlayer));
        n.a(new n.a("init") { // from class: com.bytedance.sdk.shortplay.a.l.1
            final /* synthetic */ long a;
            final /* synthetic */ Context b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, long j, Context context2) {
                super(str);
                j = j;
                context = context2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    Context context2 = l.f;
                    b.a = l.b().appId;
                    String[] strArr = {"com.bytedance.sdk.shortplay", "com.ss.ttm", "com.ss.ttvideoengine", "com.ss.mediakit", "com.ss.texturerender", "com.pandora"};
                    try {
                        String strA2 = g.a();
                        MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(context2, "10000003", 1700L, "1.7.0.0", strArr);
                        b.d = monitorCrashInitSDK;
                        monitorCrashInitSDK.setCustomDataCallback(new AttachUserData() { // from class: com.bytedance.sdk.shortplay.a.b.1
                            @Override // com.apm.insight.AttachUserData
                            @Nullable
                            public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                                HashMap map = new HashMap();
                                map.put("vod_sdk_ver", s.a());
                                return map;
                            }
                        });
                        b.d.config().setDeviceId(strA2);
                        b.d.setReportUrl("pangolin16.sgsnssdk.com");
                        b.d.addTags("host_appid", b.a);
                        b.d.addTags("sdk_version", "1.7.0.0");
                        b.d.config().setChannel("release");
                        b.b = new b.InterfaceC0232b() { // from class: com.bytedance.sdk.shortplay.a.b.2
                            @Override // com.bytedance.sdk.shortplay.a.b.InterfaceC0232b
                            public final void a(String str, String str2, Throwable th) {
                                b.d.reportCustomErr(str, str2, th);
                            }
                        };
                        if (!TextUtils.isEmpty(strA2)) {
                            n.a(new n.a("reportApmPV") { // from class: com.bytedance.sdk.shortplay.a.b.3
                                final /* synthetic */ String a;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass3(String str, String strA22) {
                                    super(str);
                                    str = strA22;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    b.a(str);
                                }
                            });
                        }
                        b.a aVar = b.c;
                        b.c = null;
                        if (aVar != null) {
                            b.b.a(aVar.a, aVar.b, aVar.c);
                        }
                    } catch (Throwable th) {
                        e.a("init Apm fail or not include Apm module, " + th.getMessage());
                    }
                    Context context22 = l.f;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    d.a = AppLog.newInstance();
                    InitConfig initConfig = new InitConfig("567658", "pssdk");
                    initConfig.setUriConfig(1);
                    initConfig.setMacEnable(false);
                    initConfig.setImeiEnable(false);
                    initConfig.setAutoStart(true);
                    initConfig.setAutoTrackEnabled(false);
                    d.a.init(context22, initConfig);
                    d.a.addDataObserver(new IDataObserver() { // from class: com.bytedance.sdk.shortplay.a.d.1
                        @Override // com.bytedance.applog.IDataObserver
                        public final void onAbVidsChange(String str, String str2) {
                        }

                        @Override // com.bytedance.applog.IDataObserver
                        public final void onIdLoaded(String str, String str2, String str3) {
                            g.a(str);
                        }

                        @Override // com.bytedance.applog.IDataObserver
                        public final void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
                        }

                        @Override // com.bytedance.applog.IDataObserver
                        public final void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
                        }

                        @Override // com.bytedance.applog.IDataObserver
                        public final void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
                            g.a(str2);
                        }
                    });
                    d.b = UUID.randomUUID().toString();
                    e.a(String.valueOf(EncryptorUtil.class));
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    Context context3 = l.f;
                    long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                    TTVideoEngine.setIntValue(1164, 1);
                    TTVideoEngine.setIntValue(DataLoaderHelper.DATALOADER_KEY_ENABLE_HLS_PROXY, 1);
                    File fileL = g.l();
                    if (fileL == null) {
                        fileL = context3.getCacheDir();
                    }
                    File file = new File(fileL, "pssdk_video_cache");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    oOoOoOoO.C6532oOooooOooo c6532oOooooOoooM18161O00ooO00oo = new oOoOoOoO.C6532oOooooOooo(context3).m18160O000oO000o(file.getAbsolutePath()).m18161O00ooO00oo(1073741824);
                    PSSDK.Config configB = l.b();
                    if (configB.autoInitVideoPlayer) {
                        p270oOOooOOo.oOooOoOooO.m18100O0OooO0Ooo(new oOooOoOooO.oOooooOooo().m18193O0oooO0ooo(context3).m18192O0oo0O0oo0(configB.vodAppId).m18194O0ooO0oo("pangleshortplay").m18191O0oOoO0oOo("googleplay").m18196OOo0OOo0("assets:///" + configB.licenseAssertPath).m18195OOOoOOOo(new LicenseManager.Callback() { // from class: com.bytedance.sdk.shortplay.a.s.1
                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseLoadError(String str, Exception exc, boolean z) {
                                e.a("license load error, " + str + ", " + z, exc);
                            }

                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseLoadRetry(String str) {
                                e.a("license load retry, ", str);
                            }

                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseLoadSuccess(String str, String str2) {
                                e.a("license load success, id is ", str2);
                            }

                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseUpdateError(String str, Exception exc, boolean z) {
                                e.a("license update error, " + str + ", " + z, exc);
                            }

                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseUpdateRetry(String str) {
                                e.a("license update retry, ", str);
                            }

                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseUpdateSuccess(String str, String str2) {
                                e.a("license update success, ", str, ", ", str2);
                            }
                        }).m18197OOoOOOoO(c6532oOooooOoooM18161O00ooO00oo.m18162oOOoooOOoo()).m18190O0oOOO0oOO());
                    }
                    String str = configB.userId;
                    if (!TextUtils.isEmpty(str)) {
                        AppLogWrapper.getAppLogInstance().setUserUniqueID(str);
                    }
                    long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime4;
                    long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                    o.a();
                    com.bytedance.sdk.shortplay.a.e.a.a(l.f);
                    l.b(PSSDK.ErrorInfo.SUCCESS);
                    l.a(j, jElapsedRealtime, jElapsedRealtime3, jElapsedRealtime5, SystemClock.elapsedRealtime() - jElapsedRealtime6);
                    c.a(l.f);
                    g.d();
                    com.bytedance.sdk.shortplay.a.d.a.a(context);
                } catch (Throwable th2) {
                    e.a("init fail", th2);
                    l.b(new PSSDK.ErrorInfo(-1, th2.getMessage()));
                }
            }
        });
    }

    public static void a(PSSDK.PSSDKInitListener pSSDKInitListener) {
        if (d.get() == 2) {
            pSSDKInitListener.onInitFinished(true, PSSDK.ErrorInfo.SUCCESS);
        } else {
            c.add(pSSDKInitListener);
        }
    }

    public static void a(PSSDK.RevenueInfo revenueInfo) {
        String str;
        i iVarA;
        m mVarA = m.a();
        if (mVarA != null) {
            com.bytedance.sdk.shortplay.a.a.f fVar = mVarA.c;
            iVarA = fVar == null ? null : fVar.a();
            str = mVarA.b;
        } else {
            str = null;
            iVarA = null;
        }
        if (revenueInfo != null) {
            d.a("shortplay_revenue", iVarA, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.d.8
                final /* synthetic */ String b;

                public AnonymousClass8(String str2) {
                    str = str2;
                }

                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("activity", revenueInfo.revenueType.type);
                        jSONObject.put(AlexMaxConst.KEY_REVENUE, revenueInfo.dollars);
                        jSONObject.put("currency", revenueInfo.currency);
                        jSONObject.put("adn_name", revenueInfo.adnName);
                        jSONObject.put("action_id", str);
                        jSONObject.put("reason", revenueInfo.aboutUnlock ? 1 : 2);
                        PSSDK.RevenueInfo.AdFormat adFormat = revenueInfo.adFormat;
                        if (adFormat != null) {
                            jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, adFormat.type);
                        }
                    } catch (Exception unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void a(PSSDK.ServiceCheckResultListener serviceCheckResultListener) {
        if (serviceCheckResultListener == null) {
            return;
        }
        f.a(new ShortPlay(101001L, "", 1, 1, "", "", ""), 1, 1, (f.b<i>) new f.b<i>() { // from class: com.bytedance.sdk.shortplay.a.l.3
            public AnonymousClass3() {
            }

            @Override // com.bytedance.sdk.shortplay.a.f.b
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                PSSDK.ServiceAvailableResult serviceAvailableResult = errorInfo.code == 10011 ? PSSDK.ServiceAvailableResult.NOT_SUPPORT : PSSDK.ServiceAvailableResult.NETWORK_ERROR;
                e.a("checkPlayStatus: result is ", serviceAvailableResult);
                serviceCheckResultListener.onCheckResult(serviceAvailableResult);
            }

            @Override // com.bytedance.sdk.shortplay.a.f.b
            public final void onSuccess(PSSDK.FeedListLoadResult<i> feedListLoadResult) {
                PSSDK.ServiceAvailableResult serviceAvailableResult = PSSDK.ServiceAvailableResult.SUPPORT;
                e.a("checkPlayStatus: result is ", serviceAvailableResult);
                serviceCheckResultListener.onCheckResult(serviceAvailableResult);
            }
        }, false);
    }

    public static void a(String str) {
        List<String> list = a;
        list.clear();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        list.add(str);
    }

    public static void a(String str, PSSDK.CategoryListResultListener categoryListResultListener) {
        f.a(str, categoryListResultListener);
    }

    public static void a(String str, boolean z, int i, int i2, f.b<ShortPlay> bVar) {
        f.a(str, z, i, i2, bVar);
    }

    public static void a(List<String> list) {
        a.clear();
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    a.add(str);
                }
            }
        }
    }

    public static void a(List<Long> list, List<Long> list2, int i, int i2, PSSDK.FeedListResultListener feedListResultListener) {
        f.a(list, list2, null, i, i2, 1, feedListResultListener);
    }

    public static void a(boolean z) {
        b = z;
    }
}
