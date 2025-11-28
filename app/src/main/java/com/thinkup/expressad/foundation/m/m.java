package com.thinkup.expressad.foundation.m;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class m {
    private static volatile m m = null;
    public static final String o = "m";
    private WeakReference<Context> mm;
    private WeakReference<Activity> mn;
    private boolean mo;
    private Context n;
    private String n0;
    private String o0;
    private JSONObject on;
    private String oo;
    private int om = 0;
    private boolean m0 = false;

    private m() {
    }

    public static m n() {
        if (m == null) {
            synchronized (m.class) {
                try {
                    if (m == null) {
                        m = new m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final String m() {
        try {
            Context context = this.n;
            if (context != null) {
                return context.getPackageName();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Context m0() {
        WeakReference<Context> weakReference = this.mm;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final JSONObject mm() {
        return this.on;
    }

    public final int mo() {
        return this.om;
    }

    public final void o(String str) {
        this.n0 = str;
    }

    public final void o0() throws JSONException {
        if (this.m0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            this.on = jSONObject;
            jSONObject.put("webgl", 0);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public final String om() {
        return !TextUtils.isEmpty(this.o0) ? this.o0 : "";
    }

    public final String on() {
        return !TextUtils.isEmpty(this.oo) ? this.oo : "";
    }

    public final Context oo() {
        return this.n;
    }

    public final String o() {
        return this.n0;
    }

    public final void o(Context context) {
        this.n = context;
    }

    private void o(int i) {
        this.om = i;
    }

    public final void m(String str) {
        this.o0 = str;
    }

    private void o(JSONObject jSONObject) {
        this.on = jSONObject;
    }

    public final void m(Context context) {
        this.mm = new WeakReference<>(context);
    }

    public final void n(String str) {
        this.oo = str;
    }
}
