package com.thinkup.core.api;

import android.content.Context;
import androidx.camera.video.AudioStats;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.oo;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class TUInitMediation {
    public static final String KEY_LOCAL = "thinkup_local";
    protected String devBundleName;

    /* renamed from: com.thinkup.core.api.TUInitMediation$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ int val$eventType;
        final /* synthetic */ Map val$msgMap;
        final /* synthetic */ int val$networkFirmId;

        public AnonymousClass1(int i, int i2, Map map) {
            i = i;
            i = i2;
            map = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = i;
            int i2 = i;
            Map<String, Object> map = map;
            try {
                if (i != 2) {
                    if (i == 15 || i == 46 || i == 92) {
                        if (i2 == 10002 || i2 == 10003) {
                            oo.o().o(i, map);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i2 != 10001 || map == null) {
                    return;
                }
                long jM = o0o.m(map, "init_st");
                long jM2 = o0o.m(map, "init_et");
                long jM3 = o0o.m(map, "token_st");
                long jM4 = o0o.m(map, "token_et");
                com.thinkup.core.common.oo0.oo.o(o0o.o(map, TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, PerfUtils.NATIVE_SECURITY_SESSION_ID), o0o.o(map, "admob_init_adsource_id", ""), o0o.o(map, "admob_token_adsource_id", ""), o0o.o(map, mo.oon.m0o, 0), jM, jM2, jM3, jM4, (jM <= 0 || jM2 <= 0 || jM3 <= 0 || jM4 <= 0 || jM <= jM3) ? -1L : jM2 - jM3);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean getBooleanFromMap(Map<String, Object> map, String str) {
        return getBooleanFromMap(map, str, false);
    }

    public static double getDoubleFromMap(Map<String, Object> map, String str) {
        return getDoubleFromMap(map, str, AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public static int getIntFromMap(Map<String, Object> map, String str) {
        return getIntFromMap(map, str, 0);
    }

    public static long getLongFromMap(Map<String, Object> map, String str) {
        return getLongFromMap(map, str, 0L);
    }

    public static String getStringFromMap(Map<String, Object> map, String str) {
        return getStringFromMap(map, str, "");
    }

    public final void checkToSaveInitData(String str, Map<String, Object> map, String... strArr) {
        o0n.m().o(str, map, strArr);
    }

    public List getActivityStatus() {
        return null;
    }

    public String getAdapterVersion() {
        return "";
    }

    public String getBundleName() {
        return o0n.m().mnn();
    }

    public String getDevBundleName() {
        return this.devBundleName;
    }

    public List getMetaValutStatus() {
        return null;
    }

    public String getNetworkName() {
        return "";
    }

    public String getNetworkSDKClass() {
        return "";
    }

    public String getNetworkVersion() {
        return "";
    }

    public List getPermissionStatus() {
        return null;
    }

    public Map<String, Boolean> getPluginClassStatus() {
        return null;
    }

    public List getProviderStatus() {
        return null;
    }

    public List getResourceStatus() {
        return null;
    }

    public List getServiceStatus() {
        return null;
    }

    public String getUserId() {
        Map<String, Object> mapNo = o0n.m().no();
        return mapNo != null ? getStringFromMap(mapNo, "user_id") : "";
    }

    public abstract void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback);

    public boolean needCheckAdapterVersion() {
        return true;
    }

    public final void runOnMainThread(Runnable runnable) {
        o0n.m().m(runnable);
    }

    public final void runOnThreadPool(Runnable runnable) {
        o0n.m();
        o0n.n(runnable);
    }

    public final void sendNetworkEvent(int i, int i2, Map<String, Object> map) {
        runOnThreadPool(new Runnable() { // from class: com.thinkup.core.api.TUInitMediation.1
            final /* synthetic */ int val$eventType;
            final /* synthetic */ Map val$msgMap;
            final /* synthetic */ int val$networkFirmId;

            public AnonymousClass1(int i3, int i22, Map map2) {
                i = i3;
                i = i22;
                map = map2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i;
                int i22 = i;
                Map<String, Object> map2 = map;
                try {
                    if (i3 != 2) {
                        if (i3 == 15 || i3 == 46 || i3 == 92) {
                            if (i22 == 10002 || i22 == 10003) {
                                oo.o().o(i3, map2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i22 != 10001 || map2 == null) {
                        return;
                    }
                    long jM = o0o.m(map2, "init_st");
                    long jM2 = o0o.m(map2, "init_et");
                    long jM3 = o0o.m(map2, "token_st");
                    long jM4 = o0o.m(map2, "token_et");
                    com.thinkup.core.common.oo0.oo.o(o0o.o(map2, TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, PerfUtils.NATIVE_SECURITY_SESSION_ID), o0o.o(map2, "admob_init_adsource_id", ""), o0o.o(map2, "admob_token_adsource_id", ""), o0o.o(map2, mo.oon.m0o, 0), jM, jM2, jM3, jM4, (jM <= 0 || jM2 <= 0 || jM3 <= 0 || jM4 <= 0 || jM <= jM3) ? -1L : jM2 - jM3);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void setDevBundleName(String str) {
        this.devBundleName = str;
    }

    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return false;
    }

    public static boolean getBooleanFromMap(Map<String, Object> map, String str, boolean z) {
        return ((Boolean) o0o.o(map, str, Boolean.valueOf(z))).booleanValue();
    }

    public static double getDoubleFromMap(Map<String, Object> map, String str, double d) {
        return ((Double) o0o.o(map, str, Double.valueOf(d))).doubleValue();
    }

    public static int getIntFromMap(Map<String, Object> map, String str, int i) {
        return ((Integer) o0o.o(map, str, Integer.valueOf(i))).intValue();
    }

    public static long getLongFromMap(Map<String, Object> map, String str, long j) {
        return ((Long) o0o.o(map, str, Long.valueOf(j))).longValue();
    }

    public static String getStringFromMap(Map<String, Object> map, String str, String str2) {
        return (String) o0o.o(map, str, str2);
    }
}
