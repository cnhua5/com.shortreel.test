package com.thinkup.expressad.foundation.o0;

import java.util.List;

/* loaded from: classes7.dex */
public final class nm {
    public static final String m = "time";
    public static final String m0 = "network_type";
    public static final String mm = "2000006";
    public static final String mn = "hb";
    public static final String mo = "network_str";
    public static final String n = "ad_source_id";
    public static final String o = "key";
    public static final String o0 = "num";
    public static final String om = "fb";
    public static final String on = "timeout";
    public static final String oo = "unit_id";
    private int n0;
    private int nm;
    private String nn;
    private String no;
    private int o00;
    private int o0m;
    private String o0n;
    private int o0o;
    private int oo0;
    private String ooo;

    private nm(int i, String str, int i2, String str2, int i3, int i4, int i5) {
        this.n0 = i;
        this.no = str;
        this.nm = i2;
        this.nn = str2;
        this.o00 = i3;
        this.o0o = i4;
        this.o0m = i5;
    }

    private int m() {
        return this.n0;
    }

    private int m0() {
        return this.o0o;
    }

    private String mm() {
        return this.o0n;
    }

    private int mo() {
        return this.o0m;
    }

    private String n() {
        return this.no;
    }

    private int o() {
        return this.oo0;
    }

    private String o0() {
        return this.ooo;
    }

    private String om() {
        return this.nn;
    }

    private int on() {
        return this.o00;
    }

    private int oo() {
        return this.nm;
    }

    private void m(int i) {
        this.n0 = i;
    }

    private void n(int i) {
        this.nm = i;
    }

    private void o(int i) {
        this.oo0 = i;
    }

    private void o0(int i) {
        this.o00 = i;
    }

    private void om(int i) {
        this.o0m = i;
    }

    private void oo(int i) {
        this.o0o = i;
    }

    private void m(String str) {
        this.ooo = str;
    }

    private void n(String str) {
        this.nn = str;
    }

    private void o(String str) {
        this.no = str;
    }

    private void o0(String str) {
        this.o0n = str;
    }

    private static String o(List<nm> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (nm nmVar : list) {
            stringBuffer.append("ad_source_id=" + nmVar.n0);
            stringBuffer.append("&time=" + nmVar.no);
            stringBuffer.append("&num=" + nmVar.nm);
            stringBuffer.append("&unit_id=" + nmVar.nn);
            stringBuffer.append("&key=2000006");
            stringBuffer.append("&fb=" + nmVar.o00);
            if (nmVar.oo0 == 1) {
                stringBuffer.append("&hb=1");
            }
            stringBuffer.append("&timeout=" + nmVar.o0o + "\n");
        }
        return stringBuffer.toString();
    }

    public nm() {
    }
}
