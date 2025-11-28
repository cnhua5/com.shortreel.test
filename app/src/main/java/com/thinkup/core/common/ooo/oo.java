package com.thinkup.core.common.ooo;

import android.text.TextUtils;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class oo {
    private static volatile oo m = null;
    private static volatile int mo = -1;
    private static final String n = "t_b";
    private static final String o = "thinkup_platform_check";
    private static final String o0 = "g_m";
    private static final String om = "t_ps";
    private static final String on = "p_g";
    private static final String oo = "t_p";
    private final JSONObject m0 = new JSONObject();

    private oo() {
    }

    public static oo o() {
        if (m == null) {
            synchronized (oo.class) {
                try {
                    if (m == null) {
                        m = new oo();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void o(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (mo == -1 || mo != jSONArray.length()) {
                        Thread.currentThread().getName();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                            if (jSONObject != null) {
                                String strOptString = jSONObject.optString("network_name");
                                String strOptString2 = jSONObject.optString("network_class");
                                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                    try {
                                        try {
                                            Class.forName(strOptString2);
                                            this.m0.put(strOptString, "");
                                        } catch (Throwable unused) {
                                        }
                                    } catch (ClassNotFoundException unused2) {
                                    }
                                    switch (strOptString.hashCode()) {
                                        case 102037:
                                            if (strOptString.equals(o0)) {
                                                Class<?> cls = Class.forName(strOptString2);
                                                Method method = cls.getMethod("getAdManager", null);
                                                method.setAccessible(true);
                                                Object objInvoke = method.invoke(cls, null);
                                                if (objInvoke != null) {
                                                    Method method2 = objInvoke.getClass().getMethod("getSDKVersion", null);
                                                    method2.setAccessible(true);
                                                    String str = (String) method2.invoke(objInvoke, null);
                                                    if (TextUtils.isEmpty(str)) {
                                                        break;
                                                    } else {
                                                        this.m0.put(strOptString, str);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        case 110680:
                                            if (strOptString.equals(on)) {
                                                Class<?> cls2 = Class.forName(strOptString2);
                                                Method method3 = cls2.getMethod("getSDKVersion", null);
                                                method3.setAccessible(true);
                                                String str2 = (String) method3.invoke(cls2, null);
                                                if (TextUtils.isEmpty(str2)) {
                                                    break;
                                                } else {
                                                    this.m0.put(strOptString, str2);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        case 114519:
                                            if (strOptString.equals(n)) {
                                                Class<?> cls3 = Class.forName(strOptString2);
                                                Method method4 = cls3.getMethod(MobileAdsBridge.versionMethodName, null);
                                                method4.setAccessible(true);
                                                String str3 = (String) method4.invoke(cls3, null);
                                                if (TextUtils.isEmpty(str3)) {
                                                    break;
                                                } else {
                                                    this.m0.put(strOptString, str3);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        case 3550638:
                                            if (strOptString.equals(om)) {
                                                Field field = Class.forName(strOptString2).getField("VERSION_NAME");
                                                field.setAccessible(true);
                                                String str4 = (String) field.get(null);
                                                if (TextUtils.isEmpty(str4)) {
                                                    break;
                                                } else {
                                                    this.m0.put(strOptString, str4);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                    }
                                }
                            }
                        }
                        if (this.m0.length() > 0) {
                            Objects.toString(this.m0);
                            com.thinkup.core.common.oo0.oo.m(this.m0.toString(), (String) null);
                            mo = jSONArray.length();
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void o(int i, Map<String, Object> map) {
        try {
            if (this.m0.length() > 0) {
                Objects.toString(this.m0);
                Iterator<String> itKeys = this.m0.keys();
                JSONObject jSONObject = new JSONObject();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("version", (String) this.m0.get(next));
                    if (next.equals(o0) && (i == 46 || i == 15)) {
                        for (Map.Entry<String, Object> entry : map.entrySet()) {
                            jSONObject2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (next.equals(on) && i == 92) {
                        for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                            jSONObject2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    jSONObject.put(next, jSONObject2);
                }
                jSONObject.toString();
                com.thinkup.core.common.oo0.oo.m(this.m0.toString(), jSONObject.toString());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void o(String str, String str2) throws JSONException, IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            try {
                Class.forName(str2);
                this.m0.put(str, "");
            } catch (ClassNotFoundException unused) {
            }
            switch (str.hashCode()) {
                case 102037:
                    if (str.equals(o0)) {
                        Class<?> cls = Class.forName(str2);
                        Method method = cls.getMethod("getAdManager", null);
                        method.setAccessible(true);
                        Object objInvoke = method.invoke(cls, null);
                        if (objInvoke != null) {
                            Method method2 = objInvoke.getClass().getMethod("getSDKVersion", null);
                            method2.setAccessible(true);
                            String str3 = (String) method2.invoke(objInvoke, null);
                            if (!TextUtils.isEmpty(str3)) {
                                this.m0.put(str, str3);
                                break;
                            }
                        }
                    }
                    break;
                case 110680:
                    if (str.equals(on)) {
                        Class<?> cls2 = Class.forName(str2);
                        Method method3 = cls2.getMethod("getSDKVersion", null);
                        method3.setAccessible(true);
                        String str4 = (String) method3.invoke(cls2, null);
                        if (!TextUtils.isEmpty(str4)) {
                            this.m0.put(str, str4);
                            break;
                        }
                    }
                    break;
                case 114519:
                    if (str.equals(n)) {
                        Class<?> cls3 = Class.forName(str2);
                        Method method4 = cls3.getMethod(MobileAdsBridge.versionMethodName, null);
                        method4.setAccessible(true);
                        String str5 = (String) method4.invoke(cls3, null);
                        if (!TextUtils.isEmpty(str5)) {
                            this.m0.put(str, str5);
                            break;
                        }
                    }
                    break;
                case 3550638:
                    if (str.equals(om)) {
                        Field field = Class.forName(str2).getField("VERSION_NAME");
                        field.setAccessible(true);
                        String str6 = (String) field.get(null);
                        if (!TextUtils.isEmpty(str6)) {
                            this.m0.put(str, str6);
                            break;
                        }
                    }
                    break;
            }
        } catch (Throwable unused2) {
        }
    }
}
