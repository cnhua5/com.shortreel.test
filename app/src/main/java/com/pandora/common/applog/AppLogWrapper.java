package com.pandora.common.applog;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.ILogger;
import com.bytedance.applog.InitConfig;
import com.bytedance.vodsetting.Module;
import com.pandora.vod.VodSDK;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p276oOo0oOo0.oOooOoOooO;
import p309ooO0ooO0.AbstractC6606oOooooOooo;

/* loaded from: classes6.dex */
public class AppLogWrapper {
    private static final String BYTE_PLUS_LIVE_APPID = "500808";
    private static final String SECOND_APP_ID_KEY = "second_appid";
    private static final String SECOND_APP_NAME_KEY = "second_appname";
    private static final String SECOND_APP_PREFIX = "second_app_";
    private static final String SECOND_APP_PRODUCT_TYPE_KEY = "product_type";
    private static final String SECOND_APP_SPECIAL_KEY = "params_for_special";
    private static final String SECOND_APP_VALUE = "second_app";
    private static final String TAG = "AppLogWrapper";
    private static final String TTSDK_TOB_CUSTOM = "ttsdk_tob_custom";
    private static Object iDataObserver;
    private static IAppLogInstance mBytePlusAppLogInstance;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ int f13649oOooOoOooO = 0;
    private static IAppLogInstance sAppLogInstance;
    private static final HashMap<String, Object> mLogObject = new HashMap<>();
    private static Object mCustomLogLock = new Object();
    private static JSONObject mCustomLogJsonObject = new JSONObject();

