package com.thinkup.expressad.foundation.o0;

import java.util.Map;

/* loaded from: classes7.dex */
public final class m0 {
    public static final int m = 1;
    public static final int m0 = 7;
    private static final String m00 = " load time out error";
    private static final String m0m = "current unit is loading";
    private static final String m0n = "app already install";
    private static final String m0o = " no fill";
    public static final int mm = 9;
    public static final int mn = 10;
    public static final int mo = 8;
    private static final String mo0 = "adn no offer fill";
    private static final String mom = " unknown error";
    private static final String mon = "load exception";
    private static final String moo = "ad over cap ";
    public static final int n = 2;
    public static final int n0 = 11;
    public static final int nm = 16;
    public static final int nn = 18;
    public static final int no = 15;
    public static final int o = 0;
    public static final int o0 = 3;
    public static final int o00 = 17;
    public static final int o0m = 20;
    public static final int o0n = 21;
    public static final int o0o = 19;
    public static final int om = 5;
    private static final String om0 = "v3 response error";
    private static final String omm = "big template download error";
    private static final String omn = "template download error";
    private static final String omo = "video download error";
    public static final int on = 6;
    private static final String on0 = "endcard template download error";
    private static final String onm = "template render error";
    private static final String onn = " isready false error";
    private static final String ono = "big template render error";
    public static final int oo = 4;
    private static final String oo0 = "candidate failed";
    private static final String oom = "v3 request error";
    private static final String oon = "v3 time out";
    private static final String ooo = "v3 params invalid";
    private String mm0;
    private String mmm;
    private int mmn;
    private int mmo;
    private Map<String, String> mn0;
    private int mnm = -1;
    private String mno;

    private m0(int i, String str, Map<String, String> map) {
        this.mmo = i;
        this.mmm = str;
        this.mn0 = map;
        m();
    }

    private void m() {
        try {
            switch (this.mmo) {
                case 0:
                    this.mm0 = ooo;
                    break;
                case 1:
                    this.mm0 = oom;
                    break;
                case 2:
                    this.mm0 = oon;
                    break;
                case 3:
                    this.mm0 = om0;
                    break;
                case 4:
                    this.mm0 = omo;
                    break;
                case 5:
                    this.mm0 = omm;
                    break;
                case 6:
                    this.mm0 = omn;
                    break;
                case 7:
                    this.mm0 = on0;
                    break;
                case 8:
                    this.mm0 = ono;
                    break;
                case 9:
                    this.mm0 = onm;
                    break;
                case 10:
                    this.mm0 = m00;
                    break;
                case 11:
                    this.mm0 = m0o;
                    break;
                case 15:
                    this.mm0 = onn;
                    break;
                case 16:
                    this.mm0 = m0m;
                    break;
                case 17:
                    this.mm0 = mo0;
                    break;
                case 18:
                    this.mm0 = m0n;
                    break;
                case 19:
                    this.mm0 = moo;
                    break;
                case 20:
                    this.mm0 = mon;
                    break;
                case 21:
                    this.mm0 = oo0;
                    break;
            }
        } catch (Exception unused) {
            this.mm0 = mom;
        }
    }

    private String n() {
        return this.mno;
    }

    private void o(String str) {
        this.mno = str;
    }

    private int o0() {
        return this.mnm;
    }

    private int om() {
        return this.mmn;
    }

    private Map<String, String> on() {
        return this.mn0;
    }

    private int oo() {
        return this.mmo;
    }

    private void n(int i) {
        this.mmn = i;
    }

    private void o(int i) {
        this.mnm = i;
    }

    public final String o() {
        return this.mmm;
    }

    private m0(int i, String str, boolean z) {
        this.mmo = 0;
        if (z) {
            if (i == 200) {
                this.mmo = 4;
            } else if (i == 201) {
                this.mmo = 7;
            } else if (i == 203) {
                this.mmo = 6;
            } else if (i == 205) {
                this.mmo = 5;
            }
        }
        this.mmm = str;
        m();
    }

    private m0(int i, String str) {
        this.mmo = i;
        this.mmm = str;
        m();
    }

    private void m(int i) {
        this.mmo = i;
    }

    private void m(String str) {
        this.mmm = str;
    }
}
