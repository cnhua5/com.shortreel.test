package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.lang.reflect.Proxy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ah {
    public static final String a = "YW5kcm9pZC5hcHAuQWN0aXZpdHlUaHJlYWQ=";
    public final String b = "YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2Vy";
    public final String c = "YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2VyTmF0aXZl";
    public final String d = "YW5kcm9pZC5hcHAuQWN0aXZpdHlUYXNrTWFuYWdlcg==";
    public final String e = "SUFjdGl2aXR5VGFza01hbmFnZXJTaW5nbGV0b24=";

    private void b(JSONObject jSONObject, int i) {
        try {
            Object objA = df.a(new String(c.a(a.getBytes(), 2)), (Object) null, "getPackageManager", new Object[0]);
            if (objA != null) {
                a(objA, jSONObject, i);
            }
        } catch (Exception unused) {
        }
    }

    private void c(JSONObject jSONObject, int i) {
        Object objA;
        Object objA2;
        try {
            if (Build.VERSION.SDK_INT < 29 || (objA = df.a(new String(c.a("YW5kcm9pZC5hcHAuQWN0aXZpdHlUYXNrTWFuYWdlcg==".getBytes(), 2)), new String(c.a("SUFjdGl2aXR5VGFza01hbmFnZXJTaW5nbGV0b24=".getBytes(), 2)))) == null || (objA2 = df.a("android.util.Singleton", objA, "get", new Object[0])) == null) {
                return;
            }
            a(objA2, jSONObject, i);
        } catch (Exception unused) {
        }
    }

    private void d(JSONObject jSONObject, int i) {
        Object objA;
        try {
            Object objA2 = df.a(new String(c.a(a.getBytes(), 2)), (Object) null, "currentActivityThread", new Object[0]);
            if (objA2 == null || (objA = df.a(objA2.getClass(), objA2, "mInstrumentation")) == null) {
                return;
            }
            a(objA, jSONObject, i);
        } catch (Exception unused) {
        }
    }

    public JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            b(jSONObject, 0);
            a(jSONObject, 1);
            c(jSONObject, 2);
            d(jSONObject, 3);
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            PackageManager packageManager = context.getPackageManager();
            Object objA = df.a(packageManager.getClass(), packageManager, "mPM");
            if (objA == null) {
                return null;
            }
            if (a(objA, jSONObject, 0)) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private void a(JSONObject jSONObject, int i) {
        Object objA;
        try {
            Object objA2 = Build.VERSION.SDK_INT >= 26 ? df.a(new String(c.a("YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2Vy".getBytes(), 2)), "IActivityManagerSingleton") : df.a(new String(c.a("YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2VyTmF0aXZl".getBytes(), 2)), "gDefault");
            if (objA2 == null || (objA = df.a("android.util.Singleton", objA2, "get", new Object[0])) == null) {
                return;
            }
            a(objA, jSONObject, i);
        } catch (Exception unused) {
        }
    }

    private boolean a(Object obj, JSONObject jSONObject, int i) throws JSONException {
        StringBuilder sb;
        if (jSONObject == null) {
            return false;
        }
        try {
            boolean zIsProxyClass = Proxy.isProxyClass(obj.getClass());
            String name = obj.getClass().getName();
            if (!zIsProxyClass) {
                if (i == 3 && !name.contains("Instrumentation")) {
                    jSONObject.put("" + i, zIsProxyClass ? 1 : 0);
                    sb = new StringBuilder();
                    sb.append("");
                    sb.append(i);
                }
                return zIsProxyClass;
            }
            jSONObject.put("" + i, zIsProxyClass ? 1 : 0);
            sb = new StringBuilder();
            sb.append("");
            sb.append(i);
            sb.append("-c");
            jSONObject.put(sb.toString(), name);
            return zIsProxyClass;
        } catch (Exception unused) {
            return false;
        }
    }
}