    private static JSONObject addCustomLog(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = mCustomLogJsonObject;
        if (jSONObject2 != null && jSONObject2.length() > 0 && jSONObject != null) {
            try {
                jSONObject.put(TTSDK_TOB_CUSTOM, mCustomLogJsonObject.toString());
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }

    private static void addEventCache(String str, JSONObject jSONObject) {
        HashMap<String, Object> map = mLogObject;
        synchronized (map) {
            try {
                ArrayList arrayList = (ArrayList) map.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(jSONObject);
                map.put(str, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void addVersionInfo() {
        IAppLogInstance iAppLogInstance = sAppLogInstance;
        if (iAppLogInstance != null) {
            iAppLogInstance.setHeaderInfo("ttsdk_version", "1.47.200.2");
            oOooOoOooO ooooooooooM18097O0O0oO0O0o = p270oOOooOOo.oOooOoOooO.m18097O0O0oO0O0o();
            if (ooooooooooM18097O0O0oO0O0o != null && !TextUtils.isEmpty(ooooooooooM18097O0O0oO0O0o.m18163O000oO000o())) {
                sAppLogInstance.setHeaderInfo("app_version", ooooooooooM18097O0O0oO0O0o.m18163O000oO000o());
            }
        }
        IAppLogInstance iAppLogInstance2 = mBytePlusAppLogInstance;
        if (iAppLogInstance2 != null) {
            iAppLogInstance2.setHeaderInfo("ttsdk_version", "1.47.200.2");
        }
        AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "ttsdk_version 1.47.200.2");
    }

    public static IAppLogInstance createAppLogInstance(Context context, String str, String str2, String str3, boolean z, boolean z2) {
        InitConfig initConfig = new InitConfig(str, str3);
        initConfig.setUriConfig(AppLogParams.getUriConfig(str2));
        initConfig.setAutoStart(z);
        initConfig.setMacEnable(false);
        initConfig.setGaidEnabled(false);
        if (z2) {
            AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "init security deviceId");
            initConfig.setImeiEnable(false);
            initConfig.setAndroidIdEnabled(false);
            initConfig.setOaidEnabled(false);
            initConfig.setIccIdEnabled(false);
            initConfig.setSerialNumberEnable(false);
        }
        initConfig.setLogger(new ILogger() { // from class: com.pandora.common.applog.AppLogWrapper.2
            @Override // com.bytedance.applog.ILogger
            public void log(String str4, Throwable th) {
                AbstractC6606oOooooOooo.m18630oOooOoOooO(AppLogWrapper.TAG, "AppLogWrapper,AppLog------->:" + str4);
                if (th != null) {
                    AbstractC6606oOooooOooo.m18631oOooooOooo(th);
                }
            }
        });
        IAppLogInstance iAppLogInstanceNewInstance = AppLog.newInstance();
        iAppLogInstanceNewInstance.addDataObserver((IDataObserver) dataObserverInstance());
        if (z2) {
            iAppLogInstanceNewInstance.setClipboardEnabled(false);
        }
        iAppLogInstanceNewInstance.init(context, initConfig);
        if (z2) {
            iAppLogInstanceNewInstance.setForbidReportPhoneDetailInfo(true);
        }
        return iAppLogInstanceNewInstance;
    }

    private static synchronized Object dataObserverInstance() {
        try {
            if (iDataObserver == null) {
                iDataObserver = new IDataObserver() { // from class: com.pandora.common.applog.AppLogWrapper.1
                    @Override // com.bytedance.applog.IDataObserver
                    public void onAbVidsChange(String str, String str2) {
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public void onIdLoaded(String str, String str2, String str3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        AbstractC6606oOooooOooo.m18630oOooOoOooO(AppLogWrapper.TAG, "onIdLoaded");
                        AppLogWrapper.updateDeviceID(AppLogWrapper.getDid());
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        AbstractC6606oOooooOooo.m18630oOooOoOooO(AppLogWrapper.TAG, "onRemoteIdGet");
                        AppLogWrapper.updateDeviceID(AppLogWrapper.getDid());
                    }
                };
            }
        } catch (Throwable th) {
            throw th;
        }
        return iDataObserver;
    }

    public static IAppLogInstance getAppLogInstance() {
        return sAppLogInstance;
    }

    public static String getDid() {
        IAppLogInstance iAppLogInstance = sAppLogInstance;
        return iAppLogInstance == null ? "" : iAppLogInstance.getDid();
    }

    public static String getUserUniqueID() {
        IAppLogInstance iAppLogInstance = sAppLogInstance;
        return iAppLogInstance == null ? "" : iAppLogInstance.getUserUniqueID();
    }

    public static void init(Context context, String str, String str2, String str3, boolean z, boolean z2) {
        if (sAppLogInstance != null) {
            AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "already init");
            return;
        }
        sAppLogInstance = createAppLogInstance(context, str, str2, str3, z2, z);
        InitConfig initConfig = new InitConfig(BYTE_PLUS_LIVE_APPID, str3);
        initConfig.setUriConfig(AppLogParams.getUriConfig(str2));
        initConfig.setAutoStart(true);
        initConfig.setMacEnable(false);
        initConfig.setGaidEnabled(false);
        if (z) {
            AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "init security deviceId");
            initConfig.setImeiEnable(false);
            initConfig.setAndroidIdEnabled(false);
            initConfig.setOaidEnabled(false);
            initConfig.setIccIdEnabled(false);
            initConfig.setSerialNumberEnable(false);
        }
        IAppLogInstance iAppLogInstanceNewInstance = AppLog.newInstance();
        mBytePlusAppLogInstance = iAppLogInstanceNewInstance;
        iAppLogInstanceNewInstance.init(context, initConfig);
        if (z) {
            mBytePlusAppLogInstance.setClipboardEnabled(false);
        }
        if (z) {
            mBytePlusAppLogInstance.setForbidReportPhoneDetailInfo(true);
        }
        mBytePlusAppLogInstance.setHeaderInfo("ttsdk_appid", str);
        addVersionInfo();
        uploadCacheLog();
    }

    public static boolean onBDUploaderEventV3(String str, JSONObject jSONObject) {
        if (sAppLogInstance == null) {
            AbstractC6606oOooooOooo.m18629oOoOoOoO(TAG, "onBDUploaderEventV3 but not init");
            return false;
        }
        AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "onBDUploaderEventV3 " + str + " " + jSONObject);
        sAppLogInstance.onEventV3(str, jSONObject);
        return true;
    }

    public static boolean onEventV3(String str, JSONObject jSONObject) {
        if (sAppLogInstance == null) {
            addEventCache(str, jSONObject);
            AbstractC6606oOooooOooo.m18629oOoOoOoO(TAG, "onEventV3 but not init");
            return false;
        }
        AbstractC6606oOooooOooo.m18630oOooOoOooO(Module.UPLOAD, "onEventV3 " + str + " " + jSONObject);
        onInternalEventV3(str, jSONObject, "159973", "159973", str);
        return true;
    }

    public static void onInternalEventV3(String str, JSONObject jSONObject, String str2, String str3, String str4) {
        JSONObject jSONObjectAddCustomLog;
        if (sAppLogInstance == null) {
            return;
        }
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            AbstractC6606oOooooOooo.m18629oOoOoOoO(TAG, "both second appid and second app name is empty");
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str5 = SECOND_APP_PREFIX + str;
        synchronized (mCustomLogLock) {
            jSONObjectAddCustomLog = addCustomLog(jSONObject);
        }
        mBytePlusAppLogInstance.onEventV3(str, jSONObjectAddCustomLog);
        AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "onEventV3：" + str5 + "，" + jSONObjectAddCustomLog);
    }

    public static void setAppLogCustomData(JSONObject jSONObject) {
        synchronized (mCustomLogLock) {
            mCustomLogJsonObject = jSONObject;
        }
    }

    public static void setAppLogInstance(IAppLogInstance iAppLogInstance) {
        AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "setAppLogInstance " + iAppLogInstance);
        sAppLogInstance = iAppLogInstance;
        if (iAppLogInstance != null && TextUtils.isEmpty(iAppLogInstance.getAppId())) {
            sAppLogInstance.addDataObserver((IDataObserver) dataObserverInstance());
        }
        addVersionInfo();
        uploadCacheLog();
    }

