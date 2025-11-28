package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* loaded from: classes4.dex */
public class ij {
    private static String fxn;

    public static boolean fxn() {
        return com.bytedance.sdk.component.utils.ckl.hm() && com.bytedance.sdk.openadsdk.core.jq.kg().rmu() && com.bytedance.sdk.openadsdk.core.jq.kg().ud();
    }

    public static boolean gff() {
        return false;
    }

    public static String kg() {
        if (TextUtils.isEmpty(fxn)) {
            fxn = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return fxn;
    }

    public static String fxn(String str) {
        try {
            if (!fxn()) {
                return str;
            }
            String strDx = com.bytedance.sdk.openadsdk.core.jq.kg().dx();
            if (TextUtils.isEmpty(strDx)) {
                return str;
            }
            Log.d("TestHelperUtils", "AnyDoorId=".concat(String.valueOf(strDx)));
            return Uri.parse(str).buildUpon().appendQueryParameter(kg(), strDx).appendQueryParameter(TTVideoEngineInterface.PLAY_API_KEY_APPID, "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
