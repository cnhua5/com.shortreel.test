package com.thinkup.core.api;

import android.content.Context;
import com.thinkup.core.o0.m;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IOdHandler {
    boolean checkDebuggerDevice(Context context, String str);

    String fillCDataParam(String str);

    void fillRequestData(JSONObject jSONObject, m mVar, int i);

    void fillTestDeviceData(JSONObject jSONObject, m mVar);

    String getUniqueId(Context context);

    void initDeviceInfo(Context context);
}
