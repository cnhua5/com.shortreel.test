package com.chartboost.sdk.impl;

import android.os.Build;
import androidx.annotation.NonNull;
import com.unity3d.services.core.di.ServiceProvider;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class f9 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final JSONObject m;
    public final String n;
    public final String o;
    public final Integer p;
    public final r2 q;
    public final PrivacyBodyFields r;
    public final t9 s;
    public final IdentityBodyFields t;
    public final ReachabilityBodyFields u;
    public final TimeSourceBodyFields v;
    public final ConfigurationBodyFields w;
    public final DeviceBodyFields x;
    public final MediationBodyFields y;

    public f9(String str, String str2, IdentityBodyFields identityBodyFields, ReachabilityBodyFields reachabilityBodyFields, r2 r2Var, t9 t9Var, TimeSourceBodyFields timeSourceBodyFields, PrivacyBodyFields privacyBodyFields, ConfigurationBodyFields configurationBodyFields, DeviceBodyFields deviceBodyFields, MediationBodyFields mediationBodyFields) {
        String str3;
        this.t = identityBodyFields;
        this.u = reachabilityBodyFields;
        this.q = r2Var;
        this.s = t9Var;
        this.v = timeSourceBodyFields;
        this.r = privacyBodyFields;
        this.h = str;
        this.i = str2;
        this.w = configurationBodyFields;
        this.x = deviceBodyFields;
        this.y = mediationBodyFields;
        String str4 = Build.PRODUCT;
        if (ServiceProvider.NAMED_SDK.equals(str4) || "google_sdk".equals(str4) || ((str3 = Build.MANUFACTURER) != null && str3.contains("Genymotion"))) {
            this.a = "Android Simulator";
        } else {
            this.a = Build.MODEL;
        }
        String str5 = Build.MANUFACTURER;
        this.k = str5 == null ? "unknown" : str5;
        this.j = str5 + " " + Build.MODEL;
        this.l = deviceBodyFields.getDeviceType();
        this.b = "Android " + Build.VERSION.RELEASE;
        this.c = Locale.getDefault().getCountry();
        this.d = Locale.getDefault().getLanguage();
        this.g = "9.8.3";
        this.e = deviceBodyFields.getVersionName();
        this.f = deviceBodyFields.getPackageName();
        this.n = b(r2Var);
        this.m = a(r2Var);
        this.o = n2.a();
        this.p = reachabilityBodyFields.getCellularConnectionType();
    }

    public final JSONObject a(r2 r2Var) {
        return r2Var != null ? a(r2Var, new t2()) : new JSONObject();
    }

    public final String b(r2 r2Var) {
        return r2Var != null ? r2Var.d() : "";
    }

    public IdentityBodyFields c() {
        return this.t;
    }

    public MediationBodyFields d() {
        return this.y;
    }

    public Integer e() {
        return Integer.valueOf(this.x.getOrtbDeviceType());
    }

    @NonNull
    public PrivacyBodyFields f() {
        return this.r;
    }

    public ReachabilityBodyFields g() {
        return this.u;
    }

    public t9 h() {
        return this.s;
    }

    public int i() {
        t9 t9Var = this.s;
        if (t9Var != null) {
            return t9Var.getSessionCounter();
        }
        return -1;
    }

    public TimeSourceBodyFields j() {
        return this.v;
    }

    public ConfigurationBodyFields a() {
        return this.w;
    }

    public DeviceBodyFields b() {
        return this.x;
    }

    public JSONObject a(r2 r2Var, t2 t2Var) {
        if (t2Var != null) {
            return t2Var.a(r2Var);
        }
        return new JSONObject();
    }
}
