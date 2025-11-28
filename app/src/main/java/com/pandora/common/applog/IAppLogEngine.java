package com.pandora.common.applog;

import org.json.JSONObject;
import p263oOOOoOOO.oOooOoOooO;

/* loaded from: classes6.dex */
public interface IAppLogEngine {
    void addDataObserver(IApplogObserver iApplogObserver);

    oOooOoOooO getConfig();

    String getDeviceID();

    String getUUID();

    @Deprecated
    void onPause();

    @Deprecated
    void onResume();

    void onUpload(String str, JSONObject jSONObject);
}
