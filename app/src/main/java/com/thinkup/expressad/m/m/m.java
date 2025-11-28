package com.thinkup.expressad.m.m;

import com.thinkup.expressad.foundation.o0.o0;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class m {
    public static int m = 1;
    public static int o;
    private String m0;
    private boolean mm;
    private boolean mn;
    private int mo;
    private String n;
    private int n0;
    private int o0;
    private o0 on;
    private HashSet<String> oo = new HashSet<>();
    private long om = System.currentTimeMillis();

    public m(String str, String str2) {
        this.n = str;
        m(str2);
    }

    private HashSet<String> mm() {
        return this.oo;
    }

    private String mo() {
        return this.n;
    }

    public final boolean m() {
        return this.mn;
    }

    public final long m0() {
        return this.om;
    }

    public final int n() {
        return this.n0;
    }

    public final boolean o() {
        return this.mm;
    }

    public final int o0() {
        return this.mo;
    }

    public final o0 om() {
        return this.on;
    }

    public final int on() {
        return this.o0;
    }

    public final String oo() {
        return this.m0;
    }

    public final void m(boolean z) {
        this.mn = z;
    }

    public final void o(boolean z) {
        this.mm = z;
    }

    public final void m(int i) {
        this.mo = i;
    }

    public final void o(int i) {
        this.n0 = i;
    }

    public final void m(String str) {
        this.o0++;
        this.oo.add(str);
    }

    public final void o(String str) {
        this.m0 = str;
    }

    public final void o(o0 o0Var) {
        this.on = o0Var;
    }
}
