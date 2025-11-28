package com.bytedance.sdk.component.bh.fxn.fxn.fxn;

import android.text.TextUtils;
import android.util.Base64;

/* loaded from: classes3.dex */
public class bh {
    public static String fxn(String str) {
        return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(str.getBytes(), 10);
    }

    public static String kg(String str) {
        return TextUtils.isEmpty(str) ? "" : new String(Base64.decode(str, 10));
    }
}
