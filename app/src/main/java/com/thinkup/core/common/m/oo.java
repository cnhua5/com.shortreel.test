package com.thinkup.core.common.m;

import android.content.Context;

/* loaded from: classes7.dex */
public abstract class oo implements om {
    static final int m = 2;
    static final int n = 3;
    static final int o = 1;
    protected String o0;
    protected String om;
    protected long on;
    protected Context oo;

    public oo(Context context, String str, String str2, long j) {
        this.o0 = str;
        this.oo = context;
        this.om = str2;
        this.on = j;
    }

    private String o0() {
        return this.om;
    }

    private long oo() {
        return this.on;
    }

    @Override // com.thinkup.core.common.m.om
    public final String n() {
        return this.o0;
    }
}
