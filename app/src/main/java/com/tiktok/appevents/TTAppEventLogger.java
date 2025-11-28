package com.tiktok.appevents;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTAppEvent;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.appevents.edp.TTEDPEventTrack;
import com.tiktok.unity.TTUnityBridge;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTHandlerUtil;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TTAppEventLogger {
    public static final String NETWORK_IS_TURNED_OFF = "SDK can't send tracking events to server, it will be cached locally, and will be sent in batches only after startTracking";
    static final String SKIP_FLUSHING_BECAUSE_GLOBAL_CONFIG_IS_NOT_FETCHED = "Skip flushing because global config is not fetched";
    static final String SKIP_FLUSHING_BECAUSE_GLOBAL_SWITCH_IS_TURNED_OFF = "Skip flushing because global switch is turned off";
    static final String TAG = "com.tiktok.appevents.TTAppEventLogger";
    static final int THRESHOLD = 100;
    private static int TIME_BUFFER = 0;
    public static boolean autoTrackPaymentEnable = true;
    public static boolean autoTrackRetentionEnable = true;
    static int totalDumped;
    final TTAutoEventsManager autoEventsManager;
    int counter;
    final List<TTConst.AutoEvents> disabledEvents;
    Lifecycle lifecycle;
    final boolean lifecycleTrackEnable;
    static ScheduledExecutorService eventLoop = Executors.newSingleThreadScheduledExecutor(new TTThreadFactory());
    static ScheduledExecutorService timerService = Executors.newSingleThreadScheduledExecutor(new TTThreadFactory());
    static boolean metricsEnabled = true;
    private static final TTLifecycleListener mLifecycleListener = new TTLifecycleListener();
    int flushId = 0;
    ScheduledFuture<?> future = null;
    ScheduledFuture<?> timeFuture = null;
    private final Runnable batchFlush = new Runnable() { // from class: com.tiktok.appevents.O0oOOŲO0oOOࢲŲ
        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            TTAppEventLogger.m13327oOoOoOoO(this.f15118oOOoooOOoo);
        }
    };
    Handler uiThreadHandler = new Handler(Looper.getMainLooper());
    private Runnable heartRunnable = new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                TTAppEventLogger.this.startHeart();
                if (!TTActivityLifecycleCallbacksListener.isBackground() && TikTokBusinessSdk.isGlobalConfigFetched().booleanValue() && TikTokBusinessSdk.isSystemActivated()) {
                    TikTokBusinessSdk.getAppEventLogger().monitorMetric("session_activity", TTUtil.getMetaWithTS(Long.valueOf(System.currentTimeMillis())), null);
                }
            } catch (Throwable unused) {
            }
        }
    };
    TTLogger logger = new TTLogger(TAG, TikTokBusinessSdk.getLogLevel());

    public enum FlushReason {
        THRESHOLD,
        TIMER,
        START_UP,
        FORCE_FLUSH,
        IDENTIFY,
        LOGOUT
    }

    public TTAppEventLogger(boolean z, List<TTConst.AutoEvents> list, int i, boolean z2) {
        this.lifecycleTrackEnable = z;
        this.disabledEvents = list;
        TIME_BUFFER = i;
        this.counter = i;
        this.lifecycle = ProcessLifecycleOwner.get().getLifecycle();
        if (z2) {
            metricsEnabled = false;
        }
        final TTActivityLifecycleCallbacksListener tTActivityLifecycleCallbacksListener = new TTActivityLifecycleCallbacksListener(this);
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.lifecycle.addObserver(tTActivityLifecycleCallbacksListener);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.2
                    @Override // java.lang.Runnable
                    public void run() {
                        TTAppEventLogger.this.lifecycle.addObserver(tTActivityLifecycleCallbacksListener);
                    }
                });
            }
            TikTokBusinessSdk.getApplicationContext().registerActivityLifecycleCallbacks(mLifecycleListener);
        } catch (Throwable unused) {
        }
        this.autoEventsManager = new TTAutoEventsManager(this);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static /* synthetic */ void m13318O000oO000o(TTAppEventLogger tTAppEventLogger, List list) throws JSONException {
        tTAppEventLogger.getClass();
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TTPurchaseInfo tTPurchaseInfo = (TTPurchaseInfo) it.next();
            JSONObject purchaseProps = TTInAppPurchaseManager.getPurchaseProps(tTPurchaseInfo);
            if (purchaseProps != null) {
                tTAppEventLogger.track(TTContentsEventConstants.ContentsEventName.EVENT_NAME_PURCHASE, purchaseProps, tTPurchaseInfo.getEventId());
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static /* synthetic */ void m13319O00ooO00oo(TTAppEventLogger tTAppEventLogger) throws JSONException {
        tTAppEventLogger.getClass();
        try {
            try {
                tTAppEventLogger.logger.info("Fetching global config....", new Object[0]);
                JSONObject businessSDKConfig = TTRequest.getBusinessSDKConfig();
                if (businessSDKConfig == null) {
                    tTAppEventLogger.logger.info("Opt out of initGlobalConfig because global config is null, api returns error", new Object[0]);
                    if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                        return;
                    }
                } else {
                    JSONObject jSONObject = (JSONObject) businessSDKConfig.get("business_sdk_config");
                    boolean z = jSONObject.getBoolean(EDPConfig.ConfigConst.ENABLE_SDK);
                    Boolean boolValueOf = Boolean.valueOf(z);
                    String string = jSONObject.getString("available_version");
                    String string2 = jSONObject.getString("domain");
                    boolean zOptBoolean = jSONObject.optBoolean("enable_debug_mode", false);
                    TikTokBusinessSdk.setSdkGlobalSwitch(boolValueOf);
                    tTAppEventLogger.logger.debug("enable_sdk=" + boolValueOf, new Object[0]);
                    if (!z) {
                        tTAppEventLogger.logger.info("Clear all events and stop timers because global switch is not turned on", new Object[0]);
                        tTAppEventLogger.clearAllImmediately();
                    }
                    if (zOptBoolean) {
                        TikTokBusinessSdk.enableDebugMode();
                    } else {
                        TikTokBusinessSdk.disableDebugMode();
                    }
                    TikTokBusinessSdk.setApiAvailableVersion(string);
                    TikTokBusinessSdk.setApiTrackDomain(string2);
                    tTAppEventLogger.logger.debug("available_version=" + string, new Object[0]);
                    TikTokBusinessSdk.setGlobalConfigFetched();
                    autoTrackRetentionEnable = jSONObject.optBoolean("auto_track_Retention_enable");
                    autoTrackPaymentEnable = jSONObject.optBoolean("auto_track_Payment_enable");
                    TTUnityBridge.setConfigCallback(businessSDKConfig);
                    EDPConfig.optConfig(jSONObject.optJSONObject(EDPConfig.ConfigConst.EDP_NATIVE_SDK_CONFIG));
                    if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                        return;
                    }
                }
                TikTokBusinessSdk.isActivatedLogicRun = true;
                tTAppEventLogger.activateSdk();
            } catch (JSONException e) {
                e.printStackTrace();
                tTAppEventLogger.logger.warn("Errors happened during initGlobalConfig because the structure of api result is not correct", new Object[0]);
                if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                    return;
                }
                TikTokBusinessSdk.isActivatedLogicRun = true;
                tTAppEventLogger.activateSdk();
            } catch (Exception e2) {
                tTAppEventLogger.logger.warn("Errors occurred during initGlobalConfig because of " + e2.getMessage(), new Object[0]);
                e2.printStackTrace();
                if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                    return;
                }
                TikTokBusinessSdk.isActivatedLogicRun = true;
                tTAppEventLogger.activateSdk();
            }
        } catch (Throwable th) {
            if (TikTokBusinessSdk.isSystemActivated() && !TikTokBusinessSdk.isActivatedLogicRun) {
                TikTokBusinessSdk.isActivatedLogicRun = true;
                tTAppEventLogger.activateSdk();
            }
            throw th;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static /* synthetic */ void m13321O0OOoO0OOo(TTAppEventLogger tTAppEventLogger, TTAppEvent tTAppEvent, boolean z, JSONObject jSONObject, TTAppEvent.TTAppEventType tTAppEventType, String str, String str2) {
        tTAppEventLogger.getClass();
        if (tTAppEvent == null) {
            if (z) {
                try {
                    jSONObject.put("track_source", "edp");
                } catch (Throwable unused) {
                    return;
                }
            }
            tTAppEvent = new TTAppEvent(tTAppEventType, str, jSONObject.toString(), str2, TikTokBusinessSdk.getTTAppIds());
        }
        if (z) {
            TTEdpAppEventsQueue.addEvent(tTAppEvent);
        } else {
            TTAppEventsQueue.addEvent(tTAppEvent);
        }
        if (TTAppEventsQueue.size() + TTEdpAppEventsQueue.size() > 100) {
            tTAppEventLogger.flush(FlushReason.THRESHOLD);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static /* synthetic */ void m13322O0Oo0O0Oo0(TikTokBusinessSdk.FetchDeferredDeeplinkCompletion fetchDeferredDeeplinkCompletion) {
        try {
            JSONObject jSONObject = new JSONObject(TTRequest.fetchDeferredDeeplinkWithCompletion());
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optJSONObject("data").optString("ddl");
            if (iOptInt != 0 || TextUtils.isEmpty(strOptString)) {
                fetchDeferredDeeplinkCompletion.completion("", new ErrorData(iOptInt, jSONObject.optString(PglCryptUtils.KEY_MESSAGE, "")));
            } else {
                fetchDeferredDeeplinkCompletion.completion(strOptString, null);
            }
        } catch (Throwable unused) {
            fetchDeferredDeeplinkCompletion.completion("", new ErrorData(-2, ErrorData.TT_DDL_MSG_HTTP_ERROR));
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static /* synthetic */ void m13324O0o00O0o00(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3 = TTRequestBuilder.getHealthMonitorBase();
        } catch (Exception unused) {
        }
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("type", "metric");
            jSONObject4.put("name", str);
            if (jSONObject != null) {
                jSONObject4.put(Constants.REFERRER_API_META, jSONObject);
            }
            if (jSONObject2 != null) {
                jSONObject4.put("extra", jSONObject2);
            }
            jSONObject3.put("monitor", jSONObject4);
        } catch (Exception unused2) {
        }
        TTCrashHandler.retryLater(jSONObject3);
    }

    private void activateSdk() throws JSONException {
        this.autoEventsManager.trackOnAppOpenEvents();
        startScheduler();
        flush(FlushReason.START_UP);
        TTEDPEventTrack.trackFirstAppLaunch();
    }

    private void addToLater(Runnable runnable, int i) {
        try {
            eventLoop.schedule(runnable, i, TimeUnit.SECONDS);
        } catch (Throwable th) {
            onExecuteFailed(runnable, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addToTask(final TTAppEvent tTAppEvent, final TTAppEvent.TTAppEventType tTAppEventType, final String str, @Nullable final JSONObject jSONObject, final String str2, final boolean z) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.m13321O0OOoO0OOo(this.f15132oOOoooOOoo, tTAppEvent, z, jSONObject, tTAppEventType, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllImmediately() {
        TTAppEventsQueue.clearAll();
        TTEdpAppEventsQueue.clearAll();
        TTAppEventStorage.clearAll();
    }

    private void doStartScheduler(final int i, boolean z) {
        try {
            if (this.future == null) {
                this.future = eventLoop.scheduleAtFixedRate(this.batchFlush, z ? 0L : i, i, TimeUnit.SECONDS);
            }
            if (this.timeFuture != null || TikTokBusinessSdk.nextTimeFlushListener == null) {
                return;
            }
            this.counter = i;
            this.timeFuture = timerService.scheduleAtFixedRate(new Runnable() { // from class: com.tiktok.appevents.O0oO0űO0oO0ƙű
                @Override // java.lang.Runnable
                public final void run() {
                    TTAppEventLogger.m13326oOOoooOOoo(this.f15117oOOoooOOoo, i);
                }
            }, 0L, 1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            TikTokBusinessSdk.setSdkGlobalSwitch(Boolean.FALSE);
        }
    }

    public static List<TTAppEvent> getSuccessfulEvents() {
        return TTRequest.getSuccessfullySentRequests();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ void m13326oOOoooOOoo(TTAppEventLogger tTAppEventLogger, int i) {
        tTAppEventLogger.getClass();
        TikTokBusinessSdk.nextTimeFlushListener.timeLeft(tTAppEventLogger.counter);
        if (tTAppEventLogger.counter == 0) {
            tTAppEventLogger.counter = i;
        }
        tTAppEventLogger.counter--;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ void m13327oOoOoOoO(TTAppEventLogger tTAppEventLogger) throws JSONException {
        tTAppEventLogger.getClass();
        tTAppEventLogger.flush(FlushReason.TIMER);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m13329oOooooOooo(TikTokBusinessSdk.TTInitCallback tTInitCallback, AtomicBoolean atomicBoolean) {
        try {
            if (!TextUtils.isEmpty(TikTokBusinessSdk.getTTAppId()) && !TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
                atomicBoolean.set(true);
                if (tTInitCallback != null) {
                    tTInitCallback.success();
                    return;
                }
                return;
            }
            if (tTInitCallback != null) {
                tTInitCallback.fail(-2, TTConst.ERROR_MESSAGE_INVALID_ID);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void onExecuteFailed(Runnable runnable, Throwable th) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.logger.error(th, "Runnable execute error", new Object[0]);
        }
    }

    private void trackEvent(final TTAppEvent.TTAppEventType tTAppEventType, final String str, @Nullable JSONObject jSONObject, final String str2, final boolean z) {
        if (!TikTokBusinessSdk.isSystemActivated() || TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
            return;
        }
        try {
            if ("enhanced_data_postback".equals(jSONObject.optString("monitor_type", ""))) {
                TTEDPEventTrack.trackUnityEvent(str, jSONObject);
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        final JSONObject jSONObject2 = jSONObject;
        if (TikTokBusinessSdk.isEnableDebugMode().booleanValue()) {
            this.uiThreadHandler.post(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (z) {
                            jSONObject2.put("track_source", "edp");
                        }
                        TTAppEvent tTAppEvent = new TTAppEvent(tTAppEventType, str, jSONObject2.toString(), str2, TikTokBusinessSdk.getTTAppIds());
                        tTAppEvent.setScreenShot();
                        TTAppEventLogger.this.addToTask(tTAppEvent, null, null, null, null, z);
                    } catch (Throwable unused) {
                    }
                }
            });
        } else {
            addToTask(null, tTAppEventType, str, jSONObject2, str2, z);
        }
    }

    public void addToQ(Runnable runnable) {
        try {
            eventLoop.execute(runnable);
        } catch (Throwable th) {
            onExecuteFailed(runnable, th);
        }
    }

    public void clearAll() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.O0o0oůO0o0oͻů
            @Override // java.lang.Runnable
            public final void run() {
                this.f15115oOOoooOOoo.clearAllImmediately();
            }
        });
    }

    public void closeHeart() {
        TTHandlerUtil.getInstance().removeCallbacks(this.heartRunnable);
    }

    public void destroy() {
        TTAppEventsQueue.clearAll();
        TTEdpAppEventsQueue.clearAll();
        stopScheduler();
    }

    public void fetchDeferredDeeplinkWithCompletion(final TikTokBusinessSdk.FetchDeferredDeeplinkCompletion fetchDeferredDeeplinkCompletion) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.O0o00ŬO0o00̹Ŭ
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.m13322O0Oo0O0Oo0(fetchDeferredDeeplinkCompletion);
            }
        });
    }

    public void fetchGlobalConfig(int i) {
        addToLater(new Runnable() { // from class: com.tiktok.appevents.O0oo0ŴO0oo0ဉŴ
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                TTAppEventLogger.m13319O00ooO00oo(this.f15122oOOoooOOoo);
            }
        }, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void flush(com.tiktok.appevents.TTAppEventLogger.FlushReason r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tiktok.appevents.TTAppEventLogger.flush(com.tiktok.appevents.TTAppEventLogger$FlushReason):void");
    }

    public void flushWithReason(final FlushReason flushReason) {
        this.logger.debug(flushReason.name() + " triggered flush", new Object[0]);
        addToQ(new Runnable() { // from class: com.tiktok.appevents.O0ooŵO0ooॷŵ
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.f15124oOOoooOOoo.flush(flushReason);
            }
        });
    }

    public void forceFlush() {
        flushWithReason(FlushReason.FORCE_FLUSH);
    }

    public boolean identify(String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        TTUserInfo tTUserInfo = TTUserInfo.sharedInstance;
        if (tTUserInfo.isIdentified()) {
            this.logger.warn("SDK is already identified, if you want to switch to anotheruser account, plz call TiktokBusinessSDK.logout() first and then identify", new Object[0]);
            return false;
        }
        tTUserInfo.setIdentified();
        if (!TextUtils.isEmpty(str)) {
            tTUserInfo.setExternalId(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            tTUserInfo.setExternalUserName(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            tTUserInfo.setPhoneNumber(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            tTUserInfo.setEmail(str4);
        }
        trackEvent(TTAppEvent.TTAppEventType.identify, null, null, null, false);
        flushWithReason(FlushReason.IDENTIFY);
        return true;
    }

    public void initConfig(long j, final TikTokBusinessSdk.TTInitCallback tTInitCallback, final AtomicBoolean atomicBoolean) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.oOoOŞoOoO๓Ş
            @Override // java.lang.Runnable
            public final void run() {
                this.f15125oOOoooOOoo.startHeart();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.oOOooşoOOooವş
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initAppSessionId();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.O000oŠO000o͗Š
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initInstallReferrer();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.O00ooťO00ooӂť
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.updateSensigInfo();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.O0O0oŦO0O0oࢼŦ
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initUserAgent();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.O0OOoŨO0OOoચŨ
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventsQueue.clearAll();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.O0Oo0ũO0Oo0ಒũ
            @Override // java.lang.Runnable
            public final void run() {
                TTEdpAppEventsQueue.clearAll();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.O0OooūO0Oooېū
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.m13329oOooooOooo(tTInitCallback, atomicBoolean);
            }
        });
        fetchGlobalConfig(0);
        monitorMetric("init_start", TTUtil.getMetaWithTS(Long.valueOf(j)), null);
    }

    public void logout() {
        TTUserInfo.reset(TikTokBusinessSdk.getApplicationContext(), true);
        flushWithReason(FlushReason.LOGOUT);
    }

    public void monitorMetric(@NonNull final String str, @Nullable final JSONObject jSONObject, @Nullable final JSONObject jSONObject2) {
        if (metricsEnabled) {
            addToQ(new Runnable() { // from class: com.tiktok.appevents.O0oOoųO0oOoৈų
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    TTAppEventLogger.m13324O0o00O0o00(str, jSONObject, jSONObject2);
                }
            });
        }
    }

    public void persistEvents() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.OOOoźOOOoօź
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventStorage.persist(null);
            }
        });
    }

    public void persistMonitor() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.O0oooŷO0oooـŷ
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                TTCrashHandler.persistToFile();
            }
        });
    }

    public void restartScheduler() {
        int i = TIME_BUFFER;
        if (i != 0) {
            doStartScheduler(i, true);
        }
    }

    public void startHeart() {
        TTHandlerUtil.getInstance().removeCallbacks(this.heartRunnable);
        TTHandlerUtil.getInstance().postDelayed(this.heartRunnable, 60000L);
    }

    public void startScheduler() {
        int i = TIME_BUFFER;
        if (i != 0) {
            doStartScheduler(i, false);
        }
    }

    public void stopScheduler() {
        try {
            ScheduledFuture<?> scheduledFuture = this.future;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.future = null;
            }
            ScheduledFuture<?> scheduledFuture2 = this.timeFuture;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(false);
                this.timeFuture = null;
            }
        } catch (Throwable th) {
            this.logger.error(th, "stop scheduler exception", new Object[0]);
        }
    }

    public void track(String str, @Nullable JSONObject jSONObject) {
        trackEvent(TTAppEvent.TTAppEventType.track, str, jSONObject, null, false);
    }

    public void trackEdp(String str, @Nullable JSONObject jSONObject, String str2) {
        trackEvent(TTAppEvent.TTAppEventType.track, str, jSONObject, str2, true);
    }

    public void trackPurchase(final List<TTPurchaseInfo> list) {
        if (TikTokBusinessSdk.isSystemActivated()) {
            addToQ(new Runnable() { // from class: com.tiktok.appevents.O0o0OŮO0o0OࢎŮ
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    TTAppEventLogger.m13318O000oO000o(this.f15114oOOoooOOoo, list);
                }
            });
        } else {
            this.logger.info("Global switch is off, ignore track purchase", new Object[0]);
        }
    }

    public void track(String str, @Nullable JSONObject jSONObject, String str2) {
        trackEvent(TTAppEvent.TTAppEventType.track, str, jSONObject, str2, false);
    }
}
