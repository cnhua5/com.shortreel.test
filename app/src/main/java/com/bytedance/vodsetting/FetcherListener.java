package com.bytedance.vodsetting;

import android.support.annotation.Nullable;
import org.json.JSONObject;

/* loaded from: classes4.dex */
interface FetcherListener {
    public static final int ErrorInvalidHostCode = -998;
    public static final int ErrorInvalidJsonCode = -997;
    public static final int ErrorOverRetryTimesCode = -999;
    public static final int SuccessCode = 0;

    void onResult(int i, String str, @Nullable JSONObject jSONObject);

    void onResult(int i, String str, @Nullable JSONObject jSONObject, @Nullable String str2, @Nullable String str3);
}
