package com.bytedance.sdk.openadsdk.core;

/* loaded from: classes4.dex */
public class gff {
    private static volatile gff fxn;

    private gff() {
    }

    public static gff fxn() {
        if (fxn == null) {
            synchronized (gff.class) {
                try {
                    if (fxn == null) {
                        fxn = new gff();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public String kg(String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("ttopenadsdk", str, str2);
    }

    public int kg(String str, int i) {
        return com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("ttopenadsdk", str, i);
    }

    public Long kg(String str, long j) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("ttopenadsdk", str, j));
    }

    public void fxn(String str, String str2) {
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("ttopenadsdk", str, str2);
    }

    public void fxn(String str, int i) {
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("ttopenadsdk", str, Integer.valueOf(i));
    }

    public void fxn(String str, long j) {
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("ttopenadsdk", str, Long.valueOf(j));
    }
}
