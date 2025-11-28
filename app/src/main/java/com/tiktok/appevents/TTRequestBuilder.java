package com.tiktok.appevents;

import android.os.Build;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.net.DNSParser;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTIdentifierFactory;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTUtil;
import com.tiktok.util.TimeUtil;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
class TTRequestBuilder {
    private static final String TAG = "com.tiktok.appevents.TTRequestBuilder";
    private static JSONObject basePayloadCache = null;
    private static boolean containTestCode = false;
    private static JSONObject contextForApiCache;
    private static JSONObject healthBasePayloadCache;

    private static void addDeviceInfo(JSONObject jSONObject) {
        try {
            jSONObject.put("locale", getBcp47Language());
            int[] screenWidthAndHeight = SystemInfoUtil.getScreenWidthAndHeight();
            jSONObject.put("screen_width", screenWidthAndHeight[0]);
            jSONObject.put("screen_height", screenWidthAndHeight[1]);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("version", Build.VERSION.RELEASE);
            jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, TikTokBusinessSdk.getApplicationContext().getResources().getDisplayMetrics().density);
        } catch (Throwable unused) {
        }
    }

    private static JSONObject contextBuilder(@Nullable TTIdentifierFactory.AdIdInfo adIdInfo, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TikTokBusinessSdk.bothIdsProvided()) {
            jSONObject.put("id", TikTokBusinessSdk.getAppId());
        }
        jSONObject.put("name", SystemInfoUtil.getAppName());
        jSONObject.put("namespace", SystemInfoUtil.getPackageName());
        jSONObject.put("version", SystemInfoUtil.getAppVersionName());
        jSONObject.put("build", SystemInfoUtil.getAppVersionCode() + "");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("platform", "Android");
        jSONObject2.put("os_version", SystemInfoUtil.getAndroidVersion());
        if (adIdInfo != null) {
            jSONObject2.put("gaid", adIdInfo.getAdId());
        }
        addDeviceInfo(jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
        jSONObject.put("app_session_id", SystemInfoUtil.getAppSessionId());
        jSONObject.put("anonymous_id", TTUserInfo.sharedInstance.anonymousId);
        jSONObject3.put("app", jSONObject);
        jSONObject3.put("device", jSONObject2);
        if (SystemInfoUtil.getInstallReferrer() != null) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("gp_referrer", SystemInfoUtil.getInstallReferrer().getGoogleInstallReferrer());
            jSONObject3.put("ad", jSONObject4);
        }
        if (!z) {
            jSONObject3.put(DNSParser.DNS_RESULT_IP, SystemInfoUtil.getLocalIpAddress());
            String userAgent = SystemInfoUtil.getUserAgent();
            if (userAgent != null) {
                jSONObject3.put("user_agent", userAgent);
            }
        }
        return jSONObject3;
    }

    private static JSONObject contextBuilderWithLocalAndLibrary(@Nullable TTIdentifierFactory.AdIdInfo adIdInfo) throws JSONException {
        JSONObject jSONObjectContextBuilder = contextBuilder(adIdInfo, false);
        jSONObjectContextBuilder.put("locale", getBcp47Language());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "tiktok/" + TTRequest.LIBRARY_NAME);
        jSONObject.put("version", SystemInfoUtil.getSDKVersion());
        jSONObjectContextBuilder.put("library", jSONObject);
        return jSONObjectContextBuilder;
    }

    public static JSONObject ddlJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectContextBuilder = contextBuilder(TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null, true);
            jSONObjectContextBuilder.put("user", TTUserInfo.sharedInstance.toJsonObject());
            jSONObject.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
            jSONObject.put("context", jSONObjectContextBuilder);
            jSONObject.put("timestamp", TimeUtil.getISO8601Timestamp(new Date(System.currentTimeMillis())));
            jSONObject.put(DNSParser.DNS_RESULT_IP, SystemInfoUtil.getLocalIpAddress());
            String userAgent = SystemInfoUtil.getUserAgent();
            if (userAgent != null) {
                jSONObject.put("user_agent", userAgent);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private static JSONObject enrichDeviceBase(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
        jSONObject2.put("id", TTUtil.getOrGenAnoId(TikTokBusinessSdk.getApplicationContext(), false));
        jSONObject2.put("user_agent", SystemInfoUtil.getUserAgent());
        jSONObject2.put(DNSParser.DNS_RESULT_IP, SystemInfoUtil.getLocalIpAddress());
        jSONObject2.put("network", SystemInfoUtil.getNetworkClass(TikTokBusinessSdk.getApplicationContext()));
        jSONObject2.put("session", TikTokBusinessSdk.getSessionID());
        jSONObject2.put("locale", getBcp47Language());
        jSONObject2.put("ts", System.currentTimeMillis() - SystemClock.elapsedRealtime());
        addDeviceInfo(jSONObject2);
        return jSONObject2;
    }

    private static void freshOsVersion(JSONObject jSONObject, TTAppEvent tTAppEvent) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("device");
            if (tTAppEvent == null || jSONObject2 == null) {
                jSONObject2.put("version", SystemInfoUtil.getAndroidVersion());
                jSONObject2.remove("os_version");
            } else {
                jSONObject2.put("os_version", SystemInfoUtil.getAndroidVersion());
                jSONObject2.remove("version");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static JSONObject getBasePayload() throws JSONException {
        TTUtil.checkThread(TAG);
        boolean z = TikTokBusinessSdk.isInSdkDebugMode().booleanValue() || TikTokBusinessSdk.isEnableDebugMode().booleanValue();
        try {
            JSONObject jSONObject = basePayloadCache;
            if (jSONObject != null) {
                if (z != containTestCode) {
                    if (z) {
                        jSONObject.put("test_event_code", String.valueOf(TikTokBusinessSdk.getTTAppId()));
                        containTestCode = true;
                    } else {
                        jSONObject.remove("test_event_code");
                        containTestCode = false;
                    }
                }
                return basePayloadCache;
            }
            JSONObject jSONObject2 = new JSONObject();
            if (TikTokBusinessSdk.onlyAppIdProvided()) {
                jSONObject2.put("app_id", TikTokBusinessSdk.getAppId());
            } else {
                jSONObject2.put("tiktok_app_id", TikTokBusinessSdk.getFirstTTAppIds());
            }
            if (z) {
                jSONObject2.put("test_event_code", String.valueOf(TikTokBusinessSdk.getTTAppId()));
                containTestCode = true;
            }
            jSONObject2.put("event_source", "APP_EVENTS_SDK");
            basePayloadCache = jSONObject2;
            return jSONObject2;
        } catch (Exception e) {
            TTCrashHandler.handleCrash(TAG, e, 2);
            JSONObject jSONObject3 = new JSONObject();
            basePayloadCache = jSONObject3;
            return jSONObject3;
        }
    }

    public static JSONObject getBasePayloadWithTs() {
        JSONObject basePayload = getBasePayload();
        try {
            basePayload.put("timestamp", TimeUtil.getISO8601Timestamp(new Date()));
        } catch (Exception unused) {
        }
        return basePayload;
    }

    public static String getBcp47Language() {
        return getCurrentLocale().toLanguageTag();
    }

    public static JSONObject getContextForApi(TTAppEvent tTAppEvent) throws JSONException {
        JSONObject jSONObject = new JSONObject(getImmutableContextForApi(tTAppEvent).toString());
        jSONObject.put("user", tTAppEvent.getUserInfo().toJsonObject());
        return jSONObject;
    }

    private static Locale getCurrentLocale() {
        return TikTokBusinessSdk.getApplicationContext().getResources().getConfiguration().getLocales().get(0);
    }

    public static JSONObject getHealthMonitorBase() throws JSONException {
        JSONObject jSONObject = healthBasePayloadCache;
        if (jSONObject != null) {
            jSONObject.put("device", enrichDeviceBase(jSONObject.getJSONObject("device")));
            healthBasePayloadCache.put("timestamp", TimeUtil.getISO8601Timestamp(new Date()));
            return healthBasePayloadCache;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject(getImmutableContextForApi(null).getJSONObject("app").toString());
        jSONObject3.put("app_namespace", SystemInfoUtil.getPackageName());
        jSONObject2.put("app", jSONObject3);
        jSONObject2.put("library", getImmutableContextForApi(null).get("library"));
        jSONObject2.put("device", enrichDeviceBase(getImmutableContextForApi(null).getJSONObject("device")));
        jSONObject2.put("log_extra", (Object) null);
        healthBasePayloadCache = jSONObject2;
        jSONObject2.put("timestamp", TimeUtil.getISO8601Timestamp(new Date()));
        return healthBasePayloadCache;
    }

    private static JSONObject getImmutableContextForApi(TTAppEvent tTAppEvent) throws JSONException {
        TTIdentifierFactory.AdIdInfo googleAdIdInfo;
        JSONObject jSONObject = contextForApiCache;
        if (jSONObject != null) {
            freshOsVersion(jSONObject, tTAppEvent);
            return contextForApiCache;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        TTIdentifierFactory.AdIdInfo adIdInfo = null;
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("did_start", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)), null);
            googleAdIdInfo = TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null;
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                TikTokBusinessSdk.getAppEventLogger().monitorMetric("did_end", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put("success", (googleAdIdInfo.getAdId() == null || googleAdIdInfo.getAdId() == "") ? false : true), null);
            } catch (Exception unused) {
                adIdInfo = googleAdIdInfo;
                googleAdIdInfo = adIdInfo;
                JSONObject jSONObjectContextBuilderWithLocalAndLibrary = contextBuilderWithLocalAndLibrary(googleAdIdInfo);
                contextForApiCache = jSONObjectContextBuilderWithLocalAndLibrary;
                freshOsVersion(jSONObjectContextBuilderWithLocalAndLibrary, tTAppEvent);
                return contextForApiCache;
            }
        } catch (Exception unused2) {
        }
        JSONObject jSONObjectContextBuilderWithLocalAndLibrary2 = contextBuilderWithLocalAndLibrary(googleAdIdInfo);
        contextForApiCache = jSONObjectContextBuilderWithLocalAndLibrary2;
        freshOsVersion(jSONObjectContextBuilderWithLocalAndLibrary2, tTAppEvent);
        return contextForApiCache;
    }
}
