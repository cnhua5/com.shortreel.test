package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import java.io.File;

/* renamed from: com.facebook.soloader.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4685oOooOoOooO extends Oo0o0Oo0o0 implements O0ooO0oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f9394oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O000oO000o f9395oOooooOooo;

    public C4685oOooOoOooO(Context context, int i) {
        this.f9394oOooOoOooO = i;
        this.f9395oOooooOooo = new O000oO000o(m8022O00ooO00oo(context), i);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static File m8022O00ooO00oo(Context context) {
        return new File(context.getApplicationInfo().nativeLibraryDir);
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: O000oŠO000o͗Š */
    public void mo7952O000oO000o(int i) {
        this.f9395oOooooOooo.mo7952O000oO000o(i);
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: oOOooşoOOooವş */
    public int mo7904oOOoooOOoo(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return this.f9395oOooooOooo.mo7904oOOoooOOoo(str, i, threadPolicy);
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo7905oOoOoOoO() {
        return "ApplicationSoSource";
    }

    @Override // com.facebook.soloader.O0ooO0oo
    /* renamed from: oOoooĚoOoooюĚ */
    public Oo0o0Oo0o0 mo7946oOooooOooo(Context context) {
        this.f9395oOooooOooo = new O000oO000o(m8022O00ooO00oo(context), this.f9394oOooOoOooO | 1);
        return this;
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    public String toString() {
        return mo7905oOoOoOoO() + "[" + this.f9395oOooooOooo.toString() + "]";
    }
}
