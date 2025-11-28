package com.google.firebase.analytics;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/google/firebase/analytics/ConsentBuilder;", "", "<init>", "()V", "", "Lcom/google/firebase/analytics/FirebaseAnalytics$oOoooĚoOoooюĚ;", "Lcom/google/firebase/analytics/FirebaseAnalytics$oOooOęoOooOၑę;", "oOooOęoOooOၑę", "()Ljava/util/Map;", "java.com.google.android.gmscore.integ.client.measurement_api_measurement_api"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ConsentBuilder {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public FirebaseAnalytics.oOooOoOooO f12669oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public FirebaseAnalytics.oOooOoOooO f12670oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public FirebaseAnalytics.oOooOoOooO f12671oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public FirebaseAnalytics.oOooOoOooO f12672oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map m11333oOooOoOooO() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FirebaseAnalytics.oOooOoOooO oooooooooo = this.f12671oOooOoOooO;
        if (oooooooooo != null) {
            linkedHashMap.put(FirebaseAnalytics.EnumC5266oOooooOooo.AD_STORAGE, oooooooooo);
        }
        FirebaseAnalytics.oOooOoOooO oooooooooo2 = this.f12672oOooooOooo;
        if (oooooooooo2 != null) {
            linkedHashMap.put(FirebaseAnalytics.EnumC5266oOooooOooo.ANALYTICS_STORAGE, oooooooooo2);
        }
        FirebaseAnalytics.oOooOoOooO oooooooooo3 = this.f12670oOoOoOoO;
        if (oooooooooo3 != null) {
            linkedHashMap.put(FirebaseAnalytics.EnumC5266oOooooOooo.AD_USER_DATA, oooooooooo3);
        }
        FirebaseAnalytics.oOooOoOooO oooooooooo4 = this.f12669oOOoooOOoo;
        if (oooooooooo4 != null) {
            linkedHashMap.put(FirebaseAnalytics.EnumC5266oOooooOooo.AD_PERSONALIZATION, oooooooooo4);
        }
        return linkedHashMap;
    }
}
