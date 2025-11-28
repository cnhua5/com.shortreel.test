package com.bytedance.adsdk.fxn;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class bh implements tw {
    @Override // com.bytedance.adsdk.fxn.tw
    /* renamed from: kg, reason: merged with bridge method [inline-methods] */
    public String fxn(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length < 2) {
            return null;
        }
        String strValueOf = String.valueOf(objArr[0]);
        if (TextUtils.isEmpty(strValueOf)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strValueOf);
            String strValueOf2 = String.valueOf(objArr[1]);
            if (TextUtils.isEmpty(strValueOf2)) {
                return null;
            }
            Object objFxn = com.bytedance.adsdk.fxn.kg.fxn.fxn(strValueOf2).fxn(jSONObject2);
            if (!TextUtils.isEmpty(String.valueOf(objFxn))) {
                return String.valueOf(objFxn);
            }
            if (objArr.length >= 3) {
                return String.valueOf(objArr[2]);
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }
}
