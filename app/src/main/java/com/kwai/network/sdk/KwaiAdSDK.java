package com.kwai.network.sdk;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.kwai.network.sdk.annotations.KsAdSdkApi;
import com.kwai.network.sdk.annotations.KwaiAdSdkApi;
import com.kwai.network.sdk.api.KwaiAdLoaderManager;
import com.kwai.network.sdk.api.KwaiInitCallback;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.core.IKwaiAdSDK;
import java.util.concurrent.atomic.AtomicBoolean;

@Keep
@KwaiAdSdkApi
/* loaded from: classes6.dex */
public class KwaiAdSDK {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "KwaiAdSDK";
    private static IKwaiAdSDK mKwaiAdSDK;
    private static final AtomicBoolean sHasInit = new AtomicBoolean(false);

    /* renamed from: com.kwai.network.sdk.KwaiAdSDK$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements KwaiInitCallback {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ SdkConfig f13352oOooOoOooO;

        public oOooOoOooO(SdkConfig sdkConfig) {
            this.f13352oOooOoOooO = sdkConfig;
        }

        @Override // com.kwai.network.sdk.api.KwaiInitCallback
        public void onFail(int i, String str) {
            this.f13352oOooOoOooO.ksInitCallback.onFail(i, str);
        }

        @Override // com.kwai.network.sdk.api.KwaiInitCallback
        public void onSuccess() {
            KwaiAdSDK.sHasInit.set(true);
            this.f13352oOooOoOooO.ksInitCallback.onSuccess();
        }
    }

    @Keep
    @KwaiAdSdkApi
    public static String getAppId() {
        IKwaiAdSDK iKwaiAdSDK;
        return (!sHasInit.get() || (iKwaiAdSDK = mKwaiAdSDK) == null) ? "" : iKwaiAdSDK.getAppId();
    }

    @Keep
    @KwaiAdSdkApi
    public static String getAppName() {
        IKwaiAdSDK iKwaiAdSDK;
        return (!sHasInit.get() || (iKwaiAdSDK = mKwaiAdSDK) == null) ? "" : iKwaiAdSDK.getAppName();
    }

    @Keep
    @KsAdSdkApi
    public static String getDid() {
        IKwaiAdSDK iKwaiAdSDK;
        return (!sHasInit.get() || (iKwaiAdSDK = mKwaiAdSDK) == null) ? "" : iKwaiAdSDK.getDid();
    }

    @Keep
    @KwaiAdSdkApi
    public static KwaiAdLoaderManager getKwaiAdLoaderManager() {
        IKwaiAdSDK iKwaiAdSDK;
        if (sHasInit.get() && (iKwaiAdSDK = mKwaiAdSDK) != null) {
            return iKwaiAdSDK.getAdManager();
        }
        Log.e(TAG, "Can not obtain KwaiAdRequestManager.SDK init failed.");
        return null;
    }

    @NonNull
    @MainThread
    public static synchronized IKwaiAdSDK getKwaiAdSDKImpl(ClassLoader classLoader) {
        Object objInvoke;
        try {
            objInvoke = Class.forName(((KsAdSdkApi) IKwaiAdSDK.class.getAnnotation(KsAdSdkApi.class)).value(), true, classLoader).getDeclaredMethod("get", null).invoke(null, null);
            if (objInvoke == null) {
                throw new RuntimeException("Can not get sdk form " + classLoader);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return (IKwaiAdSDK) objInvoke;
    }

    @Keep
    @KwaiAdSdkApi
    public static String getSDKVersion() {
        IKwaiAdSDK iKwaiAdSDK;
        return (!sHasInit.get() || (iKwaiAdSDK = mKwaiAdSDK) == null) ? "" : iKwaiAdSDK.getSDKVersion();
    }

    @Keep
    @KwaiAdSdkApi
    public static int getSDKVersionCode() {
        IKwaiAdSDK iKwaiAdSDK;
        if (!sHasInit.get() || (iKwaiAdSDK = mKwaiAdSDK) == null) {
            return 0;
        }
        return iKwaiAdSDK.getSDKVersionCode();
    }

    @MainThread
    public static synchronized void init(Context context, SdkConfig sdkConfig) {
        if (context != null && sdkConfig != null) {
            try {
            } finally {
                return;
            }
            if (!sdkConfig.isInvalid()) {
                if (sHasInit.get()) {
                    sdkConfig.ksInitCallback.onFail(p272oOOoOO.oOooOoOooO.f18195oOooooOooo, "sdk already initialized");
                    return;
                }
                IKwaiAdSDK kwaiAdSDKImpl = getKwaiAdSDKImpl(KwaiAdSDK.class.getClassLoader());
                mKwaiAdSDK = kwaiAdSDKImpl;
                kwaiAdSDKImpl.init(context, sdkConfig, new oOooOoOooO(sdkConfig));
                return;
            }
        }
        if (sdkConfig != null) {
            sdkConfig.ksInitCallback.onFail(p272oOOoOO.oOooOoOooO.f18194oOooOoOooO, "context or config is isInvalid");
        }
    }

    @Keep
    @KwaiAdSdkApi
    public static boolean isDebugLogEnable() {
        IKwaiAdSDK iKwaiAdSDK;
        if (!sHasInit.get() || (iKwaiAdSDK = mKwaiAdSDK) == null) {
            return false;
        }
        return iKwaiAdSDK.isDebugLogEnable();
    }
}
