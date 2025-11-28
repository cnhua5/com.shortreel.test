package com.thinkup.expressad.foundation.oo;

import android.text.TextUtils;
import android.util.SparseArray;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes7.dex */
public final class m {
    public static final int m = 880001;
    public static final int m0 = 880007;
    public static final int m00 = 880032;
    public static final int m0m = 880034;
    public static final int m0n = 880035;
    public static final int m0o = 880033;
    public static final int mm = 880009;
    public static final int mm0 = 880040;
    private static final String mmm = "v3 params invalid";
    private static final String mmn = "v3 request error";
    public static final int mmo = 880041;
    public static final int mn = 880010;
    private static final String mn0 = "v3 time out";
    private static final String mnm = "video download error";
    private static final String mnn = "big template download error";
    private static final String mno = "v3 response error";
    public static final int mo = 880008;
    public static final int mo0 = 880036;
    public static final int mom = 880038;
    public static final int mon = 880039;
    public static final int moo = 880037;
    public static final int n = 880002;
    public static final int n0 = 880012;
    private static final String n00 = "template download error";
    private static final String n0m = "image download error";
    private static final String n0n = "big template render error";
    private static final String n0o = "endcard template download error";
    public static final int nm = 880014;
    private static final String nm0 = "render half img fail";
    private static final String nmm = "download js file fail";
    private static final String nmn = "current unit is loading";
    private static final String nmo = "write marid fail";
    public static final int nn = 880015;
    private static final String nn0 = "app already install";
    private static final String nnm = "local return empty";
    private static final String nnn = "ad over cap";
    private static final String nno = "adn no offer fill";
    public static final int no = 880013;
    private static final String no0 = "template render error";
    private static final String nom = "load time out error";
    private static final String non = "no fill";
    private static final String noo = "isready false error";
    public static final int o = 880000;
    public static final int o0 = 880003;
    public static final int o00 = 880016;
    private static final String o000 = "load exception";
    private static final String o00m = "exception when request";
    private static final String o00n = "context is null";
    private static final String o00o = "unknown error";
    public static final int o0m = 880018;
    private static final String o0m0 = "AD display requires webView but current environment not included";
    private static final String o0mm = "webView was destroyed";
    private static final String o0mn = "unitId is null";
    private static final String o0mo = "view is null";
    public static final int o0n = 880019;
    private static final String o0n0 = "campaign is filtered";
    private static final String o0nm = "bid token is null";
    private static final String o0nn = "view container is null";
    private static final String o0no = "render dynamic view fail";
    public static final int o0o = 880017;
    private static final String o0o0 = "auto refresh fail because unitId status is pause or stop";
    private static final String o0om = "has exception happen : ";
    private static final String o0on = "view width or height is 0 or view size is too small";
    private static final String o0oo = "download resource fail";
    public static final int om = 880005;
    public static final int om0 = 880024;
    public static final int omm = 880026;
    public static final int omn = 880027;
    public static final int omo = 880025;
    public static final int on = 880006;
    public static final int on0 = 880028;
    public static final int onm = 880030;
    public static final int onn = 880031;
    public static final int ono = 880029;
    public static final int oo = 880004;
    public static final int oo0 = 880020;
    private static final String oo00 = "AD parameter setting error";
    private static final String oo0m = "db restore failed";
    private static final String oo0n = "network no connection error";
    private static final String oo0o = "cb is open";
    public static final int oom = 880022;
    public static final int oon = 880023;
    public static final int ooo = 880021;
    private static final SparseArray<String> ooo0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        ooo0 = sparseArray;
        sparseArray.put(oom, o00m);
        sparseArray.put(m, mmm);
        sparseArray.put(n, mmn);
        sparseArray.put(o0, mno);
        sparseArray.put(oo, mnm);
        sparseArray.put(om, mnn);
        sparseArray.put(on, n00);
        sparseArray.put(m0, n0o);
        sparseArray.put(mon, n0m);
        sparseArray.put(mo, n0n);
        sparseArray.put(mm, no0);
        sparseArray.put(mn, nom);
        sparseArray.put(n0, nm0);
        sparseArray.put(no, nmo);
        sparseArray.put(nm, nmm);
        sparseArray.put(nn, noo);
        sparseArray.put(o00, nmn);
        sparseArray.put(o0o, nno);
        sparseArray.put(o0m, nnm);
        sparseArray.put(ooo, nn0);
        sparseArray.put(o0n, nnn);
        sparseArray.put(oo0, o000);
        sparseArray.put(oon, mn0);
        sparseArray.put(om0, o00o);
        sparseArray.put(omo, "context is null");
        sparseArray.put(omm, o0o0);
        sparseArray.put(omn, o0oo);
        sparseArray.put(o, o0om);
        sparseArray.put(on0, o0on);
        sparseArray.put(ono, o0m0);
        sparseArray.put(onm, o0mo);
        sparseArray.put(onn, o0mm);
        sparseArray.put(m00, o0mn);
        sparseArray.put(m0o, o0n0);
        sparseArray.put(m0m, o0no);
        sparseArray.put(m0n, o0nm);
        sparseArray.put(mo0, o0nn);
        sparseArray.put(moo, oo00);
        sparseArray.put(mom, oo0o);
        sparseArray.put(mm0, oo0m);
        sparseArray.put(mmo, oo0n);
    }

    private m() {
    }

    public static int m(int i) {
        if (i == 880023) {
            return 2;
        }
        if (i == 880035) {
            return 0;
        }
        if (i == 880038) {
            return 21;
        }
        switch (i) {
            case m /* 880001 */:
                return 0;
            case n /* 880002 */:
                return 1;
            case o0 /* 880003 */:
                return 3;
            case oo /* 880004 */:
                return 4;
            case om /* 880005 */:
                return 5;
            case on /* 880006 */:
                return 6;
            case m0 /* 880007 */:
                return 7;
            case mo /* 880008 */:
                return 8;
            case mm /* 880009 */:
                return 9;
            case mn /* 880010 */:
                return 10;
            default:
                switch (i) {
                    case n0 /* 880012 */:
                        return 12;
                    case no /* 880013 */:
                        return 13;
                    case nm /* 880014 */:
                        return 14;
                    case nn /* 880015 */:
                        return 15;
                    case o00 /* 880016 */:
                        return 16;
                    case o0o /* 880017 */:
                        return 17;
                    case o0m /* 880018 */:
                        return 18;
                    case o0n /* 880019 */:
                        return 19;
                    case oo0 /* 880020 */:
                        return 20;
                    case ooo /* 880021 */:
                        return 11;
                    default:
                        return om0;
                }
        }
    }

    public static String o(int i) {
        String str = ooo0.get(i);
        return TextUtils.isEmpty(str) ? "" : str;
    }

    private static String m(int i, String str) {
        return i + "#" + ooo0.get(i) + "#" + str;
    }

    public static n o(int i, String str) {
        return new n(i, str);
    }

    private static n o(int i, int i2, String str) {
        return new n(i, i2, str);
    }
}
