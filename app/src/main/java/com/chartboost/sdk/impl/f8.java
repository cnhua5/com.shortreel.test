package com.chartboost.sdk.impl;

/* loaded from: classes4.dex */
public class f8 {
    public final String a;
    public final String b;

    public f8(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static f8 a(String str, String str2) {
        ld.a(str, "Name is null or empty");
        ld.a(str2, "Version is null or empty");
        return new f8(str, str2);
    }

    public String b() {
        return this.b;
    }

    public String a() {
        return this.a;
    }
}
