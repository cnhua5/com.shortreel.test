package com.airbnb.lottie;

import android.os.Build;
import java.util.HashSet;
import p081OOo0OOo0.O000oO000o;

/* renamed from: com.airbnb.lottie.OooOoƛOooOo߰ƛ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C2445OooOoOooOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final HashSet f7118oOooOoOooO = new HashSet();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m6106oOooOoOooO(EnumC2444Ooo0oOoo0o enumC2444Ooo0oOoo0o, boolean z) {
        if (!z) {
            return this.f7118oOooOoOooO.remove(enumC2444Ooo0oOoo0o);
        }
        if (Build.VERSION.SDK_INT >= enumC2444Ooo0oOoo0o.minRequiredSdkVersion) {
            return this.f7118oOooOoOooO.add(enumC2444Ooo0oOoo0o);
        }
        O000oO000o.m1626oOoOoOoO(String.format("%s is not supported pre SDK %d", enumC2444Ooo0oOoo0o.name(), Integer.valueOf(enumC2444Ooo0oOoo0o.minRequiredSdkVersion)));
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m6107oOooooOooo(EnumC2444Ooo0oOoo0o enumC2444Ooo0oOoo0o) {
        return this.f7118oOooOoOooO.contains(enumC2444Ooo0oOoo0o);
    }
}
