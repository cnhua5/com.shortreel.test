package com.airbnb.lottie;

import android.graphics.Bitmap;

/* renamed from: com.airbnb.lottie.Oooo0ƜOooo0भƜ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C2446Oooo0Oooo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f7119O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Bitmap f7120O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f7121oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f7122oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f7123oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f7124oOooooOooo;

    public C2446Oooo0Oooo0(int i, int i2, String str, String str2, String str3) {
        this.f7123oOooOoOooO = i;
        this.f7124oOooooOooo = i2;
        this.f7122oOoOoOoO = str;
        this.f7121oOOoooOOoo = str2;
        this.f7119O000oO000o = str3;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String m6108O000oO000o() {
        return this.f7122oOoOoOoO;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m6109O00ooO00oo() {
        return this.f7123oOooOoOooO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m6110O0O0oO0O0o(Bitmap bitmap) {
        this.f7120O00ooO00oo = bitmap;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m6111oOOoooOOoo() {
        return this.f7124oOooooOooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String m6112oOoOoOoO() {
        return this.f7121oOOoooOOoo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public C2446Oooo0Oooo0 m6113oOooOoOooO(float f) {
        C2446Oooo0Oooo0 c2446Oooo0Oooo0 = new C2446Oooo0Oooo0((int) (this.f7123oOooOoOooO * f), (int) (this.f7124oOooooOooo * f), this.f7122oOoOoOoO, this.f7121oOOoooOOoo, this.f7119O000oO000o);
        Bitmap bitmap = this.f7120O00ooO00oo;
        if (bitmap != null) {
            c2446Oooo0Oooo0.m6110O0O0oO0O0o(Bitmap.createScaledBitmap(bitmap, c2446Oooo0Oooo0.f7123oOooOoOooO, c2446Oooo0Oooo0.f7124oOooooOooo, true));
        }
        return c2446Oooo0Oooo0;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Bitmap m6114oOooooOooo() {
        return this.f7120O00ooO00oo;
    }
}
