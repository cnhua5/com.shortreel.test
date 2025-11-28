package com.pandora.vod;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.bytedance.vodsetting.SettingsListener;
import com.pandora.ttlicense2.LicenseManager;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.EngineAdapter;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p276oOo0oOo0.oOoOoOoO;
import p309ooO0ooO0.AbstractC6606oOooooOooo;

/* loaded from: classes6.dex */
public class VodSDK {
    private static final String TAG = "VodSDK";

    /* renamed from: com.pandora.vod.VodSDK$oOooOęoOooOၑę */
    public static class oOooOoOooO implements EngineAdapter.DeviceIdListener {
        @Override // com.ss.ttvideoengine.EngineAdapter.DeviceIdListener
        public void onDeviceIdUpdate(String str) {
            p022O0OoO0Oo.oOooOoOooO.m192oOooooOooo();
        }
    }

    /* renamed from: com.pandora.vod.VodSDK$oOoooĚoOoooюĚ */
    public static class C5484oOooooOooo implements SettingsListener {
        @Override // com.bytedance.vodsetting.SettingsListener
        public void onNotify(String str, int i) {
            if (TextUtils.equals("vod", str)) {
                p022O0OoO0Oo.oOooOoOooO.m192oOooooOooo();
            }
        }
    }

    public static void init(p276oOo0oOo0.oOooOoOooO oooooooooo) {
        Context contextM18164O00ooO00oo = oooooooooo.m18164O00ooO00oo();
        EngineAdapter.setsDeviceIdListener(new oOooOoOooO());
        HashMap map = new HashMap();
        map.put("appname", oooooooooo.m18173oOoOoOoO());
        map.put("appid", oooooooooo.m18175oOooooOooo());
        map.put("appchannel", oooooooooo.m18174oOooOoOooO());
        map.put("region", oooooooooo.m18172oOOoooOOoo());
        map.put("appversion", oooooooooo.m18163O000oO000o());
        TTVideoEngine.setAppInfo(contextM18164O00ooO00oo, map);
        initMDL(oooooooooo);
        p022O0OoO0Oo.oOooOoOooO.m192oOooooOooo();
    }

    public static void initLog(Context context, String str) {
        p022O0OoO0Oo.oOooOoOooO.m189oOOoooOOoo(context.getApplicationContext());
        SettingsHelper.helper().addListener(new C5484oOooooOooo());
        p022O0OoO0Oo.oOooOoOooO.m192oOooooOooo();
    }

    private static void initMDL(p276oOo0oOo0.oOooOoOooO oooooooooo) {
        Context contextM18164O00ooO00oo = oooooooooo.m18164O00ooO00oo();
        oOoOoOoO ooooooooM18168O0OooO0Ooo = oooooooooo.m18168O0OooO0Ooo();
        int iM18154oOoOoOoO = ooooooooM18168O0OooO0Ooo.m18154oOoOoOoO();
        String strM18155oOooOoOooO = ooooooooM18168O0OooO0Ooo.m18155oOooOoOooO();
        int iM18156oOooooOooo = ooooooooM18168O0OooO0Ooo.m18156oOooooOooo();
        TTVideoEngine.setStringValue(0, strM18155oOooOoOooO);
        TTVideoEngine.setIntValue(1, iM18154oOoOoOoO);
        TTVideoEngine.setIntValue(DataLoaderHelper.DATALOADER_KEY_INT_ENABLE_HLS, 1);
        TTVideoEngine.setIntValue(5, iM18156oOooooOooo);
        try {
            TTVideoEngine.startDataLoader(contextM18164O00ooO00oo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void openAllVodLog() {
        AbstractC6606oOooooOooo.m18627O000oO000o(1, 1);
        TTVideoEngineLog.turnOn(1, 1);
        TTVideoEngine.setPlayerOutputLog(1);
        AVMDLLog.turnOn(1, 1);
        try {
            LicenseManager.turnOnLogcat(true);
        } catch (Exception e) {
            TTVideoEngineLog.d(TAG, "open LicenseLog e:" + e);
        }
        try {
            CmLog.turnLogLevel(CmLog.LogLevel.V, true);
        } catch (Exception e2) {
            TTVideoEngineLog.d(TAG, "open CacheModule e:" + e2);
        }
        try {
            AbstractC6447O0oo0O0oo0.setLogcatOutPut(true);
        } catch (Throwable th) {
            TTVideoEngineLog.d(TAG, "open exo log e:" + th);
        }
    }

    public static void updateDeviceID(String str) {
        EngineAdapter.updateDeviceId();
        p022O0OoO0Oo.oOooOoOooO.m192oOooooOooo();
    }
}
