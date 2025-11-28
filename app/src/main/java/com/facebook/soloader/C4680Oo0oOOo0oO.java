package com.facebook.soloader;

import android.os.StrictMode;

/* renamed from: com.facebook.soloader.Oo0oOƆOo0oOࡂƆ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4680Oo0oOOo0oO extends Oo0o0Oo0o0 {
    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: oOOooşoOOooವş */
    public int mo7904oOOoooOOoo(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        try {
            System.loadLibrary(str.substring(3, str.length() - 3));
            return 1;
        } catch (Exception e) {
            AbstractC4672O0o0oO0o0o.m7921oOoOoOoO("SoLoader", "Error loading library: " + str, e);
            return 0;
        }
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo7905oOoOoOoO() {
        return "SystemLoadWrapperSoSource";
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    public String toString() {
        return mo7905oOoOoOoO() + "[" + SysUtil.getClassLoaderLdLoadLibrary() + "]";
    }
}
