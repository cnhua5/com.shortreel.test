package com.ss.ttvideoengine;

import android.content.Context;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class BaseAppInfo {
    public static String mAppChannel = null;
    public static int mAppID = -1;
    public static String mAppName;
    public static String mAppVersion;
    public static Context mContext;
    public static String mDeviceId;
    public static String mOpenApiHostName;
    public static String mRegion;
    public static int mScreenHeight;
    public static int mScreenWidth;
    public static String mSmartUrlApiHostName;

    public static String toJsonString() {
        HashMap map = new HashMap();
        map.put("app_id", Integer.valueOf(mAppID));
        map.put("app_name", mAppName);
        map.put("screen_width", Integer.valueOf(mScreenWidth));
        map.put("screen_height", Integer.valueOf(mScreenHeight));
        String str = mDeviceId;
        if (str != null && !str.isEmpty()) {
            map.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, mDeviceId);
        }
        String str2 = mAppVersion;
        if (str2 != null && !str2.isEmpty()) {
            map.put("app_version", mAppVersion);
        }
        return new JSONObject(map).toString();
    }
}
