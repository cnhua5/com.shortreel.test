package com.thinkup.core.common.on;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class o0 {
    private String m;
    private int m0;
    private int mm;
    private long mn;
    private int mo;
    private String n;
    private String n0;
    private int nm;
    private int nn;
    private String no;
    public int o;
    private String o0;
    private long o00;
    private String om;
    private String on;
    private String oo;

    public o0(String str) {
        this.m = str;
    }

    private String nn() {
        return this.on;
    }

    private int o00() {
        return this.o;
    }

    public final String m() {
        return this.n;
    }

    public final int m0() {
        return this.mm;
    }

    public final String mm() {
        return this.n0;
    }

    public final String mn() {
        return this.no;
    }

    public final long mo() {
        return this.mn;
    }

    public final String n() {
        return this.o0;
    }

    public final int n0() {
        return this.nm;
    }

    public final long nm() {
        return this.o00;
    }

    public final int no() {
        return this.nn;
    }

    public final String o() {
        return this.m;
    }

    public final String o0() {
        return this.oo;
    }

    public final int om() {
        return this.m0;
    }

    public final int on() {
        return this.mo;
    }

    public final String oo() {
        return this.om;
    }

    public final String toString() {
        return "{eventType='" + this.m + "', networkId='" + this.n + "', format='" + this.o0 + "', placementId='" + this.oo + "', sourceId='" + this.om + "', extra='" + this.on + "', month=" + this.m0 + ", day=" + this.mo + ", hour=" + this.mm + ", timeStamp=" + this.mn + ", reqNum=" + this.o + ", app='" + this.n0 + "', networkFormat='" + this.no + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    private void n(int i) {
        this.o = i;
    }

    public final void m(int i) {
        this.nn = i;
    }

    public final void o(long j) {
        this.mn = j;
    }

    public o0(String str, String str2, String str3, long j, int i) {
        this.m = str;
        this.mn = j;
        this.o = i;
        str3.getClass();
        switch (str3) {
            case "network_format":
                this.no = str2;
                break;
            case "source_id":
                this.om = str2;
                break;
            case "format":
                this.o0 = str2;
                break;
            case "network_id":
                this.n = str2;
                break;
            case "app":
                this.n0 = str2;
                break;
            case "placement_id":
                this.oo = str2;
                break;
        }
    }

    public final void m(long j) {
        this.o00 = j;
    }

    public final void o(String str) {
        this.om = str;
    }

    public final void o(int i) {
        this.nm = i;
    }

    public o0(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, int i3, long j) {
        this.m = str;
        this.n0 = str2;
        this.n = str3;
        this.o0 = str4;
        this.no = str5;
        this.oo = str6;
        this.om = str7;
        this.m0 = i;
        this.mo = i2;
        this.mm = i3;
        this.mn = j;
    }
}
