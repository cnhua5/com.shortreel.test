package com.kwai.network.sdk.impl;

import android.content.Context;
import android.text.TextUtils;
import com.kwai.network.a.h6;
import com.kwai.network.a.ia;
import com.kwai.network.a.ja;
import com.kwai.network.a.nd;
import com.kwai.network.a.o;
import com.kwai.network.a.pw;
import com.kwai.network.a.qw;
import com.kwai.network.a.sw;
import com.kwai.network.a.tx;
import com.kwai.network.a.vw;
import com.kwai.network.a.ww;
import com.kwai.network.a.xw;
import com.kwai.network.a.yw;
import com.kwai.network.a.zv;
import com.kwai.network.framework.adRequest.info.AppInfo;
import com.kwai.network.sdk.annotations.KsAdSdkImpl;
import com.kwai.network.sdk.api.KwaiAdLoaderManager;
import com.kwai.network.sdk.api.KwaiInitCallback;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.core.IKwaiAdSDK;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@KsAdSdkImpl(IKwaiAdSDK.class)
/* loaded from: classes6.dex */
public class KwaiAdSDKImpl implements IKwaiAdSDK {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Context f13353oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public KwaiAdLoaderManager f13354oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public SdkConfig f13355oOooooOooo;

    /* renamed from: com.kwai.network.sdk.impl.KwaiAdSDKImpl$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final KwaiAdSDKImpl f13356oOooOoOooO = new KwaiAdSDKImpl();
    }

    @KsAdSdkImpl(IKwaiAdSDK.class)
    public static KwaiAdSDKImpl get() {
        return oOooOoOooO.f13356oOooOoOooO;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public KwaiAdLoaderManager getAdManager() {
        if (this.f13354oOooOoOooO == null) {
            this.f13354oOooOoOooO = new tx();
        }
        return this.f13354oOooOoOooO;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public String getAppId() {
        SdkConfig sdkConfig = this.f13355oOooooOooo;
        return sdkConfig != null ? sdkConfig.appId : "";
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public JSONObject getAppInfo() {
        return AppInfo.m11887oOooOoOooO();
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public String getAppName() {
        SdkConfig sdkConfig = this.f13355oOooooOooo;
        return sdkConfig != null ? sdkConfig.appName : "";
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public Context getContext() {
        return this.f13353oOoOoOoO;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public JSONObject getDeviceInfo() {
        return null;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public String getDid() {
        String strE = h6.e();
        return TextUtils.isEmpty(strE) ? "" : strE;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public JSONObject getNetworkInfo() {
        return null;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public int getSDKType() {
        return 0;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public String getSDKVersion() {
        return "1.2.21";
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public int getSDKVersionCode() {
        return 10221;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDKInit
    public void init(Context context, SdkConfig sdkConfig, KwaiInitCallback kwaiInitCallback) {
        try {
            ((ja) ia.d).a("alliance_sdk_init_start", "");
            KwaiInitCallback kwaiInitCallback2 = sdkConfig.ksInitCallback;
            if (!(kwaiInitCallback2 instanceof pw)) {
                sdkConfig.ksInitCallback = new pw(kwaiInitCallback2);
            }
            this.f13353oOoOoOoO = context;
            this.f13355oOooooOooo = sdkConfig;
            o oVar = new o(new zv());
            oVar.a(new ww());
            oVar.a(new xw());
            oVar.a(new vw());
            oVar.a(new yw());
            sw context2 = new sw(context, sdkConfig);
            qw callback = new qw(kwaiInitCallback);
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            oVar.c = context2;
            oVar.a(oVar.a.iterator(), context2, callback);
        } catch (Throwable th) {
            sdkConfig.ksInitCallback.onFail(1001000, "sdk init error.");
            nd.b(th);
        }
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public boolean isDebugLogEnable() {
        SdkConfig sdkConfig = this.f13355oOooooOooo;
        if (sdkConfig != null) {
            return sdkConfig.enableDebug;
        }
        return false;
    }
}
