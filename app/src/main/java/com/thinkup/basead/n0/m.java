package com.thinkup.basead.n0;

/* loaded from: classes7.dex */
public final class m extends Exception {
    protected static final int m = -2;
    public static final int n = -3;
    protected static final int o = -1;
    private String o0;

    private m(String str) {
        this.o0 = "-1: ".concat(String.valueOf(str));
    }

    private void o(String str) {
        this.o0 = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.o0;
    }

    public m(String str, String str2) {
        this.o0 = str + ": " + str2;
    }
}
