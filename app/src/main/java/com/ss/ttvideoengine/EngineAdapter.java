package com.ss.ttvideoengine;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.vodsetting.SettingsListener;
import com.bytedance.vodsetting.SettingsManager;
import com.pandora.ttlicense2.LicenseLogger;
import com.ss.ttvideoengine.log.AppLogTOBVer2;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p012O00oO00o.oOooOoOooO;

/* loaded from: classes7.dex */
public class EngineAdapter {
    private static final int GET_DEVICE_ID_INTERVAL = 100;
    private static final int GET_DEVICE_ID_TIMEOUT = 2000;
    private static final String TAG = "EngineAdapter";
    private static boolean mInitSyncLicenseIdOnce = false;
    private static DeviceIdListener sDeviceIdListener;
    private static ScheduledExecutorService sGetDidExecutor;
    private static boolean sSettingEnable;

    /* renamed from: com.ss.ttvideoengine.EngineAdapter$1 */
    public static class AnonymousClass1 implements LicenseLogger.EventListener {
        @Override // com.pandora.ttlicense2.LicenseLogger.EventListener
        public void onLicenseAddSuccess(String str) {
            EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.oOoOŞoOoO๓Ş
                @Override // java.lang.Runnable
                public final void run() {
                    SettingsHelper.helper().config();
                }
            });
        }
    }

    public interface DeviceIdListener {
        void onDeviceIdUpdate(String str);
    }

    private static synchronized boolean checkDeviceId() {
        try {
            String deviceId = AppInfo.getDeviceId();
            if (TextUtils.isEmpty(deviceId)) {
                return false;
            }
            DeviceIdListener deviceIdListener = sDeviceIdListener;
            if (deviceIdListener != null) {
                deviceIdListener.onDeviceIdUpdate(deviceId);
            }
            updateSettingsWithDid();
            closeDeviceIdExecutor();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized void closeDeviceIdExecutor() {
        if (sGetDidExecutor != null) {
            TTVideoEngineLog.d(TAG, "closeDeviceIdExecutor");
            sGetDidExecutor.shutdownNow();
            sGetDidExecutor = null;
        }
    }

    public static void initDefaultEventUploader() {
        boolean zIsAppLogVer2Exist = AppLogTOBVer2.isAppLogVer2Exist();
        TTVideoEngineLog.d(TAG, "_setDefaultEventUploader hasAppLogLib = " + zIsAppLogVer2Exist);
        if (zIsAppLogVer2Exist) {
            TTVideoEngine.setVideoEventUploader(AppLogTOBVer2.instance());
            DataLoaderHelper.getDataLoader().setUploader(AppLogTOBVer2.instance());
        }
    }

    public static void initSettings(Context context) {
        if (TextUtils.equals(BaseAppInfo.mRegion, "china") || TextUtils.equals(BaseAppInfo.mRegion, AppInfo.APP_REGION_MYA)) {
            SettingsHelper.helper().setRegionHost(116, oOooOoOooO.m96O00ooO00oo());
        } else {
            if (!TextUtils.equals(BaseAppInfo.mRegion, AppInfo.APP_REGION_SINGAPORE)) {
                throw new IllegalArgumentException("Unsupported SDK region! Engine:CN TTSDK:GLOBAL");
            }
            SettingsHelper.helper().setRegionHost(117, oOooOoOooO.m96O00ooO00oo());
        }
        SettingsHelper.helper().setContext(context.getApplicationContext());
        SettingsHelper.helper().addListener(new SettingsListener() { // from class: com.ss.ttvideoengine.oOoooĚoOoooюĚ
            @Override // com.bytedance.vodsetting.SettingsListener
            public final void onNotify(String str, int i) {
                EngineAdapter.m13186oOooooOooo(str, i);
            }
        });
        loadSettings();
        if (mInitSyncLicenseIdOnce) {
            return;
        }
        mInitSyncLicenseIdOnce = true;
        LicenseLogger.init(context);
        LicenseLogger.getInstance().addEventListener(new AnonymousClass1());
    }

    private static void loadSettings() {
        SettingsHelper.helper().setEnableNotLoad(1);
        if (!AppLogTOBVer2.isAppLogVer2Exist()) {
            TTVideoEngineLog.d(TAG, "applog not exist");
            SettingsHelper.helper().config().load(SettingsHelper.MODULE_ALL);
        } else {
            if (!TextUtils.isEmpty(AppInfo.getDeviceId())) {
                TTVideoEngineLog.d(TAG, "deviceId exist");
                updateSettingsWithDid();
                return;
            }
            JSONObject jsonObject = SettingsHelper.helper().getJsonObject(SettingsHelper.MODULE_VOD);
            if (jsonObject == null || jsonObject.length() == 0) {
                TTVideoEngineLog.d(TAG, "settings no cache");
                SettingsHelper.helper().config().load(SettingsHelper.MODULE_ALL);
            }
            startDeviceIdExecutor();
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m13185oOooOoOooO(long j) {
        TTVideoEngineLog.d(TAG, "deviceId executor check");
        if (!checkDeviceId() && System.currentTimeMillis() - j > 2000) {
            TTVideoEngineLog.d(TAG, "deviceId executor timeout");
            SettingsHelper.helper().config().load(SettingsHelper.MODULE_ALL);
            closeDeviceIdExecutor();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static /* synthetic */ void m13186oOooooOooo(String str, int i) {
        if (TextUtils.equals("vod", str)) {
            int iMaxRetryTimeOut = InfoWrapper.maxRetryTimeOut();
            TTVideoEngineLog.d(TAG, "set maxRetryTimeOut " + iMaxRetryTimeOut);
            TTHTTPNetwork.setMaxRetryTimeOut(iMaxRetryTimeOut);
            TTHTTPNetwork.isRetryWhenFail(iMaxRetryTimeOut > 0 ? 1 : 0);
            StrategyManager.instance().updateSettings();
            InfoWrapper.printSettings();
            DataLoaderHelper.getDataLoader().updateSettings();
        }
    }

    public static void setsDeviceIdListener(DeviceIdListener deviceIdListener) {
        sDeviceIdListener = deviceIdListener;
    }

    private static synchronized void startDeviceIdExecutor() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (sGetDidExecutor != null) {
            return;
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        sGetDidExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: com.ss.ttvideoengine.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() {
                EngineAdapter.m13185oOooOoOooO(jCurrentTimeMillis);
            }
        }, 0L, 100L, TimeUnit.MILLISECONDS);
    }

    public static void updateDeviceId() {
        TTVideoEngineLog.d(TAG, "updateDeviceId:" + AppInfo.getDeviceId());
        checkDeviceId();
    }

    private static synchronized void updateSettingsWithDid() {
        if (sSettingEnable) {
            return;
        }
        sSettingEnable = true;
        SettingsHelper.helper().config().load(SettingsHelper.MODULE_ALL);
        SettingsManager.shareSettings().refresh();
    }
}
