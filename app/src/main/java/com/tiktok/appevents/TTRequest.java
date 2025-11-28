package com.tiktok.appevents;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.core.common.n0.o;
import com.thinkup.expressad.foundation.on.om.on.m;
import com.tiktok.BuildConfig;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.HttpRequestUtil;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import com.tiktok.util.TimeUtil;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
class TTRequest {
    public static String LIBRARY_NAME = null;
    private static final int MAX_EVENT_SIZE = 50;
    private static final String TAG = "com.tiktok.appevents.TTRequest";
    private static final Map<String, String> getHeadParamMap;
    private static final Map<String, String> headParamMap;
    private static final TTLogger logger = new TTLogger(TTRequest.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());
    private static int toBeSentRequests = 0;
    private static int failedRequests = 0;
    private static int successfulRequests = 0;
    private static final TreeSet<Long> allRequestIds = new TreeSet<>();
    private static final List<TTAppEvent> successfullySentRequests = new ArrayList();

    static {
        HashMap map = new HashMap();
        headParamMap = map;
        getHeadParamMap = new HashMap();
        LIBRARY_NAME = "tiktok-business-android-sdk";
        map.put("Content-Type", o.o0o);
        map.put("Connection", m.n);
        try {
            Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
            LIBRARY_NAME = "tiktok-business-unity-android-sdk";
        } catch (Throwable unused) {
        }
        String str = String.format("tiktok-business-android-sdk/%s/%s", BuildConfig.VERSION_NAME, TikTokBusinessSdk.getApiAvailableVersion());
        headParamMap.put(Command.HTTP_HEADER_USER_AGENT, str);
        Map<String, String> map2 = getHeadParamMap;
        map2.put("Connection", m.n);
        map2.put(Command.HTTP_HEADER_USER_AGENT, str);
        map2.put("Content-Type", o.o0o);
    }

