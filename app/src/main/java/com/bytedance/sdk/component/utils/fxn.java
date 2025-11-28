package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class fxn {

    /* renamed from: com.bytedance.sdk.component.utils.fxn$fxn, reason: collision with other inner class name */
    public static class C0168fxn {
        static final Random fxn = fxn.gff();
    }

    public static JSONObject fxn(JSONObject jSONObject) {
        return jSONObject == null ? new JSONObject() : fxn(jSONObject.toString());
    }

    public static String gff(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strFxn = fxn(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strFxn == null) ? str : com.bytedance.sdk.component.hm.fxn.kg(str.substring(49), strSubstring, strFxn);
    }

    public static String kg(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strFxn = fxn();
        String strFxn2 = fxn(strFxn, 32);
        String strKg = kg();
        return 3 + strFxn + strKg + ((strFxn2 == null || strKg == null) ? null : com.bytedance.sdk.component.hm.fxn.fxn(str, strKg, strFxn2));
    }

    public static JSONObject fxn(String str) {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            try {
                try {
                    String strKg = kg(str);
                    if (!TextUtils.isEmpty(strKg)) {
                        jSONObject.put(PglCryptUtils.KEY_MESSAGE, strKg);
                        jSONObject.put("cypher", 3);
                        return jSONObject;
                    }
                    jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
                    jSONObject.put("cypher", 0);
                    return jSONObject;
                } catch (Throwable unused) {
                    jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return jSONObject;
    }

    public static Random gff() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return SecureRandom.getInstanceStrong();
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public static String kg() {
        String strFxn = fxn(8);
        if (strFxn == null || strFxn.length() != 16) {
            return null;
        }
        return strFxn;
    }

    public static String fxn() {
        String strFxn = fxn(16);
        if (strFxn == null || strFxn.length() != 32) {
            return null;
        }
        return strFxn;
    }

    public static String fxn(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String fxn(int i) {
        try {
            byte[] bArr = new byte[i];
            C0168fxn.fxn.nextBytes(bArr);
            return rb.fxn(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
