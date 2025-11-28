package com.thinkup.core.common.on;

/* loaded from: classes7.dex */
public final class on {
    private String m;
    private int n;
    private String o;

    public on(String str, String str2, int i) {
        this.o = str;
        this.m = str2;
        this.n = i;
    }

    private String m() {
        return this.o;
    }

    private int n() {
        return this.n;
    }

    public final String o() {
        return this.m;
    }

    public final boolean o(o0mm o0mmVar) {
        if (o0mmVar != null) {
            int i = o0mmVar.o;
            return i != 2 ? i == 3 && o0mmVar.n0() == this.n : o0mmVar.onn().equals(this.o);
        }
        return false;
    }
}
