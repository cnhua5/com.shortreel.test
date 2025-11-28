package com.thinkup.core.api;

import android.content.Context;
import android.webkit.GeolocationPermissions;
import com.thinkup.core.common.mm.o0;
import com.thinkup.core.o0.m;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IExHandler {
    void addPlLoadStateListener(o0 o0Var);

    String fillCDataParam(String str);

    void fillRequestData(JSONObject jSONObject, m mVar);

    void fillRequestData(JSONObject jSONObject, m mVar, int i);

    void fillRequestDeviceData(JSONObject jSONObject, int i);

    void fillTestDeviceData(JSONObject jSONObject, m mVar);

    String getAid(Context context);

    String getDefaultMarketSchemePackageName();

    String getUniqueId(Context context);

    void initDeviceInfo(Context context);

    boolean isContainsPlStr(String str);

    boolean onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback);

    void resetSSID();

    void startPlugin(Context context);

    void startRefreshes(long j);

    void uploadAegisData(m mVar);
}
