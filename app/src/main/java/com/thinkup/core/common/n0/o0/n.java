package com.thinkup.core.common.n0.o0;

import android.text.TextUtils;

/* loaded from: classes7.dex */
public final class n extends o0 {
    int n;
    String o;
    private final String n0 = n.class.getSimpleName();
    boolean m = true;

    public n(String str, int i) {
        this.n = 1;
        this.o = str;
        if (i == 1000) {
            this.n = 1;
        } else if (i == 1001) {
            this.n = 2;
        }
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final int n() {
        return this.n;
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final void o(String str, String str2, String str3, int i) {
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final int o0() {
        return 3;
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final boolean om() {
        return this.m;
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final byte[] oo() {
        return !TextUtils.isEmpty(this.o) ? o0.o(this.o) : new byte[0];
    }
}
