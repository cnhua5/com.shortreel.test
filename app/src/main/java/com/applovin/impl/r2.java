package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class r2 implements Comparable {
    private final String a;
    private final String b;
    private final boolean c;
    private final b3 d;

    public r2(String str, String str2, boolean z, b3 b3Var) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = b3Var;
    }

    public String a() {
        return this.b;
    }

    public List b() {
        List listL = this.d.l();
        return (listL == null || listL.isEmpty()) ? Collections.singletonList(this.a) : listL;
    }

    public String c() {
        return this.a;
    }

    public b3 d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            r2 r2Var = (r2) obj;
            String str = this.a;
            if (str == null ? r2Var.a != null : !str.equals(r2Var.a)) {
                return false;
            }
            String str2 = this.b;
            if (str2 == null ? r2Var.b != null : !str2.equals(r2Var.b)) {
                return false;
            }
            if (this.c == r2Var.c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.c ? 1 : 0);
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(r2 r2Var) {
        return this.b.compareToIgnoreCase(r2Var.b);
    }
}
