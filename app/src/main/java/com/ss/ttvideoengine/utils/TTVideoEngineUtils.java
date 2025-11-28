package com.ss.ttvideoengine.utils;

import android.text.TextUtils;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.MDLCacheKeyGenerator;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.log.VideoEventLoggerV2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class TTVideoEngineUtils {
    public static final int SENSITIVE_SCENE_GUEST_MODE = 3;
    public static final int SENSITIVE_SCENE_NONE = 0;
    public static final int SENSITIVE_SCENE_TEEN_MODE = 2;
    public static final int SENSITIVE_SCENE_USER_DISAGREE = 1;
    private static final String TAG = "TTVideoEngineUtils";
    public static int sEnableHTTPSForFetch = 1;
    public static int sSensitiveScene;

    public static String BuildHttpsApi(String str) {
        if (sEnableHTTPSForFetch != 1 || TextUtils.isEmpty(str) || !str.startsWith("http://")) {
            return str;
        }
        TTVideoEngineLog.i(TAG, "fetch api need replace https");
        return str.replaceFirst("http://", "https://");
    }

    public static <T> void addToList(ArrayList<T> arrayList, T t) {
        if (arrayList == null) {
            return;
        }
        if (!TTVideoEngine.sBuryDataOptimize || arrayList.size() >= 100) {
            arrayList.add(t);
        } else {
            arrayList.add(t);
        }
    }

    public static int getSensitiveScene() {
        boolean zBooleanValue;
        int i;
        if (VideoEventLoggerV2.sIsColdStart == 1 && (i = sSensitiveScene) > 0) {
            return i;
        }
        try {
            boolean zBooleanValue2 = ((Boolean) Class.forName("com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils").getMethod("isUserAgreePrivacyPolicy", null).invoke(null, null)).booleanValue();
            TTVideoEngineLog.d(TAG, "isUserAgreePrivacyPolicy:" + zBooleanValue2);
            if (!zBooleanValue2) {
                return 1;
            }
        } catch (Throwable th) {
            TTVideoEngineLog.e(TAG, "get PrivacyPolicy failed:" + th.toString());
        }
        try {
            Class<?> cls = Class.forName("com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider");
            try {
                boolean zBooleanValue3 = ((Boolean) Class.forName("com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService").getMethod("isTeenModeON", null).invoke(cls.getMethod("teenModeService", null).invoke(null, null), null)).booleanValue();
                TTVideoEngineLog.d(TAG, "isTeenModeOn:" + zBooleanValue3);
                if (zBooleanValue3) {
                    return 2;
                }
            } catch (Throwable th2) {
                TTVideoEngineLog.e(TAG, "get teenModeService failed:" + th2.toString());
            }
            try {
                zBooleanValue = ((Boolean) Class.forName("com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService").getMethod("isGuestMode", null).invoke(cls.getMethod("businessService", null).invoke(null, null), null)).booleanValue();
                TTVideoEngineLog.d(TAG, "isGuestMode:" + zBooleanValue);
            } catch (Throwable th3) {
                TTVideoEngineLog.e(TAG, "get businessService failed:" + th3.toString());
            }
            return zBooleanValue ? 3 : -1;
        } catch (Throwable th4) {
            TTVideoEngineLog.e(TAG, "get ComplianceServiceProvider failed:" + th4.toString());
            return -1;
        }
    }

    public static String getSubtitleProxyUrl(String str, MDLCacheKeyGenerator mDLCacheKeyGenerator) {
        if (TextUtils.isEmpty(str) || mDLCacheKeyGenerator == null) {
            TTVideoEngineLog.e(TAG, "getSubtitleProxyUrl failed, url empty or generator null");
            return str;
        }
        if (DataLoaderHelper.getDataLoader().isRunning()) {
            return DataLoaderHelper.getDataLoader().proxyUrl(mDLCacheKeyGenerator.generateCacheKey(str), str);
        }
        TTVideoEngineLog.i(TAG, "getSubtitleProxyUrl failed, MDL is not running");
        return str;
    }

    public static boolean isFlagOn(long j, long j2) {
        return (j & j2) != 0;
    }

    public static void setSensitiveScene(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            sSensitiveScene = i;
        }
    }

    public static <T> void addToList(ArrayList<T> arrayList, T t, int i) {
        if (arrayList == null || i < 0) {
            return;
        }
        if (TTVideoEngine.sBuryDataOptimize && arrayList.size() < i) {
            arrayList.add(t);
        } else {
            arrayList.add(t);
        }
    }
}
