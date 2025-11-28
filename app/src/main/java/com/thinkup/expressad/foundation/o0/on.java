package com.thinkup.expressad.foundation.o0;

import java.util.List;

/* loaded from: classes7.dex */
public final class on {
    public static final String m = "click_type";
    public static final String m0 = "code";
    public static final String mm = "header";
    public static final String mn = "content";
    public static final String mo = "exception";
    public static final String n = "network_type";
    public static final String n0 = "network_type";
    public static final String nm = "key";
    public static final String nn = "rid_n";
    public static final String no = "rid";
    public static final String o = "cid";
    public static final String o0 = "network_str";
    public static final String o00 = "unit_id";
    public static final String o0m = "link_type";
    public static final String o0n = "click_time";
    public static final String o0o = "landing_type";
    public static final String om = "last_url";
    public static final String on = "type";
    public static final String oo = "click_duration";
    public static final String oo0 = "market_result";
    public static final String oom = "2000012";
    public static final String ooo = "2000013";
    private int m00;
    private String m0m;
    private int m0n;
    private int m0o;
    private int mm0;
    private int mo0;
    private int mom;
    private String mon;
    private String moo;
    private String om0;
    private String omm;
    private String omn;
    private String omo;
    private int on0;
    private String onm;
    private String onn;
    private String ono;
    private int oon;

    public on() {
    }

    private int m() {
        return this.mom;
    }

    private int m0() {
        return this.m0o;
    }

    private void mm(String str) {
        this.mon = str;
    }

    private String mn() {
        return this.onm;
    }

    private String mo() {
        return this.ono;
    }

    private String n() {
        return this.mon;
    }

    private String n0() {
        return this.onn;
    }

    private String nm() {
        return this.omn;
    }

    private String nn() {
        return this.omo;
    }

    private int no() {
        return this.m00;
    }

    private int o() {
        return this.mm0;
    }

    private String o0() {
        return this.m0m;
    }

    private String o00() {
        return this.omm;
    }

    private String o0m() {
        return this.om0;
    }

    private int o0o() {
        return this.oon;
    }

    private void om(int i) {
        this.mm0 = i;
    }

    private void on(int i) {
        this.mom = i;
    }

    private int oo() {
        return this.m0n;
    }

    public final String toString() {
        return "ClickTime [campaignId=" + this.omo + ", click_duration=" + this.omm + ", lastUrl=" + this.omn + ", code=" + this.on0 + ", excepiton=" + this.ono + ", header=" + this.onm + ", content=" + this.onn + ", type=" + this.m00 + ", click_type=" + this.m0o + "]";
    }

    private on(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, int i2, int i3, String str8, int i4, int i5, String str9, int i6, int i7, String str10) {
        this.om0 = str;
        this.omo = str2;
        this.omm = str3;
        this.omn = str4;
        this.on0 = i;
        this.ono = str5;
        this.onm = str6;
        this.onn = str7;
        this.m00 = i2;
        this.m0o = i3;
        this.m0m = str8;
        this.m0n = i4;
        this.mo0 = i5;
        this.moo = str9;
        this.mom = i6;
        this.mon = str10;
        this.mm0 = i7;
    }

    private int mm() {
        return this.on0;
    }

    private int om() {
        return this.mo0;
    }

    private String on() {
        return this.moo;
    }

    public final void m(int i) {
        this.mo0 = i;
    }

    public final void m0(String str) {
        this.omm = str;
    }

    public final void mo(String str) {
        this.om0 = str;
    }

    public final void n(int i) {
        this.m0o = i;
    }

    public final void o(String str) {
        this.m0m = str;
    }

    public final void o0(int i) {
        this.on0 = i;
    }

    public final void oo(String str) {
        this.onn = str;
    }

    private void m0(int i) {
        this.oon = i;
    }

    public final void m(String str) {
        this.moo = str;
    }

    public final void n(String str) {
        this.ono = str;
    }

    public final void o(int i) {
        this.m0n = i;
    }

    public final void o0(String str) {
        this.onm = str;
    }

    public final void om(String str) {
        this.omn = str;
    }

    public final void on(String str) {
        this.omo = str;
    }

    public final void oo(int i) {
        this.m00 = i;
    }

    public static String o(List<on> list) {
        if (list.size() <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (on onVar : list) {
            sb.append("rid_n=" + onVar.om0);
            sb.append("&cid=" + onVar.omo);
            sb.append("&click_type=" + onVar.m0o);
            sb.append("&type=" + onVar.m00);
            sb.append("&click_duration=" + onVar.omm);
            sb.append("&key=2000013");
            sb.append("&unit_id=" + onVar.m0m);
            sb.append("&last_url=" + onVar.omn);
            sb.append("&content=" + onVar.onn);
            sb.append("&code=" + onVar.on0);
            sb.append("&exception=" + onVar.ono);
            sb.append("&header=" + onVar.onm);
            sb.append("&landing_type=" + onVar.m0n);
            sb.append("&link_type=" + onVar.mo0);
            sb.append("&click_time=" + onVar.moo + "\n");
        }
        return sb.toString();
    }

    private static String o(on onVar) {
        if (onVar == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String str = onVar.omn;
        sb.append("rid_n=" + onVar.om0);
        sb.append("&click_type=" + onVar.m0o);
        sb.append("&type=" + onVar.m00);
        sb.append("&cid=" + onVar.omo);
        sb.append("&click_duration=" + onVar.omm);
        sb.append("&key=2000012");
        sb.append("&unit_id=" + onVar.m0m);
        sb.append("&last_url=".concat(String.valueOf(str)));
        sb.append("&code=" + onVar.on0);
        sb.append("&exception=" + onVar.ono);
        sb.append("&landing_type=" + onVar.m0n);
        sb.append("&link_type=" + onVar.mo0);
        sb.append("&click_time=" + onVar.moo + "\n");
        return sb.toString();
    }
}
