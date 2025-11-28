package com.thinkup.core.common.on;

/* loaded from: classes7.dex */
public final class o00 extends nn0 {
    public static final int m = 2;
    public static final String n = "return_flag";
    public static final int o = 1;
    public static final String o0 = "sdk_native_im_w";
    public static final String oo = "sdk_native_im_h";
    private String oo0m;
    private String oo0n;
    private int ooo0 = 1;
    private int oooo;

    public final void m(String str) {
        this.oo0m = str;
    }

    public final void o(String str) {
        this.oo0n = str;
    }

    public final String o0() {
        return this.oo0n;
    }

    public final int om() {
        return this.ooo0;
    }

    public final int on() {
        return this.oooo;
    }

    public final String oo() {
        return this.oo0m;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final int m() {
        return this.ooo0 == 1 ? 2 : 4;
    }

    public final void o(int i) {
        this.ooo0 = i;
    }

    public final void m(int i) {
        this.oooo = i;
    }
}
