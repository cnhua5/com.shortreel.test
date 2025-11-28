package com.alex;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.camera.video.AudioStats;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.ss.ttvideoengine.model.SubInfo;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUAdapterLogUtil;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.api.TUSDKGlobalSetting;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.o0.n0;
import com.thinkup.network.applovin.ApplovinTUInitManager;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AlexMaxInitManager extends TUInitMediation {
    private static final int MAX_CHECKS = 7;
    private static final int MSG_CHECK = 1;
    private static final String TAG = "AlexMaxInitManager";
    private static volatile AlexMaxInitManager sInstance;
    private Handler backgroundHandler;
    private Method getAppLovinSDKMethod;
    private Object initManagerInstance;
    private Method initSDKMediationAppLovinMethod;
    Map<String, Map<String, AlexMaxBiddingInfo>> mAdCacheMap;
    private AppLovinSdk mAppLovinSdk;
    HandlerThread mHandlerThread;
    private List<MediationInitCallback> mListeners;
    private String mSdkKey;
    private Method setIsAgeRestrictedUserMethod;
    private Object mLock = new Object();
    private Boolean mMute = null;
    private AtomicBoolean mIsLoading = new AtomicBoolean(false);
    AtomicBoolean mHasCallbackInit = new AtomicBoolean();
    private final String APPLOVIN_MEDIATION_INIT_MANAGER = "com.thinkup.network.applovin.ApplovinTUInitManager";
    private int checkCount = 0;

    public class a extends Handler {
        final /* synthetic */ AppLovinSdk a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper, AppLovinSdk appLovinSdk) {
            super(looper);
            this.a = appLovinSdk;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                if (AlexMaxInitManager.this.mHasCallbackInit.get()) {
                    TUAdapterLogUtil.i(AlexMaxInitManager.TAG, "onTick: has callback init, return", new Object[0]);
                    return;
                }
                if (this.a.isInitialized()) {
                    TUAdapterLogUtil.i(AlexMaxInitManager.TAG, "onTick: callback init", new Object[0]);
                    if (AlexMaxInitManager.this.mHasCallbackInit.compareAndSet(false, true)) {
                        AlexMaxInitManager.this.mAppLovinSdk = this.a;
                        AlexMaxInitManager.this.mIsLoading.set(false);
                        AlexMaxInitManager.this.callbackResult("");
                        return;
                    }
                    return;
                }
                TUAdapterLogUtil.i(AlexMaxInitManager.TAG, "onTick: isInitialized = false", new Object[0]);
                AlexMaxInitManager.access$408(AlexMaxInitManager.this);
                if (AlexMaxInitManager.this.checkCount < 7) {
                    sendEmptyMessageDelayed(1, 1000L);
                } else if (AlexMaxInitManager.this.mHasCallbackInit.compareAndSet(false, true)) {
                    TUAdapterLogUtil.e(AlexMaxInitManager.TAG, "onFinish: callback timeout", new Object[0]);
                    AlexMaxInitManager.this.mIsLoading.set(false);
                    AlexMaxInitManager.this.callbackResult("init timeout");
                }
            }
        }
    }

    public class b implements AppLovinSdk.SdkInitializationListener {
        final /* synthetic */ AppLovinSdk a;

        public b(AppLovinSdk appLovinSdk) {
            this.a = appLovinSdk;
        }

        @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
        public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
            if (AlexMaxInitManager.this.mHasCallbackInit.compareAndSet(false, true)) {
                AlexMaxInitManager.this.mAppLovinSdk = this.a;
                AlexMaxInitManager.this.mIsLoading.set(false);
                AlexMaxInitManager.this.callbackResult("");
            }
        }
    }

    private AlexMaxInitManager() {
        initByTUInitManagerState();
    }

    public static /* synthetic */ int access$408(AlexMaxInitManager alexMaxInitManager) {
        int i = alexMaxInitManager.checkCount;
        alexMaxInitManager.checkCount = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackResult(String str) {
        try {
            Handler handler = this.backgroundHandler;
            if (handler != null) {
                handler.removeMessages(1);
            }
            HandlerThread handlerThread = this.mHandlerThread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
        } catch (Throwable unused) {
        }
        synchronized (this.mLock) {
            try {
                List<MediationInitCallback> list = this.mListeners;
                if (list != null && list.size() > 0) {
                    ArrayList<MediationInitCallback> arrayList = new ArrayList(this.mListeners);
                    this.mListeners.clear();
                    for (MediationInitCallback mediationInitCallback : arrayList) {
                        try {
                        } catch (Throwable th) {
                            if (mediationInitCallback != null) {
                                mediationInitCallback.onFail(th.getMessage());
                            }
                        }
                        if (!TextUtils.isEmpty(str)) {
                            if (mediationInitCallback != null) {
                                mediationInitCallback.onFail(str);
                                return;
                            }
                            return;
                        } else if (mediationInitCallback != null) {
                            mediationInitCallback.onSuccess();
                        }
                    }
                }
            } finally {
            }
        }
    }

    private Object getAppLovinInitManagerInstance() {
        Object obj = this.initManagerInstance;
        if (obj != null) {
            return obj;
        }
        try {
            int i = ApplovinTUInitManager.f15109oOooOoOooO;
            Constructor declaredConstructor = ApplovinTUInitManager.class.asSubclass(TUInitMediation.class).getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            TUInitMediation tUInitMediation = (TUInitMediation) declaredConstructor.newInstance(null);
            return tUInitMediation.getClass().getMethod(Constants.GET_INSTANCE, null).invoke(tUInitMediation, null);
        } catch (Throwable th) {
            TUAdapterLogUtil.e(TAG, "initSDK", th);
            return null;
        }
    }

    public static AlexMaxInitManager getInstance() {
        if (sInstance == null) {
            synchronized (AlexMaxInitManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AlexMaxInitManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private void handleDisableAdUnitIds(String str, AppLovinSdkSettings appLovinSdkSettings, int i) {
        String[] strArrSplit;
        ArrayList<String> arrayList = new ArrayList();
        Map<String, String> extraParameters = appLovinSdkSettings.getExtraParameters();
        String strSubstring = "";
        String str2 = extraParameters != null ? extraParameters.get("disable_b2b_ad_unit_ids") : "";
        printLog(TAG, "disableAutoLoad: origin disableAdUnitIds=" + str2);
        if (!TextUtils.isEmpty(str2) && (strArrSplit = str2.split(",")) != null) {
            for (String str3 : strArrSplit) {
                arrayList.add(str3);
            }
        }
        if (i == 1) {
            printLog(TAG, "disableAutoLoad: remove id, because switch is on: " + str);
            arrayList.remove(str);
        } else if (i == 2 && !arrayList.contains(str)) {
            printLog(TAG, "disableAutoLoad: add id, because switch is off: " + str);
            arrayList.add(str);
        }
        if (!arrayList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (String str4 : arrayList) {
                sb.append(",");
                sb.append(str4);
            }
            strSubstring = sb.substring(1);
        }
        printLog(TAG, "disableAutoLoad: final disableAdUnitIds=" + strSubstring);
        appLovinSdkSettings.setExtraParameter("disable_b2b_ad_unit_ids", strSubstring);
    }

    private void initByTUInitManagerState() {
        try {
            Object appLovinInitManagerInstance = getAppLovinInitManagerInstance();
            this.initManagerInstance = appLovinInitManagerInstance;
            if (appLovinInitManagerInstance != null) {
                this.initSDKMediationAppLovinMethod = appLovinInitManagerInstance.getClass().getMethod("initSDK", Context.class, Map.class, MediationInitCallback.class);
                this.getAppLovinSDKMethod = this.initManagerInstance.getClass().getMethod("getAppLovinSDK", null);
            }
        } catch (Throwable th) {
            if (TUSDK.isNetworkLogDebug()) {
                th.printStackTrace();
            }
        }
    }

    private void prepareDynameicUnit(AppLovinSdkSettings appLovinSdkSettings, Map<String, Object> map) {
        String strSubstring;
        Object maxUnitInfoObj;
        try {
            maxUnitInfoObj = AlexMaxConst.getMaxUnitInfoObj(map);
        } catch (Throwable unused) {
        }
        JSONObject jSONObject = maxUnitInfoObj != null ? (JSONObject) maxUnitInfoObj : null;
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("0");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("1");
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("3");
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("4");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            strSubstring = "";
        } else {
            strSubstring = "";
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                strSubstring = strSubstring + jSONArrayOptJSONArray.optString(i) + ",";
            }
        }
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                strSubstring = strSubstring + jSONArrayOptJSONArray2.optString(i2) + ",";
            }
        }
        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                strSubstring = strSubstring + jSONArrayOptJSONArray3.optString(i3) + ",";
            }
        }
        if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                strSubstring = strSubstring + jSONArrayOptJSONArray4.optString(i4) + ",";
            }
        }
        if (strSubstring.endsWith(",")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        appLovinSdkSettings.setExtraParameter("disable_b2b_ad_unit_ids", strSubstring);
        String strSubstring2 = jSONObject.has("0") ? "" + MaxAdFormat.NATIVE.getLabel() + "," : "";
        if (jSONObject.has("1")) {
            strSubstring2 = strSubstring2 + MaxAdFormat.REWARDED.getLabel() + ",";
        }
        if (jSONObject.has("2")) {
            strSubstring2 = (strSubstring2 + MaxAdFormat.BANNER.getLabel() + ",") + MaxAdFormat.MREC.getLabel() + ",";
        }
        if (jSONObject.has("3")) {
            strSubstring2 = strSubstring2 + MaxAdFormat.INTERSTITIAL.getLabel() + ",";
        }
        if (jSONObject.has("4")) {
            strSubstring2 = strSubstring2 + MaxAdFormat.APP_OPEN.getLabel() + ",";
        }
        if (strSubstring2.endsWith(",")) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
        }
        appLovinSdkSettings.setExtraParameter("disable_auto_retry_ad_formats", strSubstring2);
    }

    private void prepareUserId(AppLovinSdkSettings appLovinSdkSettings) {
        try {
            String userId = getUserId();
            if (TextUtils.isEmpty(userId)) {
                return;
            }
            appLovinSdkSettings.setUserIdentifier(userId);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void printLog(String str, String str2) {
        if (TUSDK.isNetworkLogDebug()) {
            Log.e(str, str2);
        }
    }

    public synchronized Map.Entry<String, AlexMaxBiddingInfo> checkC2SCacheOffer(String str) {
        Map<String, AlexMaxBiddingInfo> map;
        Map<String, Map<String, AlexMaxBiddingInfo>> map2 = this.mAdCacheMap;
        if (map2 != null && (map = map2.get(str)) != null) {
            Iterator<Map.Entry<String, AlexMaxBiddingInfo>> it = map.entrySet().iterator();
            if (it.hasNext()) {
                return it.next();
            }
        }
        return null;
    }

    public AppLovinSdk getApplovinSdk() {
        AppLovinSdk appLovinSdk = this.mAppLovinSdk;
        if (appLovinSdk != null) {
            return appLovinSdk;
        }
        try {
            Method method = this.getAppLovinSDKMethod;
            if (method != null) {
                Object objInvoke = method.invoke(this.initManagerInstance, null);
                TUAdapterLogUtil.i(TAG, "getApplovinSdk, by applovin init manager, obj=" + objInvoke, new Object[0]);
                if (objInvoke instanceof AppLovinSdk) {
                    this.mAppLovinSdk = (AppLovinSdk) objInvoke;
                }
            }
        } catch (Throwable th) {
            TUAdapterLogUtil.e(TAG, "getApplovinSdk error", th);
        }
        return this.mAppLovinSdk;
    }

    public double getMaxAdEcpm(MaxAd maxAd) {
        return maxAd == null ? AudioStats.AUDIO_AMPLITUDE_NONE : maxAd.getRevenue() * 1000.0d;
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkName() {
        return "Max";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkSDKClass() {
        return "com.applovin.sdk.AppLovinSdk";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkVersion() {
        return AlexMaxConst.getNetworkVersion();
    }

    public String getToken() {
        return UUID.randomUUID().toString();
    }

    public synchronized void handleAutoLoad(String str, String str2) {
        AppLovinSdkSettings settings;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AppLovinSdk applovinSdk = getApplovinSdk();
        if (applovinSdk != null && (settings = applovinSdk.getSettings()) != null) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    handleDisableAdUnitIds(str, settings, new JSONObject(str2).optInt("auto_load_sw", 1));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                return;
            }
            printLog(TAG, "disableAutoLoad: " + str + ", customExt is empty, open auto load");
            handleDisableAdUnitIds(str, settings, 1);
            return;
        }
        printLog(TAG, "disableAutoLoad: settings is null, do nothing!!!");
    }

    public Map<String, Object> handleMaxAd(MaxAd maxAd) {
        if (maxAd == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("Revenue", Double.valueOf(maxAd.getRevenue()));
        map.put("AdUnitId", maxAd.getAdUnitId());
        map.put("CreativeId", maxAd.getCreativeId());
        map.put(SubInfo.KEY_FORMAT, maxAd.getFormat().getLabel());
        map.put("NetworkName", maxAd.getNetworkName());
        map.put("NetworkPlacement", maxAd.getNetworkPlacement());
        map.put(n0.o, maxAd.getPlacement());
        AppLovinSdk appLovinSdk = this.mAppLovinSdk;
        String countryCode = appLovinSdk != null ? appLovinSdk.getConfiguration().getCountryCode() : "";
        map.put("CountryCode", countryCode);
        map.put(AlexMaxConst.KEY_REVENUE, Double.valueOf(maxAd.getRevenue()));
        map.put(AlexMaxConst.KEY_AD_UNIT_ID, maxAd.getAdUnitId());
        map.put("creative_id", maxAd.getCreativeId());
        map.put("format", maxAd.getFormat().getLabel());
        map.put("network_name", maxAd.getNetworkName());
        map.put(AlexMaxConst.KEY_NETWORK_PLACEMENT_ID, maxAd.getNetworkPlacement());
        map.put(AlexMaxConst.KEY_PLACEMENT, maxAd.getPlacement());
        map.put("country_code", countryCode);
        return map;
    }

    public synchronized void initSDK(Context context, Map<String, Object> map) {
        initSDK(context, map, null);
    }

    public synchronized AlexMaxBiddingInfo requestC2SOffer(String str, String str2) {
        Map<String, AlexMaxBiddingInfo> map;
        Map<String, Map<String, AlexMaxBiddingInfo>> map2 = this.mAdCacheMap;
        if (map2 == null || (map = map2.get(str)) == null) {
            return null;
        }
        return map.remove(str2);
    }

    public synchronized String saveC2SOffer(String str, Object obj, MaxAd maxAd) {
        String string;
        try {
            if (this.mAdCacheMap == null) {
                this.mAdCacheMap = new ConcurrentHashMap(3);
            }
            Map<String, AlexMaxBiddingInfo> concurrentHashMap = this.mAdCacheMap.get(str);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap<>(2);
                this.mAdCacheMap.put(str, concurrentHashMap);
            }
            concurrentHashMap.clear();
            string = UUID.randomUUID().toString();
            concurrentHashMap.put(string, new AlexMaxBiddingInfo(obj, maxAd));
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }

    public void setMute(boolean z) {
        try {
            this.mMute = Boolean.valueOf(z);
            AppLovinSdk applovinSdk = getApplovinSdk();
            if (applovinSdk != null) {
                applovinSdk.getSettings().setMuted(z);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        try {
            AppLovinPrivacySettings.setHasUserConsent(z);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public synchronized void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        String str = (String) map.get(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY);
        if (this.initSDKMediationAppLovinMethod == null) {
            try {
                boolean booleanFromMap = TUInitMediation.getBooleanFromMap(map, mo.oon.oo);
                if (AppLovinSdk.VERSION_CODE < 13000000) {
                    try {
                        if (this.setIsAgeRestrictedUserMethod == null) {
                            this.setIsAgeRestrictedUserMethod = AppLovinPrivacySettings.class.getDeclaredMethod("setIsAgeRestrictedUser", Boolean.TYPE, Context.class);
                        }
                        this.setIsAgeRestrictedUserMethod.setAccessible(true);
                        this.setIsAgeRestrictedUserMethod.invoke(null, Boolean.valueOf(booleanFromMap), context);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } else if (booleanFromMap) {
                    if (mediationInitCallback != null) {
                        mediationInitCallback.onFail("AppLovin SDK 13.0.0 or higher does not support child users.");
                    }
                    return;
                }
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(this.mSdkKey) || !TextUtils.equals(this.mSdkKey, str)) {
                this.mSdkKey = str;
            }
            try {
                if (((Boolean) map.get(mo.oon.o0)).booleanValue()) {
                    AppLovinPrivacySettings.setDoNotSell(true);
                } else {
                    AppLovinPrivacySettings.setDoNotSell(false);
                }
            } catch (Throwable unused2) {
            }
            AppLovinSdk appLovinSdk = this.mAppLovinSdk;
            if (appLovinSdk != null) {
                AppLovinSdkSettings settings = appLovinSdk.getSettings();
                if (settings != null) {
                    prepareUserId(settings);
                    prepareDynameicUnit(settings, map);
                }
                if (mediationInitCallback != null) {
                    mediationInitCallback.onSuccess();
                }
                return;
            }
            AppLovinSdk appLovinSdk2 = AppLovinSdk.getInstance(context);
            AppLovinSdkSettings settings2 = appLovinSdk2.getSettings();
            if (settings2 != null) {
                prepareUserId(settings2);
                prepareDynameicUnit(settings2, map);
                settings2.setVerboseLogging(TUSDK.isNetworkLogDebug());
                Boolean bool = TUSDKGlobalSetting.isGlobalMute;
                if (bool != null || (bool = this.mMute) != null) {
                    settings2.setMuted(bool.booleanValue());
                }
            }
            if (appLovinSdk2.isInitialized()) {
                this.mAppLovinSdk = appLovinSdk2;
                if (mediationInitCallback != null) {
                    mediationInitCallback.onSuccess();
                }
                callbackResult("");
                return;
            }
            synchronized (this.mLock) {
                try {
                    if (this.mListeners == null) {
                        this.mListeners = new ArrayList();
                    }
                    if (mediationInitCallback != null) {
                        this.mListeners.add(mediationInitCallback);
                    }
                } finally {
                }
            }
            if (this.mIsLoading.get()) {
                return;
            }
            this.mIsLoading.set(true);
            AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfigurationBuild = AppLovinSdkInitializationConfiguration.builder(str).setMediationProvider(AppLovinMediationProvider.MAX).build();
            this.checkCount = 0;
            HandlerThread handlerThread = new HandlerThread("alex_max_init");
            this.mHandlerThread = handlerThread;
            handlerThread.start();
            a aVar = new a(this.mHandlerThread.getLooper(), appLovinSdk2);
            this.backgroundHandler = aVar;
            aVar.sendEmptyMessageDelayed(1, 1000L);
            appLovinSdk2.initialize(appLovinSdkInitializationConfigurationBuild, new b(appLovinSdk2));
            return;
        }
        try {
            map.put("sdkkey", str);
            TUAdapterLogUtil.i(TAG, "initSDK, by applovin init manager", new Object[0]);
            this.initSDKMediationAppLovinMethod.invoke(this.initManagerInstance, context, map, mediationInitCallback);
            return;
        } catch (Throwable th2) {
            TUAdapterLogUtil.e(TAG, "initSDK", th2);
        }
    }
}
