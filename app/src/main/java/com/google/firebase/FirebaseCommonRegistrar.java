package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p011O00oO00o.O000oO000o;
import p011O00oO00o.O0OOoO0OOo;
import p011O00oO00o.oOoOoOoO;
import p226o0oOoo0oOo.O00ooO00oo;

/* loaded from: classes5.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* renamed from: O000oŠO000o͗Š */
    public static String m11320O000oO000o(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    /* renamed from: oOOooşoOOooವş */
    public static /* synthetic */ String m11321oOOoooOOoo(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : (Build.VERSION.SDK_INT < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static /* synthetic */ String m11322oOoOoOoO(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ String m11323oOooOoOooO(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? m11320O000oO000o(installerPackageName) : "";
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static /* synthetic */ String m11324oOooooOooo(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(oOoOoOoO.m94oOooooOooo());
        arrayList.add(O00ooO00oo.m17293O00ooO00oo());
        arrayList.add(O0OOoO0OOo.m88oOooooOooo("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(O0OOoO0OOo.m88oOooooOooo("fire-core", "22.0.0"));
        arrayList.add(O0OOoO0OOo.m88oOooooOooo("device-name", m11320O000oO000o(Build.PRODUCT)));
        arrayList.add(O0OOoO0OOo.m88oOooooOooo("device-model", m11320O000oO000o(Build.DEVICE)));
        arrayList.add(O0OOoO0OOo.m88oOooooOooo("device-brand", m11320O000oO000o(Build.BRAND)));
        arrayList.add(O0OOoO0OOo.m86oOoOoOoO("android-target-sdk", new O0OOoO0OOo.oOooOoOooO() { // from class: oOO0ɥoOO0గɥ.O0O0oŦO0O0oࢼŦ
            @Override // p011O00oO00o.O0OOoO0OOo.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final String mo89oOooOoOooO(Object obj) {
                return FirebaseCommonRegistrar.m11322oOoOoOoO((Context) obj);
            }
        }));
        arrayList.add(O0OOoO0OOo.m86oOoOoOoO("android-min-sdk", new O0OOoO0OOo.oOooOoOooO() { // from class: oOO0ɥoOO0గɥ.O0OOoŨO0OOoચŨ
            @Override // p011O00oO00o.O0OOoO0OOo.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final String mo89oOooOoOooO(Object obj) {
                return FirebaseCommonRegistrar.m11324oOooooOooo((Context) obj);
            }
        }));
        arrayList.add(O0OOoO0OOo.m86oOoOoOoO("android-platform", new O0OOoO0OOo.oOooOoOooO() { // from class: oOO0ɥoOO0గɥ.O0Oo0ũO0Oo0ಒũ
            @Override // p011O00oO00o.O0OOoO0OOo.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final String mo89oOooOoOooO(Object obj) {
                return FirebaseCommonRegistrar.m11321oOOoooOOoo((Context) obj);
            }
        }));
        arrayList.add(O0OOoO0OOo.m86oOoOoOoO("android-installer", new O0OOoO0OOo.oOooOoOooO() { // from class: oOO0ɥoOO0గɥ.O0OooūO0Oooېū
            @Override // p011O00oO00o.O0OOoO0OOo.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final String mo89oOooOoOooO(Object obj) {
                return FirebaseCommonRegistrar.m11323oOooOoOooO((Context) obj);
            }
        }));
        String strM81oOooOoOooO = O000oO000o.m81oOooOoOooO();
        if (strM81oOooOoOooO != null) {
            arrayList.add(O0OOoO0OOo.m88oOooooOooo("kotlin", strM81oOooOoOooO));
        }
        return arrayList;
    }
}
