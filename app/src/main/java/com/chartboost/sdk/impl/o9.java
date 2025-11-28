package com.chartboost.sdk.impl;

import androidx.annotation.NonNull;
import com.chartboost.sdk.privacy.model.CCPA;
import com.chartboost.sdk.privacy.model.COPPA;
import com.chartboost.sdk.privacy.model.LGPD;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class o9 {
    public final a A;
    public b B;
    public final String C;
    public final TrackingConfig D;
    public final VideoPreCachingModel E;
    public final OmSdkModel F;
    public final String a;
    public final boolean b;
    public final boolean c;
    public final List<String> d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final int m;
    public final int n;
    public final int o;
    public final List<String> p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final int t;
    public final boolean u;
    public final int v;
    public final boolean w;
    public final String x;
    public final String y;
    public final boolean z;

    public static class a {
        public boolean a;

        public boolean a() {
            return this.a;
        }

        public static a a(JSONObject jSONObject) {
            a aVar = new a();
            aVar.a = jSONObject.optBoolean("bannerEnable", true);
            return aVar;
        }
    }

    public static class b {
        public HashSet<String> a;

        public static void a(HashSet<String> hashSet, int i) {
            if (i == 0) {
                hashSet.clear();
            }
        }

        public HashSet<String> a() {
            return this.a;
        }

        public static void a(@NonNull JSONArray jSONArray, HashSet<String> hashSet, int i) throws JSONException {
            for (int i2 = 0; i2 < i; i2++) {
                hashSet.add(jSONArray.getString(i2));
            }
        }

        public static b a(JSONObject jSONObject) throws JSONException {
            b bVar = new b();
            HashSet<String> hashSet = new HashSet<>();
            hashSet.add(CCPA.CCPA_STANDARD);
            hashSet.add(COPPA.COPPA_STANDARD);
            hashSet.add(LGPD.LGPD_STANDARD);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("privacyStandards");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                a(jSONArrayOptJSONArray, hashSet, length);
                a(hashSet, length);
            }
            bVar.a = hashSet;
            return bVar;
        }
    }

    public o9(JSONObject jSONObject) {
        this.a = jSONObject.optString("configVariant");
        this.b = jSONObject.optBoolean("prefetchDisable");
        this.c = jSONObject.optBoolean("publisherDisable");
        this.A = a.a(jSONObject);
        try {
            this.B = b.a(jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.C = jSONObject.optString("publisherWarning", null);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("invalidateFolderList");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!strOptString.isEmpty()) {
                    arrayList.add(strOptString);
                }
            }
        }
        this.d = Collections.unmodifiableList(arrayList);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("trackingLevels");
        jSONObjectOptJSONObject = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        this.e = jSONObjectOptJSONObject.optBoolean("critical", true);
        this.l = jSONObjectOptJSONObject.optBoolean("includeStackTrace", true);
        this.f = jSONObjectOptJSONObject.optBoolean("error");
        this.g = jSONObjectOptJSONObject.optBoolean("debug");
        this.h = jSONObjectOptJSONObject.optBoolean("session");
        this.i = jSONObjectOptJSONObject.optBoolean("system");
        this.j = jSONObjectOptJSONObject.optBoolean("timing");
        this.k = jSONObjectOptJSONObject.optBoolean("user");
        this.D = ja.b(jSONObject);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("videoPreCaching");
        this.E = VideoPreCachingModel.a(jSONObjectOptJSONObject2 == null ? new JSONObject() : jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("omSdk");
        this.F = o7.b(jSONObjectOptJSONObject3 == null ? new JSONObject() : jSONObjectOptJSONObject3);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("webview");
        jSONObjectOptJSONObject4 = jSONObjectOptJSONObject4 == null ? new JSONObject() : jSONObjectOptJSONObject4;
        this.m = jSONObjectOptJSONObject4.optInt("cacheMaxBytes", 104857600);
        int iOptInt = jSONObjectOptJSONObject4.optInt("cacheMaxUnits", 10);
        this.n = iOptInt > 0 ? iOptInt : 10;
        this.o = (int) TimeUnit.SECONDS.toDays(jSONObjectOptJSONObject4.optInt("cacheTTLs", r1.a));
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray("directories");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                if (!strOptString2.isEmpty()) {
                    arrayList2.add(strOptString2);
                }
            }
        }
        this.p = Collections.unmodifiableList(arrayList2);
        this.q = jSONObjectOptJSONObject4.optBoolean("enabled", i());
        this.r = jSONObjectOptJSONObject4.optBoolean("inplayEnabled", true);
        this.s = jSONObjectOptJSONObject4.optBoolean("interstitialEnabled", true);
        int iOptInt2 = jSONObjectOptJSONObject4.optInt("invalidatePendingImpression", 3);
        this.t = iOptInt2 <= 0 ? 3 : iOptInt2;
        this.u = jSONObjectOptJSONObject4.optBoolean("lockOrientation", true);
        this.v = jSONObjectOptJSONObject4.optInt("prefetchSession", 3);
        this.w = jSONObjectOptJSONObject4.optBoolean("rewardVideoEnabled", true);
        String strOptString3 = jSONObjectOptJSONObject4.optString("version", "v2");
        this.x = strOptString3;
        this.y = String.format("%s/%s%s", "webview", strOptString3, "/prefetch");
        this.z = jSONObjectOptJSONObject4.optBoolean("redirectOpenToNativeBrowser", false);
    }

    public static boolean i() {
        int[] iArr = {4, 4, 2};
        String strA = v0.b().a();
        if (strA != null && strA.length() > 0) {
            String[] strArrSplit = strA.replaceAll("[^\\d.]", "").split("\\.");
            for (int i = 0; i < strArrSplit.length && i < 3; i++) {
                try {
                    if (Integer.parseInt(strArrSplit[i]) > iArr[i]) {
                        return true;
                    }
                    if (Integer.parseInt(strArrSplit[i]) < iArr[i]) {
                        return false;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return false;
    }

    public a a() {
        return this.A;
    }

    public OmSdkModel b() {
        return this.F;
    }

    public VideoPreCachingModel c() {
        return this.E;
    }

    public boolean d() {
        return this.b;
    }

    public boolean e() {
        return this.c;
    }

    public String f() {
        return this.C;
    }

    public TrackingConfig g() {
        return this.D;
    }

    public boolean h() {
        return this.q;
    }

    public boolean j() {
        return this.u;
    }

    public ConfigurationBodyFields k() {
        return new ConfigurationBodyFields(this.a, this.q, this.x);
    }
}