    public static void start() {
        IAppLogInstance iAppLogInstance = sAppLogInstance;
        if (iAppLogInstance == null) {
            AbstractC6606oOooooOooo.m18629oOoOoOoO(TAG, "sAppLogInstance is null, call init first!");
        } else {
            iAppLogInstance.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateDeviceID(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "updateDeviceID:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            VodSDK.class.getMethod("updateDeviceID", String.class).invoke(VodSDK.class, str);
        } catch (Exception e) {
            AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "updateDeviceID " + e);
            e.printStackTrace();
        }
    }

    public static boolean upload(String str, JSONObject jSONObject) {
        IAppLogInstance iAppLogInstance = sAppLogInstance;
        if (iAppLogInstance != null) {
            iAppLogInstance.onMiscEvent(str, jSONObject);
            return true;
        }
        addEventCache(str, jSONObject);
        AbstractC6606oOooooOooo.m18629oOoOoOoO(TAG, "upload but not init");
        return false;
    }

    private static void uploadCacheLog() {
        if (sAppLogInstance == null) {
            return;
        }
        HashMap<String, Object> map = mLogObject;
        synchronized (map) {
            try {
                for (String str : map.keySet()) {
                    ArrayList arrayList = (ArrayList) mLogObject.get(str);
                    for (int i = 0; i < arrayList.size(); i++) {
                        upload(str, (JSONObject) arrayList.get(i));
                    }
                }
                mLogObject.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setAppLogInstance(IAppLogInstance iAppLogInstance, boolean z) {
        AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "setAppLogInstance " + iAppLogInstance);
        sAppLogInstance = iAppLogInstance;
        if (iAppLogInstance != null && TextUtils.isEmpty(iAppLogInstance.getAppId())) {
            sAppLogInstance.addDataObserver((IDataObserver) dataObserverInstance());
        }
        AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "setAppLogInstance appid init");
        if (!z) {
            addVersionInfo();
        }
        AbstractC6606oOooooOooo.m18630oOooOoOooO(TAG, "setAppLogInstance version info init");
        uploadCacheLog();
    }
}