    public static <T> List<List<T>> averageAssign(List<T> list, int i) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i2 = size % i == 0 ? size / i : (size / i) + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * i;
            arrayList.add(new ArrayList(list.subList(i4, Math.min(size, i4 + i))));
        }
        return arrayList;
    }

    public static String fetchDeferredDeeplinkWithCompletion() {
        return HttpRequestUtil.doPost("https://" + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/ddl", headParamMap, TTRequestBuilder.ddlJson().toString(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject getBusinessSDKConfig() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tiktok.appevents.TTRequest.getBusinessSDKConfig():org.json.JSONObject");
    }

    public static synchronized List<TTAppEvent> getSuccessfullySentRequests() {
        return successfullySentRequests;
    }

    private static void notifyChange() {
        TikTokBusinessSdk.NetworkListener networkListener = TikTokBusinessSdk.networkListener;
        if (networkListener != null) {
            networkListener.onNetworkChange(toBeSentRequests, successfulRequests, failedRequests, allRequestIds.size() + TTAppEventsQueue.size(), successfullySentRequests.size());
        }
    }

    public static synchronized List<TTAppEvent> reportAppEvent(JSONObject jSONObject, List<TTAppEvent> list, boolean z) {
        String strDoPost;
        try {
            TTUtil.checkThread(TAG);
            if (list != null && list.size() != 0) {
                toBeSentRequests = list.size();
                Iterator<TTAppEvent> it = list.iterator();
                while (it.hasNext()) {
                    allRequestIds.add(it.next().getUniqueId());
                }
                failedRequests = 0;
                successfulRequests = 0;
                notifyChange();
                String str = "https://" + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/batch";
                ArrayList arrayList = new ArrayList();
                int size = 0;
                for (List list2 : averageAssign(list, 50)) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        JSONObject jSONObjectTransferJson = transferJson((TTAppEvent) it2.next());
                        if (jSONObjectTransferJson != null) {
                            arrayList2.add(jSONObjectTransferJson);
                        }
                    }
                    try {
                        jSONObject.put("batch", new JSONArray((Collection) arrayList2));
                        strDoPost = HttpRequestUtil.doPost(str, headParamMap, jSONObject.toString());
                    } catch (Throwable th) {
                        if (!z) {
                            arrayList.addAll(list2);
                        }
                        TTCrashHandler.handleCrash(TAG, th, 2);
                    }
                    if (z) {
                        return null;
                    }
                    if (strDoPost == null) {
                        arrayList.addAll(list2);
                        failedRequests += list2.size();
                    } else {
                        try {
                            int i = new JSONObject(strDoPost).getInt("code");
                            if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue() || i == TTConst.ApiErrorCodes.API_ERROR.code.intValue() || i == TTConst.ApiErrorCodes.PARTIAL_SUCCESS.code.intValue()) {
                                size += list2.size();
                                failedRequests += list2.size();
                            } else if (i != 0) {
                                arrayList.addAll(list2);
                                failedRequests += list2.size();
                            } else {
                                successfulRequests += list2.size();
                                successfullySentRequests.addAll(list2);
                            }
                        } catch (JSONException e) {
                            failedRequests += list2.size();
                            arrayList.addAll(list2);
                            TTCrashHandler.handleCrash(TAG, e, 2);
                        }
                        logger.debug(TTUtil.ppStr(strDoPost), new Object[0]);
                    }
                    notifyChange();
                }
                TTLogger tTLogger = logger;
                tTLogger.debug("Flushed %d events successfully", Integer.valueOf(successfulRequests));
                if (arrayList.size() != 0) {
                    tTLogger.debug("Failed to flush %d events, will save them to disk", Integer.valueOf(arrayList.size()));
                }
                if (size != 0) {
                    tTLogger.debug("Failed to flush " + size + " events, will discard them", new Object[0]);
                    TTAppEventLogger.totalDumped = TTAppEventLogger.totalDumped + size;
                    TikTokBusinessSdk.DiskStatusListener diskStatusListener = TikTokBusinessSdk.diskListener;
                    if (diskStatusListener != null) {
                        diskStatusListener.onDumped(TTAppEventLogger.totalDumped);
                    }
                }
                tTLogger.debug("Failed to flush %d events in total", Integer.valueOf(failedRequests));
                toBeSentRequests = 0;
                failedRequests = 0;
                successfulRequests = 0;
                notifyChange();
                return arrayList;
            }
            return new ArrayList();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static String reportMonitorEvent(JSONObject jSONObject) {
        return HttpRequestUtil.doPost("https://" + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/monitor", headParamMap, jSONObject.toString());
    }

    private static JSONObject transferJson(TTAppEvent tTAppEvent) throws JSONException {
        if (tTAppEvent == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", tTAppEvent.getType());
            if (tTAppEvent.getEventName() != null) {
                jSONObject.put("event", tTAppEvent.getEventName());
            }
            if (!TextUtils.isEmpty(tTAppEvent.getEventId())) {
                jSONObject.put("event_id", tTAppEvent.getEventId());
            }
            jSONObject.put("timestamp", TimeUtil.getISO8601Timestamp(tTAppEvent.getTimeStamp()));
            if (TikTokBusinessSdk.isInSdkLDUMode().booleanValue()) {
                jSONObject.put("limited_data_use", true);
            }
            JSONObject jSONObject2 = new JSONObject(tTAppEvent.getPropertiesJson());
            if (jSONObject2.length() != 0) {
                jSONObject.put("properties", jSONObject2);
            }
            jSONObject.put("context", TTRequestBuilder.getContextForApi(tTAppEvent));
            if (SystemInfoUtil.getInstallReferrer() != null) {
                jSONObject.put("gp_referrer_install_ts", SystemInfoUtil.getInstallReferrer().getGpReferrerInstallTs());
                jSONObject.put("gp_referrer_click_ts", SystemInfoUtil.getInstallReferrer().getGpReferrerClickTs());
            }
            if (tTAppEvent.getScreenShot() != null) {
                jSONObject.put("screenshot", tTAppEvent.getScreenShot());
            }
            return jSONObject;
        } catch (JSONException e) {
            TTCrashHandler.handleCrash(TAG, e, 2);
            return null;
        }
    }
}
