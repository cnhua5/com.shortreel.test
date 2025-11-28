package com.thinkup.core.common.on;

/* loaded from: classes7.dex */
public final class o00n {
    private boolean m;
    private Boolean n;
    private String o;

    public o00n(String str, boolean z) {
        this.o = str;
        this.m = z;
    }

    public final synchronized boolean m() {
        return this.m;
    }

    public final synchronized Boolean n() {
        return this.n;
    }

    public final synchronized void o(boolean z) {
        this.n = Boolean.valueOf(z);
    }

    public final synchronized String o() {
        return this.o;
    }
}
